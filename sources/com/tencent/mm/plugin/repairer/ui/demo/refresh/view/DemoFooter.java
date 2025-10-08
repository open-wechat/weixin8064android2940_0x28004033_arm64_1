package com.tencent.mm.plugin.repairer.ui.demo.refresh.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import i75.c;
import i75.e;
import i75.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m75.b;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/view/DemoFooter;", "Landroid/widget/RelativeLayout;", "Li75/c;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Lm75/c;", "getSpinnerStyle", "()Lm75/c;", "spinnerStyle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DemoFooter extends RelativeLayout implements c {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f148772d;

    /* renamed from: e, reason: collision with root package name */
    public final String f148773e;

    /* renamed from: f, reason: collision with root package name */
    public final String f148774f;

    /* renamed from: g, reason: collision with root package name */
    public final String f148775g;

    /* renamed from: h, reason: collision with root package name */
    public final String f148776h;

    /* renamed from: i, reason: collision with root package name */
    public final String f148777i;

    /* renamed from: m, reason: collision with root package name */
    public final String f148778m;

    /* renamed from: n, reason: collision with root package name */
    public final String f148779n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f148780o;

    /* renamed from: p, reason: collision with root package name */
    public final int f148781p;

    public DemoFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f148781p = 500;
        View.inflate(getContext(), R.layout.cf6, this);
        View viewFindViewById = findViewById(R.id.m68);
        o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f148772d = textView;
        this.f148773e = "\u4e0a\u62c9\u52a0\u8f7d\u66f4\u591a";
        this.f148774f = "\u91ca\u653e\u7acb\u5373\u52a0\u8f7d";
        this.f148775g = "\u6b63\u5728\u52a0\u8f7d\u2026";
        this.f148776h = "\u7b49\u5f85\u5934\u90e8\u5237\u65b0\u5b8c\u6210\u2026";
        this.f148777i = "\u52a0\u8f7d\u5b8c\u6210";
        this.f148778m = "\u52a0\u8f7d\u5931\u8d25";
        this.f148779n = "\u6ca1\u6709\u66f4\u591a\u6570\u636e\u4e86";
        textView.setText(isInEditMode() ? "\u6b63\u5728\u52a0\u8f7d\u2026" : "\u4e0a\u62c9\u52a0\u8f7d\u66f4\u591a");
    }

    @Override // i75.c
    public boolean a(boolean z16) {
        if (this.f148780o == z16) {
            return true;
        }
        this.f148780o = z16;
        TextView textView = this.f148772d;
        if (z16) {
            textView.setText(this.f148779n);
            return true;
        }
        textView.setText(this.f148773e);
        return true;
    }

    @Override // k75.e
    public void b(f refreshLayout, b oldState, b newState) {
        o.g(refreshLayout, "refreshLayout");
        o.g(oldState, "oldState");
        o.g(newState, "newState");
        if (this.f148780o) {
            return;
        }
        int iOrdinal = newState.ordinal();
        TextView textView = this.f148772d;
        if (iOrdinal == 1 || iOrdinal == 2) {
            textView.setText(this.f148775g);
            return;
        }
        String str = this.f148773e;
        if (iOrdinal == 3) {
            textView.setText(str);
            return;
        }
        if (iOrdinal == 7) {
            textView.setText(str);
        } else if (iOrdinal == 10) {
            textView.setText(this.f148776h);
        } else {
            if (iOrdinal != 11) {
                return;
            }
            textView.setText(this.f148774f);
        }
    }

    @Override // i75.g
    public void c(float f16, int i16, int i17) {
    }

    @Override // i75.g
    public boolean d() {
        return false;
    }

    @Override // i75.g
    public void e(f refreshLayout, int i16, int i17) {
        o.g(refreshLayout, "refreshLayout");
    }

    @Override // i75.g
    public void f(f refreshLayout, int i16, int i17) {
        o.g(refreshLayout, "refreshLayout");
    }

    @Override // i75.g
    public void g(e kernel, int i16, int i17) {
        o.g(kernel, "kernel");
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
    public int h(f refreshLayout, boolean z16) {
        o.g(refreshLayout, "refreshLayout");
        if (this.f148780o) {
            return 0;
        }
        this.f148772d.setText(z16 ? this.f148777i : this.f148778m);
        return this.f148781p;
    }

    @Override // i75.g
    public void i(boolean z16, float f16, int i16, int i17, int i18) {
    }
}
