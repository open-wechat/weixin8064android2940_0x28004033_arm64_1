package com.tencent.mm.plugin.finder.convert.comment;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.AdapterView;
import android.widget.SpinnerAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.ui.tools.j4;
import com.tencent.mm.ui.tools.m4;
import h52.n;
import kotlin.Metadata;
import u32.b1;
import u32.c1;
import u32.d1;
import u32.e1;
import u32.f1;
import u32.g1;
import u32.j1;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0004&'()B%\b\u0016\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010\"\u001a\u00020\u0014\u00a2\u0006\u0004\b#\u0010$B\u001d\b\u0016\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u00a2\u0006\u0004\b#\u0010%J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016R$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00148F\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001a8F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\u00a8\u0006*"}, d2 = {"Lcom/tencent/mm/plugin/finder/convert/comment/FinderCommentImageGalleryView;", "Lcom/tencent/mm/ui/tools/MMGestureGallery;", "Lcom/tencent/mm/ui/tools/m4;", "singleClickOverListener", "Loh5/f0;", "setSingleClickOverListener", "Lcom/tencent/mm/ui/tools/j4;", "longClickOverListener", "setLongClickOverListener", "Landroid/widget/AdapterView$OnItemSelectedListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnItemSelectedListener", "Lh52/n;", "l1", "Lh52/n;", "getMenuData", "()Lh52/n;", "setMenuData", "(Lh52/n;)V", "menuData", "", "getBitmapWidth", "()I", "bitmapWidth", "getBitmapHeight", "bitmapHeight", "", "getLocalImagePath", "()Ljava/lang/String;", "localImagePath", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "u32/b1", "u32/c1", "u32/d1", "u32/e1", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderCommentImageGalleryView extends MMGestureGallery {

    /* renamed from: l1, reason: collision with root package name and from kotlin metadata */
    public n menuData;

    /* renamed from: p1, reason: collision with root package name */
    public m4 f97548p1;

    /* renamed from: q1, reason: collision with root package name */
    public j4 f97549q1;

    /* renamed from: r1, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f97550r1;

    /* renamed from: s1, reason: collision with root package name */
    public float f97551s1;

    /* renamed from: t1, reason: collision with root package name */
    public float f97552t1;

    /* renamed from: u1, reason: collision with root package name */
    public boolean f97553u1;

    /* renamed from: v1, reason: collision with root package name */
    public final e1 f97554v1;

    /* renamed from: w1, reason: collision with root package name */
    public final d1 f97555w1;

    /* renamed from: x0, reason: collision with root package name */
    public b1 f97556x0;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f97557y0;

    public FinderCommentImageGalleryView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f97549q1 = new j1(this);
        this.f97554v1 = new e1();
        this.f97555w1 = new d1();
        e();
    }

    @Override // com.tencent.mm.ui.tools.MMGestureGallery, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f97551s1 = motionEvent.getX();
            this.f97552t1 = motionEvent.getY();
            this.f97553u1 = false;
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            if (Math.abs(this.f97551s1 - motionEvent.getX()) < 10.0f && Math.abs(this.f97552t1 - motionEvent.getY()) < 10.0f) {
                this.f97553u1 = true;
            }
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 1, motionEvent.getX(), motionEvent.getY(), motionEvent.getMetaState());
            super.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            return zDispatchTouchEvent;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        this.f97556x0 = new b1(this, null, false, 3, null);
        setVerticalFadingEdgeEnabled(false);
        setHorizontalFadingEdgeEnabled(false);
        setAdapter((SpinnerAdapter) this.f97556x0);
        setSelection(0);
        super.setSingleClickOverListener(new c1(this));
        super.setLongClickOverListener(new f1(this));
        super.setOnItemSelectedListener(new g1(this));
    }

    public final void f(String str, boolean z16) {
        this.f97557y0 = false;
        b1 b1Var = this.f97556x0;
        if (b1Var != null) {
            b1Var.a(null);
            b1Var.f369297f = null;
            b1Var.f369296e = str;
        }
        b1 b1Var2 = this.f97556x0;
        if (b1Var2 != null) {
            b1Var2.f369295d = z16;
        }
        if (b1Var2 != null) {
            b1Var2.notifyDataSetChanged();
        }
    }

    public final int getBitmapHeight() {
        Bitmap bitmap;
        b1 b1Var = this.f97556x0;
        if (b1Var == null || (bitmap = b1Var.f369297f) == null) {
            return 0;
        }
        return bitmap.getHeight();
    }

    public final int getBitmapWidth() {
        Bitmap bitmap;
        b1 b1Var = this.f97556x0;
        if (b1Var == null || (bitmap = b1Var.f369297f) == null) {
            return 0;
        }
        return bitmap.getWidth();
    }

    public final String getLocalImagePath() {
        b1 b1Var = this.f97556x0;
        if (b1Var != null) {
            return b1Var.f369298g;
        }
        return null;
    }

    public final n getMenuData() {
        return this.menuData;
    }

    @Override // com.tencent.mm.ui.tools.MMGestureGallery
    public void setLongClickOverListener(j4 j4Var) {
        this.f97549q1 = j4Var;
    }

    public final void setMenuData(n nVar) {
        this.menuData = nVar;
    }

    @Override // android.widget.AdapterView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f97550r1 = onItemSelectedListener;
    }

    @Override // com.tencent.mm.ui.tools.MMGestureGallery
    public void setSingleClickOverListener(m4 m4Var) {
        this.f97548p1 = m4Var;
    }

    public FinderCommentImageGalleryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f97549q1 = new j1(this);
        this.f97554v1 = new e1();
        this.f97555w1 = new d1();
        e();
    }
}
