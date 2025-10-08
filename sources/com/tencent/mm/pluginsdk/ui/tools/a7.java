package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;

/* loaded from: classes7.dex */
public abstract class a7 {
    public static int a(m3 m3Var) {
        if (m3Var == null) {
            return 0;
        }
        int childCount = m3Var.getChildCount();
        int height = m3Var.getHeight() - m3Var.getPaddingBottom();
        View childAt = m3Var.getChildAt(childCount - 1);
        return (childAt != null ? childAt.getBottom() : 0) - height;
    }

    public static void b(m3 m3Var, int i16, int i17, boolean z16, boolean z17) {
        int iC;
        if (m3Var == null) {
            return;
        }
        if ((m3Var.getFirstVisiblePosition() < i16 && i16 < m3Var.getLastVisiblePosition()) && z17) {
            com.tencent.mm.sdk.platformtools.m2.g();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ScrollController", "setSelectionFromTop position22 %s smooth %s, y %s", Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(i17));
        m3Var.setItemChecked(i16, true);
        if (!z16 || !eo.h.c(24) || c(m3Var, i16)) {
            com.tencent.mm.sdk.platformtools.m2.g();
            m3Var.setSelectionFromTop(i16, i17);
            return;
        }
        int lastVisiblePosition = m3Var.getLastVisiblePosition();
        int firstVisiblePosition = m3Var.getFirstVisiblePosition();
        int iC2 = m3Var.getHeight() > 0 ? (int) ((is4.a.c(m3Var.getContext(), r0) / 712.0f) * 1800.0f) : 1800;
        if (i16 < firstVisiblePosition) {
            iC2 /= firstVisiblePosition - i16;
        } else if (i16 > lastVisiblePosition) {
            iC2 /= ((i16 - lastVisiblePosition) + 1) * 2;
        } else if (i16 == m3Var.q().getCount() - 1) {
            int iC3 = is4.a.c(m3Var.getContext(), a(m3Var));
            boolean z18 = m3Var instanceof ScrollControlListView;
            if (z18) {
                iC = is4.a.c(m3Var.getContext(), ((ScrollControlListView) m3Var).getF181002h());
                if (iC != 0) {
                    iC3 -= iC;
                }
            } else {
                iC = 0;
            }
            float f16 = iC3;
            if (f16 >= 52.0f) {
                iC2 = (int) ((52.0f / f16) * iC2);
            }
            if (z18 && iC < 15) {
                m3Var.getChildCount();
                long j16 = 0;
                if (j16 > 0) {
                    iC2 = (int) (iC2 + j16);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.g();
        }
        com.tencent.mm.sdk.platformtools.m2.g();
        m3Var.smoothScrollToPositionFromTop(i16, i17, iC2);
    }

    public static boolean c(m3 m3Var, int i16) {
        int lastVisiblePosition = m3Var.getLastVisiblePosition();
        int firstVisiblePosition = m3Var.getFirstVisiblePosition();
        if (i16 < firstVisiblePosition && firstVisiblePosition - i16 >= 20) {
            com.tencent.mm.sdk.platformtools.m2.g();
            return true;
        }
        if (i16 <= lastVisiblePosition || i16 - lastVisiblePosition < 20) {
            com.tencent.mm.sdk.platformtools.m2.g();
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.g();
        return true;
    }
}
