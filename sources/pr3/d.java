package pr3;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Context f330237a;

    /* renamed from: b, reason: collision with root package name */
    public final int f330238b;

    /* renamed from: c, reason: collision with root package name */
    public final int f330239c;

    /* renamed from: d, reason: collision with root package name */
    public final int f330240d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f330241e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f330242f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f330243g;

    /* renamed from: h, reason: collision with root package name */
    public View f330244h;

    public d(Context context, int i16, int i17, int i18, boolean z16, int i19, kotlin.jvm.internal.i iVar) {
        i16 = (i19 & 2) != 0 ? R.color.f35445ae2 : i16;
        i17 = (i19 & 4) != 0 ? R.color.adz : i17;
        i18 = (i19 & 8) != 0 ? R.drawable.f38648cp4 : i18;
        z16 = (i19 & 16) != 0 ? true : z16;
        kotlin.jvm.internal.o.g(context, "context");
        this.f330237a = context;
        this.f330238b = i16;
        this.f330239c = i17;
        this.f330240d = i18;
        this.f330241e = z16;
        this.f330242f = oh5.h.a(new c(this));
        this.f330243g = oh5.h.a(new a(this));
        oh5.h.a(new b(this));
    }

    public final View a() {
        SnsMethodCalculate.markStartTimeMs("getHeaderLine", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenDraggableHelper");
        View view = (View) ((oh5.n) this.f330242f).getValue();
        SnsMethodCalculate.markEndTimeMs("getHeaderLine", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenDraggableHelper");
        return view;
    }

    public final View b() throws Resources.NotFoundException {
        WeImageView weImageView;
        View viewFindViewById;
        View viewFindViewById2;
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenDraggableHelper");
        View view = this.f330244h;
        Context context = this.f330237a;
        if (view == null) {
            this.f330244h = ad.b(context).inflate(R.layout.dji, (ViewGroup) null);
        }
        View view2 = this.f330244h;
        if (view2 != null && (viewFindViewById2 = view2.findViewById(R.id.f41689gy1)) != null) {
            viewFindViewById2.setBackgroundResource(this.f330240d);
        }
        View view3 = this.f330244h;
        boolean z16 = this.f330241e;
        if (view3 != null && (viewFindViewById = view3.findViewById(R.id.gxy)) != null) {
            if (!z16) {
                viewFindViewById.getLayoutParams().height = -2;
            }
            viewFindViewById.setBackgroundColor(context.getResources().getColor(this.f330238b));
        }
        View view4 = this.f330244h;
        if (view4 != null && (weImageView = (WeImageView) view4.findViewById(R.id.gxz)) != null) {
            weImageView.setVisibility(z16 ? 0 : 8);
            weImageView.setIconColor(context.getResources().getColor(this.f330239c));
        }
        View view5 = this.f330244h;
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenDraggableHelper");
        return view5;
    }

    public final void c(float f16) {
        SnsMethodCalculate.markStartTimeMs("onTranslationChange", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenDraggableHelper");
        if (!this.f330241e) {
            SnsMethodCalculate.markEndTimeMs("onTranslationChange", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenDraggableHelper");
            return;
        }
        Context context = this.f330237a;
        float fB = (f16 - 0) / (is4.a.b(context, 56) - 0);
        float f17 = (fB - 0.5f) * 2.0f;
        if (f17 < 0.0f) {
            f17 = 0.0f;
        }
        if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        if (fB > 1.0f) {
            fB = 1.0f;
        }
        float f18 = 0.0f < fB ? fB : 0.0f;
        int iB = is4.a.b(context, 16);
        int iB2 = is4.a.b(context, 4);
        View viewA = a();
        ViewGroup.LayoutParams layoutParams = a().getLayoutParams();
        layoutParams.height = (int) (iB2 + (f18 * (iB - iB2)));
        viewA.setLayoutParams(layoutParams);
        SnsMethodCalculate.markStartTimeMs("getHeaderArrow", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenDraggableHelper");
        WeImageView weImageView = (WeImageView) ((oh5.n) this.f330243g).getValue();
        SnsMethodCalculate.markEndTimeMs("getHeaderArrow", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenDraggableHelper");
        weImageView.setAlpha(f17);
        SnsMethodCalculate.markEndTimeMs("onTranslationChange", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenDraggableHelper");
    }
}
