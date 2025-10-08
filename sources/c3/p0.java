package c3;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import w2.m1;

/* loaded from: classes12.dex */
public final class p0 implements x {

    /* renamed from: a */
    public final View f19321a;

    /* renamed from: b */
    public final n f19322b;

    /* renamed from: c */
    public boolean f19323c;

    /* renamed from: d */
    public di5.l f19324d;

    /* renamed from: e */
    public di5.l f19325e;

    /* renamed from: f */
    public e0 f19326f;

    /* renamed from: g */
    public l f19327g;

    /* renamed from: h */
    public y f19328h;

    /* renamed from: i */
    public final oh5.g f19329i;

    /* renamed from: j */
    public final zk5.w f19330j;

    public p0(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "view.context");
        p pVar = new p(context);
        this.f19321a = view;
        this.f19322b = pVar;
        this.f19324d = k0.f19304d;
        this.f19325e = l0.f19311d;
        this.f19326f = new e0("", m1.f388578b, (m1) null, 4, (kotlin.jvm.internal.i) null);
        this.f19327g = l.f19305f;
        this.f19329i = oh5.h.b(oh5.i.f319905f, new i0(this));
        this.f19330j = zk5.z.a(Integer.MAX_VALUE, null, null, 6, null);
    }

    public final void a() {
        p pVar = (p) this.f19322b;
        pVar.getClass();
        View view = this.f19321a;
        kotlin.jvm.internal.o.g(view, "view");
        ((InputMethodManager) pVar.f19320a.getValue()).restartInput(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x005c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0051 -> B:84:0x0054). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c3.p0.b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
