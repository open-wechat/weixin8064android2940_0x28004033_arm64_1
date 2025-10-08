package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.SpinnerAdapter;
import com.tencent.mm.ui.tools.MMGestureGallery;
import tw4.d5;

/* loaded from: classes13.dex */
public class GetHdHeadImageGalleryView extends MMGestureGallery {

    /* renamed from: l1 */
    public Bitmap f179475l1;

    /* renamed from: p1 */
    public a1 f179476p1;

    /* renamed from: q1 */
    public String f179477q1;

    /* renamed from: r1 */
    public String f179478r1;

    /* renamed from: x0 */
    public d5 f179479x0;

    /* renamed from: y0 */
    public Bitmap f179480y0;

    public GetHdHeadImageGalleryView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        e();
    }

    public final void e() {
        this.f179476p1 = new a1(this, null);
        setVerticalFadingEdgeEnabled(false);
        setHorizontalFadingEdgeEnabled(false);
        setAdapter((SpinnerAdapter) this.f179476p1);
        setSelection(0);
        setSingleClickOverListener(new e1(this, null));
        setLongClickOverListener(new d1(this, null));
    }

    public void setHdHeadImage(Bitmap bitmap) {
        this.f179475l1 = bitmap;
        this.f179476p1.notifyDataSetChanged();
    }

    public void setHdHeadImagePath(String str) {
        this.f179478r1 = str;
    }

    public void setParentWindow(d5 d5Var) {
        this.f179479x0 = d5Var;
    }

    public void setThumbImage(Bitmap bitmap) {
        this.f179480y0 = bitmap;
        this.f179476p1.notifyDataSetChanged();
    }

    public void setUsername(String str) {
        this.f179477q1 = str;
    }

    public GetHdHeadImageGalleryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e();
    }
}
