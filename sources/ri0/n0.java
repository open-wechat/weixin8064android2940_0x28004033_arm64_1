package ri0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o0 f346206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(o0 o0Var) {
        super(0);
        this.f346206d = o0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        o0 o0Var = this.f346206d;
        boolean z16 = false;
        if (o0Var.O && (str = o0Var.P) != null) {
            boolean z17 = false;
            for (String str2 : wk5.n0.b0(str, new String[]{"$"}, false, 0, 6, null)) {
                String str3 = o0Var.N;
                if (str3 != null && wk5.n0.y(str3, str2, false)) {
                    m2.j("MicroMsg.GLTextureRenderProc", "should use direct rendering", null);
                    z17 = true;
                }
            }
            z16 = z17;
        }
        return Boolean.valueOf(z16);
    }
}
