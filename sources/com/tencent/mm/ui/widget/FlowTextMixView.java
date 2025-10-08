package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ph5.n0;
import y45.o;
import y45.p;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001:\u0002\"#B\u001b\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0004\b\u001e\u0010\u001fB#\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u0010 \u001a\u00020\u0002\u00a2\u0006\u0004\b\u001e\u0010!J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0019\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006$"}, d2 = {"Lcom/tencent/mm/ui/widget/FlowTextMixView;", "Landroid/widget/FrameLayout;", "", "size", "Loh5/f0;", "setItemSpacing", "maxPixels", "setMaxWidth", "", "enable", "setOneLineMode", "Lkotlin/Function0;", "i", "Ldi5/a;", "getMeasuredListener", "()Ldi5/a;", "setMeasuredListener", "(Ldi5/a;)V", "measuredListener", "m", "Z", "getIgnoreLastLineSpace", "()Z", "setIgnoreLastLineSpace", "(Z)V", "ignoreLastLineSpace", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "y45/o", "y45/p", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public class FlowTextMixView extends FrameLayout {

    /* renamed from: n */
    public static final o f197864n = new o(null);

    /* renamed from: d */
    public int f197865d;

    /* renamed from: e */
    public int f197866e;

    /* renamed from: f */
    public int f197867f;

    /* renamed from: g */
    public final ArrayList f197868g;

    /* renamed from: h */
    public boolean f197869h;

    /* renamed from: i, reason: from kotlin metadata */
    public di5.a measuredListener;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean ignoreLastLineSpace;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowTextMixView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f197868g = new ArrayList();
        c(context, attributeSet);
    }

    public final p a(int i16) {
        ArrayList arrayList = this.f197868g;
        if (arrayList.size() <= i16) {
            p pVar = new p(i16, this.f197865d, this.f197866e);
            arrayList.add(pVar);
            return pVar;
        }
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.d(obj);
        return (p) obj;
    }

    public final int b() {
        Iterator it = this.f197868g.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            int lineCount = 0;
            for (View view : ((p) it.next()).f429901d) {
                if (view instanceof TextView) {
                    TextView textView = (TextView) view;
                    if (textView.getLineCount() > 1 && lineCount < textView.getLineCount()) {
                        lineCount = textView.getLineCount();
                    }
                }
                if (view instanceof NeatTextView) {
                    NeatTextView neatTextView = (NeatTextView) view;
                    if (neatTextView.getLineCount() > 1 && lineCount < neatTextView.getLineCount()) {
                        lineCount = neatTextView.getLineCount();
                    }
                }
            }
            if (lineCount > 1) {
                i16 += lineCount - 1;
            }
            i16++;
        }
        return i16;
    }

    public final void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.f261579i);
        kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.f197865d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            this.f197866e = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
            this.f197867f = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
            this.ignoreLastLineSpace = typedArrayObtainStyledAttributes.getBoolean(0, false);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final boolean getIgnoreLastLineSpace() {
        return this.ignoreLastLineSpace;
    }

    public final di5.a getMeasuredListener() {
        return this.measuredListener;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int iD;
        int iE;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        Iterator it = this.f197868g.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            Iterator it5 = pVar.f429901d.iterator();
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            while (it5.hasNext()) {
                Object next = it5.next();
                int i29 = i26 + 1;
                if (i26 < 0) {
                    c0.p();
                    throw null;
                }
                View view = (View) next;
                if (i26 > 0) {
                    paddingStart += this.f197865d;
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                int marginStart = ((FrameLayout.LayoutParams) layoutParams).getMarginStart();
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                int i36 = marginStart + paddingStart;
                int measuredHeight = (i27 <= 0 ? ((pVar.f429904g - view.getMeasuredHeight()) / 2) + paddingTop : paddingTop + i27 + ((i28 - view.getMeasuredHeight()) / 2)) + ((FrameLayout.LayoutParams) layoutParams2).topMargin;
                view.layout(i36, measuredHeight, view.getMeasuredWidth() + i36, view.getMeasuredHeight() + measuredHeight);
                o oVar = f197864n;
                paddingStart += o.a(oVar, view);
                if (view instanceof TextView) {
                    TextView textView = (TextView) view;
                    iD = textView.getLayout() == null ? 0 : textView.getLayout().getLineTop(textView.getLineCount() - 1);
                    if (textView.getLayout() != null) {
                        Rect rect = new Rect();
                        textView.getLayout().getLineBounds(textView.getLineCount() - 1, rect);
                        iE = rect.height();
                        i28 = iE;
                        i27 = iD;
                    }
                    i27 = iD;
                    i28 = 0;
                } else if (view instanceof NeatTextView) {
                    NeatTextView neatTextView = (NeatTextView) view;
                    iD = o.d(oVar, neatTextView);
                    if (neatTextView.getLayout() != null) {
                        int iD2 = neatTextView.getLayout().d() - 1;
                        iE = neatTextView.getLayout().e(iD2) - neatTextView.getLayout().a(iD2);
                        i28 = iE;
                        i27 = iD;
                    }
                    i27 = iD;
                    i28 = 0;
                }
                i26 = i29;
            }
            paddingStart = getPaddingStart();
            paddingTop += pVar.f429903f;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        o oVar;
        p pVarA;
        int i18;
        int size = this.f197867f;
        if (size > 0) {
            int size2 = View.MeasureSpec.getSize(i16);
            if (size > size2) {
                size = size2;
            }
        } else {
            size = View.MeasureSpec.getSize(i16);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), i17);
        ArrayList<p> arrayList = this.f197868g;
        arrayList.clear();
        int childCount = getChildCount();
        int i19 = 0;
        int i26 = 0;
        int i27 = 0;
        while (true) {
            oVar = f197864n;
            if (i26 >= childCount) {
                break;
            }
            View childAt = getChildAt(i26);
            if (childAt.getVisibility() != 8) {
                p pVarA2 = a(i27);
                int iA = o.a(oVar, childAt);
                if (iA > size) {
                    if (pVarA2.f429902e > 0) {
                        i27++;
                        pVarA2 = a(i27);
                    }
                    pVarA2.a(childAt);
                } else if (pVarA2.f429905h + iA <= size) {
                    pVarA2.a(childAt);
                } else {
                    i27++;
                    a(i27).a(childAt);
                }
            }
            i26++;
        }
        if (this.ignoreLastLineSpace && arrayList.size() != 0 && (i18 = (pVarA = a(arrayList.size() - 1)).f429900c) != 0) {
            pVarA.f429903f -= i18;
            pVarA.f429900c = 0;
        }
        if (this.f197869h && arrayList.size() > 0) {
            Object obj = arrayList.get(0);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            p pVar = (p) obj;
            if (arrayList.size() > 1) {
                int size3 = arrayList.size();
                for (int i28 = 1; i28 < size3; i28++) {
                    Iterator it = ((p) arrayList.get(i28)).f429901d.iterator();
                    while (it.hasNext()) {
                        pVar.a((View) it.next());
                    }
                }
                arrayList.subList(1, arrayList.size()).clear();
            }
            if (pVar.f429902e > size) {
                ArrayList arrayList2 = pVar.f429901d;
                if (arrayList2.size() > 1) {
                    Object obj2 = arrayList2.get(0);
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    View view = (View) obj2;
                    int iC = size - (pVar.f429902e - o.c(oVar, view));
                    if (iC > 0) {
                        view.measure(View.MeasureSpec.makeMeasureSpec(iC, 1073741824), View.MeasureSpec.makeMeasureSpec(o.b(oVar, view), 1073741824));
                        pVar.f429902e = 0;
                        pVar.f429905h = 0;
                        List listT0 = n0.T0(arrayList2);
                        arrayList2.clear();
                        Iterator it5 = listT0.iterator();
                        while (it5.hasNext()) {
                            pVar.a((View) it5.next());
                        }
                    }
                }
            }
        }
        int i29 = 0;
        for (p pVar2 : arrayList) {
            i29 += pVar2.f429903f;
            int i36 = pVar2.f429902e;
            if (i19 < i36) {
                i19 = i36;
            }
        }
        setMeasuredDimension(Math.min(size, i19) + getPaddingStart() + getPaddingEnd(), i29 + getPaddingTop() + getPaddingBottom());
        di5.a aVar = this.measuredListener;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void setIgnoreLastLineSpace(boolean z16) {
        this.ignoreLastLineSpace = z16;
    }

    public final void setItemSpacing(int i16) {
        this.f197865d = i16;
        requestLayout();
        invalidate();
    }

    public void setMaxWidth(int i16) {
        this.f197867f = i16;
        requestLayout();
        invalidate();
    }

    public final void setMeasuredListener(di5.a aVar) {
        this.measuredListener = aVar;
    }

    public final void setOneLineMode(boolean z16) {
        m2.j("FlowTextMixView", "@" + hashCode() + " setOneLineMode: " + z16, null);
        this.f197869h = z16;
        requestLayout();
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowTextMixView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f197868g = new ArrayList();
        c(context, attributeSet);
    }
}
