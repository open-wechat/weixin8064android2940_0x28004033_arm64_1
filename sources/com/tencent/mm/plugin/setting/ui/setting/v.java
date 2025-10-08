package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.NewPersionalQRCodeReportStruct;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public class v extends i implements com.tencent.mm.modelbase.u0 {
    public static final oh5.g A;
    public static final List B;
    public static String C;
    public static final Map D;
    public static final Map E;
    public static final List F;

    /* renamed from: z, reason: collision with root package name */
    public static final k f152083z = new k(null);

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f152084d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f152085e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f152086f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f152087g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f152088h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f152089i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f152090m;

    /* renamed from: n, reason: collision with root package name */
    public View f152091n;

    /* renamed from: o, reason: collision with root package name */
    public ViewGroup f152092o;

    /* renamed from: p, reason: collision with root package name */
    public String f152093p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f152094q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f152095r;

    /* renamed from: s, reason: collision with root package name */
    public di5.l f152096s;

    /* renamed from: t, reason: collision with root package name */
    public h f152097t;

    /* renamed from: u, reason: collision with root package name */
    public di5.a f152098u;

    /* renamed from: v, reason: collision with root package name */
    public final Map f152099v;

    /* renamed from: w, reason: collision with root package name */
    public long f152100w;

    /* renamed from: x, reason: collision with root package name */
    public int f152101x;

    /* renamed from: y, reason: collision with root package name */
    public com.tencent.mm.modelbase.n1 f152102y;

    static {
        int i16 = v55.c1.f378898a.i(v55.y.RepairerConfig_Global_ColorfulQRHardcodeStyle16_Int, 0);
        if (i16 != 0) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_QRCODE_NOW_SORT_INDEX_INT, 0);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_QRCODE_HAS_SET_INT, 0);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_QRCODE_OLD_STYLE_INT, Integer.valueOf(i16));
            rg0.j1.u().d().w(66561, Integer.valueOf(i16));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "repairerCode set", null);
        }
        A = oh5.h.a(j.f151685d);
        B = ph5.c0.i(Integer.valueOf(i61.f1.CTRL_INDEX), 995, 996, 997);
        C = "";
        D = new LinkedHashMap();
        E = new LinkedHashMap();
        l[] lVarArr = new l[10];
        lVarArr[0] = new l(0, 997, 0, 0, 0, null, null, 0, 0, 504, null);
        lVarArr[1] = new l(1, 997, 0, 0, 0, null, null, 0, 0, 504, null);
        l lVar = new l(2, 995, 0, 0, 0, null, null, 0, 0, 504, null);
        int i17 = com.tencent.mm.sdk.platformtools.r4.H("qrcode").getInt("color1", 0);
        int i18 = com.tencent.mm.sdk.platformtools.r4.H("qrcode").getInt("color2", 0);
        if (i17 != 0 && i18 != 0) {
            lVar.f151761f = ph5.c0.k(Integer.valueOf(i17), Integer.valueOf(i18));
            lVar.f151760e = 2;
        }
        lVarArr[2] = lVar;
        l lVar2 = new l(3, 996, 1, 0, 0, null, null, 0, 0, 504, null);
        int i19 = com.tencent.mm.sdk.platformtools.r4.H("qrcode").getInt("color1", 0);
        int i26 = com.tencent.mm.sdk.platformtools.r4.H("qrcode").getInt("color2", 0);
        if (i19 != 0 && i26 != 0) {
            lVar2.f151761f = ph5.c0.k(Integer.valueOf(i19), Integer.valueOf(i26));
            lVar2.f151760e = 2;
        }
        lVarArr[3] = lVar2;
        lVarArr[4] = new l(4, 800, 0, 0, 0, null, null, Color.parseColor("#FF00A361"), Color.parseColor("#FF00A361"), 120, null);
        lVarArr[5] = new l(5, 803, 0, 0, 0, null, null, Color.parseColor("#FFCE5247"), Color.parseColor("#FF8D5EC7"), 120, null);
        lVarArr[6] = new l(6, 802, 0, 0, 0, null, null, Color.parseColor("#FFDB7E00"), Color.parseColor("#FFCE5247"), 120, null);
        lVarArr[7] = new l(7, 804, 0, 0, 0, null, null, Color.parseColor("#FF8D5EC7"), Color.parseColor("#FF4372D4"), 120, null);
        lVarArr[8] = new l(8, 805, 0, 0, 0, null, null, Color.parseColor("#FF4372D4"), Color.parseColor("#FF2394C5"), 120, null);
        lVarArr[9] = new l(9, com.tencent.mm.plugin.appbrand.jsapi.share.o0.CTRL_INDEX, 0, 0, 0, null, null, Color.parseColor("#FF00A361"), Color.parseColor("#FF7AAE34"), 120, null);
        F = ph5.c0.i(lVarArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f152084d = oh5.h.a(u.f152052d);
        oh5.g gVarA = oh5.h.a(o.f151861d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "clientVersion last: %x, current: %x", Integer.valueOf(((Number) ((oh5.n) gVarA).getValue()).intValue()), Integer.valueOf(tq4.lf.f366626g));
        if (((Number) ((oh5.n) gVarA).getValue()).intValue() != tq4.lf.f366626g) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "clientVersion changed and remove MMKV_Key_LocalGenFinishSuccess", null);
            com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("LocalGenFinishSuccess");
            r4VarH.remove("LocalGenFinishSuccess");
            r4VarH.putInt("LocalGenClientVersion", tq4.lf.f366626g);
        }
        this.f152093p = "";
        this.f152095r = true;
        this.f152098u = s.f151990d;
        this.f152099v = ph5.c1.j(new oh5.l(1, 0), new oh5.l(2, 1), new oh5.l(3, 1), new oh5.l(4, 10), new oh5.l(5, 11), new oh5.l(6, 12), new oh5.l(7, 13), new oh5.l(8, 14), new oh5.l(9, 15), new oh5.l(0, 9));
    }

    public static final String E3(v vVar, String str, int i16) {
        String str2;
        String strConcat;
        vVar.getClass();
        if (!((Boolean) ((oh5.n) A).getValue()).booleanValue() || !vVar.L3()) {
            return str;
        }
        String string = "";
        switch (i16) {
            case 800:
                str2 = "3";
                break;
            case com.tencent.mm.plugin.appbrand.jsapi.share.o0.CTRL_INDEX /* 801 */:
            case 802:
            case 803:
            case 804:
            case 805:
                str2 = "4";
                break;
            default:
                switch (i16) {
                    case 995:
                        str2 = "0";
                        break;
                    case 996:
                        str2 = "1";
                        break;
                    case 997:
                        str2 = "2";
                        break;
                    default:
                        str2 = "";
                        break;
                }
        }
        boolean z16 = true;
        if (!(str == null || str.length() == 0)) {
            if (str2.length() == 0) {
                return str;
            }
            try {
                URI uri = new URI(str);
                String query = uri.getQuery();
                if (query != null && query.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    strConcat = "s=".concat(str2);
                } else {
                    strConcat = query + "&s=" + str2;
                }
                string = new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), strConcat, uri.getFragment()).toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", e16, "addParameterToUrl exception", new Object[0]);
                return str;
            }
        } else if (str != null) {
            return str;
        }
        return string;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.i
    public void B3(boolean z16) throws Throwable {
        int iI3 = I3("doChangeStyle errorExit: " + z16) + 1;
        if (iI3 == 3) {
            iI3++;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "doChangeStyle: newIdx: " + iI3, null);
        }
        List list = F;
        boolean z17 = false;
        if (!(iI3 >= 0 && iI3 < list.size())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "doChangeStyle: newIdx: 1", null);
            iI3 = 1;
        }
        if (iI3 >= 0 && iI3 < list.size()) {
            z17 = true;
        }
        int i16 = z17 ? iI3 : 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "saveLastIndex: index: " + iI3 + ", willSaveIndex: " + i16, null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_QRCODE_NOW_SORT_INDEX_INT, Integer.valueOf(i16));
        N3(z16);
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.i
    public void C3(boolean z16) {
        Set setC = ph5.p1.c(997);
        Object objL = rg0.j1.u().d().l(66561, null);
        Integer num = objL instanceof Integer ? (Integer) objL : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "fetchQRCode useLocalGenQR: " + L3() + ", curStyle: " + (num != null ? num.intValue() : 0), null);
        if (L3()) {
            w80.n2 n2Var = (w80.n2) bv4.n0.c(w80.n2.class);
            String str = this.f152093p;
            ((v80.q2) n2Var).getClass();
            F3(new nv0.a(str, i61.f1.CTRL_INDEX, 1));
        } else {
            Iterator it = setC.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                w80.n2 n2Var2 = (w80.n2) bv4.n0.c(w80.n2.class);
                String str2 = this.f152093p;
                String strF = yp3.r.f438387a.f(iIntValue);
                ((v80.q2) n2Var2).getClass();
                F3(new nv0.a(str2, iIntValue, 1, strF));
            }
        }
        if (z16) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f152094q;
            if ((r3Var != null && r3Var.isShowing()) || !this.f152095r) {
                return;
            }
            this.f152094q = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.f48557hq2), true, true, null);
        }
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.i
    public String D3(boolean z16) {
        if (z16) {
            this.f152100w = System.currentTimeMillis();
        }
        return String.valueOf(this.f152100w);
    }

    public final void F3(com.tencent.mm.modelbase.n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        this.f152101x++;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "[" + hashCode() + "] doScene %d ", Integer.valueOf(this.f152101x));
        rg0.j1.d().g(scene);
        this.f152102y = scene;
    }

    public int G3() {
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_QRCODE_NOW_SORT_INDEX_INT, null);
        Integer num = objM instanceof Integer ? (Integer) objM : null;
        int iIntValue = num != null ? num.intValue() : 1;
        if (iIntValue == 0) {
            iIntValue = 1;
        }
        if (iIntValue == 3) {
            iIntValue = 2;
        }
        boolean z16 = false;
        if (iIntValue >= 0 && iIntValue < F.size()) {
            z16 = true;
        }
        if (z16) {
            return iIntValue;
        }
        return 1;
    }

    public final int I3(String str) {
        int iG3 = G3();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "[" + hashCode() + "] getLastIndex:" + iG3 + " for " + str, null);
        return iG3;
    }

    public int J3() {
        StringBuilder sb6 = new StringBuilder("getLastStyle(): ");
        int iI3 = I3("getLastStyle");
        List list = F;
        sb6.append(((l) list.get(iI3)).f151757b);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", sb6.toString(), null);
        return ((l) list.get(I3("getLastStyle"))).f151757b;
    }

    public int K3() {
        Integer num = (Integer) this.f152099v.get(Integer.valueOf(I3("index2pattern")));
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public final boolean L3() {
        return ((Boolean) ((oh5.n) this.f152084d).getValue()).booleanValue();
    }

    public final void M3() throws Throwable {
        D3(true);
        this.f152101x--;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "[" + hashCode() + "] onSceneEnd %d ", Integer.valueOf(this.f152101x));
        if (this.f152101x <= 0) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f152094q;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            this.f152094q = null;
            View view = this.f152091n;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/ColorSelfQRCodeGradientFgWhiteBgUIC", "onAllSceneEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/ColorSelfQRCodeGradientFgWhiteBgUIC", "onAllSceneEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            N3(true);
        }
    }

    public void N3(boolean z16) throws Throwable {
        String str;
        int iI3 = I3("updateQrCode");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "updateQrCode lastIdx of totalQRInfo: " + iI3 + ", errorExit: " + z16, null);
        List list = F;
        if (!(iI3 >= 0 && iI3 < list.size())) {
            iI3 = 1;
        }
        l lVar = (l) list.get(iI3);
        int i16 = lVar.f151757b;
        Map map = D;
        byte[] bArr = (byte[]) ((LinkedHashMap) map).get(Integer.valueOf(i16));
        int length = bArr != null ? bArr.length : 0;
        str = "";
        int i17 = lVar.f151757b;
        if (length > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "updateQrCode from companion object cache", null);
            byte[] bArr2 = (byte[]) ((LinkedHashMap) map).get(Integer.valueOf(i17));
            if (bArr2 != null) {
                ImageView imageView = this.f152086f;
                if (imageView != null) {
                    imageView.setImageBitmap(com.tencent.mm.sdk.platformtools.x.C(bArr2));
                }
                this.f152095r = false;
                View view = this.f152091n;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/ColorSelfQRCodeGradientFgWhiteBgUIC", "updateQrCode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/ColorSelfQRCodeGradientFgWhiteBgUIC", "updateQrCode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ViewGroup viewGroup = this.f152092o;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                int iK3 = K3();
                String qrUrl = C;
                String str2 = (String) ((LinkedHashMap) E).get(Integer.valueOf(i17));
                str = str2 != null ? str2 : "";
                kotlin.jvm.internal.o.g(qrUrl, "qrUrl");
                NewPersionalQRCodeReportStruct newPersionalQRCodeReportStruct = new NewPersionalQRCodeReportStruct();
                newPersionalQRCodeReportStruct.f56792d = 34;
                newPersionalQRCodeReportStruct.f56793e = nt0.kc.c();
                newPersionalQRCodeReportStruct.f56794f = iK3;
                newPersionalQRCodeReportStruct.f56795g = newPersionalQRCodeReportStruct.b("QRCodeUrl", qrUrl, true);
                newPersionalQRCodeReportStruct.f56796h = newPersionalQRCodeReportStruct.b("Username", nt0.w1.s(), true);
                newPersionalQRCodeReportStruct.f56797i = newPersionalQRCodeReportStruct.b("QRCodeUrlWithStyle", str, true);
                newPersionalQRCodeReportStruct.k();
            }
        } else {
            yp3.r rVar = yp3.r.f438387a;
            byte[] bArrD = rVar.d(i17);
            if ((bArrD != null ? bArrD.length : 0) > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "updateQrCode from file", null);
                byte[] bArrD2 = rVar.d(i17);
                if (bArrD2 != null) {
                    ImageView imageView2 = this.f152086f;
                    if (imageView2 != null) {
                        imageView2.setImageBitmap(com.tencent.mm.sdk.platformtools.x.C(bArrD2));
                    }
                    this.f152095r = false;
                    View view2 = this.f152091n;
                    if (view2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/ColorSelfQRCodeGradientFgWhiteBgUIC", "updateQrCode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/setting/ui/setting/ColorSelfQRCodeGradientFgWhiteBgUIC", "updateQrCode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    ViewGroup viewGroup2 = this.f152092o;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                    int iK32 = K3();
                    String qrUrl2 = C;
                    if (L3() && rVar.i(i17) && rVar.a(i17)) {
                        String string = com.tencent.mm.sdk.platformtools.r4.H("qrcode_url_style").getString(rVar.e(i17), "");
                        str = string != null ? string : "";
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QRCodeCacheManager", "getUrlWithStyle() called return : ".concat(str), null);
                    }
                    kotlin.jvm.internal.o.g(qrUrl2, "qrUrl");
                    NewPersionalQRCodeReportStruct newPersionalQRCodeReportStruct2 = new NewPersionalQRCodeReportStruct();
                    newPersionalQRCodeReportStruct2.f56792d = 34;
                    newPersionalQRCodeReportStruct2.f56793e = nt0.kc.c();
                    newPersionalQRCodeReportStruct2.f56794f = iK32;
                    newPersionalQRCodeReportStruct2.f56795g = newPersionalQRCodeReportStruct2.b("QRCodeUrl", qrUrl2, true);
                    newPersionalQRCodeReportStruct2.f56796h = newPersionalQRCodeReportStruct2.b("Username", nt0.w1.s(), true);
                    newPersionalQRCodeReportStruct2.f56797i = newPersionalQRCodeReportStruct2.b("QRCodeUrlWithStyle", str, true);
                    newPersionalQRCodeReportStruct2.k();
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "updateQrCode fail", null);
                View view3 = this.f152091n;
                if (view3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/ColorSelfQRCodeGradientFgWhiteBgUIC", "updateQrCode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/setting/ui/setting/ColorSelfQRCodeGradientFgWhiteBgUIC", "updateQrCode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ViewGroup viewGroup3 = this.f152092o;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(8);
                }
                com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f152094q;
                if (!(r3Var != null && r3Var.isShowing()) && this.f152095r) {
                    this.f152094q = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.f48557hq2), true, true, null);
                }
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "updateQrCode fail, exit", null);
                    com.tencent.mm.sdk.platformtools.r4.H("qrcode_url").d();
                    com.tencent.mm.sdk.platformtools.r4.H("qrcode_url_style").d();
                    int[] iArr = {995, 996, 997};
                    com.tencent.mm.vfs.r6[] r6VarArrE = yp3.r.f438388b.E();
                    if (r6VarArrE != null) {
                        for (com.tencent.mm.vfs.r6 r6Var : r6VarArrE) {
                            for (int i18 = 0; i18 < 3; i18++) {
                                int i19 = iArr[i18];
                                yp3.r.f438387a.c(i19);
                                if (r6Var.getName().equals(String.valueOf(i19))) {
                                    r6Var.l();
                                }
                            }
                        }
                    }
                    com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getContext());
                    r1Var.g(getContext().getString(R.string.hpx));
                    r1Var.n(getContext().getString(R.string.hpw));
                    r1Var.a(false);
                    r1Var.l(new t(this));
                    r1Var.o();
                }
            }
        }
        ImageView imageView3 = this.f152087g;
        if (imageView3 != null) {
            imageView3.setImageResource(R.color.f35393an);
        }
        ImageView imageView4 = this.f152086f;
        if (imageView4 != null) {
            imageView4.setVisibility(0);
        }
        h hVar = h.f151619d;
        if (hVar != this.f152097t) {
            this.f152097t = hVar;
            TextView textView = this.f152088h;
            if (textView != null) {
                textView.setTextColor(getActivity().getResources().getColor(R.color.UN_BW_0_Alpha_0_3));
            }
            TextView textView2 = this.f152089i;
            if (textView2 != null) {
                textView2.setTextColor(getActivity().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            }
            TextView textView3 = this.f152090m;
            if (textView3 != null) {
                textView3.setTextColor(getActivity().getResources().getColor(R.color.UN_BW_0_Alpha_0_3));
            }
            di5.l lVar2 = this.f152096s;
            if (lVar2 != null) {
                lVar2.invoke(hVar);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        rg0.j1.d().a(x61.r0.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        String strS = nt0.w1.s();
        kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
        this.f152093p = strS;
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f152085e, nt0.w1.s());
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        Object objL = rg0.j1.u().d().l(2, null);
        String str = objL instanceof String ? (String) objL : null;
        if (str == null) {
            str = "";
        }
        ((o53.a) u0Var).getClass();
        String strF = nt0.x1.f(str);
        TextView textView = this.f152089i;
        if (textView != null) {
            textView.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(getActivity(), strF, is4.a.h(getContext(), R.dimen.f36665h2)));
        }
        TextView textView2 = this.f152089i;
        com.tencent.mm.ui.oj.p0(textView2 != null ? textView2.getPaint() : null);
        nt0.na naVarA = nt0.na.a();
        String strD = naVarA.d();
        if (strD == null) {
            strD = "";
        }
        String strC = naVarA.c();
        String str2 = ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).ma(strD) + ' ' + (strC != null ? strC : "");
        TextView textView3 = this.f152090m;
        if (textView3 != null) {
            textView3.setText(str2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "onCreateAfter bitmap == null, try fetchQRCode", null);
        C3(false);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f152085e = null;
        this.f152086f = null;
        this.f152087g = null;
        this.f152088h = null;
        this.f152089i = null;
        this.f152090m = null;
        this.f152091n = null;
        this.f152092o = null;
        rg0.j1.d().s(x61.r0.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws Throwable {
        N3(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        TextView textView;
        if ((n1Var instanceof w80.a2) && kotlin.jvm.internal.o.b(n1Var, this.f152102y)) {
            w80.a2 a2Var = (w80.a2) n1Var;
            StringBuilder sb6 = new StringBuilder("[");
            sb6.append(hashCode());
            sb6.append("] onGetQRSceneEnd() called with: errType = ");
            sb6.append(i16);
            sb6.append(", errCode = ");
            sb6.append(i17);
            sb6.append(", errMsg = ");
            sb6.append(str);
            sb6.append(", respStyle = ");
            nv0.a aVar = (nv0.a) a2Var;
            sb6.append(aVar.f314792i);
            sb6.append('.');
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", sb6.toString(), null);
            qo4.q1 q1VarA = hp3.g.a();
            Activity context = getContext();
            ((com.tencent.mm.app.f7) q1VarA).getClass();
            if (com.tencent.mm.ui.ic.a(context, i16, i17, str, 7)) {
                M3();
                return;
            }
            if (i16 != 0 || i17 != 0) {
                M3();
                return;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(aVar.f314789f) && (textView = this.f152088h) != null) {
                textView.setText(aVar.f314789f);
            }
            String str2 = aVar.f314795o;
            kotlin.jvm.internal.o.f(str2, "getQRUrl(...)");
            C = str2;
            kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new r(this, a2Var, null), 3, null);
        }
    }
}
