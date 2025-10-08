package a95;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f1843d = new c0();

    public c0() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).longValue();
        m2.j("MicroMsg.MVR.VoIPMPRenderLogic", "on cam frame", null);
        return Boolean.TRUE;
    }
}
