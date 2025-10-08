package wu3;

import android.app.Activity;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class t {

    /* renamed from: a */
    public final Activity f417498a;

    /* renamed from: b */
    public final mt3.a1 f417499b;

    /* renamed from: c */
    public final OverScrollRecyclerView f417500c;

    /* renamed from: d */
    public final ViewGroup f417501d;

    /* renamed from: e */
    public final ViewGroup f417502e;

    /* renamed from: f */
    public final ViewStub f417503f;

    /* renamed from: g */
    public final ImageView f417504g;

    /* renamed from: h */
    public final ViewStub f417505h;

    public t(Activity activity, mt3.a1 a1Var, OverScrollRecyclerView overScrollRecyclerView, ViewGroup viewGroup, ViewGroup viewGroup2, ViewStub viewStub, ImageView imageView, ViewStub viewStub2) {
        this.f417498a = activity;
        this.f417499b = a1Var;
        this.f417500c = overScrollRecyclerView;
        this.f417501d = viewGroup;
        this.f417502e = viewGroup2;
        this.f417503f = viewStub;
        this.f417504g = imageView;
        this.f417505h = viewStub2;
    }

    public final ImageView a() {
        SnsMethodCalculate.markStartTimeMs("getCharmImageView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        SnsMethodCalculate.markEndTimeMs("getCharmImageView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        return this.f417504g;
    }

    public final OverScrollRecyclerView b() {
        SnsMethodCalculate.markStartTimeMs("getRecyclerView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        SnsMethodCalculate.markEndTimeMs("getRecyclerView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        return this.f417500c;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
            return true;
        }
        if (!(obj instanceof t)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
            return false;
        }
        t tVar = (t) obj;
        if (!kotlin.jvm.internal.o.b(this.f417498a, tVar.f417498a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f417499b, tVar.f417499b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f417500c, tVar.f417500c)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f417501d, tVar.f417501d)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f417502e, tVar.f417502e)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f417503f, tVar.f417503f)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f417504g, tVar.f417504g)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f417505h, tVar.f417505h);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        Activity activity = this.f417498a;
        int iHashCode = (activity == null ? 0 : activity.hashCode()) * 31;
        mt3.a1 a1Var = this.f417499b;
        int iHashCode2 = (iHashCode + (a1Var == null ? 0 : a1Var.hashCode())) * 31;
        OverScrollRecyclerView overScrollRecyclerView = this.f417500c;
        int iHashCode3 = (iHashCode2 + (overScrollRecyclerView == null ? 0 : overScrollRecyclerView.hashCode())) * 31;
        ViewGroup viewGroup = this.f417501d;
        int iHashCode4 = (iHashCode3 + (viewGroup == null ? 0 : viewGroup.hashCode())) * 31;
        ViewGroup viewGroup2 = this.f417502e;
        int iHashCode5 = (iHashCode4 + (viewGroup2 == null ? 0 : viewGroup2.hashCode())) * 31;
        ViewStub viewStub = this.f417503f;
        int iHashCode6 = (iHashCode5 + (viewStub == null ? 0 : viewStub.hashCode())) * 31;
        ImageView imageView = this.f417504g;
        int iHashCode7 = (iHashCode6 + (imageView == null ? 0 : imageView.hashCode())) * 31;
        ViewStub viewStub2 = this.f417505h;
        int iHashCode8 = iHashCode7 + (viewStub2 != null ? viewStub2.hashCode() : 0);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        return iHashCode8;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        String str = "LookbookContext(activity=" + this.f417498a + ", snsAdStatistic=" + this.f417499b + ", recyclerView=" + this.f417500c + ", recyclerViewContainer=" + this.f417501d + ", contentKeeperLayout=" + this.f417502e + ", pagAnimContainerStub=" + this.f417503f + ", charmImageView=" + this.f417504g + ", splashCardStub=" + this.f417505h + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        return str;
    }
}
