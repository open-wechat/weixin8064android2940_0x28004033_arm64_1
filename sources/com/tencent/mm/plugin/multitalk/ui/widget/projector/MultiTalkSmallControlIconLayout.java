package com.tencent.mm.plugin.multitalk.ui.widget.projector;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p73.a;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/multitalk/ui/widget/projector/MultiTalkSmallControlIconLayout;", "Landroid/widget/FrameLayout;", "", "isChecked", "Loh5/f0;", "setChecked", "enable", "setIconEnabled", "m", "Z", "isChceked", "()Z", "setChceked", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-multitalk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MultiTalkSmallControlIconLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f141566d;

    /* renamed from: e, reason: collision with root package name */
    public final int f141567e;

    /* renamed from: f, reason: collision with root package name */
    public final int f141568f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f141569g;

    /* renamed from: h, reason: collision with root package name */
    public final View f141570h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f141571i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public boolean isChceked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTalkSmallControlIconLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        o.g(attributeSet, "attributeSet");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c3z, this);
        o.f(viewInflate, "inflate(...)");
        this.f141570h = viewInflate;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f325662b);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        this.f141567e = resourceId;
        typedArrayObtainStyledAttributes.getInteger(5, -1);
        boolean z16 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        this.f141569g = z16;
        this.f141568f = typedArrayObtainStyledAttributes.getResourceId(8, -1);
        typedArrayObtainStyledAttributes.getDimension(3, -1.0f);
        this.f141571i = typedArrayObtainStyledAttributes.getBoolean(7, false);
        typedArrayObtainStyledAttributes.recycle();
        View viewFindViewById = findViewById(R.id.h6y);
        o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.f141566d = imageView;
        if (resourceId != -1) {
            if (z16) {
                imageView.setImageDrawable(gk.e(context, resourceId, -16777216));
            } else {
                imageView.setImageDrawable(gk.e(context, resourceId, -1));
            }
        }
    }

    public final void setChceked(boolean z16) {
        this.isChceked = z16;
    }

    public final void setChecked(boolean z16) {
        int i16;
        this.isChceked = z16;
        setSelected(z16);
        if ((this.f141571i && z16) || (i16 = this.f141567e) == -1) {
            return;
        }
        boolean z17 = this.isChceked;
        int i17 = this.f141568f;
        boolean z18 = this.f141569g;
        this.f141566d.setImageDrawable(z17 ? z18 ? gk.e(getContext(), i17, -1) : gk.e(getContext(), i16, -16777216) : z18 ? gk.e(getContext(), i16, -16777216) : gk.e(getContext(), i17, -1));
    }

    public final void setIconEnabled(boolean z16) {
        if (z16) {
            View view = this.f141570h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/MultiTalkSmallControlIconLayout", "setIconEnabled", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/projector/MultiTalkSmallControlIconLayout", "setIconEnabled", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            return;
        }
        View view2 = this.f141570h;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(Float.valueOf(0.3f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/MultiTalkSmallControlIconLayout", "setIconEnabled", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/projector/MultiTalkSmallControlIconLayout", "setIconEnabled", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
