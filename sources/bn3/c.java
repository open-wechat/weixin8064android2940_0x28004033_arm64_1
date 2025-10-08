package bn3;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.provider.ContactsContract;
import android.view.LayoutInflater;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.i1;
import gj4.y2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import tw4.h4;
import wk5.n0;

/* loaded from: classes.dex */
public final class c extends cn3.c {

    /* renamed from: e */
    public static final c f17126e = new c();

    public static final void e(c cVar, Context context, String str) {
        cVar.getClass();
        Intent intent = new Intent("android.intent.action.INSERT_OR_EDIT", ContactsContract.Contacts.CONTENT_URI);
        intent.setType("vnd.android.cursor.item/person");
        intent.putExtra("phone", str);
        if (x8.I0(context, intent, false, false)) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/scanner/box/jsapi/JsApiAddToAddressBook", "phoneModifyContact", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/scanner/box/jsapi/JsApiAddToAddressBook", "phoneModifyContact", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (Exception e16) {
                m2.n("MicroMsg.JsApiOpenDialPad", e16, "", new Object[0]);
            }
        }
    }

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) throws Resources.NotFoundException {
        String[] stringArray;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("phoneNum");
        if (str == null) {
            str = "";
        }
        String string = n0.q0(str).toString();
        m2.j("MicroMsg.JsApiOpenDialPad", "ScanJsApi-Call doAddToAddressBook phoneNum: " + string, null);
        boolean z16 = string == null || n0.K(string);
        gj4.g gVar = env.f247399d;
        if (z16) {
            m2.e("MicroMsg.JsApiOpenDialPad", "ScanJsApi-Call doAddToAddressBook param is empty", null);
            HashMap map = new HashMap();
            map.put("ret", "1");
            gVar.c(msg.f247558c, msg.f247564i + ":param invalid", map);
        } else {
            if (f() && x8.I0(a3.f181960a, new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI), false, false)) {
                stringArray = env.f247396a.getResources().getStringArray(R.array.a2);
                kotlin.jvm.internal.o.d(stringArray);
            } else {
                stringArray = f() ? new String[]{env.f247396a.getResources().getString(R.string.ia2)} : new String[]{env.f247396a.getResources().getString(R.string.ia3)};
            }
            Context context = env.f247396a;
            LayoutInflater.from(context);
            i1 i1Var = new i1(context, 1, false);
            ArrayList arrayList = new ArrayList();
            new ArrayList();
            a aVar = new a(stringArray);
            b bVar = new b(env, string);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                h4 h4Var = (h4) ((MenuItem) it.next());
                h4Var.f367668x = null;
                h4Var.f367669y = null;
            }
            arrayList.clear();
            ArrayList arrayList2 = new ArrayList();
            String[] strArr = aVar.f17123d;
            int length = strArr.length;
            for (int i16 = 0; i16 < length; i16++) {
                String str2 = strArr[i16];
                h4 h4Var2 = new h4(context, i16, 0);
                h4Var2.f367656i = str2;
                arrayList2.add(h4Var2);
            }
            if (arrayList2.size() == 0) {
                m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
            } else {
                i1Var.f198461i = aVar;
                i1Var.f198469q = bVar;
                i1Var.f198453d = null;
                i1Var.E = null;
                i1Var.u();
            }
            HashMap map2 = new HashMap();
            map2.put("ret", "0");
            gVar.c(msg.f247558c, msg.f247564i + ":ok", map2);
        }
        return true;
    }

    @Override // gj4.q2
    public String c() {
        return "addToAddressBook";
    }

    public final boolean f() {
        Context context = a3.f181960a;
        Intent intent = new Intent("android.intent.action.INSERT");
        intent.setType("vnd.android.cursor.dir/contact");
        intent.putExtra("phone", "10086");
        return x8.I0(context, intent, false, false);
    }
}
