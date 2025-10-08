package com.tencent.mm.plugin.transvoice.ui;

import android.content.Context;
import android.support.design.widget.MMBottomSheetBehavior;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.ui.widget.InputPanelFrameLayout;
import com.tencent.mm.ui.widget.MMEditText;
import eo.w;
import ia4.l0;
import ia4.m;
import ia4.m0;
import ia4.n;
import ia4.v;

/* loaded from: classes7.dex */
public class TransVoicePanelLayout extends InputPanelFrameLayout {

    /* renamed from: f */
    public m0 f165436f;

    public TransVoicePanelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.ui.widget.InputPanelFrameLayout, y45.v
    public void C2(boolean z16, int i16) {
        super.C2(z16, i16);
        m0 m0Var = this.f165436f;
        if (m0Var != null) {
            l0 l0Var = ((v) m0Var).f269001a;
            l0Var.f268987z = z16;
            if (z16) {
                l0Var.B = m.f268990f;
                MMBottomSheetBehavior mMBottomSheetBehavior = l0Var.R;
                if (mMBottomSheetBehavior != null && 3 == mMBottomSheetBehavior.f4746o) {
                    l0Var.S = n.f268993e;
                }
                MMEditText mMEditText = l0Var.f268972n;
                if (mMEditText != null) {
                    mMEditText.setCursorVisible(true);
                }
                l0.z(l0Var, true);
                l0.y(l0Var, false);
                l0.A(l0Var, false);
                ImageView imageView = l0Var.f268977r;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.o1);
                }
                l0Var.B(true);
            } else {
                MMBottomSheetBehavior mMBottomSheetBehavior2 = l0Var.R;
                if ((mMBottomSheetBehavior2 != null && 3 == mMBottomSheetBehavior2.f4746o) && m.f268989e != l0Var.B) {
                    l0Var.S = n.f268992d;
                }
                if (l0Var.B.ordinal() == 2) {
                    l0Var.B = m.f268988d;
                    if (n.f268993e != l0Var.S) {
                        l0.z(l0Var, false);
                        l0.y(l0Var, true);
                        ChatFooterPanel chatFooterPanel = l0Var.f268979t;
                        if (chatFooterPanel != null) {
                            chatFooterPanel.setVisibility(8);
                        }
                        MMEditText mMEditText2 = l0Var.f268972n;
                        if (mMEditText2 != null) {
                            mMEditText2.setCursorVisible(false);
                        }
                        l0Var.B(false);
                    }
                }
            }
            if (l0Var.A == i16 || i16 == 0) {
                return;
            }
            l0Var.A = i16;
            w.m(l0Var.getContext(), i16);
            int iG = d2.g(l0Var.getContext());
            ChatFooterPanel chatFooterPanel2 = l0Var.f268979t;
            if (chatFooterPanel2 != null) {
                chatFooterPanel2.setPortHeightPx(iG);
            }
            ChatFooterPanel chatFooterPanel3 = l0Var.f268979t;
            ViewGroup.LayoutParams layoutParams = chatFooterPanel3 != null ? chatFooterPanel3.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.height = iG;
            }
        }
    }

    public void setOnInputPanelChange(m0 m0Var) {
        this.f165436f = m0Var;
    }

    public TransVoicePanelLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
