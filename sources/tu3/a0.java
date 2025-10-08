package tu3;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.k4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.i0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import mt3.a1;
import wq4.r50;

/* loaded from: classes4.dex */
public final class a0 {

    /* renamed from: a */
    public final ViewGroup f367020a;

    /* renamed from: b */
    public final Activity f367021b;

    /* renamed from: c */
    public final SnsInfo f367022c;

    /* renamed from: d */
    public final a1 f367023d;

    /* renamed from: e */
    public final int f367024e;

    /* renamed from: f */
    public final di5.a f367025f;

    /* renamed from: g */
    public final di5.a f367026g;

    /* renamed from: h */
    public final k4 f367027h;

    /* renamed from: i */
    public final oh5.g f367028i;

    /* renamed from: j */
    public final oh5.g f367029j;

    /* renamed from: k */
    public final oh5.g f367030k;

    /* renamed from: l */
    public final oh5.g f367031l;

    /* renamed from: m */
    public final oh5.g f367032m;

    /* renamed from: n */
    public final oh5.g f367033n;

    /* renamed from: o */
    public final oh5.g f367034o;

    /* renamed from: p */
    public final oh5.g f367035p;

    public a0(ViewGroup viewGroup, Activity mActivity, SnsInfo snsInfo, a1 a1Var, int i16, di5.a isForbidShowPlayBtn, di5.a isPlayingSight, k4 k4Var) {
        kotlin.jvm.internal.o.g(mActivity, "mActivity");
        kotlin.jvm.internal.o.g(isForbidShowPlayBtn, "isForbidShowPlayBtn");
        kotlin.jvm.internal.o.g(isPlayingSight, "isPlayingSight");
        this.f367020a = viewGroup;
        this.f367021b = mActivity;
        this.f367022c = snsInfo;
        this.f367023d = a1Var;
        this.f367024e = i16;
        this.f367025f = isForbidShowPlayBtn;
        this.f367026g = isPlayingSight;
        this.f367027h = k4Var;
        this.f367028i = oh5.h.a(new t(this));
        this.f367029j = oh5.h.a(new m(this));
        this.f367030k = oh5.h.a(new s(this));
        this.f367031l = oh5.h.a(new p(this));
        this.f367032m = oh5.h.a(new q(this));
        this.f367033n = oh5.h.a(new r(this));
        this.f367034o = oh5.h.a(n.f367062d);
        this.f367035p = oh5.h.a(new o(this));
    }

