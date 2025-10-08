package u32;

import android.view.View;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class k2 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ sf2.y0 f369375d;

    /* renamed from: e */
    public final /* synthetic */ FinderEmojiView f369376e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f369377f;

    /* renamed from: g */
    public final /* synthetic */ CommentDrawerContract.NPresenter f369378g;

    public k2(sf2.y0 y0Var, FinderEmojiView finderEmojiView, c75.s0 s0Var, CommentDrawerContract.NPresenter nPresenter) {
        this.f369375d = y0Var;
        this.f369376e = finderEmojiView;
        this.f369377f = s0Var;
        this.f369378g = nPresenter;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshCommentEmoji$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Object[] objArr = new Object[2];
        IEmojiInfo iEmojiInfo = this.f369375d.f355670r;
        String md52 = iEmojiInfo != null ? iEmojiInfo.getMd5() : null;
        if (md52 == null) {
            md52 = "";
        }
        objArr[0] = md52;
        FinderEmojiView finderEmojiView = this.f369376e;
        objArr[1] = Integer.valueOf(finderEmojiView.getStatus());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "emoji longClick %s emojiStatus:%d", objArr);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(this.f369377f.f20431e, 1, false);
        i1Var.f198461i = new h2(finderEmojiView, 0, 1);
        sf2.y0 y0Var = this.f369375d;
        i1Var.f198469q = new i2(0, y0Var, this.f369377f, 1, this.f369378g);
        i1Var.f198483x = new j2(0, y0Var);
        i1Var.u();
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshCommentEmoji$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
