package lu;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f300529d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_magic_brandecs_subscribe_rec_android, 0) == 1);
        m2.j("MicroMsg.BizFlutterDynamicCardHelper", "openEcsTLSubscribeMagicCard," + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
