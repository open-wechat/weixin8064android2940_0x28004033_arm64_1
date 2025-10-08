package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.R;
import nt0.s9;
import tw4.g4;
import tw4.o4;

/* loaded from: classes7.dex */
public class o0 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ s0 f146236d;

    public o0(s0 s0Var) {
        this.f146236d = s0Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        s0 s0Var = this.f146236d;
        if (s9.e(s0Var.f146257e.f146059x)) {
            return;
        }
        RecordMsgDetailUI recordMsgDetailUI = s0Var.f146257e;
        if (recordMsgDetailUI.B && !s9.B(recordMsgDetailUI.f146059x)) {
            g4Var.f(0, s0Var.f146257e.getString(R.string.ccw));
        }
        RecordMsgDetailUI recordMsgDetailUI2 = s0Var.f146257e;
        if (recordMsgDetailUI2.B && recordMsgDetailUI2.getIntent().getIntExtra("from_scene", 0) == 0) {
            g4Var.f(2, s0Var.f146257e.getString(R.string.hjg));
        }
        if (s0Var.f146256d) {
            g4Var.f(3, s0Var.f146257e.getString(R.string.b2b));
        }
    }
}
