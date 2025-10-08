package iv2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.Launch3RdAppEvent;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.pluginsdk.model.app.v4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.li;
import ds.q0;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import org.json.JSONException;
import wq4.hr3;

/* loaded from: classes15.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f272670d;

    /* renamed from: e */
    public final /* synthetic */ int f272671e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.modelbase.o f272672f;

    /* renamed from: g */
    public final /* synthetic */ v f272673g;

    public u(v vVar, int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        this.f272673g = vVar;
        this.f272670d = i16;
        this.f272671e = i17;
        this.f272672f = oVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, NoSuchAlgorithmException {
        String strN;
        Signature[] signatureArrA;
        Signature signature;
        String strN2;
        int i16;
        int i17 = this.f272670d;
        v vVar = this.f272673g;
        if (i17 != 0 || this.f272671e != 0) {
            vVar.f272683p.f134947f.a("check fail");
            return;
        }
        hr3 hr3Var = (hr3) this.f272672f.f66621b.f66604a;
        if (vVar.f272674d.booleanValue() && (i16 = hr3Var.f400984e) != 0) {
            if (i16 != 2) {
                vVar.f272683p.f134947f.a("check fail");
                return;
            } else {
                vVar.f272683p.f134947f.a("check fail forbidden scene");
                return;
            }
        }
        q0 q0Var = (q0) bv4.n0.c(q0.class);
        t tVar = new t(this);
        ((cs.q0) q0Var).getClass();
        v4 v4Var = new v4(tVar);
        m2.j("LiteAppJsApiLaunchApplication", "launchApplication check result(showType : %d, errCode : %d)", Integer.valueOf(hr3Var.f400985f), Integer.valueOf(hr3Var.f400984e));
        Context context = a3.f181960a;
        if (!x8.K0(vVar.f272675e)) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(vVar.f272675e));
            intent.addFlags(268435456);
            List listW1 = x8.w1(context, intent);
            if ((listW1 != null && !listW1.isEmpty()) || x8.v0(a3.f181960a)) {
                if (TextUtils.isEmpty(intent.getPackage()) && listW1 != null && listW1.size() == 1) {
                    ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                    ResolveInfo resolveInfo = (ResolveInfo) listW1.get(0);
                    ((cs.c) i0Var).getClass();
                    strN2 = com.tencent.mm.pluginsdk.model.app.w.n(resolveInfo);
                } else {
                    strN2 = intent.getPackage();
                }
                String str = a3.f181961b;
                if (str == null) {
                    str = "";
                }
                if (!str.equals(strN2)) {
                    v4Var.b(((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ka(context, intent, null, hr3Var.f400985f, v4Var, vVar.f272676f));
                    return;
                }
            }
        }
        if (!x8.K0(vVar.f272677g) && !x8.K0(vVar.f272678h) && (signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(context, vVar.f272677g, false)) != null && (signature = signatureArrA[0]) != null) {
            String strG = rj.k.g(signature.toByteArray());
            if (strG == null || !strG.equalsIgnoreCase(vVar.f272678h)) {
                m2.j("LiteAppJsApiLaunchApplication", "launchApplication signature not match", null);
            } else {
                try {
                    Intent launchIntentForPackage = a3.f181960a.getPackageManager().getLaunchIntentForPackage(vVar.f272677g);
                    if (launchIntentForPackage != null) {
                        Bundle bundle = new Bundle();
                        k1.i(bundle, vVar.f272679i);
                        launchIntentForPackage.putExtras(bundle);
                        launchIntentForPackage.addFlags(268435456);
                        ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
                        Bundle bundle2 = vVar.f272676f;
                        ((cs.c) i0Var2).getClass();
                        v4Var.b(com.tencent.mm.pluginsdk.model.app.w.u(context, launchIntentForPackage, null, v4Var, bundle2));
                        return;
                    }
                } catch (Exception e16) {
                    m2.e("LiteAppJsApiLaunchApplication", "launchApplication getLaunchIntentForPackage, %s", e16.getMessage());
                }
            }
        }
        WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
        wXAppExtendObject.extInfo = vVar.f272680m;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXAppExtendObject);
        wXMediaMessage.sdkVer = Build.SDK_INT;
        wXMediaMessage.messageExt = vVar.f272680m;
        Launch3RdAppEvent launch3RdAppEvent = new Launch3RdAppEvent();
        li liVar = launch3RdAppEvent.f51808g;
        liVar.f213510a = wXMediaMessage;
        liVar.f213511b = vVar.f272681n;
        liVar.f213512c = hr3Var.f400985f;
        liVar.f213513d = context;
        liVar.f213515f = vVar.f272676f;
        liVar.f213516g = vVar.f272677g;
        liVar.f213517h = vVar.f272682o.booleanValue();
        liVar.f213514e = v4Var;
        launch3RdAppEvent.e();
        boolean zU = launch3RdAppEvent.f51809h.f213589a;
        if (!zU && !x8.K0(vVar.f272681n) && !x8.K0(vVar.f272679i)) {
            String str2 = vVar.f272681n + "://" + vVar.f272679i;
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str2));
            m2.j("LiteAppJsApiLaunchApplication", "launchApplication by opensdk failed, try to launch by scheme(%s).", str2);
            intent2.addFlags(268435456);
            List listW12 = x8.w1(context, intent2);
            if ((listW12 != null && !listW12.isEmpty()) || x8.v0(a3.f181960a)) {
                if (TextUtils.isEmpty(intent2.getPackage()) && listW12 != null && listW12.size() == 1) {
                    ds.i0 i0Var3 = (ds.i0) bv4.n0.c(ds.i0.class);
                    ResolveInfo resolveInfo2 = (ResolveInfo) listW12.get(0);
                    ((cs.c) i0Var3).getClass();
                    strN = com.tencent.mm.pluginsdk.model.app.w.n(resolveInfo2);
                } else {
                    strN = intent2.getPackage();
                }
                String str3 = a3.f181961b;
                if (!(str3 != null ? str3 : "").equals(strN)) {
                    v4Var.f178878c = false;
                    v4Var.f178877b = false;
                    v4Var.f178879d = false;
                    v4Var.f178876a = false;
                    ds.i0 i0Var4 = (ds.i0) bv4.n0.c(ds.i0.class);
                    Bundle bundle3 = vVar.f272676f;
                    ((cs.c) i0Var4).getClass();
                    zU = com.tencent.mm.pluginsdk.model.app.w.u(context, intent2, null, v4Var, bundle3);
                }
            }
        }
        v4Var.b(zU);
    }
}
