package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import wq4.k47;
import wq4.l47;
import wq4.m47;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u00a2\u0006\u0004\b#\u0010$B!\b\u0016\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010%\u001a\u00020\u0016\u00a2\u0006\u0004\b#\u0010&J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\u00168BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a\u00a8\u0006'"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveModeItemView;", "Landroid/widget/FrameLayout;", "Lwq4/l47;", "subMode", "Loh5/f0;", "setVideoModeSelected", "Lwq4/k47;", "mode", "setModeUnSelected", "Lwq4/m47;", "setVoiceModeSelected", "", "gameName", "setGameModeSelected", "Landroid/view/View;", "g", "Landroid/view/View;", "getRedDotView", "()Landroid/view/View;", "setRedDotView", "(Landroid/view/View;)V", "redDotView", "", "h", "Loh5/g;", "getPadding1_5A", "()I", "padding1_5A", "i", "getPaddingA", "paddingA", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleInt", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveModeItemView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f109681d;

    /* renamed from: e, reason: collision with root package name */
    public View f109682e;

    /* renamed from: f, reason: collision with root package name */
    public View f109683f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public View redDotView;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final oh5.g padding1_5A;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final oh5.g paddingA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveModeItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.padding1_5A = oh5.h.a(new d8(this));
        this.paddingA = oh5.h.a(new e8(this));
        b(context);
    }

    private final int getPadding1_5A() {
        return ((Number) this.padding1_5A.getValue()).intValue();
    }

    private final int getPaddingA() {
        return ((Number) this.paddingA.getValue()).intValue();
    }

    public final void a() {
        View view = this.f109682e;
        if (view == null) {
            kotlin.jvm.internal.o.o("arrow");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveModeItemView", "hideArrow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveModeItemView", "hideArrow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f109683f;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("itemGroup");
            throw null;
        }
        int padding1_5A = getPadding1_5A();
        View view3 = this.f109683f;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("itemGroup");
            throw null;
        }
        int paddingTop = view3.getPaddingTop();
        int padding1_5A2 = getPadding1_5A();
        View view4 = this.f109683f;
        if (view4 != null) {
            view2.setPadding(padding1_5A, paddingTop, padding1_5A2, view4.getPaddingBottom());
        } else {
            kotlin.jvm.internal.o.o("itemGroup");
            throw null;
        }
    }

    public final void b(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dl8, this);
        View viewFindViewById = viewInflate.findViewById(R.id.qui);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109681d = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.que);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f109682e = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.qud);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f109683f = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.quh);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        setRedDotView(viewFindViewById4);
    }

    public final void c() {
        TextView textView = this.f109681d;
        if (textView == null) {
            kotlin.jvm.internal.o.o("contentTxt");
            throw null;
        }
        textView.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_9));
        TextView textView2 = this.f109681d;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("contentTxt");
            throw null;
        }
        sj.a(textView2);
        View view = this.f109682e;
        if (view == null) {
            kotlin.jvm.internal.o.o("arrow");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveModeItemView", "selected", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveModeItemView", "selected", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f109683f;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("itemGroup");
            throw null;
        }
        view2.setBackground(getContext().getDrawable(R.drawable.cpx));
        View view3 = this.f109683f;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("itemGroup");
            throw null;
        }
        int padding1_5A = getPadding1_5A();
        View view4 = this.f109683f;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("itemGroup");
            throw null;
        }
        int paddingTop = view4.getPaddingTop();
        int paddingA = getPaddingA();
        View view5 = this.f109683f;
        if (view5 != null) {
            view3.setPadding(padding1_5A, paddingTop, paddingA, view5.getPaddingBottom());
        } else {
            kotlin.jvm.internal.o.o("itemGroup");
            throw null;
        }
    }

    public final View getRedDotView() {
        View view = this.redDotView;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("redDotView");
        throw null;
    }

    public final void setGameModeSelected(String gameName) {
        kotlin.jvm.internal.o.g(gameName, "gameName");
        c();
        TextView textView = this.f109681d;
        if (textView != null) {
            textView.setText(getContext().getString(R.string.f47571m01, getContext().getString(R.string.m08), gameName));
        } else {
            kotlin.jvm.internal.o.o("contentTxt");
            throw null;
        }
    }

    public final void setModeUnSelected(k47 mode) {
        kotlin.jvm.internal.o.g(mode, "mode");
        TextView textView = this.f109681d;
        if (textView == null) {
            kotlin.jvm.internal.o.o("contentTxt");
            throw null;
        }
        textView.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_6));
        TextView textView2 = this.f109681d;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("contentTxt");
            throw null;
        }
        sj.c(textView2);
        View view = this.f109682e;
        if (view == null) {
            kotlin.jvm.internal.o.o("arrow");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveModeItemView", "unSelected", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveModeItemView", "unSelected", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f109683f;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("itemGroup");
            throw null;
        }
        view2.setBackground(null);
        View view3 = this.f109683f;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("itemGroup");
            throw null;
        }
        int padding1_5A = getPadding1_5A();
        View view4 = this.f109683f;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("itemGroup");
            throw null;
        }
        int paddingTop = view4.getPaddingTop();
        int padding1_5A2 = getPadding1_5A();
        View view5 = this.f109683f;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("itemGroup");
            throw null;
        }
        view3.setPadding(padding1_5A, paddingTop, padding1_5A2, view5.getPaddingBottom());
        int iOrdinal = mode.ordinal();
        if (iOrdinal == 0) {
            TextView textView3 = this.f109681d;
            if (textView3 != null) {
                textView3.setText(getContext().getString(R.string.m08));
                return;
            } else {
                kotlin.jvm.internal.o.o("contentTxt");
                throw null;
            }
        }
        if (iOrdinal == 1) {
            TextView textView4 = this.f109681d;
            if (textView4 != null) {
                textView4.setText(getContext().getString(R.string.f47572m02));
                return;
            } else {
                kotlin.jvm.internal.o.o("contentTxt");
                throw null;
            }
        }
        if (iOrdinal != 3) {
            return;
        }
        TextView textView5 = this.f109681d;
        if (textView5 != null) {
            textView5.setText(getContext().getString(R.string.m09));
        } else {
            kotlin.jvm.internal.o.o("contentTxt");
            throw null;
        }
    }

    public final void setRedDotView(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.redDotView = view;
    }

    public final void setVideoModeSelected(l47 subMode) {
        kotlin.jvm.internal.o.g(subMode, "subMode");
        c();
        int iOrdinal = subMode.ordinal();
        String string = iOrdinal != 0 ? iOrdinal != 1 ? "" : getContext().getString(R.string.m0a) : getContext().getString(R.string.m0c);
        kotlin.jvm.internal.o.d(string);
        TextView textView = this.f109681d;
        if (textView != null) {
            textView.setText(getContext().getString(R.string.f47571m01, getContext().getString(R.string.m09), string));
        } else {
            kotlin.jvm.internal.o.o("contentTxt");
            throw null;
        }
    }

    public final void setVoiceModeSelected(m47 subMode) {
        kotlin.jvm.internal.o.g(subMode, "subMode");
        c();
        int iOrdinal = subMode.ordinal();
        String string = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? "" : getContext().getString(R.string.epw) : getContext().getString(R.string.f47573m03) : getContext().getString(R.string.f47575m05);
        kotlin.jvm.internal.o.d(string);
        TextView textView = this.f109681d;
        if (textView != null) {
            textView.setText(getContext().getString(R.string.f47571m01, getContext().getString(R.string.f47572m02), string));
        } else {
            kotlin.jvm.internal.o.o("contentTxt");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveModeItemView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.padding1_5A = oh5.h.a(new d8(this));
        this.paddingA = oh5.h.a(new e8(this));
        b(context);
    }
}
