package com.tencent.mm.ui.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import y45.f;
import y45.g;
import y45.h;
import y45.i;
import y45.j;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/ui/widget/BasePopupWindow;", "Landroid/widget/PopupWindow;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "y45/f", "y45/g", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class BasePopupWindow extends PopupWindow {

    /* renamed from: a, reason: collision with root package name */
    public final String f197857a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f197858b;

    /* renamed from: c, reason: collision with root package name */
    public int f197859c;

    /* renamed from: d, reason: collision with root package name */
    public int f197860d;

    /* renamed from: e, reason: collision with root package name */
    public int f197861e;

    /* renamed from: f, reason: collision with root package name */
    public int f197862f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BasePopupWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
        o.g(context, "context");
    }

    public final void a(View view, f horizontalAlign, g verticalAlign, int i16, int i17, di5.a aVar, di5.a aVar2) {
        o.g(view, "view");
        o.g(horizontalAlign, "horizontalAlign");
        o.g(verticalAlign, "verticalAlign");
        setFocusable(false);
        setOutsideTouchable(true);
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setTouchInterceptor(new h(rect, this));
        getContentView().setOnClickListener(new i(this, aVar));
        if (aVar2 != null) {
            setOnDismissListener(new j(this, aVar2));
        }
        if (getBackground() == null) {
            setBackgroundDrawable(new ColorDrawable(0));
        }
        boolean z16 = x8.f182599a;
        Object[] objArr = {new c4()};
        String str = this.f197857a;
        m2.j(str, "measureContentView: %s", objArr);
        int i18 = oj.t().widthPixels;
        int i19 = oj.t().heightPixels;
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        m2.j(str, "anchorLocation in Window: %d, %d", Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
        setWidth(-2);
        setHeight(-2);
        int iOrdinal = horizontalAlign.ordinal();
        if (iOrdinal == 0) {
            this.f197861e = is4.a.f(a3.f181960a, R.dimen.f36516cx);
        } else if (iOrdinal == 1) {
            this.f197861e = iArr[0];
        } else if (iOrdinal == 2) {
            this.f197861e = (i18 - iArr[0]) - view.getWidth();
        } else if (iOrdinal == 3) {
            this.f197861e = i18 - iArr[0];
        } else if (iOrdinal == 4) {
            this.f197861e = iArr[0] + view.getWidth();
        }
        int iOrdinal2 = verticalAlign.ordinal();
        if (iOrdinal2 == 0) {
            this.f197862f = i19;
        } else if (iOrdinal2 == 1) {
            this.f197862f = iArr[1];
        } else if (iOrdinal2 == 2) {
            this.f197862f = (i19 - iArr[1]) - view.getHeight();
        } else if (iOrdinal2 == 3) {
            this.f197862f = (i19 - iArr[1]) + view.getHeight();
        } else if (iOrdinal2 == 4) {
            this.f197862f = iArr[1] + view.getHeight();
        }
        m2.j(str, "maxWidth: %d, maxHeight: %d", Integer.valueOf(this.f197861e), Integer.valueOf(this.f197861e));
        FrameLayout frameLayout = this.f197858b;
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(this.f197861e, View.MeasureSpec.getMode(Integer.MIN_VALUE)), View.MeasureSpec.makeMeasureSpec(this.f197862f, View.MeasureSpec.getMode(Integer.MIN_VALUE)));
        setWidth(Math.min(frameLayout.getMeasuredWidth(), this.f197861e));
        setHeight(Math.min(frameLayout.getMeasuredHeight(), this.f197862f));
        m2.j(str, "computePosition: %s", new c4());
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr2);
        m2.j(str, "anchorLocation in Window: %d, %d", Integer.valueOf(iArr2[0]), Integer.valueOf(iArr2[1]));
        this.f197859c = 0;
        this.f197860d = 0;
        int iOrdinal3 = horizontalAlign.ordinal();
        if (iOrdinal3 == 0) {
            this.f197859c = (-(frameLayout.getMeasuredWidth() - view.getWidth())) / 2;
        } else if (iOrdinal3 == 1) {
            this.f197859c = -frameLayout.getMeasuredWidth();
        } else if (iOrdinal3 == 2) {
            this.f197859c = view.getWidth();
        } else if (iOrdinal3 == 3) {
            this.f197859c = 0;
        } else if (iOrdinal3 == 4) {
            this.f197859c = view.getWidth() - frameLayout.getMeasuredWidth();
        }
        int iOrdinal4 = verticalAlign.ordinal();
        if (iOrdinal4 == 0) {
            this.f197860d = (-view.getHeight()) - ((frameLayout.getMeasuredHeight() - view.getHeight()) / 2);
        } else if (iOrdinal4 == 1) {
            this.f197860d = ((-frameLayout.getMeasuredHeight()) - view.getHeight()) + lk.e(a3.f181960a, R.dimen.f36550dv);
        } else if (iOrdinal4 == 2) {
            this.f197860d -= lk.e(a3.f181960a, R.dimen.f36550dv);
        } else if (iOrdinal4 == 3) {
            this.f197860d = -view.getHeight();
        } else if (iOrdinal4 == 4) {
            this.f197860d = -frameLayout.getMeasuredHeight();
        }
        int i26 = this.f197859c + i16;
        this.f197859c = i26;
        this.f197860d += i17;
        m2.j(str, "res of computePosition: x=%d, y=%d", Integer.valueOf(i26), Integer.valueOf(this.f197860d));
        m2.j(str, "will show at location [" + this.f197859c + ", " + this.f197860d + "], isShowing=" + isShowing(), null);
        if (isShowing()) {
            update(view, this.f197859c, this.f197860d, getWidth(), getHeight());
        } else {
            showAsDropDown(view, this.f197859c, this.f197860d);
        }
    }

    @Override // android.widget.PopupWindow
    public View getContentView() {
        View childAt = this.f197858b.getChildAt(0);
        o.f(childAt, "getChildAt(...)");
        return childAt;
    }

    @Override // android.widget.PopupWindow
    public void setContentView(View view) {
        FrameLayout frameLayout = this.f197858b;
        frameLayout.removeAllViews();
        frameLayout.addView(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePopupWindow(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f197857a = "MicroMsg.BasePopupWindow";
        FrameLayout frameLayout = new FrameLayout(context);
        this.f197858b = frameLayout;
        super.setContentView(frameLayout);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BasePopupWindow(View contentView) {
        o.g(contentView, "contentView");
        Context context = contentView.getContext();
        o.f(context, "getContext(...)");
        this(context, null);
        FrameLayout frameLayout = new FrameLayout(contentView.getContext());
        this.f197858b = frameLayout;
        super.setContentView(frameLayout);
        setContentView(contentView);
    }
}
