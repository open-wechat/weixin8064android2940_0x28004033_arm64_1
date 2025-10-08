package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class fj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f100865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f100866e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj(zk zkVar, long j16) {
        super(0);
        this.f100865d = zkVar;
        this.f100866e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderItem feedObject;
        xm2.o9 videoView;
        zk zkVar = this.f100865d;
        Object obj = zkVar.f().f20435i;
        sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
        long j16 = this.f100866e;
        if (j16 > 10000) {
            if (((Number) ((o32.g) ((oh5.n) a20.Z5).getValue()).p()).intValue() != 1) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "show remind dialog not open", null);
            } else {
                String stringExtra = zkVar.f105435d.getIntent().getStringExtra("FLOAT_BALL_KEY");
                boolean z16 = false;
                if (!(!(stringExtra == null || stringExtra.length() == 0))) {
                    if (r1Var != null && zkVar.f105454z == r1Var.getItemId()) {
                        z16 = true;
                    }
                    if (z16) {
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "same feed id", null);
                    } else {
                        zkVar.f().n(R.id.frs).getLocationInWindow(new int[2]);
                        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) zkVar.f().n(R.id.e_k);
                        long videoDurationMs = (finderVideoLayout == null || (videoView = finderVideoLayout.getVideoView()) == null) ? 0L : videoView.getVideoDurationMs();
                        if (videoDurationMs <= 0) {
                            videoDurationMs = 1000 * ((r1Var == null || (feedObject = r1Var.getFeedObject()) == null) ? 0L : feedObject.getVideoDuration());
                        }
                        if (videoDurationMs > 0) {
                            com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "setupSeekLayoutRemindDialog, timeMill:" + j16 + ", duration:" + videoDurationMs, null);
                            double width = ((double) ((FinderVideoLayout) zkVar.f().n(R.id.e_k)).getWidth()) * 0.15d;
                            Context context = zkVar.f().f20431e;
                            kotlin.jvm.internal.o.f(context, "getContext(...)");
                            ef2.k kVar = new ef2.k(context);
                            kVar.e((int) width, r12[1] - 8);
                            zkVar.B = kVar;
                            kVar.show();
                            ah0.v.T(3500L, new tk(zkVar));
                        }
                    }
                }
            }
        }
        c75.c cVar = (c75.c) zkVar.f().f20435i;
        long itemId = cVar != null ? cVar.getItemId() : 0L;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "[checkSeek] video feedId=" + ah0.v.t(itemId) + " seekTime=" + j16, null);
        ((to2.i2) d05.u.f207372a.e(dz0.w6.class).a(to2.i2.class)).A3(itemId);
        Object obj2 = zkVar.f().f20435i;
        sf2.r1 r1Var2 = obj2 instanceof sf2.r1 ? (sf2.r1) obj2 : null;
        if (r1Var2 != null) {
            r1Var2.f355561f = true;
        }
        FinderVideoLayout finderVideoLayout2 = (FinderVideoLayout) zkVar.f().n(R.id.e_k);
        if (finderVideoLayout2 != null) {
            FinderVideoLayout.Z(finderVideoLayout2, this.f100866e, 3, 0.0f, false, null, 28, null);
        }
        return oh5.f0.f319900a;
    }
}
