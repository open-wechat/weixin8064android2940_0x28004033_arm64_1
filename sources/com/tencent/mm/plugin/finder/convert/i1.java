package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class i1 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f97975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f97976e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiView f97977f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97978g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CommentDrawerContract.NPresenter f97979h;

    public i1(l1 l1Var, sf2.y0 y0Var, FinderEmojiView finderEmojiView, c75.s0 s0Var, CommentDrawerContract.NPresenter nPresenter) {
        this.f97975d = l1Var;
        this.f97976e = y0Var;
        this.f97977f = finderEmojiView;
        this.f97978g = s0Var;
        this.f97979h = nPresenter;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        l1.n(this.f97975d);
        Object[] objArr = new Object[2];
        IEmojiInfo iEmojiInfo = this.f97976e.f355670r;
        String md52 = iEmojiInfo != null ? iEmojiInfo.getMd5() : null;
        if (md52 == null) {
            md52 = "";
        }
        objArr[0] = md52;
        FinderEmojiView finderEmojiView = this.f97977f;
        objArr[1] = Integer.valueOf(finderEmojiView.getStatus());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "emoji longClick %s emojiStatus:%d", objArr);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(this.f97978g.f20431e, 1, false);
        i1Var.f198461i = new f1(finderEmojiView, 0, 1);
        sf2.y0 y0Var = this.f97976e;
        i1Var.f198469q = new g1(0, y0Var, this.f97978g, 1, this.f97979h);
        i1Var.f198483x = new h1(0, y0Var);
        i1Var.u();
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
