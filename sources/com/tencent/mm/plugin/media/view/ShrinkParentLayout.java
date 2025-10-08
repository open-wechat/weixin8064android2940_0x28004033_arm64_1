package com.tencent.mm.plugin.media.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import h53.d;
import h53.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.g0;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0002\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/media/view/ShrinkParentLayout;", "Landroid/widget/RelativeLayout;", "", "getShrinkDetail", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ShrinkParentLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final List f139804d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShrinkParentLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final String getShrinkDetail() throws Resources.NotFoundException {
        String resourceEntryName;
        StringBuilder sb6 = new StringBuilder();
        int childCount = getChildCount();
        int measuredWidth = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            measuredWidth += childAt.getMeasuredWidth();
            int id6 = childAt.getId();
            if (id6 != -1) {
                try {
                    resourceEntryName = getResources().getResourceEntryName(id6);
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = "no_name";
                }
            } else {
                resourceEntryName = "no_id";
            }
            sb6.append(childAt.getMeasuredWidth() + " (" + resourceEntryName + ')');
            if (i16 != getChildCount() - 1) {
                sb6.append(" + ");
            }
        }
        sb6.append(" = " + measuredWidth);
        String string = sb6.toString();
        o.f(string, "toString(...)");
        return string;
    }

    public final void a() {
        List list = this.f139804d;
        ((ArrayList) list).clear();
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt instanceof ShrinkNestedLayout) {
                ((ArrayList) list).add(childAt);
            }
        }
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() > 1) {
            g0.t(arrayList, new p());
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) throws Resources.NotFoundException {
        String resourceEntryName;
        measureChildren(i16, i17);
        ArrayList arrayList = (ArrayList) this.f139804d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ShrinkNestedLayout) it.next()).setShrunk(false);
        }
        int size = View.MeasureSpec.getSize(i16);
        int childCount = getChildCount();
        int measuredWidth = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            measureChild(childAt, i16, i17);
            measuredWidth += childAt.getMeasuredWidth();
        }
        getShrinkDetail();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            ShrinkNestedLayout shrinkNestedLayout = (ShrinkNestedLayout) it5.next();
            while (!shrinkNestedLayout.getF139799f() && measuredWidth >= size) {
                Iterator it6 = ((ArrayList) shrinkNestedLayout.f139801x).iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        break;
                    }
                    d dVar = (d) it6.next();
                    shrinkNestedLayout.getResources().getResourceEntryName(dVar.getViewId());
                    if (!dVar.getF139799f()) {
                        dVar.setShrunk(true);
                        break;
                    }
                }
                measureChild(shrinkNestedLayout, i16, i17);
                int childCount2 = getChildCount();
                measuredWidth = 0;
                for (int i19 = 0; i19 < childCount2; i19++) {
                    View childAt2 = getChildAt(i19);
                    measureChild(childAt2, i16, i17);
                    measuredWidth += childAt2.getMeasuredWidth();
                }
                if (shrinkNestedLayout.getId() != -1) {
                    try {
                        resourceEntryName = shrinkNestedLayout.getResources().getResourceEntryName(shrinkNestedLayout.getId());
                    } catch (Resources.NotFoundException unused) {
                        resourceEntryName = "no_name";
                    }
                    o.d(resourceEntryName);
                }
                getShrinkDetail();
            }
        }
        super.onMeasure(i16, i17);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View child) {
        o.g(child, "child");
        super.onViewAdded(child);
        a();
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View child) {
        o.g(child, "child");
        super.onViewRemoved(child);
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShrinkParentLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f139804d = new ArrayList();
    }
}
