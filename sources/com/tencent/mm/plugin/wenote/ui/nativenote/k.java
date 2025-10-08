package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class k implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178019d;

    public k(NoteEditorUI noteEditorUI) {
        this.f178019d = noteEditorUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$16", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        NoteEditorUI noteEditorUI = this.f178019d;
        if (action == 0) {
            noteEditorUI.L1 = motionEvent.getX();
            noteEditorUI.M1 = motionEvent.getY();
        }
        if (motionEvent.getAction() == 1 && noteEditorUI.f177946o.j0(motionEvent.getX(), motionEvent.getY()) == null) {
            float fAbs = Math.abs(noteEditorUI.L1 - motionEvent.getX());
            float fAbs2 = Math.abs(noteEditorUI.M1 - motionEvent.getY());
            if (fAbs < 30.0f && fAbs2 < 30.0f) {
                if (noteEditorUI.f177954s.getVisibility() != 8) {
                    tl4.a0 a0Var = noteEditorUI.f177956t;
                    if (a0Var != null) {
                        a0Var.f365588a.dismiss();
                    }
                    noteEditorUI.f177954s.setVisibility(8);
                } else {
                    tl4.d dVar = noteEditorUI.C1;
                    int iD = dVar.D() - 1;
                    pl4.c cVarL = dVar.l(iD);
                    if (cVarL != null) {
                        boolean z16 = cVarL.f328356b;
                        dVar.h();
                        cVarL.f328356b = true;
                        cVarL.f328362h = false;
                        cVarL.f328357c = -1;
                        if (iD < noteEditorUI.f177947p.getItemCount()) {
                            noteEditorUI.f177947p.notifyItemChanged(iD);
                        }
                        noteEditorUI.n7(true, 50L);
                        noteEditorUI.m7(1, 0L);
                        if (noteEditorUI.f177961v1 && z16) {
                            noteEditorUI.K.postDelayed(new j(this), 100L);
                        }
                    }
                }
            }
        } else if (motionEvent.getAction() == 2) {
            float fAbs3 = Math.abs(noteEditorUI.L1 - motionEvent.getX());
            float fAbs4 = Math.abs(noteEditorUI.M1 - motionEvent.getY());
            if (fAbs3 > 120.0f || fAbs4 > 120.0f) {
                if (noteEditorUI.f177961v1) {
                    if (ul4.u.h().m() == 1) {
                        noteEditorUI.e7();
                        ul4.u.h().c();
                    }
                } else if (!noteEditorUI.M) {
                    noteEditorUI.e7();
                }
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$16", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
