package com.tencent.mm.plugin.finder.convert;

import android.view.MotionEvent;
import android.view.View;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class j9 implements com.tencent.mm.plugin.finder.view.nq {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ od f98072a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98073b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f98074c;

    public j9(od odVar, c75.s0 s0Var, int i16) {
        this.f98072a = odVar;
        this.f98073b = s0Var;
        this.f98074c = i16;
    }

    @Override // com.tencent.mm.plugin.finder.view.nq
    public boolean a(View view, MotionEvent e16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(e16, "e");
        this.f98072a.m0(this.f98073b, view, e16, this.f98074c);
        return true;
    }
}
