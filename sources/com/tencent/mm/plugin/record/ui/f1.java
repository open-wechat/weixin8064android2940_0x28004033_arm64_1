package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.handoff.model.AbsHandOffFile;
import com.tencent.mm.vfs.w6;
import tw4.g4;
import tw4.o4;

/* loaded from: classes7.dex */
public class f1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f146164d;

    public f1(h1 h1Var) {
        this.f146164d = h1Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        h1 h1Var = this.f146164d;
        g4Var.f(0, h1Var.f146190d.getString(R.string.ccw));
        RecordMsgFileUI recordMsgFileUI = h1Var.f146190d;
        String strO = w6.o(oh3.g2.t(recordMsgFileUI.f146080w, recordMsgFileUI.f146078u, recordMsgFileUI.f146077t, 1));
        if (((mx2.i) bv4.n0.c(mx2.i.class)).of() && recordMsgFileUI.f146083z != null && AbsHandOffFile.Companion.a(strO)) {
            g4Var.f(1, recordMsgFileUI.getString(R.string.cff));
        }
    }
}
