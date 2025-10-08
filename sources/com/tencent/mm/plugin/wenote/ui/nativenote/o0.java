package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.d2;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f178038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178039e;

    public o0(NoteEditorUI noteEditorUI, Context context) {
        this.f178039e = noteEditorUI;
        this.f178038d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        NoteEditorUI noteEditorUI = this.f178039e;
        int iD = noteEditorUI.C1.D();
        int childCount = noteEditorUI.f177946o.getChildCount();
        if (iD == childCount) {
            float bottom = 0.0f;
            for (int i16 = childCount - 1; i16 >= 0; i16--) {
                View childAt = noteEditorUI.f177946o.getChildAt(i16);
                WeakHashMap weakHashMap = g4.o1.f235921a;
                float translationY = childAt.getTranslationY();
                if (bottom <= childAt.getBottom() + translationY) {
                    bottom = childAt.getBottom() + translationY;
                }
            }
            if (bottom < d2.f(this.f178038d)[1] && bottom > 0.0f) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) noteEditorUI.f177954s.getLayoutParams();
                layoutParams.height = (int) bottom;
                noteEditorUI.f177954s.setLayoutParams(layoutParams);
            }
        }
        noteEditorUI.f177954s.setVisibility(0);
        tl4.a0 a0Var = noteEditorUI.f177956t;
        if (a0Var != null) {
            int[] iArr = {0, 0};
            View view = a0Var.f365589b;
            view.getLocationOnScreen(iArr);
            a0Var.f365588a.showAtLocation(view, 49, 0, iArr[1] + 50);
        }
    }
}
