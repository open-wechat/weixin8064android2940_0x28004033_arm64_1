package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.h24;
import wq4.q04;
import wq4.v04;

/* loaded from: classes2.dex */
public final class p1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ sf2.k0 f98524d;

    public p1(sf2.k0 k0Var) {
        this.f98524d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderDraftInfoConvert$updateProgress$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        im2.e0 e0Var = im2.e0.f270956a;
        e30 draft = this.f98524d.f355439d;
        kotlin.jvm.internal.o.g(draft, "draft");
        com.tencent.mm.sdk.platformtools.m2.j("LogPost.FinderPostManager", "Finder.PostLog repost draft " + draft.field_localId + ", " + draft.field_objectId, null);
        e30 e30VarO0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Wc().O0(draft.field_localId);
        if (e30VarO0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("LogPost.FinderPostManager", "repost draftItem empty, " + draft.E0(), null);
        } else {
            e30VarO0.field_localFlag = 1;
            FinderItem finderItemY0 = e30VarO0.y0();
            v04 postInfo = finderItemY0.getPostInfo();
            postInfo.set(1, 0);
            postInfo.set(4, 0);
            if (postInfo.getInteger(2) == 2) {
                postInfo.set(2, 0);
            }
            Iterator<T> it = finderItemY0.getMediaList().iterator();
            while (it.hasNext()) {
                h24 h24Var = (h24) ((q04) it.next()).getCustom(14);
                if (h24Var != null) {
                    h24Var.set(7, 0);
                }
            }
            FinderFeedReportObject finderFeedReportObject = finderItemY0.field_reportObject;
            if (finderFeedReportObject != null) {
                finderFeedReportObject.setClickRepostCount(finderFeedReportObject.getClickRepostCount() + 1);
                j42.j0.b(finderFeedReportObject, "clickRepost");
            }
            if (finderItemY0.isMvFeed()) {
                Iterator<T> it5 = finderItemY0.getClipListExt().iterator();
                while (it5.hasNext()) {
                    Iterator<T> it6 = ((FinderItem) it5.next()).getMediaList().iterator();
                    while (it6.hasNext()) {
                        h24 h24Var2 = (h24) ((q04) it6.next()).getCustom(14);
                        if (h24Var2 != null) {
                            h24Var2.set(7, 0);
                        }
                    }
                }
            }
            dl2.n.f214857a.b(e30VarO0);
            e0Var.c();
            boolean zIsLongVideo = e30VarO0.y0().isLongVideo();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.B(1718L, 15L, 1L);
            if (zIsLongVideo) {
                g0Var.B(1719L, 15L, 1L);
            }
            boolean zIsLongVideo2 = e30VarO0.y0().isLongVideo();
            g0Var.B(1718L, 42L, 1L);
            if (zIsLongVideo2) {
                g0Var.B(1719L, 42L, 1L);
            }
            if (e30VarO0.y0().isLongVideo()) {
                g0Var.B(1718L, 53L, 1L);
                g0Var.B(1719L, 53L, 1L);
            }
            FeedPostProgressEvent feedPostProgressEvent = new FeedPostProgressEvent();
            long j16 = e30VarO0.field_localId;
            dl.ha haVar = feedPostProgressEvent.f51597g;
            haVar.f213014a = j16;
            haVar.f213015b = e30VarO0.getPostInfo().getInteger(4);
            feedPostProgressEvent.e();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderDraftInfoConvert$updateProgress$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
