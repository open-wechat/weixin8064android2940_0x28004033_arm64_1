package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/widget/DemoFooter;", "Landroid/widget/RelativeLayout;", "Li75/c;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Lm75/c;", "getSpinnerStyle", "()Lm75/c;", "spinnerStyle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DemoFooter extends RelativeLayout implements i75.c {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f117594d;

    /* renamed from: e, reason: collision with root package name */
    public final String f117595e;

    /* renamed from: f, reason: collision with root package name */
    public final String f117596f;

    /* renamed from: g, reason: collision with root package name */
    public final String f117597g;

    /* renamed from: h, reason: collision with root package name */
    public final String f117598h;

    /* renamed from: i, reason: collision with root package name */
    public final String f117599i;

    /* renamed from: m, reason: collision with root package name */
    public final String f117600m;

    /* renamed from: n, reason: collision with root package name */
    public final String f117601n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f117602o;

    /* renamed from: p, reason: collision with root package name */
    public final int f117603p;

    public DemoFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f117603p = 500;
        View.inflate(getContext(), R.layout.b6t, this);
        View viewFindViewById = findViewById(R.id.m68);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f117594d = textView;
        this.f117595e = "\u4e0a\u62c9\u52a0\u8f7d\u66f4\u591a";
        this.f117596f = "\u91ca\u653e\u7acb\u5373\u52a0\u8f7d";
        this.f117597g = "\u6b63\u5728\u52a0\u8f7d\u2026";
        this.f117598h = "\u7b49\u5f85\u5934\u90e8\u5237\u65b0\u5b8c\u6210\u2026";
        this.f117599i = "\u52a0\u8f7d\u5b8c\u6210";
        this.f117600m = "\u52a0\u8f7d\u5931\u8d25";
        this.f117601n = "\u6ca1\u6709\u66f4\u591a\u6570\u636e\u4e86";
        textView.setText(isInEditMode() ? "\u6b63\u5728\u52a0\u8f7d\u2026" : "\u4e0a\u62c9\u52a0\u8f7d\u66f4\u591a");
    }

    @Override // i75.c
    public boolean a(boolean z16) {
        if (this.f117602o == z16) {
            return true;
        }
        this.f117602o = z16;
        TextView textView = this.f117594d;
        if (z16) {
            textView.setText(this.f117601n);
            return true;
        }
        textView.setText(this.f117595e);
        return true;
    }

    @Override // k75.e
    public void b(i75.f refreshLayout, m75.b oldState, m75.b newState) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
        kotlin.jvm.internal.o.g(oldState, "oldState");
        kotlin.jvm.internal.o.g(newState, "newState");
        if (this.f117602o) {
            return;
        }
        int iOrdinal = newState.ordinal();
        TextView textView = this.f117594d;
        if (iOrdinal == 1 || iOrdinal == 2) {
            textView.setText(this.f117597g);
            return;
        }
        String str = this.f117595e;
        if (iOrdinal == 3) {
            textView.setText(str);
            return;
        }
        if (iOrdinal == 7) {
            textView.setText(str);
        } else if (iOrdinal == 10) {
            textView.setText(this.f117598h);
        } else {
            if (iOrdinal != 11) {
                return;
            }
            textView.setText(this.f117596f);
        }
    }

    @Override // i75.g
    public void c(float f16, int i16, int i17) {
    }

    @Override // i75.g
    public void e(i75.f refreshLayout, int i16, int i17) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
    }

    @Override // i75.g
    public void f(i75.f refreshLayout, int i16, int i17) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
    }

    @Override // i75.g
    public void g(i75.e kernel, int i16, int i17) {
        kotlin.jvm.internal.o.g(kernel, "kernel");
    }

    @Override // i75.g
    public m75.c getSpinnerStyle() {
        return m75.c.f303054b;
    }

    @Override // i75.g
    public View getView() {
        return this;
    }

    @Override // i75.g
    public int h(i75.f refreshLayout, boolean z16) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
        if (this.f117602o) {
            return 0;
        }
        this.f117594d.setText(z16 ? this.f117599i : this.f117600m);
        return this.f117603p;
    }

    @Override // i75.g
    public void i(boolean z16, float f16, int i16, int i17, int i18) {
    }
}
