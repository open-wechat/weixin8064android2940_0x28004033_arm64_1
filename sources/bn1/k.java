package bn1;

import android.content.Intent;
import android.graphics.Point;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import wk5.h0;
import wk5.n0;
import wm1.n;
import wq4.yk1;
import wq4.z02;

/* loaded from: classes13.dex */
public final class k implements u0 {

    /* renamed from: d */
    public final /* synthetic */ l f17119d;

    public k(l lVar) {
        this.f17119d = lVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        z02 z02Var;
        String strOptString;
        float f16;
        float f17;
        float f18;
        float f19;
        float f26;
        o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.cast.netscene.NetSceneGetScreenCastAuthorization");
        yk1 yk1Var = ((dn1.a) n1Var).f215082e;
        if (yk1Var == null || (z02Var = (z02) yk1Var.getCustom(2)) == null) {
            return;
        }
        if (n.f393561e == null) {
            n.f393561e = new cn1.o();
        }
        cn1.o oVar = n.f393561e;
        if (oVar != null) {
            String string = z02Var.getString(0);
            this.f17119d.getClass();
            m2.j("ScanQrcodeLiveAuthorizationEventListner", "#getRemoteConfig jsonStr=" + string, null);
            ym1.b bVar = new ym1.b();
            if (string != null) {
                try {
                    lf0.g gVar = new lf0.g(string);
                    bVar.f263311d = gVar.optInt("VideoBitRate") * 1000;
                    bVar.f437781o = Integer.valueOf(gVar.optInt("port"));
                    String strOptString2 = gVar.optString("CanvasDirection");
                    o.f(strOptString2, "optString(...)");
                    Integer numG = h0.g(strOptString2);
                    if (numG != null) {
                        bVar.f437784r = numG.intValue();
                    }
                    String strOptString3 = gVar.optString("VideoSolution");
                    o.d(strOptString3);
                    List listB0 = n0.b0(strOptString3, new String[]{"*"}, false, 0, 6, null);
                    Integer numG2 = h0.g((String) ph5.n0.V(listB0));
                    int iIntValue = numG2 != null ? numG2.intValue() : 0;
                    Integer numG3 = h0.g((String) ph5.n0.g0(listB0));
                    int iIntValue2 = numG3 != null ? numG3.intValue() : 0;
                    if (iIntValue == 0 || iIntValue2 == 0) {
                        Point pointH = oj.h(a3.f181960a);
                        if (bVar.f437784r == 0) {
                            int i18 = pointH.y;
                            bVar.f263310c = (pointH.x / 16) * 16;
                            bVar.f263309b = (i18 / 16) * 16;
                            m2.j("MicroMsg.PluginCast", "width is " + iIntValue + " and height is " + iIntValue2 + " and screen size is" + pointH.x + " amd " + pointH.y, null);
                        } else {
                            int i19 = pointH.x;
                            bVar.f263310c = (pointH.y / 16) * 16;
                            bVar.f263309b = (i19 / 16) * 16;
                        }
                    } else {
                        Point pointH2 = oj.h(a3.f181960a);
                        if (iIntValue > iIntValue2) {
                            int i26 = pointH2.x;
                            int i27 = pointH2.y;
                            pointH2.x = i27;
                            pointH2.y = i26;
                            if (i27 > i26) {
                                f16 = iIntValue;
                                f17 = i26 / (i27 / f16);
                                m2.j("MicroMsg.PluginCast", "width is " + iIntValue + " and height is " + iIntValue2 + " and screen size is" + pointH2.x + " amd " + pointH2.y + " and resule is " + f16 + " * " + f17, null);
                                bVar.f263310c = (((int) f17) / 16) * 16;
                                bVar.f263309b = (((int) f16) / 16) * 16;
                            } else {
                                f18 = iIntValue;
                                f26 = i26 / f18;
                                f19 = i27;
                                float f27 = f18;
                                f16 = f26 * f19;
                                f17 = f27;
                                m2.j("MicroMsg.PluginCast", "width is " + iIntValue + " and height is " + iIntValue2 + " and screen size is" + pointH2.x + " amd " + pointH2.y + " and resule is " + f16 + " * " + f17, null);
                                bVar.f263310c = (((int) f17) / 16) * 16;
                                bVar.f263309b = (((int) f16) / 16) * 16;
                            }
                        } else {
                            int i28 = pointH2.x;
                            int i29 = pointH2.y;
                            if (i28 > i29) {
                                f18 = iIntValue;
                                f19 = i29 / f18;
                                f26 = i28;
                                float f272 = f18;
                                f16 = f26 * f19;
                                f17 = f272;
                                m2.j("MicroMsg.PluginCast", "width is " + iIntValue + " and height is " + iIntValue2 + " and screen size is" + pointH2.x + " amd " + pointH2.y + " and resule is " + f16 + " * " + f17, null);
                                bVar.f263310c = (((int) f17) / 16) * 16;
                                bVar.f263309b = (((int) f16) / 16) * 16;
                            } else {
                                f16 = iIntValue2;
                                f17 = (i28 / f16) * i29;
                                m2.j("MicroMsg.PluginCast", "width is " + iIntValue + " and height is " + iIntValue2 + " and screen size is" + pointH2.x + " amd " + pointH2.y + " and resule is " + f16 + " * " + f17, null);
                                bVar.f263310c = (((int) f17) / 16) * 16;
                                bVar.f263309b = (((int) f16) / 16) * 16;
                            }
                        }
                    }
                    String strOptString4 = gVar.optString("VideoFrameRate");
                    o.f(strOptString4, "optString(...)");
                    Integer numG4 = h0.g(strOptString4);
                    if (numG4 != null) {
                        bVar.f263312e = numG4.intValue();
                    }
                    String strOptString5 = gVar.optString("VideoIFrameInterval");
                    o.f(strOptString5, "optString(...)");
                    Integer numG5 = h0.g(strOptString5);
                    if (numG5 != null) {
                        bVar.f263314g = numG5.intValue();
                    }
                    String strOptString6 = gVar.optString("AudioRecordUseAndroidMic");
                    o.f(strOptString6, "optString(...)");
                    Integer numG6 = h0.g(strOptString6);
                    ym1.a aVar = bVar.f437782p;
                    if (numG6 != null) {
                        aVar.f437778a = numG6.intValue() == 1;
                    }
                    String strOptString7 = gVar.optString("AudioSampleRate");
                    o.f(strOptString7, "optString(...)");
                    Integer numG7 = h0.g(strOptString7);
                    if (numG7 != null) {
                        aVar.f437779b = numG7.intValue();
                    }
                    String strOptString8 = gVar.optString("AudioChannelCnt");
                    o.f(strOptString8, "optString(...)");
                    Integer numG8 = h0.g(strOptString8);
                    if (numG8 != null) {
                        aVar.f437780c = numG8.intValue();
                    }
                    ArrayList arrayList = new ArrayList();
                    lf0.e eVarF = gVar.f("ip_list");
                    if (eVarF != null) {
                        int length = eVarF.length();
                        for (int i36 = 0; i36 < length; i36++) {
                            String strOptString9 = eVarF.optString(i36);
                            if (strOptString9 != null) {
                                arrayList.add(strOptString9);
                                m2.j("ScanQrcodeLiveAuthorizationEventListner", "add new ip: " + strOptString9, null);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && (strOptString = gVar.optString(TPReportKeys.PlayerStep.PLAYER_CGI_PROXY_IP)) != null) {
                        arrayList.add(strOptString);
                        m2.j("ScanQrcodeLiveAuthorizationEventListner", "add old ip: " + strOptString, null);
                    }
                    bVar.f437783q = arrayList;
                } catch (Exception e16) {
                    m2.n("MicroMsg.PluginCast", e16, "isScreenCastCode error", new Object[0]);
                }
            }
            oVar.f25401a = bVar;
        }
        oq4.l.j(a3.f181960a, "cast", ".ui.ScreenCastActivity", new Intent(), null);
    }
}
