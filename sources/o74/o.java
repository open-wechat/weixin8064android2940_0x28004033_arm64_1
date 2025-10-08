package o74;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final o f317234d = new o();

    public o() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        z74.s sVar = new z74.s();
        r listener = r.f317237d;
        kotlin.jvm.internal.o.g(listener, "listener");
        sVar.f442541e.add(listener);
        m2.j("MicroMsg.TingMusicPlayerManager", "addPlayTaskControllerListener:" + listener, null);
        sVar.f442540d.add(listener);
        return sVar;
    }
}
