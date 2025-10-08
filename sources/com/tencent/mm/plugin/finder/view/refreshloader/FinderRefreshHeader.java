package com.tencent.mm.plugin.finder.view.refreshloader;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMProcessBar;
import i75.d;
import i75.e;
import i75.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m75.b;
import m75.c;
import r75.a0;
import yc0.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011B%\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0010\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/refreshloader/FinderRefreshHeader;", "Landroid/widget/RelativeLayout;", "Li75/d;", "", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Lm75/c;", "getSpinnerStyle", "()Lm75/c;", "spinnerStyle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderRefreshHeader extends RelativeLayout implements d, a0 {

    /* renamed from: d, reason: collision with root package name */
    public TextView f124925d;

    /* renamed from: e, reason: collision with root package name */
    public MMProcessBar f124926e;

    public FinderRefreshHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // k75.e
    public void b(f refreshLayout, b oldState, b newState) {
        o.g(refreshLayout, "refreshLayout");
        o.g(oldState, "oldState");
        o.g(newState, "newState");
        int iOrdinal = newState.ordinal();
        if (iOrdinal == 3) {
            MMProcessBar mMProcessBar = this.f124926e;
            if (mMProcessBar != null) {
                mMProcessBar.setVisibility(8);
                return;
            } else {
                o.o("loadingIcon");
                throw null;
            }
        }
        if (iOrdinal != 5) {
            return;
        }
        MMProcessBar mMProcessBar2 = this.f124926e;
        if (mMProcessBar2 == null) {
            o.o("loadingIcon");
            throw null;
        }
        if (mMProcessBar2.getVisibility() != 0) {
            MMProcessBar mMProcessBar3 = this.f124926e;
            if (mMProcessBar3 != null) {
                mMProcessBar3.setVisibility(0);
            } else {
                o.o("loadingIcon");
                throw null;
            }
        }
    }

    @Override // i75.g
    public void c(float f16, int i16, int i17) {
    }

    @Override // i75.g
    public void e(f refreshLayout, int i16, int i17) {
        o.g(refreshLayout, "refreshLayout");
        TextView textView = this.f124925d;
        if (textView != null) {
            textView.setVisibility(8);
        } else {
            o.o("headerTips");
            throw null;
        }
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
    public c getSpinnerStyle() {
        return c.f303054b;
    }

    @Override // i75.g
    public View getView() {
        return this;
    }

    @Override // i75.g
    public int h(f refreshLayout, boolean z16) {
        o.g(refreshLayout, "refreshLayout");
        MMProcessBar mMProcessBar = this.f124926e;
        if (mMProcessBar == null) {
            o.o("loadingIcon");
            throw null;
        }
        mMProcessBar.setVisibility(8);
        if (z16) {
            return 0;
        }
        TextView textView = this.f124925d;
        if (textView != null) {
            textView.setVisibility(0);
            return 500;
        }
        o.o("headerTips");
        throw null;
    }

    @Override // i75.g
    public void i(boolean z16, float f16, int i16, int i17, int i18) {
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.f40281be0);
        o.f(viewFindViewById, "findViewById(...)");
        this.f124925d = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.lr5);
        o.f(viewFindViewById2, "findViewById(...)");
        MMProcessBar mMProcessBar = (MMProcessBar) viewFindViewById2;
        this.f124926e = mMProcessBar;
        mMProcessBar.setVisibility(8);
    }

    public FinderRefreshHeader(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a.f433694d);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            View.inflate(getContext(), resourceId, this);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
