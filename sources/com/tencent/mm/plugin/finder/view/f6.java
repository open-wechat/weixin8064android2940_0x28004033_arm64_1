package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.api.IEmojiInfo;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124183d;

    public f6(FinderCommentFooter finderCommentFooter) {
        this.f124183d = finderCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderCommentFooter$onFinishInflate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderCommentFooter finderCommentFooter = this.f124183d;
        IEmojiInfo iEmojiInfo = finderCommentFooter.getPostContent().f124423a;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(iEmojiInfo != null ? iEmojiInfo.getMd5() : null)) {
            IEmojiInfo iEmojiInfo2 = finderCommentFooter.getPostContent().f124423a;
            String md52 = iEmojiInfo2 != null ? iEmojiInfo2.getMd5() : null;
            if (md52 == null) {
                md52 = "";
            }
            vj.u uVar = new vj.u(md52, finderCommentFooter.getPostContent().f124423a);
            uVar.f383170a = 41;
            com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
            if (p6Var != null) {
                ((com.tencent.mm.feature.emoji.t3) p6Var).aa(finderCommentFooter.getContext(), uVar);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderCommentFooter$onFinishInflate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
