package com.tencent.mm.plugin.scanner.ui.component;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import do3.a;
import do3.b;
import go3.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B#\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u000f\u0010\u0013J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/scanner/ui/component/ScanUITopOpButtonComponent;", "Landroid/widget/RelativeLayout;", "Landroid/view/View$OnClickListener;", "onClickListener", "Loh5/f0;", "setOnCloseClickListener", "setOnCancelClickListener", "setOnMoreClickListener", "", "show", "setShowMoreButton", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-scan_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ScanUITopOpButtonComponent extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f150190d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f150191e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f150192f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f150193g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanUITopOpButtonComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a(boolean z16) {
        ImageView imageView = this.f150193g;
        if (imageView != null) {
            z2.b(imageView, z16, null);
        } else {
            o.o("moreButton");
            throw null;
        }
    }

    public final void b(boolean z16, Animator.AnimatorListener animatorListener) {
        if (z16) {
            ImageView imageView = this.f150191e;
            if (imageView != null) {
                z2.b(imageView, false, new a(this, animatorListener));
                return;
            } else {
                o.o("closeButton");
                throw null;
            }
        }
        TextView textView = this.f150192f;
        if (textView != null) {
            z2.b(textView, false, new b(this, animatorListener));
        } else {
            o.o("cancelButton");
            throw null;
        }
    }

    public final void setOnCancelClickListener(View.OnClickListener onClickListener) {
        o.g(onClickListener, "onClickListener");
        TextView textView = this.f150192f;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        } else {
            o.o("cancelButton");
            throw null;
        }
    }

    public final void setOnCloseClickListener(View.OnClickListener onClickListener) {
        o.g(onClickListener, "onClickListener");
        ImageView imageView = this.f150191e;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        } else {
            o.o("closeButton");
            throw null;
        }
    }

    public final void setOnMoreClickListener(View.OnClickListener onClickListener) {
        o.g(onClickListener, "onClickListener");
        ImageView imageView = this.f150193g;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        } else {
            o.o("moreButton");
            throw null;
        }
    }

    public final void setShowMoreButton(boolean z16) {
        ImageView imageView = this.f150193g;
        if (imageView != null) {
            imageView.setVisibility(z16 ? 0 : 8);
        } else {
            o.o("moreButton");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanUITopOpButtonComponent(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f45255bp1, this);
        View viewFindViewById = viewInflate.findViewById(R.id.off);
        o.f(viewFindViewById, "findViewById(...)");
        this.f150190d = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.bz6);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f150191e = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.b5j);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f150192f = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.jqu);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f150193g = (ImageView) viewFindViewById4;
    }
}
