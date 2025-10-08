package com.tencent.mm.plugin.component.editor;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class b1 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91111d;

    public b1(EditorUI editorUI) {
        this.f91111d = editorUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/EditorUI$21", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        EditorUI editorUI = this.f91111d;
        if (action == 0) {
            editorUI.C = motionEvent.getX();
            editorUI.D = motionEvent.getY();
        }
        if (motionEvent.getAction() == 1 && editorUI.f91076e.j0(motionEvent.getX(), motionEvent.getY()) == null) {
            float fAbs = Math.abs(editorUI.C - motionEvent.getX());
            float fAbs2 = Math.abs(editorUI.D - motionEvent.getY());
            if (fAbs < 30.0f && fAbs2 < 30.0f) {
                if (editorUI.f91080i.getVisibility() != 8) {
                    vp1.j jVar = editorUI.f91081m;
                    if (jVar != null) {
                        jVar.f385322a.dismiss();
                    }
                    editorUI.f91080i.setVisibility(8);
                } else {
                    int iB = vp1.d.q().B() - 1;
                    qp1.a aVarL = vp1.d.q().l(iB);
                    if (aVarL != null) {
                        boolean z16 = aVarL.f338698b;
                        vp1.d.q().i();
                        aVarL.f338698b = true;
                        aVarL.f338703g = false;
                        aVarL.f338699c = -1;
                        editorUI.f91077f.notifyItemChanged(iB);
                        editorUI.c7(true, 50L);
                        editorUI.b7(1, 0L);
                        if (editorUI.f91083o && z16) {
                            editorUI.f91086r.postDelayed(new a1(this), 100L);
                        }
                    }
                }
            }
        } else if (motionEvent.getAction() == 2) {
            float fAbs3 = Math.abs(editorUI.C - motionEvent.getX());
            float fAbs4 = Math.abs(editorUI.D - motionEvent.getY());
            if (fAbs3 > 120.0f || fAbs4 > 120.0f) {
                if (editorUI.f91083o) {
                    if (wp1.s.h().m() == 1) {
                        editorUI.S6();
                        wp1.s.h().c();
                    }
                } else if (!editorUI.f91087s) {
                    editorUI.S6();
                }
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/component/editor/EditorUI$21", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
