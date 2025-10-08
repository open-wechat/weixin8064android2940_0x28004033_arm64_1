package com.tencent.mm.plugin.finder.convert;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class f0 implements com.tencent.mm.plugin.finder.view.rq {

    /* renamed from: a */
    public final /* synthetic */ j0 f97734a;

    /* renamed from: b */
    public final /* synthetic */ int f97735b;

    /* renamed from: c */
    public final /* synthetic */ BaseFinderFeed f97736c;

    public f0(j0 j0Var, int i16, BaseFinderFeed baseFinderFeed) {
        this.f97734a = j0Var;
        this.f97735b = i16;
        this.f97736c = baseFinderFeed;
    }

    @Override // com.tencent.mm.plugin.finder.view.rq
    public boolean a(View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(view, "view");
        if (motionEvent == null) {
            return false;
        }
        d0 d0Var = this.f97734a.f98051h;
        if (d0Var == null) {
            return true;
        }
        d0Var.a(this.f97735b, this.f97736c, view);
        return true;
    }
}
