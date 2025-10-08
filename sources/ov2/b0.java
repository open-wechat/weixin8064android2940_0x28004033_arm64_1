package ov2;

import android.text.Spanned;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.tools.q3;
import tw4.u7;

/* loaded from: classes6.dex */
public final class b0 extends q3 {

    /* renamed from: h */
    public final /* synthetic */ PostCommentDialogUI f322614h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(PostCommentDialogUI postCommentDialogUI, int i16, o3 o3Var) {
        super(i16, o3Var);
        this.f322614h = postCommentDialogUI;
    }

    @Override // com.tencent.mm.ui.tools.q3, android.text.InputFilter
    public CharSequence filter(CharSequence source, int i16, int i17, Spanned spanned, int i18, int i19) {
        kotlin.jvm.internal.o.g(source, "source");
        String strValueOf = String.valueOf(spanned);
        o3 o3Var = o3.MODE_CHINESE_AS_2;
        int iE = q3.e(strValueOf, o3Var) + q3.e(source.toString(), o3Var);
        PostCommentDialogUI postCommentDialogUI = this.f322614h;
        if (iE > postCommentDialogUI.G) {
            u7.g(postCommentDialogUI.getContext(), postCommentDialogUI.getString(R.string.fq8));
        }
        return source;
    }
}
