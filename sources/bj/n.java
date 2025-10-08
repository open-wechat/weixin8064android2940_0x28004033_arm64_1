package bj;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f16409d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(boolean z16) {
        super(1);
        this.f16409d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.AppBrand.MagicPlayableService", "playableLibrary injected: " + it + ", useNativeJs:" + this.f16409d, null);
        return f0.f319900a;
    }
}
