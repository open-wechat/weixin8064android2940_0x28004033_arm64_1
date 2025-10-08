package jz2;

import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import gz2.i;
import j11.w0;
import kotlin.jvm.internal.o;
import oq4.l;
import rg0.j1;
import tw4.e1;
import wk5.i0;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: a */
    public static final a f284892a = new a();

    public final void a(Context context, String loginUrl, boolean z16) {
        o.g(context, "context");
        o.g(loginUrl, "loginUrl");
        m2.j("KidsWatchUtil", "gotoLauncherUI, context:" + context + ", url:" + loginUrl + ", isFinish:" + z16, null);
        if (!z16) {
            j1.d().g(new i(loginUrl));
        }
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.putExtra("preferred_tab", 0);
        l.u(context, ".ui.LauncherUI", intent, null);
    }

    public final void b(Context context, String appId, String path, int i16, String sceneNote) {
        o.g(context, "context");
        o.g(appId, "appId");
        o.g(path, "path");
        o.g(sceneNote, "sceneNote");
        m2.j("KidsWatchUtil", "gotoMiniProgram, appId:" + appId + ", path:" + path + ", scene:" + i16 + ", sceneNote:" + sceneNote, null);
        w0 w0Var = new w0();
        w0Var.f275952b = appId;
        w0Var.f275960f = path;
        w0Var.f275967k = i16;
        w0Var.f275968l = sceneNote;
        w0Var.f275954c = 0;
        ((oc) ((b5) n0.c(b5.class))).Ia(context, w0Var);
    }

    public final void c(Context context, LinearLayout linearLayout, LinearLayout linearLayout2) {
        o.g(context, "context");
        m2.j("KidsWatchUtil", "marginAdapter, context:" + context, null);
        int iB = lk.b(context, is4.a.B(context));
        int iA = lk.a(context, 8);
        int iA2 = lk.a(context, 40);
        if (iB >= 375) {
            iA = lk.a(context, 24);
            iA2 = lk.a(context, 96);
        }
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.leftMargin = iA;
            layoutParams2.rightMargin = iA;
            linearLayout.setLayoutParams(layoutParams2);
        }
        if (linearLayout2 != null) {
            ViewGroup.LayoutParams layoutParams3 = linearLayout2.getLayoutParams();
            o.e(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
            layoutParams4.bottomMargin = iA2;
            linearLayout2.setLayoutParams(layoutParams4);
        }
    }

    public final void d(Context context, int i16, String str) {
        o.g(context, "context");
        m2.j("KidsWatchUtil", "context:" + context + ", errCode:errCode, errMsg:" + str, null);
        if (x8.K0(str)) {
            ez2.a[] aVarArr = ez2.a.f224688d;
            if (i16 == -1) {
                e1.r(context, context.getString(R.string.g7s), "");
                return;
            }
            ez2.a[] aVarArr2 = ez2.a.f224688d;
            if (i16 == -2) {
                e1.r(context, context.getString(R.string.g7t), "");
                return;
            } else {
                e1.r(context, context.getString(R.string.g7u, Integer.valueOf(i16)), "");
                return;
            }
        }
        o.d(str);
        if (!i0.w(str, "<", false)) {
            e1.r(context, str, "");
            return;
        }
        tl.a aVarB = tl.a.b(str);
        if (aVarB != null) {
            aVarB.c(context, null, null);
        } else {
            e1.i(context, R.string.b6u, 0);
        }
    }
}
