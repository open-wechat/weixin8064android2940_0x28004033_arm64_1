package ov2;

import android.view.View;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PostCommentDialogUI f322675d;

    public w(PostCommentDialogUI postCommentDialogUI) {
        this.f322675d = postCommentDialogUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$bindView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        PostCommentDialogUI postCommentDialogUI = this.f322675d;
        if (postCommentDialogUI.f131596u != null) {
            postCommentDialogUI.T6(null);
        } else {
            postCommentDialogUI.R6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$bindView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
