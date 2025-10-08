package q84;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import pa0.z2;
import vj.q8;

/* loaded from: classes4.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f333692d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(!((z2) ((q8) n0.c(q8.class))).ma());
        m2.j("MicroMsg.TingRadioChannelFloatBallHelper", "enableStopIfNotFloatBallPermission " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
