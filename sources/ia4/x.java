package ia4;

import android.support.design.widget.MMBottomSheetBehavior;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.transvoice.ui.TransVoicePanelLayout;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public final class x extends z.c {

    /* renamed from: a */
    public final /* synthetic */ l0 f269003a;

    public x(l0 l0Var) {
        this.f269003a = l0Var;
    }

    @Override // z.c
    public void a(View bottomSheet, float f16) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        l0 l0Var = this.f269003a;
        n nVar = l0Var.S;
        MMBottomSheetBehavior mMBottomSheetBehavior = l0Var.R;
        if (mMBottomSheetBehavior != null && mMBottomSheetBehavior.f4746o == 1) {
            if (n.f268992d == nVar) {
                l0Var.T = 0.7f >= f16;
                Window window = l0Var.getWindow();
                if (window != null) {
                    window.setDimAmount((float) (0.5d - ((1 - f16) / 2.0d)));
                }
            }
            if (n.f268993e == l0Var.S) {
                l0Var.V = 0.8f >= f16;
                if (0.9f < f16) {
                    if (l0Var.U) {
                        l0Var.U = false;
                        l0Var.E(true);
                        l0.z(l0Var, true);
                        l0.y(l0Var, false);
                        l0.A(l0Var, false);
                        return;
                    }
                    return;
                }
                if (l0Var.U) {
                    return;
                }
                l0Var.U = true;
                l0Var.E(false);
                l0.z(l0Var, false);
                l0.y(l0Var, false);
                l0.A(l0Var, false);
                ImageView imageView = l0Var.f268977r;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.o1);
                }
            }
        }
    }

    @Override // z.c
    public void b(View bottomSheet, int i16) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        l0 l0Var = this.f269003a;
        n nVar = l0Var.S;
        boolean z16 = l0Var.T;
        boolean z17 = l0Var.U;
        boolean z18 = l0Var.V;
        if (i16 == 1) {
            l0Var.T = false;
            l0Var.U = false;
            l0Var.V = false;
        } else if (i16 == 2) {
            n nVar2 = n.f268992d;
            if (nVar2 == l0Var.S && l0Var.T) {
                l0Var.C(6);
            }
            if (n.f268993e == l0Var.S && l0Var.U) {
                if (l0Var.V) {
                    l0Var.S = nVar2;
                    l0.y(l0Var, true);
                    l0.z(l0Var, false);
                    ChatFooterPanel chatFooterPanel = l0Var.f268979t;
                    if (chatFooterPanel != null) {
                        chatFooterPanel.setVisibility(8);
                    }
                    MMEditText mMEditText = l0Var.f268972n;
                    if (mMEditText != null) {
                        mMEditText.setCursorVisible(false);
                    }
                    l0Var.B(false);
                    TransVoicePanelLayout transVoicePanelLayout = l0Var.f268971m;
                    if (transVoicePanelLayout != null) {
                        transVoicePanelLayout.postDelayed(new w(l0Var), 200L);
                    }
                } else {
                    l0Var.E(true);
                    l0.z(l0Var, true);
                    l0.y(l0Var, false);
                    l0.A(l0Var, false);
                }
            }
        }
        if (1 == i16 || 3 == i16) {
            return;
        }
        if (l0Var.T) {
            l0Var.C(6);
            return;
        }
        Window window = l0Var.getWindow();
        if (window != null) {
            window.setDimAmount(0.5f);
        }
        MMBottomSheetBehavior mMBottomSheetBehavior = l0Var.R;
        if (mMBottomSheetBehavior == null) {
            return;
        }
        mMBottomSheetBehavior.A(3);
    }
}
