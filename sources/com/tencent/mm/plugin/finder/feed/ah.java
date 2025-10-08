package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class ah {

    /* renamed from: a, reason: collision with root package name */
    public static final ah f100397a = new ah();

    /* renamed from: b, reason: collision with root package name */
    public static com.tencent.mm.ui.widget.dialog.i1 f100398b = null;

    /* renamed from: c, reason: collision with root package name */
    public static int f100399c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f100400d = true;

    public static final void b(View view, View view2, TextView textView, boolean z16) {
        if (z16) {
            view.setBackground(view2.getContext().getResources().getDrawable(R.drawable.f37858jh));
            textView.setTextColor(view2.getContext().getResources().getColor(R.color.f35393an));
        } else {
            view.setBackground(view2.getContext().getResources().getDrawable(R.drawable.a6n));
            textView.setTextColor(view2.getContext().getResources().getColor(R.color.BW_0_Alpha_0_3));
        }
    }

    public final void a(MMActivity activity, String jsonStr, pp2.m4 successCallback, pp2.m4 failCallback, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(jsonStr, "jsonStr");
        kotlin.jvm.internal.o.g(successCallback, "successCallback");
        kotlin.jvm.internal.o.g(failCallback, "failCallback");
        lf0.g gVar = new lf0.g(jsonStr);
        String strOptString = gVar.optString("appId");
        String strOptString2 = gVar.optString("noticeId");
        String strOptString3 = gVar.optString("wxData");
        String strOptString4 = gVar.optString("gmsgId");
        int iOptInt = gVar.optInt("verifyType", 1);
        String strOptString5 = gVar.optString("verifyBuffer");
        boolean zOptBoolean = gVar.optBoolean("preferEnterLive", false);
        String strOptString6 = gVar.optString("noticeBusinessDic");
        kotlin.jvm.internal.o.d(strOptString6);
        if (!(strOptString6.length() > 0)) {
            strOptString6 = null;
        }
        lf0.g gVar2 = strOptString6 != null ? new lf0.g(strOptString6) : null;
        if (gVar2 == null) {
            String strOptString7 = gVar.optString("noticeBussinessDic");
            kotlin.jvm.internal.o.d(strOptString7);
            if (!(strOptString7.length() > 0)) {
                strOptString7 = null;
            }
            gVar2 = strOptString7 != null ? new lf0.g(strOptString7) : null;
        }
        String strOptString8 = gVar2 != null ? gVar2.optString("clientInfo") : null;
        f100400d = z16;
        com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(activity.getContext(), activity.getContext().getString(R.string.f46576zq), true, 3, new qg(successCallback));
        kotlin.jvm.internal.o.d(strOptString2);
        kotlin.jvm.internal.o.d(strOptString);
        new g32.w0(strOptString2, strOptString, null, 0, Integer.valueOf(iOptInt), strOptString5, new pg(r3VarG, zOptBoolean, activity, strOptString3, strOptString8, successCallback, failCallback, strOptString4), null, 0, null, null, 1932, null).j().m(activity);
    }

    public final void c(yc2.n4 n4Var, String str, long j16, int i16, String _scenenote, String str2, String str3) {
        String str4;
        if (f100400d) {
            yc2.m1 m1Var = yc2.m1.f434097d;
            str4 = "temp_13";
        } else {
            str4 = "39";
        }
        String str5 = str4;
        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
        ex1.a.f(str5);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).da(((dz0.w6) bv4.n0.c(dz0.w6.class)).lc(15, 2, 65));
        yc2.p0 p0Var = (yc2.p0) ((y00.w0) bv4.n0.c(y00.w0.class));
        p0Var.getClass();
        kotlin.jvm.internal.o.g(_scenenote, "_scenenote");
        p0Var.f434238z1 = _scenenote;
        bv4.m mVarC = bv4.n0.c(y00.w0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        y00.w0.f4((y00.w0) mVarC, n4Var, str, j16, i16, str5, "", 0L, "", "", null, str3, str2, null, 0L, 0, null, 61952, null);
    }
}
