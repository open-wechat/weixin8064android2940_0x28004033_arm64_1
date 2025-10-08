package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0004\b\u001e\u0010\u001fB#\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u0010 \u001a\u00020\u0002\u00a2\u0006\u0004\b\u001e\u0010!J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderMultiPhotoLayout;", "Landroid/view/ViewGroup;", "", "getMultiThumbDisplaySize", "", "Landroid/view/View;", "getChildList", "", "h", "Z", "getAddMode", "()Z", "setAddMode", "(Z)V", "addMode", "i", "I", "getThumbDisplaySize", "()I", "setThumbDisplaySize", "(I)V", "thumbDisplaySize", "o", "getMULTI_THUMB_MAX_SIZE", "setMULTI_THUMB_MAX_SIZE", "MULTI_THUMB_MAX_SIZE", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderMultiPhotoLayout extends ViewGroup {

    /* renamed from: d */
    public int f123503d;

    /* renamed from: e */
    public final int f123504e;

    /* renamed from: f */
    public final int f123505f;

    /* renamed from: g */
    public final ArrayList f123506g;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean addMode;

    /* renamed from: i, reason: from kotlin metadata */
    public int thumbDisplaySize;

    /* renamed from: m */
    public final int f123509m;

    /* renamed from: n */
    public final int f123510n;

    /* renamed from: o, reason: from kotlin metadata */
    public int MULTI_THUMB_MAX_SIZE;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMultiPhotoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123504e = is4.a.b(getContext(), 3);
        this.f123505f = getMultiThumbDisplaySize();
        this.f123506g = new ArrayList();
        this.f123509m = 150;
        this.f123510n = 37;
        this.MULTI_THUMB_MAX_SIZE = s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 130.0f);
        this.f123505f = getMultiThumbDisplaySize();
    }

    private final int getMultiThumbDisplaySize() {
        int i16;
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        int iB = ((i17 - is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, this.f123510n)) / 3) - this.f123504e;
        this.thumbDisplaySize = iB;
        int i18 = this.MULTI_THUMB_MAX_SIZE;
        if (iB > i18) {
            iB = i18;
        } else if (iB <= 10) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImproveMultiPhotoLayout", "can not get multiThumbDisplaySize or the multiThumbDisplaySize < 10", null);
            iB = this.f123509m;
        }
        this.thumbDisplaySize = iB;
        return iB;
    }

    public final void a(int i16, int i17, int i18) {
        int i19 = this.f123504e;
        int i26 = this.f123505f;
        int i27 = i19 + i26;
        int i28 = i18 + i17;
        int i29 = 0;
        while (i17 < i28) {
            int i36 = i29 + 1;
            int i37 = i29 * i27;
            int i38 = i27 * i16;
            getChildAt(i17).layout(i37, i38, i37 + i26, i38 + i26);
            i17++;
            i29 = i36;
        }
    }

    public final void b(int i16) {
        ArrayList arrayList;
        this.f123503d = i16;
        while (true) {
            int i17 = this.f123503d;
            int childCount = getChildCount();
            arrayList = this.f123506g;
            if (i17 <= childCount) {
                break;
            }
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setBackgroundColor(com.tencent.mm.sdk.platformtools.a3.a(R.color.BW_97));
            MMImageView mMImageView = new MMImageView(getContext());
            mMImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            frameLayout.addView(mMImageView);
            arrayList.add(mMImageView);
            int i18 = this.f123505f;
            addView(frameLayout, i18, i18);
        }
        while (this.f123503d < getChildCount()) {
            int childCount2 = getChildCount() - 1;
            removeViewAt(childCount2);
            arrayList.remove(childCount2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMultiPhotoLayout", "updateMediaList media size:" + i16 + " child count:" + getChildCount(), null);
    }

    public final boolean getAddMode() {
        return this.addMode;
    }

    public final List<View> getChildList() {
        return this.f123506g;
    }

    public final int getMULTI_THUMB_MAX_SIZE() {
        return this.MULTI_THUMB_MAX_SIZE;
    }

    public final int getThumbDisplaySize() {
        return this.thumbDisplaySize;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        if (this.addMode) {
            int childCount = getChildCount();
            if (childCount >= 0 && childCount < 4) {
                a(0, 0, getChildCount());
                return;
            }
            if (4 <= childCount && childCount < 7) {
                a(0, 0, 3);
                a(1, 3, getChildCount() - 3);
                return;
            } else {
                a(0, 0, 3);
                a(1, 3, 3);
                a(2, 6, getChildCount() - 6);
                return;
            }
        }
        int childCount2 = getChildCount();
        if (childCount2 >= 0 && childCount2 < 4) {
            a(0, 0, getChildCount());
            return;
        }
        if (childCount2 == 4) {
            a(0, 0, 2);
            a(1, 2, 2);
            return;
        }
        if (5 <= childCount2 && childCount2 < 7) {
            a(0, 0, 3);
            a(1, 3, getChildCount() - 3);
            return;
        }
        if (7 <= childCount2 && childCount2 < 10) {
            a(0, 0, 3);
            a(1, 3, 3);
            a(2, 6, getChildCount() - 6);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            measureChild(childAt, 1073741824, 1073741824);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMultiPhotoLayout", "measure child size:" + childAt.getMeasuredWidth() + ' ' + childAt.getMeasuredHeight(), null);
        }
        int childCount2 = (getChildCount() / 3) + (getChildCount() % 3 > 0 ? 1 : 0);
        int i19 = this.f123505f;
        int i26 = this.f123504e;
        int i27 = childCount2 * (i19 + i26);
        if (i27 > 0) {
            i27 -= i26;
        }
        setMeasuredDimension(i16, i27);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMultiPhotoLayout", "measure parent size:" + getMeasuredWidth() + ' ' + getMeasuredHeight(), null);
    }

    public final void setAddMode(boolean z16) {
        this.addMode = z16;
    }

    public final void setMULTI_THUMB_MAX_SIZE(int i16) {
        this.MULTI_THUMB_MAX_SIZE = i16;
    }

    public final void setThumbDisplaySize(int i16) {
        this.thumbDisplaySize = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMultiPhotoLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123504e = is4.a.b(getContext(), 3);
        this.f123505f = getMultiThumbDisplaySize();
        this.f123506g = new ArrayList();
        this.f123509m = 150;
        this.f123510n = 37;
        this.MULTI_THUMB_MAX_SIZE = s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 130.0f);
        this.f123505f = getMultiThumbDisplaySize();
    }
}
