package com.tencent.mm.plugin.multitalk.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.widget.MMCheckBox;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p73.a;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/multitalk/ui/widget/MultiTalkControlIconLayout;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "l", "Loh5/f0;", "setOnClickListener", "", "isChecked", "setChecked", "enable", "setIconEnabled", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-multitalk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MultiTalkControlIconLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final MMCheckBox f141518d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f141519e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f141520f;

    /* renamed from: g, reason: collision with root package name */
    public final FrameLayout f141521g;

    /* renamed from: h, reason: collision with root package name */
    public final String f141522h;

    /* renamed from: i, reason: collision with root package name */
    public final String f141523i;

    /* renamed from: m, reason: collision with root package name */
    public final String f141524m;

    /* renamed from: n, reason: collision with root package name */
    public final int f141525n;

    /* renamed from: o, reason: collision with root package name */
    public final int f141526o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f141527p;

    /* renamed from: q, reason: collision with root package name */
    public final View f141528q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTalkControlIconLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        o.g(attributeSet, "attributeSet");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c3_, this);
        o.f(viewInflate, "inflate(...)");
        this.f141528q = viewInflate;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f325662b);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(4);
        this.f141522h = string;
        String string2 = typedArrayObtainStyledAttributes.getString(1);
        string2 = string2 == null ? "" : string2;
        this.f141523i = string2;
        String string3 = typedArrayObtainStyledAttributes.getString(9);
        String str = string3 != null ? string3 : "";
        this.f141524m = str;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        this.f141525n = resourceId;
        int integer = typedArrayObtainStyledAttributes.getInteger(5, -1);
        boolean z16 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        this.f141527p = z16;
        this.f141526o = typedArrayObtainStyledAttributes.getResourceId(8, -1);
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, -1.0f);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(2, -1);
        typedArrayObtainStyledAttributes.recycle();
        View viewFindViewById = findViewById(R.id.h67);
        o.f(viewFindViewById, "findViewById(...)");
        this.f141518d = (MMCheckBox) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.h6y);
        o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.f141519e = imageView;
        if (resourceId != -1) {
            if (z16) {
                imageView.setImageDrawable(gk.e(context, resourceId, -16777216));
            } else {
                imageView.setImageDrawable(gk.e(context, resourceId, -1));
            }
        }
        View viewFindViewById3 = findViewById(R.id.h7c);
        o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f141520f = textView;
        textView.setText(string);
        textView.setTextColor(integer);
        if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2) && TextUtils.isEmpty(str)) {
            imageView.setVisibility(8);
        }
        View viewFindViewById4 = findViewById(R.id.h78);
        o.f(viewFindViewById4, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById4;
        this.f141521g = frameLayout;
        if (!(dimension == -1.0f)) {
            int i16 = (int) dimension;
            frameLayout.setLayoutParams(new RelativeLayout.LayoutParams(lk.a(context, i16), lk.a(context, i16)));
        }
        if (resourceId2 != -1) {
            frameLayout.setBackground(getResources().getDrawable(resourceId2));
        }
        if (string != null) {
            textView.setText(string2);
        }
    }

    public final boolean a() {
        return this.f141518d.isChecked();
    }

    public final void b() {
        int i16 = this.f141525n;
        if (i16 != -1) {
            boolean zA = a();
            int i17 = this.f141526o;
            boolean z16 = this.f141527p;
            this.f141519e.setImageDrawable(zA ? z16 ? gk.e(getContext(), i17, -1) : gk.e(getContext(), i16, -16777216) : z16 ? gk.e(getContext(), i16, -16777216) : gk.e(getContext(), i17, -1));
        }
        if (this.f141522h == null) {
            this.f141520f.setText(a() ? this.f141523i : this.f141524m);
        }
    }

    public final void c(boolean z16, boolean z17, String str) throws Resources.NotFoundException {
        FrameLayout frameLayout = this.f141521g;
        if (!z17) {
            this.f141518d.setChecked(z16);
            frameLayout.setSelected(z16);
            b();
        } else {
            frameLayout.setSelected(true);
            this.f141519e.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_multiple_volume, -16777216));
            this.f141520f.setText(str);
        }
    }

    public final void setChecked(boolean z16) {
        this.f141518d.setChecked(z16);
        this.f141521g.setSelected(z16);
        b();
    }

    public final void setIconEnabled(boolean z16) {
        this.f141518d.setEnabled(z16);
        if (z16) {
            View view = this.f141528q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkControlIconLayout", "setIconEnabled", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkControlIconLayout", "setIconEnabled", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        } else {
            View view2 = this.f141528q;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(Float.valueOf(0.3f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkControlIconLayout", "setIconEnabled", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkControlIconLayout", "setIconEnabled", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if (this.f141522h == null) {
            this.f141520f.setText(a() ? this.f141523i : this.f141524m);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f141518d.setOnClickListener(onClickListener);
    }
}
