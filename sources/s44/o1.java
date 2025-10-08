package s44;

import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import e64.g2;
import java.util.LinkedList;
import java.util.Stack;
import nt0.kc;

/* loaded from: classes10.dex */
public abstract class o1 {
    public static final void a(d1 d1Var) {
        kotlin.jvm.internal.o.g(d1Var, "<this>");
        long jC = kc.c();
        d1Var.f218986m = jC;
        d1Var.G = String.valueOf(jC);
        String str = d1Var.f218984h;
        if (str == null || wk5.n0.K(str)) {
            f64.r rVar = (f64.r) ((z0) bv4.n0.c(z0.class));
            Stack stack = rVar.f226134d;
            if (stack.empty()) {
                rVar.sa();
            }
            Object objPeek = stack.peek();
            kotlin.jvm.internal.o.f(objPeek, "peek(...)");
            d1Var.f218984h = (String) objPeek;
        }
        d1Var.F = ((Number) f64.o.f226133a.d(p64.f1.a(), false).f319907d).longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean b(d1 d1Var) {
        e64.o0 o0Var;
        e64.o0 o0Var2;
        e64.o0 o0Var3;
        LinkedList linkedList;
        e64.g0 g0Var;
        e64.o0 o0Var4;
        e64.o0 o0Var5;
        e64.o0 o0Var6;
        kotlin.jvm.internal.o.g(d1Var, "<this>");
        StringBuilder sb6 = new StringBuilder("[isJumpPick] B1=");
        sb6.append(p64.i.a().I());
        sb6.append(" B2=");
        sb6.append(p64.i.a().F());
        sb6.append(" isIconValidForSet=");
        p64.f fVarA = p64.i.a();
        e64.b0 b0Var = d1Var.f218980d;
        String str = null;
        str = null;
        sb6.append(fVarA.z((b0Var == null || (o0Var6 = b0Var.f219018g) == null) ? null : o0Var6.f219264e));
        sb6.append(" setStatusMode=");
        sb6.append(d1Var.f218992s);
        sb6.append(" iconId=");
        e64.b0 b0Var2 = d1Var.f218980d;
        sb6.append((b0Var2 == null || (o0Var5 = b0Var2.f219018g) == null) ? null : o0Var5.f219264e);
        sb6.append(",action=");
        p64.f fVarA2 = p64.i.a();
        e64.b0 b0Var3 = d1Var.f218980d;
        e64.o1 o1VarJ = fVarA2.j((b0Var3 == null || (o0Var4 = b0Var3.f219018g) == null) ? null : o0Var4.f219264e);
        sb6.append((o1VarJ == null || (linkedList = o1VarJ.f219280f) == null || (g0Var = (e64.g0) linkedList.getFirst()) == null) ? null : g0Var.toJSON());
        m2.j("SetStatusParam", sb6.toString(), null);
        if (d1Var.f218992s == 1) {
            return false;
        }
        if (p64.i.a().I()) {
            e64.b0 b0Var4 = d1Var.f218980d;
            String str2 = (b0Var4 == null || (o0Var3 = b0Var4.f219018g) == null) ? null : o0Var3.f219264e;
            if ((str2 == null || str2.length() == 0) != false) {
                e64.b0 b0Var5 = d1Var.f218980d;
                e64.o0 o0Var7 = b0Var5 != null ? b0Var5.f219018g : null;
                if (o0Var7 != null) {
                    o0Var7.f219264e = "1080";
                }
                return false;
            }
        }
        if (p64.i.a().F()) {
            e64.b0 b0Var6 = d1Var.f218980d;
            String str3 = (b0Var6 == null || (o0Var2 = b0Var6.f219018g) == null) ? null : o0Var2.f219264e;
            if ((str3 == null || str3.length() == 0) != false) {
                e64.b0 b0Var7 = d1Var.f218980d;
                e64.o0 o0Var8 = b0Var7 != null ? b0Var7.f219018g : null;
                if (o0Var8 != null) {
                    o0Var8.f219264e = "userdefine";
                }
                return false;
            }
        }
        e64.b0 b0Var8 = d1Var.f218980d;
        if (b0Var8 != null && (o0Var = b0Var8.f219018g) != null) {
            str = o0Var.f219264e;
        }
        return TextUtils.isEmpty(str) || !p64.i.a().z(str);
    }

    public static final void c(d1 d1Var, ResultReceiver resultReceiver, String str, int i16, int i17) {
        g2 g2Var = new g2();
        g2Var.f219107f = true;
        e64.b0 b0Var = d1Var.f218980d;
        if (b0Var.f219025q == 0) {
            b0Var.f219025q = kc.e();
        }
        b0Var.f219026r = b0Var.f219025q + 86400;
        if (g2Var.f219107f) {
            p64.z0 z0Var = p64.z0.f325517a;
            b0Var.f219032x = z0Var.a(z0Var.c());
        }
        if (x8.K0(str)) {
            b0Var.f219017f = 0;
        } else {
            b0Var.f219017f = 1;
            g2Var.f219108g = str;
            g2Var.f219109h = str;
            b0Var.f219030v = i16;
            b0Var.f219031w = i17;
            g2Var.f219107f = false;
        }
        if (r1.i()) {
            b0Var.f219029u |= 64;
        }
        b0Var.f219029u = p64.z0.f325517a.f(b0Var.f219029u);
        g2Var.f219105d = b0Var;
        String str2 = g2Var.f219116r;
        if (str2 == null) {
            str2 = "";
        }
        g2Var.f219116r = str2;
        ((rd5.t0) rd5.t0.f344539d).h(new d64.k(g2Var), "MicroMsg.TextStatus.UploadPackHelper");
        if (resultReceiver != null) {
            e64.w wVar = new e64.w();
            e64.b0 b0Var2 = g2Var.f219105d;
            wVar.f219362e = b0Var2.f219018g.f219264e;
            wVar.f219361d = b0Var2.f219014J;
            Bundle bundle = new Bundle();
            bundle.putByteArray("select_status_info", wVar.toByteArray());
            resultReceiver.send(-1, bundle);
        }
    }
}
