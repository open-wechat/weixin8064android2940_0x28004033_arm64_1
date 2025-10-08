package com.tencent.mm.mvvm;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.chatting.widget.MaskContentMvvmView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import yw0.p;
import yw0.s;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B'\b\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bR.\u0010\u000b\u001a\u0004\u0018\u00018\u00002\b\u0010\u0004\u001a\u0004\u0018\u00018\u00008\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/mvvm/MvvmView;", "Lyw0/p;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/widget/FrameLayout;", "value", "d", "Lyw0/p;", "getViewModel", "()Lyw0/p;", "setViewModel", "(Lyw0/p;)V", "viewModel", "Landroid/view/View;", "e", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "contentView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public abstract class MvvmView<T extends p> extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public p viewModel;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public View contentView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public abstract View a(Context context);

    public void b(Context context) {
        o.g(context, "context");
        View viewA = a(context);
        if (viewA != null) {
            if (!(this instanceof MaskContentMvvmView)) {
                addView(viewA);
            }
            this.contentView = viewA;
        }
    }

    public abstract void c(p pVar, p pVar2);

    public final View getContentView() {
        return this.contentView;
    }

    public final T getViewModel() {
        return (T) this.viewModel;
    }

    public final void setContentView(View view) {
        this.contentView = view;
    }

    public final void setViewModel(T t16) {
        p pVar = this.viewModel;
        this.viewModel = t16;
        c(pVar, t16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        b(context);
        if (s.f440068a) {
            View view = new View(context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(30, 30);
            layoutParams.gravity = 83;
            view.setLayoutParams(layoutParams);
            view.setBackgroundColor(Color.parseColor("#E6FF0000"));
            addView(view);
        }
    }
}
