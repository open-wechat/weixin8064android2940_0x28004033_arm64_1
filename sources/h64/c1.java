package h64;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class c1 implements s44.g1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s44.g1 f259414a;

    public c1(s44.g1 g1Var) {
        this.f259414a = g1Var;
    }

    @Override // s44.g1
    public final void onFinishAction(int i16, String str, e64.r0 r0Var) {
        String string;
        String str2;
        StringBuilder sb6 = new StringBuilder("onFinishAction result:");
        sb6.append(i16);
        sb6.append(", errMsg:");
        sb6.append(str);
        sb6.append(", resultInfo:");
        if (r0Var != null) {
            StringBuilder sb7 = new StringBuilder("resultInfo: action:");
            sb7.append(r0Var.f219322d);
            sb7.append(" ResultSetTextStatus:");
            e64.w wVar = r0Var.f219323e;
            if (wVar != null) {
                str2 = "iconId:" + wVar.f219362e + " iconDesc:" + wVar.f219361d;
            } else {
                str2 = null;
            }
            sb7.append(str2);
            string = sb7.toString();
        } else {
            string = null;
        }
        sb6.append(string);
        m2.j("MicroMsg.TextStatus.TextStatusActionService", sb6.toString(), null);
        s44.g1 g1Var = this.f259414a;
        if (g1Var != null) {
            g1Var.onFinishAction(i16, str, r0Var);
        }
    }
}
