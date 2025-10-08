package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;

/* loaded from: classes2.dex */
public final class co extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ lo f126007d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co(lo loVar) {
        super(1);
        this.f126007d = loVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderCommentFooter footer;
        int iIntValue = ((Number) obj).intValue();
        lo loVar = this.f126007d;
        if (iIntValue != 0) {
            FinderCommentDrawer finderCommentDrawer = loVar.C3().L;
            FinderCommentFooter footer2 = finderCommentDrawer != null ? finderCommentDrawer.getFooter() : null;
            if (footer2 != null) {
                footer2.setFrozen(true);
            }
        } else {
            FinderCommentDrawer finderCommentDrawer2 = loVar.C3().L;
            if (finderCommentDrawer2 != null && (footer = finderCommentDrawer2.getFooter()) != null) {
                footer.postDelayed(new bo(loVar), 500L);
            }
        }
        return oh5.f0.f319900a;
    }
}
