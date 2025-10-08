package qo4;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelbiz.WXOpenBusinessView;
import com.tencent.mm.pluginsdk.ui.tools.e5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public final class e2 {

    /* renamed from: a, reason: collision with root package name */
    public static final e2 f338499a = new e2();

    public static final boolean a(Context context, z1 referer, String businessType, String str, a2 a2Var) {
        kotlin.jvm.internal.o.g(referer, "referer");
        kotlin.jvm.internal.o.g(businessType, "businessType");
        String strA = referer.a();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(businessType);
        sb6.append('#');
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        String string = sb6.toString();
        StringBuilder sb7 = new StringBuilder("handle for sessionId:");
        sb7.append(string);
        sb7.append(", context:");
        sb7.append(context);
        sb7.append(", appId:");
        sb7.append(strA);
        sb7.append(", businessType:");
        sb7.append(businessType);
        sb7.append(", query:");
        sb7.append(str == null ? "" : str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenBusinessViewAsLiteAppHandler", sb7.toString(), null);
        Activity activityA = mt4.a.a(context);
        AppCompatActivity appCompatActivity = activityA instanceof AppCompatActivity ? (AppCompatActivity) activityA : null;
        kotlinx.coroutines.x0 x0VarB = appCompatActivity != null ? us4.m.b(appCompatActivity) : us4.m.f375432a;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(x0VarB, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new d2(string, context, strA, businessType, str, a2Var, null), 2, null);
        return true;
    }

    public final void b(String str, String str2, String str3, int i16, String str4, String str5) {
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
        if (mVarG == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenBusinessViewAsLiteAppHandler", "sendRespToApp for appId:" + str + " sessionId:" + str3 + ", app info not found", null);
            return;
        }
        Bundle bundle = new Bundle();
        WXOpenBusinessView.Resp resp = new WXOpenBusinessView.Resp(bundle);
        resp.errCode = i16;
        resp.errStr = str4;
        resp.extMsg = str5;
        resp.openId = mVarG.field_openId;
        resp.businessType = str2;
        resp.transaction = e5.f181148a;
        resp.toBundle(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = mVarG.field_packageName;
        args.bundle = bundle;
        com.tencent.mm.pluginsdk.model.app.k1.g(bundle);
        com.tencent.mm.pluginsdk.model.app.k1.h(bundle);
        args.flags = 268435456;
        MMessageActV2.send(a3.f181960a, args);
    }
}
