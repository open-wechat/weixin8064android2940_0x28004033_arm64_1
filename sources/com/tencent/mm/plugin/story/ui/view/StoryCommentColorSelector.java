package com.tencent.mm.plugin.story.ui.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import di5.l;
import i24.w;
import i24.x;
import i24.y;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0018\u0010\u0019B\u001b\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\b\u0018\u0010\u001aR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR0\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/StoryCommentColorSelector;", "Landroid/widget/LinearLayout;", "", "m", "I", "getSelectedColor", "()I", "setSelectedColor", "(I)V", "selectedColor", "Lkotlin/Function1;", "Loh5/f0;", "n", "Ldi5/l;", "getOnColorSelected", "()Ldi5/l;", "setOnColorSelected", "(Ldi5/l;)V", "onColorSelected", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class StoryCommentColorSelector extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final int f162040d;

    /* renamed from: e, reason: collision with root package name */
    public final Drawable f162041e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f162042f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f162043g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f162044h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f162045i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int selectedColor;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public l onColorSelected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryCommentColorSelector(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.selectedColor = -1;
        View.inflate(context, R.layout.cw9, this);
        setOrientation(0);
        View viewFindViewById = findViewById(R.id.nkk);
        o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.f162042f = imageView;
        View viewFindViewById2 = findViewById(R.id.nkg);
        o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById2;
        this.f162043g = imageView2;
        View viewFindViewById3 = findViewById(R.id.nki);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f162044h = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.nkh);
        o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = findViewById(R.id.nkj);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f162045i = (TextView) viewFindViewById5;
        imageView.setOnClickListener(new w(this));
        imageView2.setOnClickListener(new x(this));
        ((LinearLayout) viewFindViewById4).setOnClickListener(new y(this));
        int iB = a.b(context, 2);
        this.f162040d = iB;
        int iB2 = a.b(context, 4);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{-372399, -352965, -15616, -7220480, -16268960, -15683841, -15432210, -10197008, -372399});
        gradientDrawable.setGradientType(2);
        gradientDrawable.setStroke(iB, -1);
        gradientDrawable.setShape(1);
        this.f162041e = new InsetDrawable((Drawable) gradientDrawable, iB2);
        a();
    }

    public final void a() {
        int i16 = this.selectedColor;
        Drawable drawable = this.f162041e;
        TextView textView = this.f162045i;
        ImageView imageView = this.f162044h;
        ImageView imageView2 = this.f162043g;
        ImageView imageView3 = this.f162042f;
        if (i16 == -16777216) {
            imageView3.setSelected(false);
            imageView2.setSelected(true);
            imageView.setImageDrawable(drawable);
            textView.setVisibility(8);
        } else if (i16 != -1) {
            imageView3.setSelected(false);
            imageView2.setSelected(false);
            int i17 = this.selectedColor;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(i17);
            gradientDrawable.setStroke(this.f162040d, -1);
            gradientDrawable.setShape(1);
            imageView.setImageDrawable(gradientDrawable);
            textView.setVisibility(0);
        } else {
            imageView3.setSelected(true);
            imageView2.setSelected(false);
            imageView.setImageDrawable(drawable);
            textView.setVisibility(8);
        }
        l lVar = this.onColorSelected;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(this.selectedColor));
        }
    }

    public final l getOnColorSelected() {
        return this.onColorSelected;
    }

    public final int getSelectedColor() {
        return this.selectedColor;
    }

    public final void setOnColorSelected(l lVar) {
        this.onColorSelected = lVar;
    }

    public final void setSelectedColor(int i16) {
        this.selectedColor = i16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoryCommentColorSelector(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
