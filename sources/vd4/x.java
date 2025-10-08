package vd4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f381144d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(c0 c0Var) {
        super(0);
        this.f381144d = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c0 c0Var = this.f381144d;
        q1 q1Var = c0Var.f380987e;
        if (q1Var != null) {
            if (c0Var.f381000r == 2) {
                if (q1Var.C == null) {
                    q1Var.C = new ud4.c();
                }
                q1Var.G = true;
                m2.j("MicroMsg.VoipRenderProcExternalTexture", "render YT face-beauty algorithm", null);
            } else {
                sd4.c cVar = sd4.c.f354941a;
                if ((sd4.c.f354942b != null) && q1Var.C == null) {
                    q1Var.C = new ud4.c();
                }
                q1Var.G = false;
            }
            q1Var.f346935e = 2;
        }
        return oh5.f0.f319900a;
    }
}
