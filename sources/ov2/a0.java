package ov2;

import android.text.Layout;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.Map;

/* loaded from: classes6.dex */
public final class a0 implements d55.f {

    /* renamed from: a */
    public final /* synthetic */ PostCommentDialogUI f322613a;

    public a0(PostCommentDialogUI postCommentDialogUI) {
        this.f322613a = postCommentDialogUI;
    }

    @Override // d55.f
    public void a(int i16, int i17, Layout layout) {
        if (i16 > i17) {
            return;
        }
        PostCommentDialogUI postCommentDialogUI = this.f322613a;
        for (Map.Entry entry : postCommentDialogUI.E.f322671e.entrySet()) {
            if (i16 > ((Number) ((oh5.l) entry.getValue()).f319907d).intValue() && i16 <= ((Number) ((oh5.l) entry.getValue()).f319908e).intValue()) {
                if (i16 != i17) {
                    MMEditText mMEditText = postCommentDialogUI.f131584f;
                    if (mMEditText != null) {
                        mMEditText.setSelection(((Number) ((oh5.l) entry.getValue()).f319908e).intValue(), i17);
                        return;
                    } else {
                        kotlin.jvm.internal.o.o("gameCommentInputTxt");
                        throw null;
                    }
                }
                int iIntValue = ((Number) ((oh5.l) entry.getValue()).f319908e).intValue();
                MMEditText mMEditText2 = postCommentDialogUI.f131584f;
                if (mMEditText2 == null) {
                    kotlin.jvm.internal.o.o("gameCommentInputTxt");
                    throw null;
                }
                if (iIntValue <= mMEditText2.getText().length()) {
                    MMEditText mMEditText3 = postCommentDialogUI.f131584f;
                    if (mMEditText3 != null) {
                        mMEditText3.setSelection(iIntValue);
                        return;
                    } else {
                        kotlin.jvm.internal.o.o("gameCommentInputTxt");
                        throw null;
                    }
                }
                return;
            }
            if (i17 > ((Number) ((oh5.l) entry.getValue()).f319907d).intValue() && i17 <= ((Number) ((oh5.l) entry.getValue()).f319908e).intValue()) {
                MMEditText mMEditText4 = postCommentDialogUI.f131584f;
                if (mMEditText4 != null) {
                    mMEditText4.setSelection(i16, ((Number) ((oh5.l) entry.getValue()).f319907d).intValue());
                    return;
                } else {
                    kotlin.jvm.internal.o.o("gameCommentInputTxt");
                    throw null;
                }
            }
        }
    }
}
