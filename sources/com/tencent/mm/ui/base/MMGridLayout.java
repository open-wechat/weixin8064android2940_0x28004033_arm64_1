package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import di5.q;
import is4.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.n0;
import ph5.p0;
import tw4.l2;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\u00020\u0004:\u0001%B'\b\u0007\u0012\u0006\u00109\u001a\u00020\u0014\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\b\b\u0002\u0010<\u001a\u00020\u0007\u00a2\u0006\u0004\b=\u0010>J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0012\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR0\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR>\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00100\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010\t\u001a\u0004\b.\u0010\u000b\"\u0004\b/\u0010\rR(\u00108\u001a\b\u0012\u0004\u0012\u00028\u0001018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107\u00a8\u0006?"}, d2 = {"Lcom/tencent/mm/ui/base/MMGridLayout;", "Landroid/view/View;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "D", "Landroid/view/ViewGroup;", "", "getChildList", "", "f", "I", "getGapSize", "()I", "setGapSize", "(I)V", "gapSize", "g", "getChildLayoutSize", "setChildLayoutSize", "childLayoutSize", "Lkotlin/Function1;", "Landroid/content/Context;", "i", "Ldi5/l;", "getOnCreateView", "()Ldi5/l;", "setOnCreateView", "(Ldi5/l;)V", "onCreateView", "Lkotlin/Function3;", "Loh5/f0;", "m", "Ldi5/q;", "getOnBindView", "()Ldi5/q;", "setOnBindView", "(Ldi5/q;)V", "onBindView", "Ltw4/l2;", "n", "Ltw4/l2;", "getAlignment", "()Ltw4/l2;", "setAlignment", "(Ltw4/l2;)V", "alignment", "o", "getColumnsLimit", "setColumnsLimit", "columnsLimit", "", "p", "Ljava/util/List;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "data", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class MMGridLayout<V extends View, D> extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public int f185788d;

    /* renamed from: e, reason: collision with root package name */
    public final int f185789e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int gapSize;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int childLayoutSize;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f185792h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public l onCreateView;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public q onBindView;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public l2 alignment;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public int columnsLimit;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public List data;

    /* renamed from: q, reason: collision with root package name */
    public List f185798q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MMGridLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public final void a(int i16, int i17, int i18) {
        int i19 = this.alignment == l2.f367716d ? 0 : this.columnsLimit - i18;
        int i26 = i18 + i17;
        while (i17 < i26) {
            View childAt = getChildAt(i17);
            if (childAt != null) {
                int measuredWidth = childAt.getMeasuredWidth();
                int i27 = this.gapSize + measuredWidth;
                int i28 = i19 + 1;
                int i29 = i19 * i27;
                int i36 = i27 * i16;
                childAt.layout(i29, i36, i29 + measuredWidth, measuredWidth + i36);
                i19 = i28;
            }
            i17++;
        }
    }

    public final void b() {
        ArrayList arrayList;
        q qVar;
        int size = this.data.size();
        this.f185788d = size;
        while (true) {
            int i16 = this.f185788d;
            int childCount = getChildCount();
            arrayList = this.f185792h;
            View view = null;
            if (i16 <= childCount) {
                break;
            }
            l lVar = this.onCreateView;
            if (lVar != null) {
                Context context = getContext();
                o.f(context, "getContext(...)");
                view = (View) lVar.invoke(context);
            }
            if (view != null) {
                arrayList.add(view);
                int i17 = this.childLayoutSize;
                addView(view, i17, i17);
            }
        }
        while (this.f185788d < getChildCount()) {
            int childCount2 = getChildCount() - 1;
            removeViewAt(childCount2);
            arrayList.remove(childCount2);
        }
        m2.j("MicroMsg.MMGridLayout", "updateMediaList media size:" + size + " child count:" + getChildCount(), null);
        int size2 = this.data.size();
        for (int i18 = 0; i18 < size2; i18++) {
            Object obj = this.data.get(i18);
            if ((this.f185798q.size() <= i18 || !o.b(this.f185798q.get(i18), obj)) && (qVar = this.onBindView) != null) {
                Integer numValueOf = Integer.valueOf(i18);
                Object obj2 = arrayList.get(i18);
                o.f(obj2, "get(...)");
                qVar.invoke(numValueOf, obj2, obj);
            }
        }
        this.f185798q = n0.Q0(this.data);
    }

    public final l2 getAlignment() {
        return this.alignment;
    }

    public final int getChildLayoutSize() {
        return this.childLayoutSize;
    }

    public final List<V> getChildList() {
        return this.f185792h;
    }

    public final int getColumnsLimit() {
        return this.columnsLimit;
    }

    public final List<D> getData() {
        return this.data;
    }

    public final int getGapSize() {
        return this.gapSize;
    }

    public final q getOnBindView() {
        return this.onBindView;
    }

    public final l getOnCreateView() {
        return this.onCreateView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        if (getChildCount() == 0) {
            return;
        }
        int childCount = getChildCount() / this.columnsLimit;
        int childCount2 = getChildCount() % this.columnsLimit;
        for (int i26 = 0; i26 < childCount; i26++) {
            int i27 = this.columnsLimit;
            a(i26, i26 * i27, i27);
        }
        a(childCount, this.columnsLimit * childCount, childCount2);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        super.onMeasure(i16, i17);
        int iMax = this.childLayoutSize;
        int size = View.MeasureSpec.getSize(i16);
        if (iMax == -1) {
            iMax = ((size - (this.f185789e * 2)) - (Math.max(this.columnsLimit - 1, 0) * this.gapSize)) / this.columnsLimit;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        int childCount = getChildCount();
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            if (childAt != null) {
                measureChild(childAt, iMakeMeasureSpec, iMakeMeasureSpec);
                childAt.getMeasuredWidth();
                childAt.getMeasuredHeight();
            }
        }
        int childCount2 = getChildCount() % this.columnsLimit;
        int childCount3 = getChildCount() / this.columnsLimit;
        if (View.MeasureSpec.getMode(i16) != 1073741824) {
            int i26 = this.columnsLimit;
            int i27 = this.gapSize;
            int iMax2 = Math.max(0, (i26 * (iMax + i27)) - i27);
            i18 = childCount2 <= 0 ? 0 : 1;
            int i28 = this.gapSize;
            setMeasuredDimension(iMax2, Math.max(0, ((childCount3 + i18) * (iMax + i28)) - i28));
        } else {
            i18 = childCount2 <= 0 ? 0 : 1;
            int i29 = this.gapSize;
            setMeasuredDimension(size, Math.max(0, ((childCount3 + i18) * (iMax + i29)) - i29));
        }
        getMeasuredWidth();
        getMeasuredHeight();
    }

    public final void setAlignment(l2 l2Var) {
        o.g(l2Var, "<set-?>");
        this.alignment = l2Var;
    }

    public final void setChildLayoutSize(int i16) {
        this.childLayoutSize = i16;
    }

    public final void setColumnsLimit(int i16) {
        this.columnsLimit = i16;
    }

    public final void setData(List<D> list) {
        o.g(list, "<set-?>");
        this.data = list;
    }

    public final void setGapSize(int i16) {
        this.gapSize = i16;
    }

    public final void setOnBindView(q qVar) {
        this.onBindView = qVar;
    }

    public final void setOnCreateView(l lVar) {
        this.onCreateView = lVar;
    }

    public /* synthetic */ MMGridLayout(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMGridLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        int iB = a.b(context, 0);
        this.f185789e = iB;
        this.gapSize = a.f(context, R.dimen.f36462bl);
        this.childLayoutSize = a.f(context, R.dimen.f36535df);
        this.f185792h = new ArrayList();
        this.alignment = l2.f367717e;
        this.columnsLimit = 3;
        this.data = new ArrayList();
        this.f185798q = p0.f327427d;
        setPadding(iB, iB, iB, iB);
    }
}
