package com.tencent.mm.ui.chatting;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class q4 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ boolean f190060d;

    public q4(p4 p4Var, boolean z16) {
        this.f190060d = z16;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.b(2, R.string.um, R.raw.icons_filled_video_call);
        if (this.f190060d) {
            return;
        }
        g4Var.b(1, R.string.uo, R.raw.icons_filled_call);
    }
}
