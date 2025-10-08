package com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import eb4.a;
import hr0.e1;
import hr0.f1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.i;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/SideBarItemView;", "Landroid/widget/FrameLayout;", "", "resId", "Loh5/f0;", "setImageResource", "", MimeTypes.BASE_TYPE_TEXT, "setText", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "d", "Loh5/g;", "getImageView", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "imageView", "Landroid/widget/TextView;", "e", "getTextView", "()Landroid/widget/TextView;", "textView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class SideBarItemView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g imageView;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g textView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SideBarItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final WeImageView getImageView() {
        Object value = this.imageView.getValue();
        o.f(value, "getValue(...)");
        return (WeImageView) value;
    }

    private final TextView getTextView() {
        Object value = this.textView.getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final void a() {
        sj.a(getTextView());
    }

    public final void setImageResource(int i16) {
        getImageView().setImageResource(i16);
    }

    public final void setText(String text) {
        o.g(text, "text");
        getTextView().setText(text);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideBarItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        i iVar = i.f319905f;
        this.imageView = h.b(iVar, new e1(this));
        this.textView = h.b(iVar, new f1(this));
        LayoutInflater.from(context).inflate(R.layout.ebr, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f220146a);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        if (resourceId != 0) {
            getImageView().setImageResource(resourceId);
        } else {
            getImageView().setBackgroundColor(typedArrayObtainStyledAttributes.getColor(1, 0));
        }
        getImageView().setEnableColorFilter(false);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
        ViewGroup.LayoutParams layoutParams = getImageView().getLayoutParams();
        if (dimension > 0) {
            layoutParams.width = dimension;
        }
        if (dimension2 > 0) {
            layoutParams.height = dimension2;
        }
        getImageView().setLayoutParams(layoutParams);
        getTextView().setText(typedArrayObtainStyledAttributes.getString(3));
        typedArrayObtainStyledAttributes.recycle();
    }
}
