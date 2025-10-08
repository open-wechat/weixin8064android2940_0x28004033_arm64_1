package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010 \u001a\u00020\u0003\u00a2\u0006\u0004\b!\u0010\"B\u001b\b\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u00a2\u0006\u0004\b!\u0010#J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016R0\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017\u00a8\u0006$"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveTextIndicator;", "Landroid/widget/RelativeLayout;", "Landroid/view/View$OnClickListener;", "", "color", "Loh5/f0;", "setTab2Color", "Landroid/view/View;", BaseSwitches.V, "onClick", "Lkotlin/Function1;", "n", "Ldi5/l;", "getOnTabSelectedListener", "()Ldi5/l;", "setOnTabSelectedListener", "(Ldi5/l;)V", "onTabSelectedListener", "", "value", "getTab1Text", "()Ljava/lang/String;", "setTab1Text", "(Ljava/lang/String;)V", "tab1Text", "getTab2Text", "setTab2Text", "tab2Text", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveTextIndicator extends RelativeLayout implements View.OnClickListener {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f109741o = 0;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f109742d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f109743e;

    /* renamed from: f, reason: collision with root package name */
    public final View f109744f;

    /* renamed from: g, reason: collision with root package name */
    public final View f109745g;

    /* renamed from: h, reason: collision with root package name */
    public final View f109746h;

    /* renamed from: i, reason: collision with root package name */
    public final View f109747i;

    /* renamed from: m, reason: collision with root package name */
    public final View f109748m;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public di5.l onTabSelectedListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveTextIndicator(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        View.inflate(context, R.layout.b08, this);
        View viewFindViewById = findViewById(R.id.fnd);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f109742d = textView;
        View viewFindViewById2 = findViewById(R.id.fng);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.f109743e = textView2;
        View viewFindViewById3 = findViewById(R.id.fnf);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f109744f = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.fni);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f109745g = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.fne);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f109746h = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.fnh);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f109747i = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.fnc);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f109748m = viewFindViewById7;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v52.j5.f378531h);
            kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            textView.setText(typedArrayObtainStyledAttributes.getString(0));
            textView2.setText(typedArrayObtainStyledAttributes.getString(1));
            typedArrayObtainStyledAttributes.recycle();
        }
        textView.setAlpha(1.0f);
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        viewFindViewById7.post(new ec(this));
    }

    public final void a(boolean z16) {
        View view = this.f109744f;
        int i16 = z16 ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveTextIndicator", "showTab1RedDot", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveTextIndicator", "showTab1RedDot", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void b(boolean z16) {
        View view = this.f109745g;
        int i16 = z16 ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveTextIndicator", "showTab2RedDot", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveTextIndicator", "showTab2RedDot", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final di5.l getOnTabSelectedListener() {
        return this.onTabSelectedListener;
    }

    public final String getTab1Text() {
        String string;
        CharSequence text = this.f109742d.getText();
        return (text == null || (string = text.toString()) == null) ? "" : string;
    }

    public final String getTab2Text() {
        String string;
        CharSequence text = this.f109743e.getText();
        return (text == null || (string = text.toString()) == null) ? "" : string;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveTextIndicator", "onAttachedToWindow tab1Tv.measuredWidth:" + this.f109742d.getMeasuredWidth(), null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        di5.l lVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveTextIndicator", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.fnd) {
            di5.l lVar2 = this.onTabSelectedListener;
            if (lVar2 != null) {
                lVar2.invoke(0);
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.fng && (lVar = this.onTabSelectedListener) != null) {
            lVar.invoke(1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveTextIndicator", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void setOnTabSelectedListener(di5.l lVar) {
        this.onTabSelectedListener = lVar;
    }

    public final void setTab1Text(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f109742d.setText(value);
    }

    public final void setTab2Color(int i16) {
        this.f109742d.setTextColor(i16);
        this.f109743e.setTextColor(i16);
        this.f109748m.setBackgroundColor(i16);
    }

    public final void setTab2Text(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f109743e.setText(value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveTextIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
