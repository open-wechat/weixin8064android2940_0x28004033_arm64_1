package com.tencent.mm.view.manager;

import android.view.View;
import android.view.ViewGroup;
import android.widget.OverScroller;
import com.tencent.mm.pluginsdk.ui.m1;
import com.tencent.mm.pluginsdk.ui.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import s65.f0;

/* loaded from: classes7.dex */
public final class c implements m1 {

    /* renamed from: a, reason: collision with root package name */
    public int f200268a;

    /* renamed from: b, reason: collision with root package name */
    public int f200269b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f200270c;

    /* renamed from: d, reason: collision with root package name */
    public int f200271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n1 f200272e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f200273f;

    public c(n1 n1Var, View view) {
        this.f200272e = n1Var;
        this.f200273f = view;
    }

    @Override // com.tencent.mm.pluginsdk.ui.m1
    public void a(int i16) {
        if (this.f200271d == i16) {
            return;
        }
        this.f200271d = i16;
        n1 n1Var = this.f200272e;
        int i17 = ((f0) n1Var).f352428p;
        ((f0) n1Var).c();
        this.f200273f.setTranslationY(i17 + (i16 * (-1.0f)));
    }

    @Override // com.tencent.mm.pluginsdk.ui.m1
    public void b(boolean z16) {
        m2.j("MicroMsg.EmojiPanelSlideIndicatorHelper", "onFinished: expanded=%s", Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        ((f0) this.f200272e).b(this.f200268a, this.f200269b, 0);
        int i16 = this.f200269b;
        View view = this.f200273f;
        a aVar = new a(this, view);
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        m2.j("MicroMsg.EmojiPanelSlideIndicatorHelper", "update height " + view.getHeight() + " to " + i16, null);
        if (layoutParams == null || view.getHeight() == i16) {
            return;
        }
        layoutParams.height = i16;
        view.setLayoutParams(layoutParams);
        aVar.invoke();
        view.requestLayout();
    }

    @Override // com.tencent.mm.pluginsdk.ui.m1
    public void c(int i16, int i17, int i18, int i19) {
        if (this.f200268a == 0 && this.f200269b == 0) {
            this.f200268a = (nk.b(a3.f181960a).y * 4) / 5;
            this.f200269b = i19;
            m2.j("MicroMsg.EmojiPanelSlideIndicatorHelper", "onPanelSizeChanged: [" + i18 + ',' + i19 + "], " + this.f200268a, null);
            ((f0) this.f200272e).b(this.f200268a, this.f200269b, 0);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.m1
    public void d() {
        int i16 = this.f200269b;
        n1 n1Var = this.f200272e;
        if (((f0) n1Var).c()) {
            i16 += ((f0) n1Var).f352428p;
        }
        m2.j("MicroMsg.EmojiPanelSlideIndicatorHelper", "onUpdateHeight: %s %s %s", Integer.valueOf(this.f200268a), Integer.valueOf(i16), 0);
        ((f0) n1Var).b(this.f200268a, i16, 0);
    }

    @Override // com.tencent.mm.pluginsdk.ui.m1
    public void e(boolean z16) {
        this.f200270c = z16;
        n1 n1Var = this.f200272e;
        if (z16) {
            ((f0) n1Var).b(this.f200268a, this.f200269b, 0);
            return;
        }
        f0 f0Var = (f0) n1Var;
        OverScroller overScroller = f0Var.f352422j;
        if (!overScroller.isFinished()) {
            overScroller.forceFinished(true);
        }
        if (f0Var.f352431s != 0) {
            f0Var.d(0);
            m1 m1Var = f0Var.f352417e;
            if (m1Var != null) {
                m1Var.b(false);
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.m1
    public void f(boolean z16) {
        m2.j("MicroMsg.EmojiPanelSlideIndicatorHelper", "onStart: expanded=%s", Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        int i16 = this.f200268a;
        int i17 = this.f200269b;
        n1 n1Var = this.f200272e;
        ((f0) n1Var).b(i16, i17, 0);
        int i18 = this.f200269b + ((f0) n1Var).f352428p;
        View view = this.f200273f;
        b bVar = new b(view, n1Var);
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        m2.j("MicroMsg.EmojiPanelSlideIndicatorHelper", "update height " + view.getHeight() + " to " + i18, null);
        if (layoutParams == null || view.getHeight() == i18) {
            return;
        }
        layoutParams.height = i18;
        view.setLayoutParams(layoutParams);
        bVar.invoke();
        view.requestLayout();
    }
}
