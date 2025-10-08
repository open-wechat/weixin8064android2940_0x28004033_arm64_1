package com.tencent.mm.plugin.profile.ui.tab.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ListView;
import g4.g0;
import g4.i0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u000b\u0010\fB%\b\u0016\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000b\u0010\u000fJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/view/BizProfileListView;", "Landroid/widget/ListView;", "Lg4/g0;", "", "enabled", "Loh5/f0;", "setNestedScrollingEnabled", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class BizProfileListView extends ListView implements g0 {

    /* renamed from: d, reason: collision with root package name */
    public final i0 f145434d;

    public BizProfileListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f145434d = new i0(this);
        setNestedScrollingEnabled(true);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f16, float f17, boolean z16) {
        return this.f145434d.a(f16, f17, z16);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f16, float f17) {
        return this.f145434d.b(f16, f17);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i16, int i17, int[] iArr, int[] iArr2) {
        return this.f145434d.c(i16, i17, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i16, int i17, int i18, int i19, int[] iArr) {
        return this.f145434d.e(i16, i17, i18, i19, iArr);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f145434d.h(0);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f145434d.f235894d;
    }

    @Override // g4.g0
    public void o(int i16) {
        this.f145434d.k(i16);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z16) {
        this.f145434d.i(z16);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i16) {
        return this.f145434d.j(i16, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f145434d.k(0);
    }

    public BizProfileListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f145434d = new i0(this);
        setNestedScrollingEnabled(true);
    }
}
