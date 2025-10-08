package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import java.util.List;

/* loaded from: classes2.dex */
public final class a2 implements CommentDrawerContract.CloseDrawerCallback {

    /* renamed from: a */
    public final /* synthetic */ FinderCommentUI f103917a;

    public a2(FinderCommentUI finderCommentUI) {
        this.f103917a = finderCommentUI;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.CloseDrawerCallback
    public void a(int i16, List data, boolean z16) {
        kotlin.jvm.internal.o.g(data, "data");
        FinderCommentUI finderCommentUI = this.f103917a;
        if (finderCommentUI.C) {
            return;
        }
        finderCommentUI.C = true;
        Intent intent = new Intent();
        com.tencent.mm.plugin.finder.view.q4 q4Var = com.tencent.mm.plugin.finder.view.s4.f124977i;
        com.tencent.mm.plugin.finder.view.p4 p4Var = new com.tencent.mm.plugin.finder.view.p4(i16, data);
        long jCurrentTimeMillis = System.currentTimeMillis();
        intent.putExtra("COMMENT_RESULT_KEY", jCurrentTimeMillis);
        com.tencent.mm.plugin.finder.view.s4.f124979k.put(Long.valueOf(jCurrentTimeMillis), p4Var);
        finderCommentUI.setResult(0, intent);
        finderCommentUI.getContentView().postDelayed(new z1(finderCommentUI), finderCommentUI.f103381r);
    }
}
