package eq;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.t2;
import ht4.e0;
import iw1.d0;

/* loaded from: classes4.dex */
public final class e extends t2 {

    /* renamed from: r */
    public static final e0 f223044r = t2.initAutoDBInfo(e.class);

    @Override // gl.t2, ht4.f0
    public e0 getDBInfo() {
        e0 info = f223044r;
        kotlin.jvm.internal.o.f(info, "info");
        return info;
    }

    public final boolean y0() {
        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(d0.clicfg_emoji_suggest_remote_request_interval, 24);
        m2.j("MicroMsg.EmojiSuggestCacheInfo", "needUpdate: config " + iSa, null);
        return x8.H1((long) this.field_updateTime) > ((long) iSa) * 3600;
    }
}
