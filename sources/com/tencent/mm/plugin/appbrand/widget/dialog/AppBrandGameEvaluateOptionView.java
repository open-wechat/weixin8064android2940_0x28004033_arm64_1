package com.tencent.mm.plugin.appbrand.widget.dialog;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;
import vu0.a;
import wd1.d1;
import wd1.e1;
import wq4.qq4;
import wq4.r37;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000fB'\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/widget/dialog/AppBrandGameEvaluateOptionView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", BaseSwitches.V, "Loh5/f0;", "onClick", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "wd1/d1", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class AppBrandGameEvaluateOptionView extends FrameLayout implements View.OnClickListener {

    /* renamed from: d */
    public qq4 f85874d;

    /* renamed from: e */
    public d1 f85875e;

    /* renamed from: f */
    public final q3 f85876f;

    /* renamed from: g */
    public final FrameLayout f85877g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppBrandGameEvaluateOptionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a(int i16, r37 config, d1 callback) {
        o.g(config, "config");
        o.g(callback, "callback");
        this.f85875e = callback;
        Object obj = config.f408709f.get(i16);
        o.f(obj, "get(...)");
        this.f85874d = (qq4) obj;
        FrameLayout frameLayout = this.f85877g;
        TextView textView = (TextView) frameLayout.findViewById(R.id.o3b);
        qq4 qq4Var = this.f85874d;
        if (qq4Var == null) {
            o.o("optionConfig");
            throw null;
        }
        textView.setText(qq4Var.f408442f);
        a aVarB = a.b();
        qq4 qq4Var2 = this.f85874d;
        if (qq4Var2 != null) {
            aVarB.g(qq4Var2.f408441e, (ImageView) frameLayout.findViewById(R.id.h88));
        } else {
            o.o("optionConfig");
            throw null;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandGameEvaluateOptionView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FrameLayout frameLayout = this.f85877g;
        frameLayout.setBackgroundResource(R.color.Brand_Alpha_0_1);
        ((TextView) frameLayout.findViewById(R.id.o3b)).setTextColor(is4.a.d(getContext(), R.color.m));
        this.f85876f.postDelayed(new e1(this), 100L);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandGameEvaluateOptionView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandGameEvaluateOptionView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f85876f = new q3(Looper.getMainLooper());
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ew, (ViewGroup) this, false);
        o.e(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        this.f85877g = frameLayout;
        addView(frameLayout);
        frameLayout.setOnClickListener(this);
    }
}
