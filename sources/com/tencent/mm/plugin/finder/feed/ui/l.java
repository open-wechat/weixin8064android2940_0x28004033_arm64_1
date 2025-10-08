package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.al2;
import wq4.go2;

/* loaded from: classes2.dex */
public final class l implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumTimelineUI f104492d;

    public l(FinderAlbumTimelineUI finderAlbumTimelineUI) {
        this.f104492d = finderAlbumTimelineUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int i17 = FinderAlbumTimelineUI.I;
        StringBuilder sb6 = new StringBuilder("[clickMoreMenu] itemId=");
        sb6.append(menuItem.getItemId());
        sb6.append(" getRelatedScene=");
        FinderAlbumTimelineUI finderAlbumTimelineUI = this.f104492d;
        sb6.append(finderAlbumTimelineUI.d7());
        sb6.append(" streamCard=");
        sb6.append(finderAlbumTimelineUI.f7() != null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AlbumTimelineUI", sb6.toString(), null);
        int itemId = menuItem.getItemId();
        com.tencent.mm.plugin.finder.assist.r7 r7Var = com.tencent.mm.plugin.finder.assist.r7.f97042a;
        if (itemId == finderAlbumTimelineUI.G) {
            if (finderAlbumTimelineUI.d7() == 10 || finderAlbumTimelineUI.d7() == 11) {
                go2 go2VarF7 = finderAlbumTimelineUI.f7();
                if (go2VarF7 != null) {
                    al2 al2VarB7 = FinderAlbumTimelineUI.b7(finderAlbumTimelineUI);
                    pp2.f fVar = new pp2.f();
                    fVar.f329444b = r7Var.g(go2VarF7);
                    r7Var.p(finderAlbumTimelineUI, fVar, al2VarB7);
                    return;
                }
                return;
            }
            if (finderAlbumTimelineUI.d7() == 14) {
                pp2.f fVar2 = new pp2.f();
                byte[] byteArrayExtra = finderAlbumTimelineUI.getIntent().getByteArrayExtra("FINDER_SHARE_ALBUM");
                if (byteArrayExtra != null) {
                    fVar2.f329444b.parseFrom(byteArrayExtra);
                }
                r7Var.p(finderAlbumTimelineUI, fVar2, FinderAlbumTimelineUI.b7(finderAlbumTimelineUI));
                return;
            }
            return;
        }
        if (menuItem.getItemId() == finderAlbumTimelineUI.H) {
            if (finderAlbumTimelineUI.d7() == 10 || finderAlbumTimelineUI.d7() == 11) {
                ((q90.z4) ((r90.s4) bv4.n0.c(r90.s4.class))).getClass();
                SnsMethodCalculate.markStartTimeMs("createSnsFinderShareAlbum", "com.tencent.mm.feature.sns.SnsShareObjectService");
                tv0.f fVar3 = new tv0.f();
                SnsMethodCalculate.markEndTimeMs("createSnsFinderShareAlbum", "com.tencent.mm.feature.sns.SnsShareObjectService");
                go2 go2VarF72 = finderAlbumTimelineUI.f7();
                if (go2VarF72 != null) {
                    fVar3.f367121a = r7Var.g(go2VarF72);
                }
                r7Var.q(finderAlbumTimelineUI, fVar3, FinderAlbumTimelineUI.b7(finderAlbumTimelineUI));
                return;
            }
            if (finderAlbumTimelineUI.d7() == 14) {
                ((q90.z4) ((r90.s4) bv4.n0.c(r90.s4.class))).getClass();
                SnsMethodCalculate.markStartTimeMs("createSnsFinderShareAlbum", "com.tencent.mm.feature.sns.SnsShareObjectService");
                tv0.f fVar4 = new tv0.f();
                SnsMethodCalculate.markEndTimeMs("createSnsFinderShareAlbum", "com.tencent.mm.feature.sns.SnsShareObjectService");
                byte[] byteArrayExtra2 = finderAlbumTimelineUI.getIntent().getByteArrayExtra("FINDER_SHARE_ALBUM");
                if (byteArrayExtra2 != null) {
                    fVar4.f367121a.parseFrom(byteArrayExtra2);
                }
                r7Var.q(finderAlbumTimelineUI, fVar4, FinderAlbumTimelineUI.b7(finderAlbumTimelineUI));
            }
        }
    }
}
