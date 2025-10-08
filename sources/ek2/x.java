package ek2;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import md2.k4;
import qb2.wd;
import wk5.n0;
import xj2.x0;

/* loaded from: classes3.dex */
public final class x implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f221942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f221943e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f221944f;

    public x(int i16, byte[] bArr, a0 a0Var) {
        this.f221942d = i16;
        this.f221943e = bArr;
        this.f221944f = a0Var;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "Live_Replay_Sei";
    }

    @Override // java.lang.Runnable
    public void run() {
        li0.a aVarA;
        wd wdVar;
        h62.y yVar;
        h62.y yVar2;
        int i16 = this.f221942d;
        if (i16 != 242 && i16 != 243 && i16 != 100) {
            k4.f304092a.M2("FinderLiveReplayerWidget", "handleSeiMessage seiType:" + i16);
            return;
        }
        byte[] bArr = this.f221943e;
        if (bArr != null) {
            boolean z16 = true;
            if (!(bArr.length == 0)) {
                String str = new String(bArr, wk5.c.f393260a);
                int iM = n0.M(str, "\\0", 0, false, 6, null);
                if (iM != -1 && iM == str.length() - 2) {
                    str = str.substring(0, iM);
                    kotlin.jvm.internal.o.f(str, "substring(...)");
                }
                if (n0.y(str, "TencentStreamSEI", false)) {
                    return;
                }
                m2.j("FinderLiveReplayerWidget", "handleSeiMessage final seiMessage:".concat(str), null);
                try {
                    lf0.g gVar = new lf0.g(str);
                    int iOptInt = gVar.optInt("wxT");
                    if (iOptInt != 0 && !x8.K0(gVar.optString("d"))) {
                        sh0.v vVar = sh0.v.f356151e;
                        boolean zY = ah0.v.y(iOptInt, 4);
                        a0 a0Var = this.f221944f;
                        if (zY) {
                            Bundle bundle = new Bundle();
                            bundle.putString("live_cdn_sei_msg", gVar.optString("d"));
                            wd wdVar2 = a0Var.f221890b;
                            if (wdVar2 != null && (yVar2 = (h62.y) ((x0) wdVar2).f424247a.e(h62.y.class)) != null) {
                                yVar2.v3(18, bundle);
                            }
                        } else {
                            sh0.v vVar2 = sh0.v.f356151e;
                            if (ah0.v.y(iOptInt, 16)) {
                                Bundle bundle2 = new Bundle();
                                bundle2.putString("live_cdn_sei_msg", gVar.optString("d"));
                                bundle2.putString("live_link_mic_info_in_anchor_sei_msg", gVar.optString("m"));
                                bundle2.putString("LIVE_LINK_MIC_INFO_FULL_SEI_MSG", str);
                                wd wdVar3 = a0Var.f221890b;
                                if (wdVar3 != null && (yVar = (h62.y) ((x0) wdVar3).f424247a.e(h62.y.class)) != null) {
                                    yVar.v3(20, bundle2);
                                }
                            } else {
                                sh0.v vVar3 = sh0.v.f356151e;
                                if (ah0.v.y(iOptInt, 32)) {
                                    String strOptString = gVar.optString("d");
                                    kotlin.jvm.internal.o.d(strOptString);
                                    if (strOptString.length() <= 0) {
                                        z16 = false;
                                    }
                                    if (!z16) {
                                        strOptString = null;
                                    }
                                    if (strOptString != null && (aVarA = li0.b.f298268a.a(strOptString)) != null && (wdVar = a0Var.f221890b) != null) {
                                        ((x0) wdVar).a(aVarA.f298258a, aVarA.f298259b, aVarA.f298260c, aVarA.f298261d, aVarA.f298262e, aVarA.f298263f, aVarA.f298264g, aVarA.f298265h, aVarA.f298266i, aVarA.f298267j);
                                    }
                                }
                            }
                        }
                    }
                    return;
                } catch (Exception e16) {
                    m2.s("FinderLiveReplayerWidget", "handleSeiMessage Exception:" + e16.getMessage() + " seiMessage:" + str, null);
                    return;
                }
            }
        }
        m2.j("FinderLiveReplayerWidget", "handleSeiMessage seiData:" + bArr, null);
    }
}
