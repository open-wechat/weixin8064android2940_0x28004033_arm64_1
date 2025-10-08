package com.tencent.mm.plugin.address.ui;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes10.dex */
public class w2 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ y2 f70267d;

    public w2(y2 y2Var) {
        this.f70267d = y2Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        y2 y2Var = this.f70267d;
        g4Var.d(3, y2Var.f70277f.getColor(R.color.Red_100), y2Var.f70277f.getString(R.string.htf));
    }
}
