package com.tencent.mm.mj_publisher.finder.movie_composing.panel.base;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.maas.model.time.MJTimeRange;
import rq0.y8;

/* loaded from: classes6.dex */
public abstract class l extends bp0.f {
    public final pq0.r I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, pq0.r focusedSegmentVM) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(focusedSegmentVM, "focusedSegmentVM");
        this.I = focusedSegmentVM;
    }

    public final pq0.r getFocusedSegmentVM() {
        return this.I;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(y8.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((y8) c1VarA).g4(this.I.i(), true);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void t() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        y8 y8Var = (y8) zVar.a((AppCompatActivity) context).a(y8.class);
        y8Var.getClass();
        MJTimeRange PositiveInfiniteTimeRange = MJTimeRange.PositiveInfiniteTimeRange;
        kotlin.jvm.internal.o.f(PositiveInfiniteTimeRange, "PositiveInfiniteTimeRange");
        y8Var.g4(PositiveInfiniteTimeRange, true);
    }
}
