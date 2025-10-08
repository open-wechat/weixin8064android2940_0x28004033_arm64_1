package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bB#\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\u0004\b\u001a\u0010\u001eJ\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nR#\u0010\u0012\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0015\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/tools/AppChooseItemCheckedView;", "Landroid/widget/FrameLayout;", "Landroid/view/View;", "kotlin.jvm.PlatformType", "getRoot", "Landroid/widget/ImageView;", "getIconImg", "Landroid/widget/TextView;", "getTitleTv", "getCheckImg", "", "checked", "Loh5/f0;", "setChecked", "e", "Loh5/g;", "getNotSetRoot", "()Landroid/view/View;", "notSetRoot", "f", "getAppRoot", "appRoot", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ui-appchooser_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AppChooseItemCheckedView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public boolean f180892d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final oh5.g notSetRoot;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final oh5.g appRoot;

    /* renamed from: g, reason: collision with root package name */
    public boolean f180895g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppChooseItemCheckedView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.notSetRoot = oh5.h.a(new d(this));
        this.appRoot = oh5.h.a(new c(this));
        ad.b(getContext()).inflate(R.layout.acv, (ViewGroup) this, false);
        setSelected(false);
    }

    private final View getAppRoot() {
        return (View) this.appRoot.getValue();
    }

    private final View getNotSetRoot() {
        return (View) this.notSetRoot.getValue();
    }

    public final void a() {
        View root = getRoot();
        if (getChildCount() == 0 || !kotlin.jvm.internal.o.b(getChildAt(0), root)) {
            removeAllViews();
            addView(root);
        }
        getCheckImg().setVisibility(this.f180895g ? 0 : 8);
    }

    public final ImageView getCheckImg() {
        View viewFindViewById = getRoot().findViewById(R.id.e1l);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (ImageView) viewFindViewById;
    }

    public final ImageView getIconImg() {
        return (ImageView) getRoot().findViewById(R.id.e1q);
    }

    public final View getRoot() {
        return this.f180892d ? getAppRoot() : getNotSetRoot();
    }

    public final TextView getTitleTv() {
        View viewFindViewById = getRoot().findViewById(R.id.e1x);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (TextView) viewFindViewById;
    }

    public final void setChecked(boolean z16) {
        this.f180895g = z16;
        setSelected(z16);
        if (z16) {
            getCheckImg().setVisibility(0);
        } else {
            getCheckImg().setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppChooseItemCheckedView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.notSetRoot = oh5.h.a(new d(this));
        this.appRoot = oh5.h.a(new c(this));
        ad.b(getContext()).inflate(R.layout.acv, (ViewGroup) this, false);
        setSelected(false);
    }
}
