package q40;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class c0 implements yt4.l0 {

    /* renamed from: a */
    public final /* synthetic */ g0 f332936a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f332937b;

    public c0(g0 g0Var, di5.l lVar) {
        this.f332936a = g0Var;
        this.f332937b = lVar;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        m2.j(this.f332936a.f332959d, "sensitivePermissionReqCallback: " + bool, null);
        kotlin.jvm.internal.o.d(bool);
        this.f332937b.invoke(bool);
    }
}
