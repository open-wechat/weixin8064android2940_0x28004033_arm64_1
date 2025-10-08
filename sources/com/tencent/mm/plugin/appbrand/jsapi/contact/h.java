package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Intent;
import android.os.Parcelable;
import android.os.RemoteException;
import android.provider.ContactsContract;
import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import tw4.t4;

/* loaded from: classes10.dex */
public class h implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f75829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f75830e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75831f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f75832g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j f75833h;

    public h(j jVar, c cVar, Activity activity, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f75833h = jVar;
        this.f75829d = cVar;
        this.f75830e = activity;
        this.f75831f = lVar;
        this.f75832g = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ContentValues contentValues;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75831f;
        c cVar = this.f75829d;
        j jVar = this.f75833h;
        Activity activity = this.f75830e;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            Intent intent = new Intent("android.intent.action.INSERT_OR_EDIT", ContactsContract.Contacts.CONTENT_URI);
            intent.setType("vnd.android.cursor.item/person");
            j.C(jVar, intent, cVar, activity, lVar);
            g gVar = new g(this);
            try {
                ue.h.a(activity).j(intent, gVar);
                return;
            } catch (RemoteException e16) {
                m2.e("MicroMsg.JsApiAddPhoneContact", "showAddContactMenu case1, get RemoteException[%s] retry", e16);
                ue.h.a(activity).j(intent, gVar);
                return;
            }
        }
        Intent intent2 = new Intent("android.intent.action.INSERT", ContactsContract.Contacts.CONTENT_URI);
        j.C(jVar, intent2, cVar, activity, lVar);
        Activity activity2 = this.f75830e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(activity2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/contact/JsApiAddPhoneContact$3", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity2, "com/tencent/mm/plugin/appbrand/jsapi/contact/JsApiAddPhoneContact$3", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        f fVar = new f(this);
        try {
            ue.h.a(activity).j(intent2, fVar);
        } catch (RemoteException e17) {
            m2.e("MicroMsg.JsApiAddPhoneContact", "showAddContactMenu case0, get RemoteException[%s] retry", e17);
            try {
                ArrayList<? extends Parcelable> parcelableArrayListExtra = intent2.getParcelableArrayListExtra("data");
                Iterator<? extends Parcelable> it = parcelableArrayListExtra.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        contentValues = null;
                        break;
                    } else {
                        contentValues = (ContentValues) it.next();
                        if (contentValues.containsKey("data15")) {
                            break;
                        }
                    }
                }
                if (contentValues != null) {
                    parcelableArrayListExtra.remove(contentValues);
                }
                intent2.putParcelableArrayListExtra("data", parcelableArrayListExtra);
            } catch (Throwable th6) {
                m2.n("MicroMsg.JsApiAddPhoneContact", th6, "removeContactAvatarDataFromIntent", new Object[0]);
            }
            ue.h.a(activity).j(intent2, fVar);
        }
    }
}
