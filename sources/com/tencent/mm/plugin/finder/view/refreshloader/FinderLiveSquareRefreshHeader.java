package com.tencent.mm.plugin.finder.view.refreshloader;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMProcessBar;
import di5.a;
import i75.d;
import i75.e;
import i75.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m75.b;
import m75.c;
import r75.a0;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\b\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\b\u001b\u0010\u001cB%\b\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\b\u001b\u0010\u001fJ\u0006\u0010\u0005\u001a\u00020\u0004R*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006 "}, d2 = {"Lcom/tencent/mm/plugin/finder/view/refreshloader/FinderLiveSquareRefreshHeader;", "Landroid/widget/RelativeLayout;", "Li75/d;", "", "Lcom/tencent/mm/ui/widget/MMProcessBar;", "getLoadingIcon", "Lkotlin/Function0;", "Loh5/f0;", "f", "Ldi5/a;", "getOnMoving", "()Ldi5/a;", "setOnMoving", "(Ldi5/a;)V", "onMoving", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Lm75/c;", "getSpinnerStyle", "()Lm75/c;", "spinnerStyle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderLiveSquareRefreshHeader extends RelativeLayout implements d, a0 {

    /* renamed from: d, reason: collision with root package name */
    public TextView f124920d;

    /* renamed from: e, reason: collision with root package name */
    public MMProcessBar f124921e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public a onMoving;

    public FinderLiveSquareRefreshHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // k75.e
    public void b(f refreshLayout, b oldState, b newState) {
        o.g(refreshLayout, "refreshLayout");
        o.g(oldState, "oldState");
        o.g(newState, "newState");
        int iOrdinal = newState.ordinal();
        if (iOrdinal == 3) {
            MMProcessBar mMProcessBar = this.f124921e;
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
        MMProcessBar mMProcessBar2 = this.f124921e;
        if (mMProcessBar2 == null) {
            o.o("loadingIcon");
            throw null;
        }
        if (mMProcessBar2.getVisibility() != 0) {
            MMProcessBar mMProcessBar3 = this.f124921e;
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
        TextView textView = this.f124920d;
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

    public final MMProcessBar getLoadingIcon() {
        MMProcessBar mMProcessBar = this.f124921e;
        if (mMProcessBar != null) {
            return mMProcessBar;
        }
        o.o("loadingIcon");
        throw null;
    }

    public final a getOnMoving() {
        return this.onMoving;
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
        MMProcessBar mMProcessBar = this.f124921e;
        if (mMProcessBar == null) {
            o.o("loadingIcon");
            throw null;
        }
        mMProcessBar.setVisibility(8);
        if (z16) {
            return 0;
        }
        TextView textView = this.f124920d;
        if (textView != null) {
            textView.setVisibility(0);
            return 500;
        }
        o.o("headerTips");
        throw null;
    }

    @Override // i75.g
    public void i(boolean z16, float f16, int i16, int i17, int i18) {
        a aVar = this.onMoving;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.lr6);
        o.f(viewFindViewById, "findViewById(...)");
        this.f124920d = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.m6l);
        o.f(viewFindViewById2, "findViewById(...)");
        MMProcessBar mMProcessBar = (MMProcessBar) viewFindViewById2;
        this.f124921e = mMProcessBar;
        mMProcessBar.setVisibility(8);
    }

    public final void setOnMoving(a aVar) {
        this.onMoving = aVar;
    }

    public FinderLiveSquareRefreshHeader(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        View.inflate(getContext(), R.layout.f45141b84, this);
    }
}
