package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class l1 implements pp4.g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f178729a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f178730b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pp4.d f178731c;

    public l1(Context context, Intent intent, pp4.d dVar) {
        this.f178729a = context;
        this.f178730b = intent;
        this.f178731c = dVar;
    }

    @Override // pp4.g0
    public void a(int i16, int i17, Intent intent) {
        Intent intent2 = this.f178730b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ApplicationUtil", "onRequestPermissionsResult, resultCode = %d", Integer.valueOf(i17));
        pp4.d dVar = this.f178731c;
        if (i17 != -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ApplicationUtil", "no get!!!", null);
            co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.h9z, 1).show();
            if (dVar != null) {
                dVar.a(false);
                return;
            }
            return;
        }
        try {
            Context context = this.f178729a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginsdk/model/app/ApplicationUtil$1", "onRequestPermissionsResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/pluginsdk/model/app/ApplicationUtil$1", "onRequestPermissionsResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ApplicationUtil", e16, "install app failed! %s", intent2);
        }
        if (dVar != null) {
            dVar.a(true);
        }
    }
}
