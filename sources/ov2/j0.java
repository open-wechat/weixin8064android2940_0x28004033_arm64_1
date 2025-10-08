package ov2;

import android.os.Bundle;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.game.api.GameInputConfig;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import vt2.u0;
import vt2.w0;
import vt2.x0;
import vt2.y0;

/* loaded from: classes9.dex */
public final class j0 implements y45.v {

    /* renamed from: d */
    public final /* synthetic */ PostCommentDialogUI f322641d;

    public j0(PostCommentDialogUI postCommentDialogUI) {
        this.f322641d = postCommentDialogUI;
    }

    @Override // y45.v
    public final void C2(boolean z16, int i16) {
        PostCommentDialogUI postCommentDialogUI = this.f322641d;
        postCommentDialogUI.B = z16;
        m2.j("MicroMsg.PostCommentDialogUI", "isKeyboardShow  = " + z16 + "   keyboardHeight = " + i16, null);
        MMEditText mMEditText = postCommentDialogUI.f131584f;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("gameCommentInputTxt");
            throw null;
        }
        mMEditText.l(z16);
        if (postCommentDialogUI.C) {
            GameInputConfig gameInputConfig = postCommentDialogUI.f131595t;
            String str = gameInputConfig != null ? gameInputConfig.identifier : null;
            MMEditText mMEditText2 = postCommentDialogUI.f131584f;
            if (mMEditText2 == null) {
                kotlin.jvm.internal.o.o("gameCommentInputTxt");
                throw null;
            }
            String string = mMEditText2.getText().toString();
            InputPanelLinearLayout inputPanelLinearLayout = postCommentDialogUI.f131586h;
            if (inputPanelLinearLayout == null) {
                kotlin.jvm.internal.o.o("linearRoot");
                throw null;
            }
            int height = inputPanelLinearLayout.getHeight();
            InputPanelLinearLayout inputPanelLinearLayout2 = postCommentDialogUI.f131586h;
            if (inputPanelLinearLayout2 == null) {
                kotlin.jvm.internal.o.o("linearRoot");
                throw null;
            }
            int paddingBottom = height - inputPanelLinearLayout2.getPaddingBottom();
            String str2 = z9.f182651c;
            Bundle bundle = new Bundle();
            bundle.putString(TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY, str);
            bundle.putBoolean("isKeyboardShow", z16);
            bundle.putString(MimeTypes.BASE_TYPE_TEXT, string);
            bundle.putInt("inputHeight", paddingBottom);
            InputPanelLinearLayout inputPanelLinearLayout3 = postCommentDialogUI.f131586h;
            if (inputPanelLinearLayout3 == null) {
                kotlin.jvm.internal.o.o("linearRoot");
                throw null;
            }
            bundle.putInt("inputTop", inputPanelLinearLayout3.getHeight());
            com.tencent.mm.ipcinvoker.d0.d(str2, bundle, PostCommentDialogUI.d.class, null);
        } else {
            y0 y0Var = x0.f386125a;
            GameInputConfig gameInputConfig2 = postCommentDialogUI.f131595t;
            String str3 = gameInputConfig2 != null ? gameInputConfig2.identifier : null;
            MMEditText mMEditText3 = postCommentDialogUI.f131584f;
            if (mMEditText3 == null) {
                kotlin.jvm.internal.o.o("gameCommentInputTxt");
                throw null;
            }
            String string2 = mMEditText3.getText().toString();
            InputPanelLinearLayout inputPanelLinearLayout4 = postCommentDialogUI.f131586h;
            if (inputPanelLinearLayout4 == null) {
                kotlin.jvm.internal.o.o("linearRoot");
                throw null;
            }
            int height2 = inputPanelLinearLayout4.getHeight();
            InputPanelLinearLayout inputPanelLinearLayout5 = postCommentDialogUI.f131586h;
            if (inputPanelLinearLayout5 == null) {
                kotlin.jvm.internal.o.o("linearRoot");
                throw null;
            }
            u0 u0Var = new u0(string2, 0, height2 - inputPanelLinearLayout5.getPaddingBottom(), z16);
            w0 w0Var = (w0) y0Var.f386126a.get(str3);
            if (w0Var != null) {
                w0Var.a(u0Var);
            }
        }
        if (z16) {
            postCommentDialogUI.O6().setVisibility(0);
            InputPanelLinearLayout inputPanelLinearLayout6 = postCommentDialogUI.f131586h;
            if (inputPanelLinearLayout6 == null) {
                kotlin.jvm.internal.o.o("linearRoot");
                throw null;
            }
            inputPanelLinearLayout6.setPadding(0, 0, 0, i16);
        } else {
            postCommentDialogUI.P6();
            postCommentDialogUI.O6().setVisibility(8);
            InputPanelLinearLayout inputPanelLinearLayout7 = postCommentDialogUI.f131586h;
            if (inputPanelLinearLayout7 == null) {
                kotlin.jvm.internal.o.o("linearRoot");
                throw null;
            }
            inputPanelLinearLayout7.setPadding(0, 0, 0, 0);
        }
        if (postCommentDialogUI.A) {
            postCommentDialogUI.S6();
            postCommentDialogUI.A = false;
        }
    }
}
