package com.tencent.mm.plugin.appbrand;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WAAfterCloseGuideReportStruct;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxAppBrandSwitch;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.rfx.RfxPagImage;
import com.tencent.mm.view.MMPAGView;
import java.util.List;
import org.libpag.PAGFile;
import org.libpag.PAGImage;

/* loaded from: classes9.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public static final s0 f83349a = new s0();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f83350b = oh5.h.a(n0.f81054d);

    public final void a(String appId, int i16, int i17) {
        kotlin.jvm.internal.o.g(appId, "appId");
        WAAfterCloseGuideReportStruct wAAfterCloseGuideReportStruct = new WAAfterCloseGuideReportStruct();
        wAAfterCloseGuideReportStruct.f58954d = wAAfterCloseGuideReportStruct.b("appid", appId, true);
        wAAfterCloseGuideReportStruct.f58955e = i16;
        wAAfterCloseGuideReportStruct.f58956f = i17;
        wAAfterCloseGuideReportStruct.k();
    }

    public final void b(Context context, String str, int i16, Bitmap bitmap, di5.a aVar) {
        CharSequence charSequence;
        kotlin.jvm.internal.o.g(context, "context");
        m0 m0Var = (m0) ((List) ((oh5.n) f83350b).getValue()).get(i16);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, m0Var.f80779d, 0, false);
        o3Var.i(R.layout.ali);
        MMPAGView mMPAGView = (MMPAGView) o3Var.f198538g.findViewById(R.id.f41676gw0);
        boolean z16 = qy1.d.g().c(new RepairerConfigRfxAppBrandSwitch()) == 1;
        mMPAGView.o(z16);
        String str2 = m0Var.f80777b;
        if (z16) {
            RfxPagFile rfxPagFileLoad = RfxPagFile.Load(context.getAssets(), str2);
            if (bitmap != null) {
                rfxPagFileLoad.replaceImage(0, RfxPagImage.FromBitmap(bitmap));
            }
            mMPAGView.setComposition(rfxPagFileLoad);
        } else {
            PAGFile pAGFileLoad = PAGFile.Load(context.getAssets(), str2);
            if (bitmap != null) {
                pAGFileLoad.replaceImage(0, PAGImage.FromBitmap(bitmap));
            }
            mMPAGView.setComposition(pAGFileLoad);
        }
        mMPAGView.setRepeatCount(m0Var.f80778c);
        mMPAGView.g();
        ((TextView) o3Var.f198538g.findViewById(R.id.r__)).setText(m0Var.f80776a);
        CharSequence charSequence2 = m0Var.f80780e;
        if (charSequence2 != null) {
            o3Var.w(charSequence2);
            o3Var.v(1);
            o3Var.F = new o0(o3Var, aVar, str, i16);
        }
        CharSequence charSequence3 = m0Var.f80781f;
        if (charSequence3 != null && (charSequence = m0Var.f80782g) != null) {
            o3Var.m(charSequence3, charSequence);
            p0 p0Var = new p0(o3Var, aVar, str, i16);
            q0 q0Var = new q0(context, aVar, str, i16);
            o3Var.D = p0Var;
            o3Var.E = q0Var;
        }
        o3Var.A();
        if (str == null) {
            str = "";
        }
        a(str, i16, 2);
    }
}
