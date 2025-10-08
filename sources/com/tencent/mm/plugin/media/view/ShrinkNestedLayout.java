package com.tencent.mm.plugin.media.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import h53.d;
import h53.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.g0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0007\u00a2\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\"\u0010\u000e\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u00078\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u000b\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/plugin/media/view/ShrinkNestedLayout;", "Lcom/google/android/flexbox/FlexboxLayout;", "Lh53/d;", "", "compressed", "Loh5/f0;", "setShrunk", "", "y", "I", "getPriority", "()I", "setPriority", "(I)V", DownloadInfo.PRIORITY, "Lh53/n;", "z", "Lh53/n;", "getShrinkListener", "()Lh53/n;", "setShrinkListener", "(Lh53/n;)V", "shrinkListener", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getViewId", "viewId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ShrinkNestedLayout extends FlexboxLayout implements d {

    /* renamed from: A, reason: from kotlin metadata */
    public final int viewId;

    /* renamed from: x, reason: collision with root package name */
    public final List f139801x;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public int priority;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public n shrinkListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShrinkNestedLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // h53.d
    /* renamed from: a */
    public boolean getF139799f() {
        Iterator it = this.f139801x.iterator();
        while (it.hasNext()) {
            if (!((d) it.next()).getF139799f()) {
                return false;
            }
        }
        return true;
    }

    @Override // h53.d
    public int getPriority() {
        return this.priority;
    }

    public n getShrinkListener() {
        return this.shrinkListener;
    }

    @Override // h53.d
    public int getViewId() {
        return this.viewId;
    }

    @Override // com.google.android.flexbox.FlexboxLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        measureChildren(i16, i17);
        super.onMeasure(i16, i17);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View child) {
        o.g(child, "child");
        super.onViewAdded(child);
        w();
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View child) {
        o.g(child, "child");
        super.onViewRemoved(child);
        w();
    }

    public void setPriority(int i16) {
        this.priority = i16;
    }

    public void setShrinkListener(n nVar) {
        this.shrinkListener = nVar;
    }

    @Override // h53.d
    public void setShrunk(boolean z16) throws Resources.NotFoundException {
        for (d dVar : this.f139801x) {
            getResources().getResourceEntryName(dVar.getViewId());
            dVar.setShrunk(z16);
        }
    }

    public final void w() {
        List list = this.f139801x;
        ((ArrayList) list).clear();
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt instanceof d) {
                ((ArrayList) list).add(childAt);
            }
        }
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() > 1) {
            g0.t(arrayList, new h53.o());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShrinkNestedLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f139801x = new ArrayList();
        this.viewId = getId();
    }
}
