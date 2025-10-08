package com.tencent.mm.voipmp.support.history;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import c75.x;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e implements x {

    /* renamed from: d */
    public final /* synthetic */ g f200413d;

    public e(g gVar) {
        this.f200413d = gVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        s0 holder = (s0) h3Var;
        o.g(adapter, "adapter");
        o.g(view, "view");
        o.g(holder, "holder");
        WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) adapter;
        if (i16 >= 0 && i16 < wxRecyclerAdapter.getItemCount() - wxRecyclerAdapter.W()) {
            this.f200413d.B3(i16, (a) wxRecyclerAdapter.getData().get(i16));
        } else {
            m2.e("MicroMsg.VoIPHistoryData", "invalid position:" + i16, null);
        }
    }
}
