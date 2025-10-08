package ih4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final y f270129d = new y();

    public y() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Long lValueOf = Long.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Ba(d0.clicfg_web_prefetch_download_pkg_interval, 3600000L));
        m2.j("MicroMsg.WebCanvasStorageLogic", "download prefetch pkg on interval " + lValueOf.longValue(), null);
        return lValueOf;
    }
}
