package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class h1 implements s65.x4 {

    /* renamed from: a, reason: collision with root package name */
    public float f177076a = Float.MAX_VALUE;

    /* renamed from: b, reason: collision with root package name */
    public float f177077b = Float.MAX_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f177078c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f177079d;

    public h1(boolean z16, m1 m1Var) {
        this.f177078c = z16;
        this.f177079d = m1Var;
    }

    public void a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        boolean z16 = this.f177078c;
        m1 m1Var = this.f177079d;
        if (z16) {
            if (view.getTranslationX() == this.f177077b) {
                return;
            }
            this.f177077b = view.getTranslationX();
            float fAbs = Math.abs(view.getTranslationX());
            kotlin.jvm.internal.o.d(m1Var.f341333g);
            float width = fAbs / r0.getWidth();
            Iterator it = m1Var.P.iterator();
            while (it.hasNext()) {
                ((a1) it.next()).b(1.0f - width);
            }
            return;
        }
        if (view.getTranslationY() == this.f177076a) {
            return;
        }
        this.f177076a = view.getTranslationY();
        float fAbs2 = Math.abs(view.getTranslationY());
        kotlin.jvm.internal.o.d(m1Var.f341333g);
        float height = fAbs2 / r0.getHeight();
        Iterator it5 = m1Var.P.iterator();
        while (it5.hasNext()) {
            ((a1) it5.next()).b(1.0f - height);
        }
    }
}
