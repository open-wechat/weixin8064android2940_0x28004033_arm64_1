package t42;

import android.content.res.Configuration;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.wj;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.uk4;
import wq4.w26;

/* loaded from: classes2.dex */
public final class j3 extends b52.h implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: v */
    public final String f361014v = "Finder.FeedJumperBubbleObserver";

    /* renamed from: w */
    public boolean f361015w;

    /* renamed from: x */
    public static final c3 f361011x = new c3(null);

    /* renamed from: y */
    public static final int[] f361012y = {-1, -1, -1};

    /* renamed from: z */
    public static final HashMap f361013z = new HashMap();
    public static final List A = ph5.c0.i(Integer.valueOf(R.id.ef_), Integer.valueOf(R.id.ef8), Integer.valueOf(R.id.ee5));

    public static final void F(j3 j3Var, c75.s0 s0Var, View view, String str) {
        j3Var.getClass();
        pg pgVarA = qg.a(s0Var.f20431e);
        int i16 = pgVarA.f196354a;
        float f16 = (i16 * 2532.0f) / 1170.0f;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = (int) f16;
        view.setLayoutParams(layoutParams);
        com.tencent.mm.sdk.platformtools.m2.j(j3Var.f361014v, "[updateRedPacketCoverHeight] translationY, top:" + view.getTop() + " height:" + f16 + " screenWidth:" + i16 + " screenHeight:" + pgVarA.f196355b + " source:" + str, null);
    }

    @Override // b52.h
    public void B(c75.s0 holder) {
        ViewTreeObserver viewTreeObserver;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.B(holder);
        View view = this.f12655d;
        if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnPreDrawListener(this);
    }

    public final void G(String str, di5.l lVar) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Integer.valueOf(Color.parseColor(str)));
            Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:206:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H(c75.s0 r27, android.view.View r28, boolean r29, java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.j3.H(c75.s0, android.view.View, boolean, java.lang.String):void");
    }

    public final int I(View view) {
        boolean z16 = false;
        int height = (view != null ? view.getHeight() : 0) + 0;
        int iB = view != null ? wj.b(view) : 0;
        if (view != null && view.getVisibility() == 0) {
            z16 = true;
        }
        return z16 ? height + iB : height;
    }

    @Override // b52.h
    public hj2.a i(FinderJumpInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        int business_type = info.getBusiness_type();
        if (business_type != 2) {
            return business_type != 101 ? super.i(info) : hj2.a.E;
        }
        y42.l0 l0Var = this.f12658g;
        return l0Var != null && l0Var.f429628r == 2 ? hj2.a.f262119i : hj2.a.f262120m;
    }

    @Override // b52.h
    public String j() {
        return this.f361014v;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        uk4 uk4Var;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        if (super.l(infoEx)) {
            return true;
        }
        w26 w26Var = this.f12660i;
        String string = (w26Var == null || (uk4Var = (uk4) w26Var.getCustom(3)) == null) ? null : uk4Var.getString(1);
        return !(string == null || string.length() == 0);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        if (!this.f361015w) {
            return true;
        }
        View view = this.f12655d;
        c75.s0 s0Var = this.f12659h;
        y42.l0 l0Var = this.f12658g;
        if (view != null && s0Var != null && l0Var != null) {
            view.post(new e3(s0Var, this, view));
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f361015w = false;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:259:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x04ed  */
    @Override // b52.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(com.tencent.mm.plugin.finder.model.BaseFinderFeed r30, c75.s0 r31, android.view.View r32, y42.l0 r33, java.lang.String r34) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1584
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.j3.p(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, android.view.View, y42.l0, java.lang.String):void");
    }

    @Override // b52.h
    public void r(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        View view = this.f12655d;
        c75.s0 s0Var = this.f12659h;
        y42.l0 l0Var = this.f12658g;
        if (view == null || s0Var == null || l0Var == null || this.f12661m != 75) {
            return;
        }
        view.post(new d3(s0Var, this, view));
    }
}
