package ov2;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import rd5.t0;
import rd5.u0;

/* loaded from: classes9.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PostCommentDialogUI f322632d;

    public g0(PostCommentDialogUI postCommentDialogUI) {
        this.f322632d = postCommentDialogUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$init$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatFooterPanel chatFooterPanel = this.f322632d.f131583e;
        if (chatFooterPanel == null) {
            kotlin.jvm.internal.o.o("smileyPanel");
            throw null;
        }
        if (chatFooterPanel.getVisibility() == 0) {
            PostCommentDialogUI.K6(this.f322632d);
            MMEditText mMEditText = this.f322632d.f131584f;
            if (mMEditText == null) {
                kotlin.jvm.internal.o.o("gameCommentInputTxt");
                throw null;
            }
            Object systemService = mMEditText.getContext().getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                mMEditText.requestFocus();
                inputMethodManager.showSoftInput(mMEditText, 0);
            }
            this.f322632d.O6().setVisibility(0);
        } else {
            AppCompatActivity context = this.f322632d.getContext();
            this.f322632d.getClass();
            com.tencent.mm.game.report.l.c(context, 90, 9001, 999, 2, 0, null);
            PostCommentDialogUI postCommentDialogUI = this.f322632d;
            MMEditText mMEditText2 = postCommentDialogUI.f131584f;
            if (mMEditText2 == null) {
                kotlin.jvm.internal.o.o("gameCommentInputTxt");
                throw null;
            }
            Object systemService2 = mMEditText2.getContext().getSystemService("input_method");
            InputMethodManager inputMethodManager2 = systemService2 instanceof InputMethodManager ? (InputMethodManager) systemService2 : null;
            if (inputMethodManager2 != null) {
                inputMethodManager2.hideSoftInputFromWindow(mMEditText2.getWindowToken(), 0);
            }
            com.tencent.mm.game.report.l.c(postCommentDialogUI.getContext(), 90, 9002, 0, 1, 0, null);
            u0 u0Var = t0.f344539d;
            n0 n0Var = new n0(postCommentDialogUI);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(n0Var, 200L, false);
            ImageView imageView = postCommentDialogUI.f131585g;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("ivSmileyIcon");
                throw null;
            }
            postCommentDialogUI.L6(imageView, R.raw.game_comment_input, postCommentDialogUI.D);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$init$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
