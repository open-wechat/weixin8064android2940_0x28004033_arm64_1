package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.view.FinderCommentAdVideoView;
import com.tencent.mm.plugin.finder.view.FinderFixedRatioLayout;
import com.tencent.mm.plugin.finder.view.FinderInterceptFrameLayout;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RingProgressView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.e30;
import wq4.et0;
import wq4.n30;
import wq4.w26;

/* loaded from: classes2.dex */
public final class f4 extends l1 {

    /* renamed from: e, reason: collision with root package name */
    public final CommentDrawerContract.NPresenter f97744e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f97745f;

    /* renamed from: g, reason: collision with root package name */
    public BaseFinderFeed f97746g;

    /* renamed from: h, reason: collision with root package name */
    public h22.g f97747h;

    public f4(CommentDrawerContract.NPresenter presenter, boolean z16, BaseFinderFeed feedObj) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        this.f97744e = presenter;
        this.f97745f = z16;
        this.f97746g = feedObj;
        oh5.h.a(d3.f97594d);
    }

    public static /* synthetic */ void H(f4 f4Var, c75.s0 s0Var, e30 e30Var, ImageView imageView, FinderFixedRatioLayout finderFixedRatioLayout, long j16, sf2.y0 y0Var, boolean z16, int i16, Object obj) throws Resources.NotFoundException {
        f4Var.G(s0Var, e30Var, imageView, finderFixedRatioLayout, j16, y0Var, (i16 & 64) != 0 ? false : z16);
    }

    public static /* synthetic */ void J(f4 f4Var, c75.s0 s0Var, n30 n30Var, ImageView imageView, ViewGroup viewGroup, FinderFixedRatioLayout finderFixedRatioLayout, long j16, sf2.y0 y0Var, boolean z16, int i16, Object obj) throws Resources.NotFoundException {
        f4Var.I(s0Var, n30Var, imageView, viewGroup, finderFixedRatioLayout, j16, y0Var, (i16 & 128) != 0 ? false : z16);
    }

    public final void G(c75.s0 s0Var, e30 e30Var, ImageView imageView, FinderFixedRatioLayout finderFixedRatioLayout, long j16, sf2.y0 y0Var, boolean z16) throws Resources.NotFoundException {
        FinderJumpInfo finderJumpInfo;
        kotlin.jvm.internal.o.d(e30Var);
        float integer = e30Var.getInteger(2) > 0 ? e30Var.getInteger(2) : 16.0f;
        float integer2 = e30Var.getInteger(3) > 0 ? e30Var.getInteger(3) : 9.0f;
        if (z16) {
            oh5.l lVarA = o2.f98444g.a(integer, integer2);
            int dimensionPixelSize = s0Var.f20431e.getResources().getDimensionPixelSize(((Number) lVarA.f319907d).intValue());
            int dimensionPixelSize2 = s0Var.f20431e.getResources().getDimensionPixelSize(((Number) lVarA.f319908e).intValue());
            ViewGroup.LayoutParams layoutParams = finderFixedRatioLayout.getLayoutParams();
            layoutParams.height = dimensionPixelSize2;
            finderFixedRatioLayout.setLayoutParams(layoutParams);
            finderFixedRatioLayout.b(dimensionPixelSize, dimensionPixelSize2, false);
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            int integer3 = e30Var.getInteger(4);
            if (integer > 0.0f && integer2 > 0.0f) {
                if (integer3 > 0) {
                    N(s0Var, finderFixedRatioLayout, integer3, integer, integer2, e30Var.getInteger(6));
                } else {
                    finderFixedRatioLayout.b(integer, integer2, false);
                }
            }
        }
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.dqg, (ViewGroup) null);
        finderFixedRatioLayout.removeView(viewInflate);
        et0 advertisement_info = y0Var.f355659d.D0().getAdvertisement_info();
        if (advertisement_info != null && (finderJumpInfo = (FinderJumpInfo) advertisement_info.getCustom(0)) != null) {
            NativeInfo native_info = finderJumpInfo.getNative_info();
            if (native_info != null && native_info.getNative_type() == 14) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.leftMargin = context.getResources().getDimensionPixelOffset(R.dimen.f36550dv);
                layoutParams2.topMargin = context.getResources().getDimensionPixelOffset(R.dimen.f36550dv);
                finderFixedRatioLayout.addView(viewInflate, layoutParams2);
            }
        }
        if (imageView != null) {
            long jC = nt0.kc.c();
            oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).I).getValue());
            String string = e30Var.getString(0);
            if (string == null) {
                string = "";
            }
            gj0.c cVarA = m1Var.a(new oe2.s0(string));
            p2 p2Var = new p2(this, j16, jC);
            cVarA.getClass();
            cVarA.f247285d = p2Var;
            cVarA.c(imageView);
        }
        s65.a1.i(finderFixedRatioLayout, new q2(this, j16));
    }

    public final void I(c75.s0 s0Var, n30 n30Var, ImageView imageView, ViewGroup viewGroup, FinderFixedRatioLayout finderFixedRatioLayout, long j16, sf2.y0 y0Var, boolean z16) throws Resources.NotFoundException {
        String string;
        String string2;
        String string3;
        FinderCommentAdVideoView finderCommentAdVideoViewE0 = this.f97744e.e0();
        String str = "";
        if (n30Var == null || (string = n30Var.getString(0)) == null) {
            string = "";
        }
        finderCommentAdVideoViewE0.getMediaReporter().a(this.f97746g.getItemId(), y0Var.f355659d.D0());
        finderCommentAdVideoViewE0.setAid(j16);
        ViewParent parent = finderCommentAdVideoViewE0.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(finderCommentAdVideoViewE0);
        }
        if (viewGroup != null) {
            viewGroup.addView(finderCommentAdVideoViewE0);
        }
        viewGroup.setVisibility(0);
        imageView.setVisibility(8);
        boolean z17 = true;
        if (finderCommentAdVideoViewE0.getPlayerState() != 1 && finderCommentAdVideoViewE0.getPlayerState() != 0 && finderCommentAdVideoViewE0.getPlayerState() != 10) {
            String str2 = finderCommentAdVideoViewE0.mediaId;
            char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
            if (!(!kotlin.jvm.internal.o.b(str2, com.tencent.mm.sdk.platformtools.z2.b(string.getBytes())))) {
                z17 = false;
            }
        }
        if (z17) {
            imageView.setVisibility(0);
            long jC = nt0.kc.c();
            oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).I).getValue());
            if (n30Var == null || (string2 = n30Var.getString(2)) == null) {
                string2 = "";
            }
            gj0.c cVarA = m1Var.a(new oe2.s0(string2));
            cVarA.f247285d = new r2(this, j16, jC);
            ((gj0.b) cVarA).c(imageView);
            if (n30Var != null && (string3 = n30Var.getString(0)) != null) {
                str = string3;
            }
            finderCommentAdVideoViewE0.u(str, new v2(finderCommentAdVideoViewE0, imageView, s0Var, y0Var));
            finderCommentAdVideoViewE0.getOnePlayContext().getClass();
            String fTPPTag = finderCommentAdVideoViewE0.getFTPPTag();
            finderCommentAdVideoViewE0.getOnePlayContext().getClass();
            com.tencent.mm.sdk.platformtools.m2.j(fTPPTag, "prepareToFirstFrameRender return for isViewFocused:true", null);
        }
        kotlin.jvm.internal.o.d(n30Var);
        float integer = n30Var.getInteger(4) > 0 ? n30Var.getInteger(4) : 16.0f;
        float integer2 = n30Var.getInteger(5) > 0 ? n30Var.getInteger(5) : 9.0f;
        if (z16) {
            oh5.l lVarA = o2.f98444g.a(integer, integer2);
            int dimensionPixelSize = s0Var.f20431e.getResources().getDimensionPixelSize(((Number) lVarA.f319907d).intValue());
            int dimensionPixelSize2 = s0Var.f20431e.getResources().getDimensionPixelSize(((Number) lVarA.f319908e).intValue());
            ViewGroup.LayoutParams layoutParams = finderFixedRatioLayout.getLayoutParams();
            layoutParams.height = dimensionPixelSize2;
            finderFixedRatioLayout.setLayoutParams(layoutParams);
            finderFixedRatioLayout.b(dimensionPixelSize, dimensionPixelSize2, false);
        } else {
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            int integer3 = n30Var.getInteger(7);
            if (integer > 0.0f && integer2 > 0.0f) {
                if (integer3 > 0) {
                    N(s0Var, finderFixedRatioLayout, integer3, integer, integer2, n30Var.getInteger(9));
                } else {
                    finderFixedRatioLayout.b(integer, integer2, false);
                }
            }
        }
        s65.a1.i(finderFixedRatioLayout, new w2(finderCommentAdVideoViewE0, j16, s0Var, y0Var));
    }

    public final BaseFinderFeed K() {
        return dl2.t.f214868a.p(this.f97744e.i0());
    }

    public final int L(String str, String str2) throws JSONException {
        int i16 = 0;
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                boolean z16 = true;
                if (!jSONObject.has(str2)) {
                    z16 = false;
                }
                if (z16) {
                    i16 = jSONObject.getInt(str2);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e16);
            }
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderFeedCommentConvert", e17.getMessage(), null);
        }
        return i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public final String M(String str, String str2) throws JSONException {
        String string = 0;
        string = 0;
        string = 0;
        string = 0;
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                boolean z16 = true;
                if (!jSONObject.has(str2)) {
                    z16 = false;
                }
                if (z16) {
                    string = jSONObject.getString(str2);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
            }
            return string == 0 ? "" : string;
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderFeedCommentConvert", e17.getMessage(), string);
            return "";
        }
    }

    public final void N(c75.s0 s0Var, FinderFixedRatioLayout finderFixedRatioLayout, int i16, float f16, float f17, int i17) throws Resources.NotFoundException {
        float f18;
        ld0 ld0Var;
        et0 advertisement_info;
        ld0 ld0Var2;
        et0 advertisement_info2;
        int dimensionPixelSize = s0Var.f20431e.getResources().getDimensionPixelSize(R.dimen.f36526d7);
        Context context = s0Var.f20431e;
        int iC = com.tencent.mm.plugin.finder.assist.j8.f96799a.c() - (dimensionPixelSize + context.getResources().getDimensionPixelSize(R.dimen.f36528d9));
        float fB = r8.b(context) * eo2.a.f222480a.a(context);
        int i18 = (int) ((i16 * fB) / 100.0f);
        int i19 = (int) ((i18 * 9.0f) / 16);
        int i26 = i19 * i18;
        int iB = is4.a.b(context, i17 > 0 ? i17 : 9216);
        int i27 = i26 < iB ? iB : i26;
        float fSqrt = (float) Math.sqrt((i27 / f16) / f17);
        int i28 = (((int) (fSqrt * f17)) / 8) * 8;
        float f19 = (i28 / f17) * f16;
        Object obj = s0Var.f20435i;
        sf2.y0 y0Var = obj instanceof sf2.y0 ? (sf2.y0) obj : null;
        StringBuilder sb6 = new StringBuilder("handleAdHeightPercentage: resultWidth=");
        sb6.append(f19);
        sb6.append(", resultHeight=");
        sb6.append(i28);
        sb6.append(", area=");
        sb6.append(i27);
        sb6.append(", calArea=");
        sb6.append(i26);
        sb6.append(", realMiniArea=");
        sb6.append(iB);
        sb6.append(", svrMiniArea=");
        sb6.append(i17);
        sb6.append("proportion=");
        sb6.append(fSqrt);
        sb6.append(", commentAreaHeight=");
        sb6.append(fB);
        sb6.append(", heightPercentage=");
        sb6.append(i16);
        sb6.append(", refWidth=");
        sb6.append(i19);
        sb6.append(", refHeight=");
        sb6.append(i18);
        sb6.append(", maxWidth=");
        sb6.append(iC);
        sb6.append(", aid=");
        sb6.append((y0Var == null || (ld0Var2 = y0Var.f355659d) == null || (advertisement_info2 = ld0Var2.D0().getAdvertisement_info()) == null) ? null : Long.valueOf(advertisement_info2.getLong(1)));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedCommentConvert", sb6.toString(), null);
        float f26 = iC;
        if (f19 > f26) {
            f18 = f17;
            i28 = (int) ((f26 / f16) * f18);
            StringBuilder sb7 = new StringBuilder("handleAdHeightPercentage: out of width limit, resultHeight=");
            sb7.append(i28);
            sb7.append(", maxWidth=");
            sb7.append(iC);
            sb7.append("aid=");
            sb7.append((y0Var == null || (ld0Var = y0Var.f355659d) == null || (advertisement_info = ld0Var.D0().getAdvertisement_info()) == null) ? null : Long.valueOf(advertisement_info.getLong(1)));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedCommentConvert", sb7.toString(), null);
        } else {
            f18 = f17;
        }
        ViewGroup.LayoutParams layoutParams = finderFixedRatioLayout.getLayoutParams();
        layoutParams.height = i28;
        finderFixedRatioLayout.setLayoutParams(layoutParams);
        finderFixedRatioLayout.b(f16, f18, false);
    }

    public final void O(c75.s0 s0Var, View view, View view2, sf2.y0 y0Var, FinderJumpInfo finderJumpInfo, String str) throws Resources.NotFoundException {
        int i16;
        View view3;
        oh5.f0 f0Var;
        if (finderJumpInfo != null) {
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert", "handleFollowPatBtn", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Lcom/tencent/mm/protocal/protobuf/FinderJumpInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert", "handleFollowPatBtn", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Lcom/tencent/mm/protocal/protobuf/FinderJumpInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (view != null) {
                view.post(new x2(view2, view, s0Var));
            }
            int business_type = finderJumpInfo.getBusiness_type();
            if (business_type == 54) {
                i16 = 0;
                view3 = view2;
                W("template", s0Var, view2, finderJumpInfo, R.string.f9v, R.raw.icons_filled_camera_template_follow, R.color.Orange_100, new y2(s0Var, finderJumpInfo, this));
            } else if (business_type != 62) {
                i16 = 0;
                view3 = view2;
                W("topic=" + str, s0Var, view2, finderJumpInfo, R.string.lox, R.raw.icons_outlined_camera, R.color.FG_2, new a3(s0Var, str, y0Var, finderJumpInfo));
            } else {
                i16 = 0;
                view3 = view2;
                W("music", s0Var, view2, finderJumpInfo, R.string.f9v, R.raw.icons_filled_music3_regular, R.color.Brand_100, new z2(this, s0Var, y0Var, finderJumpInfo));
            }
            f0Var = oh5.f0.f319900a;
        } else {
            i16 = 0;
            view3 = view2;
            f0Var = null;
        }
        if (f0Var != null || view3 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert", "handleFollowPatBtn", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Lcom/tencent/mm/protocal/protobuf/FinderJumpInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(i16)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert", "handleFollowPatBtn", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Lcom/tencent/mm/protocal/protobuf/FinderJumpInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P(c75.s0 r28, int r29, android.view.View r30, android.view.View r31, sf2.y0 r32, com.tencent.mm.protocal.protobuf.FinderJumpInfo r33, java.lang.String r34, java.lang.String r35, int r36, java.lang.String r37) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.f4.P(c75.s0, int, android.view.View, android.view.View, sf2.y0, com.tencent.mm.protocal.protobuf.FinderJumpInfo, java.lang.String, java.lang.String, int, java.lang.String):void");
    }

    public final void Q(c75.s0 s0Var, sf2.y0 y0Var) {
        C(s0Var, this.f97746g.getFeedObject(), y0Var);
        s0Var.n(R.id.tew).setOnClickListener(new c3(y0Var, this, s0Var));
    }

    public final boolean S() {
        return this.f97744e.I() == 2;
    }

    public final void T(sf2.y0 y0Var, c75.s0 s0Var, boolean z16) {
        oh5.f0 f0Var;
        String string;
        et0 advertisement_info = y0Var.f355659d.D0().getAdvertisement_info();
        String str = (advertisement_info == null || (string = advertisement_info.getString(4)) == null) ? "" : string;
        wq4.mj bizInfo = y0Var.f355659d.getBizInfo();
        if (bizInfo != null) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String string2 = bizInfo.getString(0);
            String str2 = string2 == null ? "" : string2;
            CommentDrawerContract.NPresenter nPresenter = this.f97744e;
            sf2.g0.b(y0Var, context, str2, nPresenter.getCommentScene(), nPresenter.i0(), str);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            String strE1 = y0Var.f355659d.e1();
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            sf2.g0.d(y0Var, strE1, context2, str);
        }
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        Context context3 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        f3Var.gf(context3, y0Var.f355659d.field_feedId, true, true, 1, z16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0bba  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0bbf  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0bc6  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0beb  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0bf7  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0bfd  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0c05  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0c57  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0c5d  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0c66  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0c6e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0c75  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0c7e  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0c86 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0c8d  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0c96  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0c9f  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0ddb  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0dfe  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0e07  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0e1e  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0e67  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0f2b  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0f3d  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0f40  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0f52  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0f55 A[PHI: r4
  0x0f55: PHI (r4v135 com.tencent.mm.protocal.protobuf.FinderJumpInfo) = (r4v110 com.tencent.mm.protocal.protobuf.FinderJumpInfo), (r4v137 com.tencent.mm.protocal.protobuf.FinderJumpInfo) binds: [B:463:0x0f3e, B:454:0x0f29] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0f65  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x11be  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x11c8  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x1205  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x1208  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x1259  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x1303  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x1359  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x1361  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x1364  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x13d6 A[LOOP:3: B:600:0x13d0->B:602:0x13d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:606:0x143f  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x1446  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x145f  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x1464  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x1472  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x147c  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x149e  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x14a9  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x14b7  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x14d0  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x150f  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x158f  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x15b0  */
    /* JADX WARN: Removed duplicated region for block: B:657:0x1607  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x161d  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x1624  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x1654  */
    /* JADX WARN: Removed duplicated region for block: B:672:0x16af  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x16b4  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x1712  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x18bc  */
    /* JADX WARN: Removed duplicated region for block: B:739:0x18fa  */
    /* JADX WARN: Removed duplicated region for block: B:741:0x197d  */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.tencent.mm.plugin.finder.storage.f40, kotlin.jvm.internal.i] */
    /* JADX WARN: Type inference failed for: r6v64 */
    /* JADX WARN: Type inference failed for: r6v65 */
    @Override // c75.r
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r75, sf2.y0 r76, int r77, int r78, boolean r79, java.util.List r80) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 7517
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.f4.h(c75.s0, sf2.y0, int, int, boolean, java.util.List):void");
    }

    public final void V(sf2.y0 y0Var, boolean z16, c75.s0 s0Var) {
        WeImageView weImageView = (WeImageView) s0Var.n(R.id.a_z);
        View viewN = s0Var.n(R.id.iht);
        boolean[] zArr = {false};
        viewN.setOnTouchListener(new a4(zArr));
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int iS = s(context, z16, this.f97744e);
        weImageView.setImageResource(z16 ? R.raw.icons_filled_good : R.raw.icons_outlined_star_new);
        weImageView.setIconColor(iS);
        ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
        if (layoutParams != null) {
            int iH = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36506cn);
            layoutParams.width = iH;
            layoutParams.height = iH;
        }
        viewN.setOnClickListener(new b4(s0Var, this, zArr));
    }

    public final void W(String str, c75.s0 s0Var, View view, FinderJumpInfo finderJumpInfo, int i16, int i17, int i18, di5.l lVar) throws Resources.NotFoundException {
        Object next;
        WeImageView weImageView;
        String string;
        TextView textView;
        String string2;
        LinkedList<w26> style = finderJumpInfo.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((wq4.uc) ((w26) next).getCustom(33)) != null) {
                    break;
                }
            }
        }
        w26 w26Var = (w26) next;
        wq4.uc ucVar = w26Var != null ? (wq4.uc) w26Var.getCustom(33) : null;
        if (view != null && (textView = (TextView) view.findViewById(R.id.f40488c75)) != null) {
            String string3 = ucVar != null ? ucVar.getString(1) : null;
            if (string3 == null || string3.length() == 0) {
                string2 = s0Var.f20431e.getResources().getString(i16);
            } else {
                string2 = ucVar != null ? ucVar.getString(1) : null;
            }
            textView.setText(string2);
        }
        if (view != null && (weImageView = (WeImageView) view.findViewById(R.id.f40487c74)) != null) {
            if (ucVar == null || (string = ucVar.getString(0)) == null) {
                string = "";
            }
            if (string.length() == 0) {
                weImageView.s(i17, i18);
            } else {
                weImageView.setIconColor(s0Var.f20431e.getResources().getColor(i18));
                oe2.p1 p1Var = oe2.p1.f319052a;
                gj0.c cVarB = p1Var.e().b(new oe2.z3(string, f40.f119622f), p1Var.h(oe2.o1.f319036r));
                c4 c4Var = new c4(weImageView, i17, i18);
                cVarB.getClass();
                cVarB.f247291j = c4Var;
                cVarB.f247290i = new d4(weImageView, i17, i18);
                cVarB.c(weImageView);
            }
        }
        if (view != null) {
            view.setOnClickListener(new e4(str, finderJumpInfo, lVar));
        }
    }

    public final void X(ViewGroup viewGroup) {
        View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
        FinderCommentAdVideoView finderCommentAdVideoView = childAt instanceof FinderCommentAdVideoView ? (FinderCommentAdVideoView) childAt : null;
        if (finderCommentAdVideoView == null) {
            return;
        }
        if (finderCommentAdVideoView.isAttached) {
            finderCommentAdVideoView.q();
        }
        viewGroup.removeAllViews();
    }

    @Override // c75.r
    public int e() {
        return R.layout.f43933c;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Exception {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.n(R.id.a_z), "finder_feed_first_comment_awesome_iv");
        FinderCollapsibleTextView finderCollapsibleTextView = (FinderCollapsibleTextView) holder.n(R.id.f42925lz4);
        finderCollapsibleTextView.setLimitLine(2);
        finderCollapsibleTextView.setCollapse(true);
        finderCollapsibleTextView.e(false, true);
        finderCollapsibleTextView.setOnCollapse(new w3(holder, this));
        Context context = holder.f20431e;
        finderCollapsibleTextView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_3));
        FinderCollapsibleTextView finderCollapsibleTextView2 = (FinderCollapsibleTextView) holder.n(R.id.c6d);
        finderCollapsibleTextView2.setLimitLine(4);
        finderCollapsibleTextView2.setCollapse(true);
        finderCollapsibleTextView2.e(false, true);
        finderCollapsibleTextView2.setExpandTextColor(context.getResources().getColor(R.color.f35954qk));
        finderCollapsibleTextView2.setOnCollapse(new x3(holder, this));
        FinderInterceptFrameLayout finderInterceptFrameLayout = (FinderInterceptFrameLayout) holder.n(R.id.rrw);
        if (finderInterceptFrameLayout != null) {
            finderInterceptFrameLayout.setInterceptListener(new y3(this));
        }
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        s65.a1.i(itemView, new z3(holder, this));
        RingProgressView ringProgressView = (RingProgressView) holder.n(R.id.smv);
        if (ringProgressView != null) {
            ringProgressView.setBackColor(context.getColor(R.color.BW_100_Alpha_0_1));
            ringProgressView.setForeColor(context.getColor(R.color.BW_100_Alpha_0_8));
        }
        WeImageView weImageView = (WeImageView) holder.n(R.id.f43060tu0);
        if (weImageView != null) {
            Object tag = weImageView.getTag();
            Boolean bool = Boolean.TRUE;
            if (kotlin.jvm.internal.o.b(tag, bool)) {
                return;
            }
            weImageView.setTag(bool);
            weImageView.post(new h12.a(weImageView));
        }
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        t42.j7 j7Var = (t42.j7) zVar.a((AppCompatActivity) context).a(t42.j7.class);
        j7Var.getClass();
        j7Var.T3(holder);
        h22.g gVar = this.f97747h;
        if (gVar != null) {
            gVar.k();
        }
        this.f97747h = null;
        try {
            if (kotlin.jvm.internal.o.b(holder.f20434h, Boolean.TRUE)) {
                ViewGroup viewGroup = (ViewGroup) holder.n(R.id.c6i);
                ViewGroup viewGroup2 = (ViewGroup) holder.n(R.id.rga);
                X(viewGroup);
                X(viewGroup2);
                holder.f20434h = Boolean.FALSE;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderFeedCommentConvert", "onViewRecycled error=" + th6, null);
        }
    }
}
