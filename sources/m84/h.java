package m84;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import pa0.z2;
import vj.q8;

/* loaded from: classes4.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h f303571d = new h();

    public h() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(!((z2) ((q8) n0.c(q8.class))).ma());
        m2.j("MicroMsg.TingChatRoomFloatBallHelper", "enableStopIfNotFloatBallPermission " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
