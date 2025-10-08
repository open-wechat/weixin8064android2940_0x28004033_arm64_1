package u32;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j8;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.view.FinderCommentAdVideoView;
import com.tencent.mm.plugin.finder.view.FinderFixedRatioLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import nt0.kc;
import oe2.p3;
import oe2.r4;
import org.json.JSONException;
import pp2.f5;
import t42.j7;
import wq4.al2;
import wq4.e30;
import wq4.et0;
import wq4.jt0;

/* loaded from: classes2.dex */
public final class v extends k0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(CommentDrawerContract.NPresenter presenter, long j16) {
        super(presenter, j16);
        kotlin.jvm.internal.o.g(presenter, "presenter");
        oh5.h.a(k.f369370d);
    }

    public static final void A(v vVar, c75.s0 s0Var, sf2.y0 y0Var, FinderJumpInfo finderJumpInfo, int i16) throws JSONException {
        String string;
        vVar.getClass();
        String string2 = null;
        if (y0Var.f355659d.f1()) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context2).a(fk2.r.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((fk2.r) c1VarA).B3(s0Var, al2VarJ3, y0Var, i16);
        } else if (y0Var.f355659d.p1()) {
            Context context3 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context3 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA2 = zVar2.a((AppCompatActivity) context3).a(fk2.u.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            ((fk2.u) c1VarA2).C3(ah0.v.t(y0Var.f355659d.field_feedId), i16);
        }
        if (finderJumpInfo == null) {
            vVar.q(y0Var, s0Var, true);
            return;
        }
        y42.t2 t2Var = y42.t2.f429717a;
        Context context4 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        y42.l0 l0Var = new y42.l0(finderJumpInfo);
        et0 advertisement_info = y0Var.f355659d.D0().getAdvertisement_info();
        if (advertisement_info == null || (string = advertisement_info.getString(4)) == null) {
            jt0 promotion_info = y0Var.f355659d.D0().getPromotion_info();
            if (promotion_info != null) {
                string2 = promotion_info.getString(4);
            }
        } else {
            string2 = string;
        }
        if (string2 == null) {
            string2 = "";
        }
        l0Var.f429626p = string2;
        l0Var.f429616f = vVar.f369371e.S();
        y42.t2.g(t2Var, context4, l0Var, 0, null, 12, null);
    }

    public final void B(c75.s0 s0Var, e30 e30Var, ImageView imageView, FinderFixedRatioLayout finderFixedRatioLayout, long j16, sf2.y0 y0Var, boolean z16) throws Resources.NotFoundException {
        FinderJumpInfo finderJumpInfo;
        kotlin.jvm.internal.o.d(e30Var);
        float integer = e30Var.getInteger(2) > 0 ? e30Var.getInteger(2) : 16.0f;
        float integer2 = e30Var.getInteger(3) > 0 ? e30Var.getInteger(3) : 9.0f;
        if (z16) {
            oh5.l lVarA = b.f369284g.a(integer, integer2);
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
                    D(s0Var, finderFixedRatioLayout, integer3, integer, integer2, e30Var.getInteger(6));
                } else {
                    finderFixedRatioLayout.b(integer, integer2, false);
                }
            }
        }
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        View viewInflate = ad.b(context).inflate(R.layout.dqg, (ViewGroup) null);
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
        long jC = kc.c();
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).I).getValue());
        String string = e30Var.getString(0);
        if (string == null) {
            string = "";
        }
        gj0.c cVarA = m1Var.a(new oe2.s0(string));
        c cVar = new c(this, j16, jC);
        cVarA.getClass();
        cVarA.f247285d = cVar;
        cVarA.c(imageView);
        s65.a1.i(finderFixedRatioLayout, new d(this, j16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C(c75.s0 r18, wq4.n30 r19, android.widget.ImageView r20, android.view.ViewGroup r21, com.tencent.mm.plugin.finder.view.FinderFixedRatioLayout r22, long r23, sf2.y0 r25, boolean r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u32.v.C(c75.s0, wq4.n30, android.widget.ImageView, android.view.ViewGroup, com.tencent.mm.plugin.finder.view.FinderFixedRatioLayout, long, sf2.y0, boolean):void");
    }

    public final void D(c75.s0 s0Var, FinderFixedRatioLayout finderFixedRatioLayout, int i16, float f16, float f17, int i17) throws Resources.NotFoundException {
        float f18;
        ld0 ld0Var;
        et0 advertisement_info;
        ld0 ld0Var2;
        et0 advertisement_info2;
        int dimensionPixelSize = s0Var.f20431e.getResources().getDimensionPixelSize(R.dimen.f36526d7);
        Context context = s0Var.f20431e;
        int iC = j8.f96799a.c() - (dimensionPixelSize + context.getResources().getDimensionPixelSize(R.dimen.f36528d9));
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
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", sb6.toString(), null);
        float f26 = iC;
        if (f19 > f26) {
            f18 = f17;
            i28 = (int) ((f26 / f16) * f18);
            StringBuilder sb7 = new StringBuilder("handleAdHeightPercentage: out of width limit, resultHeight=");
            sb7.append(i28);
            sb7.append(", maxWidth=");
            sb7.append(iC);
            sb7.append(" aid=");
            sb7.append((y0Var == null || (ld0Var = y0Var.f355659d) == null || (advertisement_info = ld0Var.D0().getAdvertisement_info()) == null) ? null : Long.valueOf(advertisement_info.getLong(1)));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", sb7.toString(), null);
        } else {
            f18 = f17;
        }
        ViewGroup.LayoutParams layoutParams = finderFixedRatioLayout.getLayoutParams();
        layoutParams.height = i28;
        finderFixedRatioLayout.setLayoutParams(layoutParams);
        finderFixedRatioLayout.b(f16, f18, false);
    }

    public final void E(ViewGroup viewGroup) {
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
        return R.layout.bkq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0b4b  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0b5c  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0b65  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0b7a  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0c2e  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0c7f  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0c82  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0c92  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0c95  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0ca6  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0ca9  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0cd4  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0d21 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0588  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r56, c75.c r57, int r58, int r59, boolean r60, java.util.List r61) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 3362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u32.v.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Exception {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.n(R.id.a_z), "finder_feed_second_comment_awesome_iv");
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        s65.a1.i(itemView, new u(holder, this));
        WeImageView weImageView = (WeImageView) holder.n(R.id.f43060tu0);
        if (weImageView != null) {
            Object tag = weImageView.getTag();
            Boolean bool = Boolean.TRUE;
            if (!kotlin.jvm.internal.o.b(tag, bool)) {
                weImageView.setTag(bool);
                weImageView.post(new h12.a(weImageView));
            }
        }
        o(holder);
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
        j7 j7Var = (j7) zVar.a((AppCompatActivity) context).a(j7.class);
        j7Var.getClass();
        j7Var.T3(holder);
        h22.g gVar = this.f369373g;
        if (gVar != null) {
            gVar.k();
        }
        this.f369373g = null;
        try {
            if (kotlin.jvm.internal.o.b(holder.f20434h, Boolean.TRUE)) {
                ViewGroup viewGroup = (ViewGroup) holder.n(R.id.c6i);
                ViewGroup viewGroup2 = (ViewGroup) holder.n(R.id.rga);
                E(viewGroup);
                E(viewGroup2);
                holder.f20434h = Boolean.FALSE;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderCommentConvert", "onViewRecycled error=" + th6, null);
        }
    }
}