    public static final ViewGroup a(a0 a0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMMainImageContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        a0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getMMainImageContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) a0Var.f367032m).getValue();
        SnsMethodCalculate.markEndTimeMs("getMMainImageContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        SnsMethodCalculate.markEndTimeMs("access$getMMainImageContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        return viewGroup;
    }

    public final int b(TimeLineObject timeLineObject) {
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        int i16 = (timeLineObject == null || (r50Var = timeLineObject.ContentObj) == null) ? 0 : r50Var.f408747e;
        SnsMethodCalculate.markEndTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        return i16;
    }

    public final int c(int i16) {
        SnsMethodCalculate.markStartTimeMs("getDp", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        int iB = is4.a.b(this.f367021b, i16);
        SnsMethodCalculate.markEndTimeMs("getDp", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        return iB;
    }

    public final boolean d() {
        SnsMethodCalculate.markStartTimeMs("getMIsLoadBigImage", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        boolean zBooleanValue = ((Boolean) ((oh5.n) this.f367034o).getValue()).booleanValue();
        SnsMethodCalculate.markEndTimeMs("getMIsLoadBigImage", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        return zBooleanValue;
    }

    public final List e() {
        SnsMethodCalculate.markStartTimeMs("getMListOfSubImages", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        List list = (List) ((oh5.n) this.f367035p).getValue();
        SnsMethodCalculate.markEndTimeMs("getMListOfSubImages", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        return list;
    }

    public final ImageView f() {
        SnsMethodCalculate.markStartTimeMs("getMMainImage", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        ImageView imageView = (ImageView) ((oh5.n) this.f367031l).getValue();
        SnsMethodCalculate.markEndTimeMs("getMMainImage", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        return imageView;
    }

    public final ImageView g() {
        SnsMethodCalculate.markStartTimeMs("getMMainWeAppIcon", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        ImageView imageView = (ImageView) ((oh5.n) this.f367033n).getValue();
        SnsMethodCalculate.markEndTimeMs("getMMainWeAppIcon", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        return imageView;
    }

    public final ViewGroup h() {
        SnsMethodCalculate.markStartTimeMs("getMVideoContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f367030k).getValue();
        SnsMethodCalculate.markEndTimeMs("getMVideoContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        return viewGroup;
    }

    public final ImageView i() {
        SnsMethodCalculate.markStartTimeMs("getMVideoStatusIV", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        ImageView imageView = (ImageView) ((oh5.n) this.f367028i).getValue();
        SnsMethodCalculate.markEndTimeMs("getMVideoStatusIV", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        return imageView;
    }

    public final ViewGroup j() {
        SnsMethodCalculate.markStartTimeMs("getRootContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        SnsMethodCalculate.markEndTimeMs("getRootContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        return this.f367020a;
    }

    public final void k(i0 adCombinedGridInfo, di5.l resetAdDownloadUI) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SnsMethodCalculate.markStartTimeMs("resetUILayout", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        kotlin.jvm.internal.o.g(adCombinedGridInfo, "adCombinedGridInfo");
        kotlin.jvm.internal.o.g(resetAdDownloadUI, "resetAdDownloadUI");
        int iC = c(75);
        int iC2 = c(233);
        int iC3 = c(132);
        if (adCombinedGridInfo.b() == 1) {
            iC = c(80);
            iC2 = c(248);
            iC3 = c(140);
        }
        ViewGroup viewGroup = this.f367020a;
        int width = viewGroup != null ? viewGroup.getWidth() : 0;
        if (width == 0 || width >= iC2) {
            resetAdDownloadUI.invoke(Integer.valueOf(iC2));
            m2.j("AdCombineGridCardViewLogic", "resetUILayout: imageVideoContainerW = " + iC2 + "  imageWH = " + iC, null);
            View viewFindViewById = viewGroup != null ? viewGroup.findViewById(R.id.n45) : null;
            ViewGroup.LayoutParams layoutParams = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.height = iC3;
            }
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
            if (layoutParams2 != null) {
                layoutParams2.width = iC2;
            }
            if (viewFindViewById != null) {
                viewFindViewById.requestLayout();
            }
            if (e().size() >= 3) {
                ViewGroup viewGroup2 = (ViewGroup) e().get(0);
                ViewGroup.LayoutParams layoutParams3 = viewGroup2 != null ? viewGroup2.getLayoutParams() : null;
                if (layoutParams3 != null) {
                    layoutParams3.height = iC;
                }
                ViewGroup viewGroup3 = (ViewGroup) e().get(0);
                ViewGroup.LayoutParams layoutParams4 = viewGroup3 != null ? viewGroup3.getLayoutParams() : null;
                if (layoutParams4 != null) {
                    layoutParams4.width = iC;
                }
                ViewGroup viewGroup4 = (ViewGroup) e().get(0);
                ViewGroup.LayoutParams layoutParams5 = viewGroup4 != null ? viewGroup4.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.topMargin = c(4) + iC3;
                }
                ViewGroup viewGroup5 = (ViewGroup) e().get(0);
                if (viewGroup5 != null) {
                    viewGroup5.requestLayout();
                }
                ViewGroup viewGroup6 = (ViewGroup) e().get(1);
                ViewGroup.LayoutParams layoutParams6 = viewGroup6 != null ? viewGroup6.getLayoutParams() : null;
                if (layoutParams6 != null) {
                    layoutParams6.height = iC;
                }
                ViewGroup viewGroup7 = (ViewGroup) e().get(1);
                ViewGroup.LayoutParams layoutParams7 = viewGroup7 != null ? viewGroup7.getLayoutParams() : null;
                if (layoutParams7 != null) {
                    layoutParams7.width = iC;
                }
                ViewGroup viewGroup8 = (ViewGroup) e().get(1);
                ViewGroup.LayoutParams layoutParams8 = viewGroup8 != null ? viewGroup8.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams8 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams8 : null;
                if (marginLayoutParams3 != null) {
                    marginLayoutParams3.topMargin = c(4) + iC3;
                }
                ViewGroup viewGroup9 = (ViewGroup) e().get(1);
                ViewGroup.LayoutParams layoutParams9 = viewGroup9 != null ? viewGroup9.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams9 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams9 : null;
                if (marginLayoutParams4 != null) {
                    marginLayoutParams4.leftMargin = c(4) + iC;
                }
                ViewGroup viewGroup10 = (ViewGroup) e().get(1);
                if (viewGroup10 != null) {
                    viewGroup10.requestLayout();
                }
                ViewGroup viewGroup11 = (ViewGroup) e().get(2);
                ViewGroup.LayoutParams layoutParams10 = viewGroup11 != null ? viewGroup11.getLayoutParams() : null;
                if (layoutParams10 != null) {
                    layoutParams10.height = iC;
                }
                ViewGroup viewGroup12 = (ViewGroup) e().get(2);
                ViewGroup.LayoutParams layoutParams11 = viewGroup12 != null ? viewGroup12.getLayoutParams() : null;
                if (layoutParams11 != null) {
                    layoutParams11.width = iC;
                }
                ViewGroup viewGroup13 = (ViewGroup) e().get(2);
                ViewGroup.LayoutParams layoutParams12 = viewGroup13 != null ? viewGroup13.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams12 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams12 : null;
                if (marginLayoutParams5 != null) {
                    marginLayoutParams5.topMargin = iC3 + c(4);
                }
                ViewGroup viewGroup14 = (ViewGroup) e().get(2);
                Object layoutParams13 = viewGroup14 != null ? viewGroup14.getLayoutParams() : null;
                marginLayoutParams = layoutParams13 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams13 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = (iC * 2) + (c(4) * 2);
                }
                ViewGroup viewGroup15 = (ViewGroup) e().get(2);
                if (viewGroup15 != null) {
                    viewGroup15.requestLayout();
                }
            }
            SnsMethodCalculate.markEndTimeMs("resetUILayout", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("resetUILayoutAutoSize", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        int i16 = (int) ((width * 132.0f) / 233.0f);
        int iC4 = (int) ((width - (c(4) * 2)) / 3.0f);
        m2.j("AdCombineGridCardViewLogic", "resetUILayoutAutoSize: containerWidth = " + width + "  imageWH = " + iC4, null);
        View viewFindViewById2 = viewGroup != null ? viewGroup.findViewById(R.id.n45) : null;
        ViewGroup.LayoutParams layoutParams14 = viewFindViewById2 != null ? viewFindViewById2.getLayoutParams() : null;
        if (layoutParams14 != null) {
            layoutParams14.height = i16;
        }
        ViewGroup.LayoutParams layoutParams15 = viewFindViewById2 != null ? viewFindViewById2.getLayoutParams() : null;
        if (layoutParams15 != null) {
            layoutParams15.width = width;
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.requestLayout();
        }
        if (e().size() >= 3) {
            ViewGroup viewGroup16 = (ViewGroup) e().get(0);
            ViewGroup.LayoutParams layoutParams16 = viewGroup16 != null ? viewGroup16.getLayoutParams() : null;
            if (layoutParams16 != null) {
                layoutParams16.height = iC4;
            }
            ViewGroup viewGroup17 = (ViewGroup) e().get(0);
            ViewGroup.LayoutParams layoutParams17 = viewGroup17 != null ? viewGroup17.getLayoutParams() : null;
            if (layoutParams17 != null) {
                layoutParams17.width = iC4;
            }
            ViewGroup viewGroup18 = (ViewGroup) e().get(0);
            ViewGroup.LayoutParams layoutParams18 = viewGroup18 != null ? viewGroup18.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams18 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams18 : null;
            if (marginLayoutParams6 != null) {
                marginLayoutParams6.topMargin = c(4) + i16;
            }
            ViewGroup viewGroup19 = (ViewGroup) e().get(0);
            if (viewGroup19 != null) {
                viewGroup19.requestLayout();
            }
            ViewGroup viewGroup20 = (ViewGroup) e().get(1);
            ViewGroup.LayoutParams layoutParams19 = viewGroup20 != null ? viewGroup20.getLayoutParams() : null;
            if (layoutParams19 != null) {
                layoutParams19.height = iC4;
            }
            ViewGroup viewGroup21 = (ViewGroup) e().get(1);
            ViewGroup.LayoutParams layoutParams20 = viewGroup21 != null ? viewGroup21.getLayoutParams() : null;
            if (layoutParams20 != null) {
                layoutParams20.width = iC4;
            }
            ViewGroup viewGroup22 = (ViewGroup) e().get(1);
            ViewGroup.LayoutParams layoutParams21 = viewGroup22 != null ? viewGroup22.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams21 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams21 : null;
            if (marginLayoutParams7 != null) {
                marginLayoutParams7.topMargin = c(4) + i16;
            }
            ViewGroup viewGroup23 = (ViewGroup) e().get(1);
            ViewGroup.LayoutParams layoutParams22 = viewGroup23 != null ? viewGroup23.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams8 = layoutParams22 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams22 : null;
            if (marginLayoutParams8 != null) {
                marginLayoutParams8.leftMargin = c(4) + iC4;
            }
            ViewGroup viewGroup24 = (ViewGroup) e().get(1);
            if (viewGroup24 != null) {
                viewGroup24.requestLayout();
            }
            ViewGroup viewGroup25 = (ViewGroup) e().get(2);
            ViewGroup.LayoutParams layoutParams23 = viewGroup25 != null ? viewGroup25.getLayoutParams() : null;
            if (layoutParams23 != null) {
                layoutParams23.height = iC4;
            }
            ViewGroup viewGroup26 = (ViewGroup) e().get(2);
            ViewGroup.LayoutParams layoutParams24 = viewGroup26 != null ? viewGroup26.getLayoutParams() : null;
            if (layoutParams24 != null) {
                layoutParams24.width = iC4;
            }
            ViewGroup viewGroup27 = (ViewGroup) e().get(2);
            ViewGroup.LayoutParams layoutParams25 = viewGroup27 != null ? viewGroup27.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams9 = layoutParams25 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams25 : null;
            if (marginLayoutParams9 != null) {
                marginLayoutParams9.topMargin = i16 + c(4);
            }
            ViewGroup viewGroup28 = (ViewGroup) e().get(2);
            Object layoutParams26 = viewGroup28 != null ? viewGroup28.getLayoutParams() : null;
            marginLayoutParams = layoutParams26 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams26 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = (iC4 * 2) + (c(4) * 2);
            }
            ViewGroup viewGroup29 = (ViewGroup) e().get(2);
            if (viewGroup29 != null) {
                viewGroup29.requestLayout();
            }
        }
        SnsMethodCalculate.markEndTimeMs("resetUILayoutAutoSize", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        resetAdDownloadUI.invoke(Integer.valueOf(width));
        SnsMethodCalculate.markEndTimeMs("resetUILayout", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:277:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x036e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(com.tencent.mm.plugin.sns.storage.i0 r37, java.lang.Integer r38, com.tencent.mm.plugin.sns.storage.SnsInfo r39, wq4.q84 r40, com.tencent.mm.protocal.protobuf.TimeLineObject r41, java.lang.String r42, com.tencent.mm.plugin.sns.ui.qw r43, qu3.l1 r44) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tu3.a0.l(com.tencent.mm.plugin.sns.storage.i0, java.lang.Integer, com.tencent.mm.plugin.sns.storage.SnsInfo, wq4.q84, com.tencent.mm.protocal.protobuf.TimeLineObject, java.lang.String, com.tencent.mm.plugin.sns.ui.qw, qu3.l1):void");
    }

    public final void m(l playModel) {
        SnsMethodCalculate.markStartTimeMs("updateVideoUIModel", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        kotlin.jvm.internal.o.g(playModel, "playModel");
        SnsMethodCalculate.markStartTimeMs("getMErrorTv", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        oh5.g gVar = this.f367029j;
        TextView textView = (TextView) ((oh5.n) gVar).getValue();
        SnsMethodCalculate.markEndTimeMs("getMErrorTv", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageViewI = i();
        if (imageViewI != null) {
            imageViewI.setVisibility(8);
        }
        ImageView imageViewI2 = i();
        Activity activity = this.f367021b;
        if (imageViewI2 != null) {
            imageViewI2.setContentDescription(activity.getString(R.string.hjf));
        }
        int iOrdinal = playModel.ordinal();
        if (iOrdinal == 2) {
            ImageView imageViewI3 = i();
            if (imageViewI3 != null) {
                imageViewI3.setImageResource(R.raw.shortvideo_play_icon_err);
            }
            ImageView imageViewI4 = i();
            if (imageViewI4 != null) {
                imageViewI4.setVisibility(0);
            }
        } else if (iOrdinal == 3) {
            ImageView imageViewI5 = i();
            if (imageViewI5 != null) {
                imageViewI5.setImageDrawable(is4.a.i(activity, R.raw.shortvideo_play_btn));
            }
            ImageView imageViewI6 = i();
            if (imageViewI6 != null) {
                imageViewI6.setVisibility(0);
            }
        } else if (iOrdinal == 4) {
            ImageView imageViewI7 = i();
            if (imageViewI7 != null) {
                imageViewI7.setImageDrawable(is4.a.i(activity, R.raw.shortvideo_play_btn));
            }
            ImageView imageViewI8 = i();
            if (imageViewI8 != null) {
                imageViewI8.setVisibility(0);
            }
            SnsMethodCalculate.markStartTimeMs("getMErrorTv", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
            TextView textView2 = (TextView) ((oh5.n) gVar).getValue();
            SnsMethodCalculate.markEndTimeMs("getMErrorTv", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateVideoUIModel", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardViewLogic");
    }
}
