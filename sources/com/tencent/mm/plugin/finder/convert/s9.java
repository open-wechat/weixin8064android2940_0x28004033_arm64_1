package com.tencent.mm.plugin.finder.convert;

import android.view.MotionEvent;
import android.view.View;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class s9 implements s65.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ od f98818a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98819b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f98820c;

    public s9(od odVar, c75.s0 s0Var, int i16) {
        this.f98818a = odVar;
        this.f98819b = s0Var;
        this.f98820c = i16;
    }

    @Override // s65.d1
    public void a(View view, MotionEvent e16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(e16, "e");
        this.f98818a.m0(this.f98819b, view, e16, this.f98820c);
    }
}
