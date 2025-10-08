package ov2;

import android.view.View;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes6.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PostCommentDialogUI f322678d;

    public z(PostCommentDialogUI postCommentDialogUI) {
        this.f322678d = postCommentDialogUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$bindView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        PostCommentDialogUI postCommentDialogUI = this.f322678d;
        MMEditText mMEditText = postCommentDialogUI.f131584f;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("gameCommentInputTxt");
            throw null;
        }
        int selectionStart = mMEditText.getSelectionStart();
        if (postCommentDialogUI.E.f322671e.size() == 0) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$bindView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        for (Map.Entry entry : postCommentDialogUI.E.f322671e.entrySet()) {
            if (selectionStart > ((Number) ((oh5.l) entry.getValue()).f319907d).intValue() && selectionStart <= ((Number) ((oh5.l) entry.getValue()).f319908e).intValue()) {
                MMEditText mMEditText2 = postCommentDialogUI.f131584f;
                if (mMEditText2 == null) {
                    kotlin.jvm.internal.o.o("gameCommentInputTxt");
                    throw null;
                }
                mMEditText2.setSelection(((Number) ((oh5.l) entry.getValue()).f319908e).intValue());
                ie0.a.h(this, "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$bindView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$bindView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
