package f04;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.MaskImageWithLivePhotoTagView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import d04.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import y45.i2;

/* loaded from: classes4.dex */
public final class b extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public int f224935d;

    /* renamed from: e, reason: collision with root package name */
    public final ColorDrawable f224936e;

    /* renamed from: f, reason: collision with root package name */
    public final int f224937f;

    /* renamed from: g, reason: collision with root package name */
    public final int f224938g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f224939h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        o.g(context, "context");
        this.f224936e = new ColorDrawable(is4.a.d(context, R.color.f35333d));
        int iB = is4.a.b(context, 1);
        this.f224937f = is4.a.b(context, 3);
        this.f224938g = l4.Ra();
        this.f224939h = new ArrayList();
        setPadding(iB, iB, iB, iB);
    }

    public final void a(int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("lineLayout", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout");
        int i19 = this.f224937f;
        int i26 = this.f224938g;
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
        SnsMethodCalculate.markEndTimeMs("lineLayout", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout");
    }

    public final void b(int i16) {
        ArrayList arrayList;
        SnsMethodCalculate.markStartTimeMs("updateMediaList", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout");
        this.f224935d = i16;
        while (true) {
            int i17 = this.f224935d;
            int childCount = getChildCount();
            arrayList = this.f224939h;
            if (i17 <= childCount) {
                break;
            }
            g gVar = g.f207349a;
            Context context = getContext();
            o.f(context, "getContext(...)");
            MaskImageWithLivePhotoTagView maskImageWithLivePhotoTagView = (MaskImageWithLivePhotoTagView) gVar.a(MaskImageWithLivePhotoTagView.class, context);
            maskImageWithLivePhotoTagView.getImageView().setScaleType(i2.CENTER_CROP);
            maskImageWithLivePhotoTagView.getImageView().setImageDrawable(this.f224936e);
            View livePhotoTagView = maskImageWithLivePhotoTagView.getLivePhotoTagView();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(livePhotoTagView, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/item/improve/view/ImproveMultiPhotoLayout", "updateMediaList", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            livePhotoTagView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(livePhotoTagView, "com/tencent/mm/plugin/sns/ui/item/improve/view/ImproveMultiPhotoLayout", "updateMediaList", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            arrayList.add(maskImageWithLivePhotoTagView);
            int i18 = this.f224938g;
            addView(maskImageWithLivePhotoTagView, i18, i18);
        }
        while (this.f224935d < getChildCount()) {
            int childCount2 = getChildCount() - 1;
            removeViewAt(childCount2);
            Object objRemove = arrayList.remove(childCount2);
            o.f(objRemove, "removeAt(...)");
            g.f207349a.b((MaskImageWithLivePhotoTagView) objRemove);
        }
        m2.j("MicroMsg.ImproveMultiPhotoLayout", "updateMediaList media size:" + i16 + " child count:" + getChildCount(), null);
        SnsMethodCalculate.markEndTimeMs("updateMediaList", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout");
    }

    public final List<View> getChildList() {
        SnsMethodCalculate.markStartTimeMs("getChildList", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout");
        ArrayList arrayList = this.f224939h;
        SnsMethodCalculate.markEndTimeMs("getChildList", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout");
        return arrayList;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout");
        int childCount = getChildCount();
        if (childCount >= 0 && childCount < 4) {
            a(0, 0, getChildCount());
        } else if (childCount == 4) {
            a(0, 0, 2);
            a(1, 2, 2);
        } else {
            if (5 <= childCount && childCount < 7) {
                a(0, 0, 3);
                a(1, 3, getChildCount() - 3);
            } else {
                if (7 <= childCount && childCount < 10) {
                    a(0, 0, 3);
                    a(1, 3, 3);
                    a(2, 6, getChildCount() - 6);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout");
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout");
        super.onMeasure(i16, i17);
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            measureChild(childAt, 1073741824, 1073741824);
            childAt.getMeasuredWidth();
            childAt.getMeasuredHeight();
        }
        setMeasuredDimension(i16, ((getChildCount() / 3) + (getChildCount() % 3 > 0 ? 1 : 0)) * (this.f224938g + this.f224937f));
        getMeasuredWidth();
        getMeasuredHeight();
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout");
    }
}
