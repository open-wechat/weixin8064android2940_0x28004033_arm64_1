package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import nt0.s9;
import tw4.g4;
import tw4.o4;

/* loaded from: classes13.dex */
public class l1 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ k1 f178023d;

    public l1(k1 k1Var) {
        this.f178023d = k1Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        k1 k1Var = this.f178023d;
        NoteEditorUI noteEditorUI = k1Var.f178020d;
        i8 i8VarCh = sn0.g0.ch(noteEditorUI.f177967y, noteEditorUI.f177964x);
        if (i8VarCh != null && s9.e(i8VarCh)) {
            m2.s("MicroMsg.Note.NoteEditorUI", "forbidden all menu", null);
            return;
        }
        if (k1Var.f178020d.getIntent().getBooleanExtra("show_jump_chat", false)) {
            g4Var.a(21, R.string.b2b);
        } else {
            NoteEditorUI noteEditorUI2 = k1Var.f178020d;
            int i16 = noteEditorUI2.f177968y0;
            com.tencent.mm.plugin.multitask.s0 s0Var = com.tencent.mm.plugin.multitask.s0.f141690a;
            if (i16 == 1) {
                int i17 = noteEditorUI2.f177970z;
                if (i17 < 2) {
                    if (i17 < 1) {
                        g4Var.f(4, noteEditorUI2.getString(R.string.ccw));
                    }
                    nl4.f fVar = k1Var.f178020d.f177969y1;
                    if (fVar != null && fVar.D1()) {
                        g4Var.f(15, k1Var.f178020d.getString(R.string.o0b));
                    }
                    com.tencent.mm.plugin.wenote.multitask.e eVar = k1Var.f178020d.f177971z1;
                    if (eVar != null) {
                        eVar.getClass();
                        NoteEditorUI noteEditorUI3 = k1Var.f178020d;
                        if (!noteEditorUI3.F) {
                            g4Var.f(17, s0Var.f(noteEditorUI3.getContext(), k1Var.f178020d.f177971z1.f13397a));
                        }
                    }
                    NoteEditorUI.O6(k1Var.f178020d, g4Var);
                    g4Var.f(3, k1Var.f178020d.getString(R.string.hjg));
                }
            } else if (i16 == 2) {
                if (i8VarCh == null || !s9.B(i8VarCh)) {
                    g4Var.f(0, k1Var.f178020d.getString(R.string.ccw));
                }
                if (xl4.a.a()) {
                    g4Var.f(7, k1Var.f178020d.getContext().getString(R.string.cbx));
                }
                nl4.f fVar2 = k1Var.f178020d.f177969y1;
                if (fVar2 != null && fVar2.D1()) {
                    g4Var.f(15, k1Var.f178020d.getString(R.string.o0b));
                }
                com.tencent.mm.plugin.wenote.multitask.e eVar2 = k1Var.f178020d.f177971z1;
                if (eVar2 != null) {
                    eVar2.getClass();
                    NoteEditorUI noteEditorUI4 = k1Var.f178020d;
                    if (!noteEditorUI4.F) {
                        g4Var.f(17, s0Var.f(noteEditorUI4.getContext(), k1Var.f178020d.f177971z1.f13397a));
                    }
                }
                NoteEditorUI noteEditorUI5 = k1Var.f178020d;
                if (!noteEditorUI5.f177951q1) {
                    g4Var.f(14, noteEditorUI5.getString(R.string.ccl));
                }
                String str = (String) com.tencent.mm.model.newabtest.a0.da().G0("100353").y0().get("Close");
                if ((!x8.K0(str) ? x8.O(str, 0) : 0) == 0) {
                    g4Var.f(8, k1Var.f178020d.getContext().getString(R.string.ha1));
                }
                NoteEditorUI.O6(k1Var.f178020d, g4Var);
                g4Var.f(1, k1Var.f178020d.getString(R.string.ca4));
                g4Var.f(2, k1Var.f178020d.getContext().getString(R.string.t0));
            } else if (i16 == 4) {
                if (i8VarCh == null || !s9.B(i8VarCh)) {
                    g4Var.f(9, k1Var.f178020d.getString(R.string.ccw));
                }
                nl4.f fVar3 = k1Var.f178020d.f177969y1;
                if (fVar3 != null && fVar3.D1()) {
                    g4Var.f(15, k1Var.f178020d.getString(R.string.o0b));
                }
                com.tencent.mm.plugin.wenote.multitask.e eVar3 = k1Var.f178020d.f177971z1;
                if (eVar3 != null) {
                    eVar3.getClass();
                    NoteEditorUI noteEditorUI6 = k1Var.f178020d;
                    if (!noteEditorUI6.F) {
                        g4Var.f(17, s0Var.f(noteEditorUI6.getContext(), k1Var.f178020d.f177971z1.f13397a));
                    }
                }
                if (xl4.a.a()) {
                    g4Var.f(12, k1Var.f178020d.getContext().getString(R.string.cbx));
                }
                g4Var.f(10, k1Var.f178020d.getString(R.string.hjg));
            } else if (i16 == 5 && (i8VarCh == null || !s9.B(i8VarCh))) {
                g4Var.f(20, k1Var.f178020d.getString(R.string.ccw));
            }
        }
        if (m2.k()) {
            g4Var.f(19, "test_auto_save");
        }
    }
}
