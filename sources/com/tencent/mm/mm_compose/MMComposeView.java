package com.tencent.mm.mm_compose;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import androidx.compose.ui.platform.AbstractComposeView;
import ct0.b;
import di5.p;
import j1.e1;
import j1.e4;
import j1.k3;
import j1.p4;
import j1.r4;
import j1.u2;
import j1.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wk5.n0;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006R*\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078\u0014@RX\u0094\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/mm_compose/MMComposeView;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Lkotlin/Function0;", "Loh5/f0;", "content", "setContent", "(Ldi5/p;)V", "", "<set-?>", "o", "Z", "getShouldCreateCompositionOnAttachedToWindow", "()Z", "getShouldCreateCompositionOnAttachedToWindow$annotations", "()V", "shouldCreateCompositionOnAttachedToWindow", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "compose-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MMComposeView extends AbstractComposeView {

    /* renamed from: n, reason: collision with root package name */
    public final u2 f66254n;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public boolean shouldCreateCompositionOnAttachedToWindow;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f66256p;

    /* renamed from: q, reason: collision with root package name */
    public Canvas f66257q;

    /* renamed from: r, reason: collision with root package name */
    public int f66258r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMComposeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        o.g(context, "context");
        this.f66254n = r4.c(null, null, 2, null);
        String BRAND = Build.BRAND;
        o.f(BRAND, "BRAND");
        this.f66256p = n0.y(BRAND, "vivo", false);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void a(j1.o oVar, int i16) {
        y0 y0Var = (y0) oVar;
        y0Var.V(-447956736);
        Object obj = e1.f275590a;
        p pVar = (p) ((p4) this.f66254n).getValue();
        if (pVar != null) {
            pVar.invoke(y0Var, 0);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new b(this, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void dispatchDraw(android.graphics.Canvas r10) {
        /*
            r9 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.o.g(r10, r0)
            boolean r0 = r9.f66256p
            if (r0 == 0) goto L8a
            android.graphics.Canvas r0 = r9.f66257q
            boolean r0 = kotlin.jvm.internal.o.b(r10, r0)
            r1 = 1
            if (r0 == 0) goto L14
            goto L87
        L14:
            int r0 = r9.f66258r
            r2 = 10
            r3 = 0
            if (r0 <= r2) goto L1d
            goto L86
        L1d:
            android.graphics.Canvas r2 = r9.f66257q
            java.lang.String r4 = "drawNoChildren"
            java.lang.String r5 = "getStackTrace(...)"
            r6 = 0
            if (r2 != 0) goto L4f
            int r0 = r0 + r1
            r9.f66258r = r0
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            kotlin.jvm.internal.o.f(r0, r5)
            int r2 = r0.length
            r5 = r3
        L37:
            if (r5 >= r2) goto L4a
            r7 = r0[r5]
            java.lang.String r8 = r7.getMethodName()
            boolean r8 = kotlin.jvm.internal.o.b(r8, r4)
            if (r8 == 0) goto L47
            r6 = r7
            goto L4a
        L47:
            int r5 = r5 + 1
            goto L37
        L4a:
            if (r6 == 0) goto L86
            r9.f66257q = r10
            goto L87
        L4f:
            boolean r0 = r10.isHardwareAccelerated()
            if (r0 == 0) goto L58
            r9.f66258r = r3
            goto L86
        L58:
            int r0 = r9.f66258r
            int r0 = r0 + r1
            r9.f66258r = r0
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            kotlin.jvm.internal.o.f(r0, r5)
            int r2 = r0.length
            r5 = r3
        L6b:
            if (r5 >= r2) goto L7d
            r7 = r0[r5]
            java.lang.String r8 = r7.getMethodName()
            boolean r8 = kotlin.jvm.internal.o.b(r8, r4)
            if (r8 == 0) goto L7a
            goto L7e
        L7a:
            int r5 = r5 + 1
            goto L6b
        L7d:
            r7 = r6
        L7e:
            if (r7 == 0) goto L83
            r9.f66257q = r10
            r6 = r7
        L83:
            if (r6 == 0) goto L86
            goto L87
        L86:
            r1 = r3
        L87:
            if (r1 == 0) goto L8a
            return
        L8a:
            super.dispatchDraw(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mm_compose.MMComposeView.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    public final void setContent(p content) {
        o.g(content, "content");
        this.shouldCreateCompositionOnAttachedToWindow = true;
        ((p4) this.f66254n).setValue(content);
        if (isAttachedToWindow()) {
            c();
        }
    }
}
