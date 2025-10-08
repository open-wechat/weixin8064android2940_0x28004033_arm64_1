package ov2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PostCommentDialogUI f322674d;

    public v(PostCommentDialogUI postCommentDialogUI) {
        this.f322674d = postCommentDialogUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$bindView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = PostCommentDialogUI.H;
        PostCommentDialogUI postCommentDialogUI = this.f322674d;
        postCommentDialogUI.getClass();
        i1 i1Var = new i1((Context) postCommentDialogUI.getContext(), false, 1);
        String str = postCommentDialogUI.f131597v;
        String string = str == null || str.length() == 0 ? postCommentDialogUI.getString(R.string.fnl) : postCommentDialogUI.getString(R.string.fnm);
        kotlin.jvm.internal.o.d(string);
        i1Var.f198461i = new l0(postCommentDialogUI, string);
        i1Var.f198469q = new m0(postCommentDialogUI);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$bindView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
