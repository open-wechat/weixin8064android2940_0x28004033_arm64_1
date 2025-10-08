package jq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l f281964d = new l();

    public l() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        bq.v.f17352a.a(false);
        long jH1 = x8.H1(r0.c().getInt("designer_sync_time", 0));
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_emoji_designer_sync_interval, x61.r0.CTRL_INDEX);
        m2.j("MicroMsg.EmojiPackSyncManager", "checkStart: " + (jH1 / 3600) + ", " + iSa, null);
        if (iSa > 0 && jH1 > iSa * 3600 && o.f281970e == null) {
            o oVar = new o();
            o.f281970e = oVar;
            oVar.a();
        }
        return oh5.f0.f319900a;
    }
}
