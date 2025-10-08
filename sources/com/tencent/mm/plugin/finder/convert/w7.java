package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import java.util.Map;
import wq4.q04;

/* loaded from: classes2.dex */
public final class w7 {
    public w7(kotlin.jvm.internal.i iVar) {
    }

    public final int a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (od.S > 0) {
            return com.tencent.mm.plugin.finder.assist.g4.f96694a.d(context, od.S, 14.0f);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "getRecommendTvMaxWords realMaxRecommendTvWidth=" + od.S + '!', null);
        return 0;
    }

    public final Map b(FinderItem finderItem) {
        if (finderItem == null) {
            return null;
        }
        oh5.l[] lVarArr = new oh5.l[7];
        lVarArr[0] = new oh5.l("feed_id", ah0.v.t(finderItem.getFeedObject().getId()));
        lVarArr[1] = new oh5.l("session_buffer", finderItem.getFeedObject().getSessionBuffer());
        lVarArr[2] = new oh5.l("finder_username", finderItem.getFeedObject().getUsername());
        lVarArr[3] = new oh5.l("media_type", Integer.valueOf(finderItem.getMediaType()));
        q04 q04Var = (q04) ph5.n0.X(finderItem.getMediaList());
        lVarArr[4] = new oh5.l("video_duration_time", String.valueOf(q04Var != null ? q04Var.getInteger(3) : 0));
        long localId = finderItem.field_id;
        if (localId == 0) {
            localId = finderItem.getLocalId();
        }
        lVarArr[5] = new oh5.l("long_video_id", ah0.v.t(localId));
        lVarArr[6] = new oh5.l("feed_display_type", "1");
        return ph5.c1.j(lVarArr);
    }

    public final void c(MMActivity activity, BaseFinderFeed item, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(item, "item");
        Object objA = d05.z.f207384a.a(activity).a(jz.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        g42.d dVarR = pp2.k9.R((pp2.k9) objA, 0, 1, null);
        if (dVarR != null) {
            b32.s1 contact = item.getContact();
            boolean z17 = contact != null && contact.field_liveStatus == 1;
            if (z16) {
                g42.a aVar = new g42.a(9, item.getItemId());
                aVar.f236007g = new g42.c(2, z17, false, 0, 0L, 0, 60, null);
                dVarR.a(aVar);
            } else {
                g42.a aVar2 = new g42.a(9, item.getItemId());
                aVar2.f236007g = new g42.c(1, z17, false, 0, 0L, 0, 60, null);
                dVarR.a(aVar2);
            }
        }
    }
}
