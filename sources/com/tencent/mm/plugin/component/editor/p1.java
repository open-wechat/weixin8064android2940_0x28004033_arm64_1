package com.tencent.mm.plugin.component.editor;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.d2;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f91201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91202e;

    public p1(EditorUI editorUI, Context context) {
        this.f91202e = editorUI;
        this.f91201d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iB = vp1.d.q().B();
        EditorUI editorUI = this.f91202e;
        int childCount = editorUI.f91076e.getChildCount();
        if (iB == childCount) {
            float bottom = 0.0f;
            for (int i16 = childCount - 1; i16 >= 0; i16--) {
                View childAt = editorUI.f91076e.getChildAt(i16);
                WeakHashMap weakHashMap = g4.o1.f235921a;
                float translationY = childAt.getTranslationY();
                if (bottom <= childAt.getBottom() + translationY) {
                    bottom = childAt.getBottom() + translationY;
                }
            }
            if (bottom < d2.f(this.f91201d)[1] && bottom > 0.0f) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) editorUI.f91080i.getLayoutParams();
                layoutParams.height = (int) bottom;
                editorUI.f91080i.setLayoutParams(layoutParams);
            }
        }
        editorUI.f91080i.setVisibility(0);
        vp1.j jVar = editorUI.f91081m;
        if (jVar != null) {
            int[] iArr = {0, 0};
            View view = jVar.f385323b;
            view.getLocationOnScreen(iArr);
            jVar.f385322a.showAtLocation(view, 49, 0, iArr[1] + 50);
        }
    }
}
