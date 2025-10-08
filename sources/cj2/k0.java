package cj2;

import com.tencent.mm.sdk.platformtools.m2;
import g32.p2;
import g32.s2;
import java.util.List;

/* loaded from: classes2.dex */
public final class k0 implements p2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f24120a;

    public k0(i1 i1Var) {
        this.f24120a = i1Var;
    }

    @Override // g32.p2
    public void a(int i16, int i17, String str, s2 resp, List interceptors) {
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g(interceptors, "interceptors");
        m2.j(this.f24120a.f24096c, "onCgiBack: enter load cgi back", null);
    }
}
