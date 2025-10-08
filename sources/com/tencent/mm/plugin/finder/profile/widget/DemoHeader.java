package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B#\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u000f\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/widget/DemoHeader;", "Landroid/widget/LinearLayout;", "Li75/d;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Lm75/c;", "getSpinnerStyle", "()Lm75/c;", "spinnerStyle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DemoHeader extends LinearLayout implements i75.d {

    /* renamed from: d, reason: collision with root package name */
    public TextView f117604d;

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f117605e;

    /* renamed from: f, reason: collision with root package name */
    public MMProcessBar f117606f;

    public DemoHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j();
    }

    @Override // k75.e
    public void b(i75.f refreshLayout, m75.b oldState, m75.b newState) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
        kotlin.jvm.internal.o.g(oldState, "oldState");
        kotlin.jvm.internal.o.g(newState, "newState");
        int iOrdinal = newState.ordinal();
        if (iOrdinal == 3 || iOrdinal == 5) {
            TextView textView = this.f117604d;
            if (textView == null) {
                kotlin.jvm.internal.o.o("mHeaderText");
                throw null;
            }
            textView.setText("\u4e0b\u62c9\u5f00\u59cb\u5237\u65b0");
            WeImageView weImageView = this.f117605e;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("mArrowView");
                throw null;
            }
            weImageView.setVisibility(0);
            MMProcessBar mMProcessBar = this.f117606f;
            if (mMProcessBar == null) {
                kotlin.jvm.internal.o.o("mProgressView");
                throw null;
            }
            mMProcessBar.setVisibility(8);
            WeImageView weImageView2 = this.f117605e;
            if (weImageView2 != null) {
                weImageView2.animate().rotation(0.0f);
                return;
            } else {
                kotlin.jvm.internal.o.o("mArrowView");
                throw null;
            }
        }
        if (iOrdinal != 10) {
            if (iOrdinal != 12) {
                return;
            }
            TextView textView2 = this.f117604d;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("mHeaderText");
                throw null;
            }
            textView2.setText("\u91ca\u653e\u7acb\u5373\u5237\u65b0");
            WeImageView weImageView3 = this.f117605e;
            if (weImageView3 != null) {
                weImageView3.animate().rotation(180.0f);
                return;
            } else {
                kotlin.jvm.internal.o.o("mArrowView");
                throw null;
            }
        }
        TextView textView3 = this.f117604d;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("mHeaderText");
            throw null;
        }
        textView3.setText("\u6b63\u5728\u5237\u65b0");
        MMProcessBar mMProcessBar2 = this.f117606f;
        if (mMProcessBar2 == null) {
            kotlin.jvm.internal.o.o("mProgressView");
            throw null;
        }
        mMProcessBar2.setVisibility(0);
        WeImageView weImageView4 = this.f117605e;
        if (weImageView4 != null) {
            weImageView4.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("mArrowView");
            throw null;
        }
    }

    @Override // i75.g
    public void c(float f16, int i16, int i17) {
    }

    @Override // i75.g
    public void e(i75.f refreshLayout, int i16, int i17) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
        MMProcessBar mMProcessBar = this.f117606f;
        if (mMProcessBar != null) {
            mMProcessBar.d();
        } else {
            kotlin.jvm.internal.o.o("mProgressView");
            throw null;
        }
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
        MMProcessBar mMProcessBar = this.f117606f;
        if (mMProcessBar == null) {
            kotlin.jvm.internal.o.o("mProgressView");
            throw null;
        }
        mMProcessBar.d();
        MMProcessBar mMProcessBar2 = this.f117606f;
        if (mMProcessBar2 == null) {
            kotlin.jvm.internal.o.o("mProgressView");
            throw null;
        }
        mMProcessBar2.setVisibility(8);
        if (z16) {
            TextView textView = this.f117604d;
            if (textView != null) {
                textView.setText("\u5237\u65b0\u5b8c\u6210");
                return 500;
            }
            kotlin.jvm.internal.o.o("mHeaderText");
            throw null;
        }
        TextView textView2 = this.f117604d;
        if (textView2 != null) {
            textView2.setText("\u5237\u65b0\u5931\u8d25");
            return 500;
        }
        kotlin.jvm.internal.o.o("mHeaderText");
        throw null;
    }

    @Override // i75.g
    public void i(boolean z16, float f16, int i16, int i17, int i18) {
    }

    public final void j() {
        View.inflate(getContext(), R.layout.b6u, this);
        View viewFindViewById = findViewById(R.id.crr);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f117604d = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.a4s);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f117605e = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f42088im4);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f117606f = (MMProcessBar) viewFindViewById3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DemoHeader(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(attrs, "attrs");
        j();
    }
}
