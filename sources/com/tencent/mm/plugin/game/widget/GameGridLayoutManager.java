package com.tencent.mm.plugin.game.widget;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class GameGridLayoutManager extends GridLayoutManager {
    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        try {
            super.onLayoutChildren(w2Var, e3Var);
        } catch (IndexOutOfBoundsException unused) {
            m2.e("MicroMsg.GameGridLayoutManager", "meet a IOOBE in RecyclerView", null);
        }
    }
}
