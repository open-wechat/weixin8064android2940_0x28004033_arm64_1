package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.Map;

/* loaded from: classes3.dex */
public final class d6 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124023a;

    public d6(FinderCommentFooter finderCommentFooter) {
        this.f124023a = finderCommentFooter;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[1];
        FinderItem feedObj = this.f124023a.getFeedObj();
        lVarArr[0] = new oh5.l("feed_id", ah0.v.t(feedObj != null ? feedObj.getId() : 0L));
        return ph5.c1.k(lVarArr);
    }
}
