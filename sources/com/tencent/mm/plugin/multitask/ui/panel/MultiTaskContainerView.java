package com.tencent.mm.plugin.multitask.ui.panel;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/multitask/ui/panel/MultiTaskContainerView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ui-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MultiTaskContainerView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Point f141758d;

    /* renamed from: e, reason: collision with root package name */
    public final Point f141759e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f141760f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f141761g;

    /* renamed from: h, reason: collision with root package name */
    public float f141762h;

    /* renamed from: i, reason: collision with root package name */
    public float f141763i;

    /* renamed from: m, reason: collision with root package name */
    public float f141764m;

    /* renamed from: n, reason: collision with root package name */
    public int f141765n;

    /* renamed from: o, reason: collision with root package name */
    public float f141766o;

    /* renamed from: p, reason: collision with root package name */
    public float f141767p;

    /* renamed from: q, reason: collision with root package name */
    public int f141768q;

    /* renamed from: r, reason: collision with root package name */
    public int f141769r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTaskContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        o.g(attributeSet, "attributeSet");
        this.f141758d = new Point();
        this.f141759e = new Point();
        this.f141760f = new Paint();
        this.f141761g = new Paint();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f1  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void dispatchDraw(android.graphics.Canvas r17) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitask.ui.panel.MultiTaskContainerView.dispatchDraw(android.graphics.Canvas):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTaskContainerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        o.g(attributeSet, "attributeSet");
        this.f141758d = new Point();
        this.f141759e = new Point();
        this.f141760f = new Paint();
        this.f141761g = new Paint();
    }
}
