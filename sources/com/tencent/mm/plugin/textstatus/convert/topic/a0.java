package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class a0 extends a3 {

    /* renamed from: d */
    public final RecyclerView f163350d;

    /* renamed from: e */
    public final g4.u f163351e;

    public a0(Context context, RecyclerView recyclerView, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        this.f163350d = recyclerView;
        this.f163351e = new g4.u(context, new z(this, i16));
    }

    @Override // androidx.recyclerview.widget.s2
    public boolean b(RecyclerView rv5, MotionEvent e16) {
        kotlin.jvm.internal.o.g(rv5, "rv");
        kotlin.jvm.internal.o.g(e16, "e");
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.SquareTitleItemTouchListener", "[onInterceptTouchEvent]", null);
        g4.u uVar = this.f163351e;
        if (uVar != null) {
            return uVar.a(e16);
        }
        kotlin.jvm.internal.o.o("mGestureDetector");
        throw null;
    }
}
