package com.tencent.mm.plugin.multitalk.ilinkservice;

import com.tencent.mm.plugin.voip.video.OpenGlRender;
import com.tencent.wxmm.v2conference;
import java.util.TimerTask;

/* loaded from: classes13.dex */
public abstract class p4 extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public byte[] f140941d = new byte[1];

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f140942e;

    public p4(s4 s4Var) {
        this.f140942e = s4Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        boolean z16;
        int i16;
        s4 s4Var = this.f140942e;
        while (true) {
            try {
                synchronized (s4Var) {
                    z16 = s4Var.f140987f;
                }
                if (!z16) {
                    return;
                }
                i4 i4Var = i4.INSTANCE;
                byte[] bArr = this.f140941d;
                i4Var.getClass();
                v2conference v2conferenceVar = g0.f140784c;
                int iGetDecodeVideoData = v2conferenceVar.GetDecodeVideoData(bArr, 128);
                int i17 = v2conferenceVar.field_remoteScreenImgLength;
                int i18 = v2conferenceVar.field_remoteScreenImgHeight;
                int i19 = v2conferenceVar.field_remoteScreenImgWidth;
                int i26 = v2conferenceVar.field_remoteScreenImgMember;
                if (iGetDecodeVideoData != -100) {
                    int i27 = v2conferenceVar.field_remoteScreenImgFormat;
                    if ((i27 & 256) == 0) {
                        int i28 = (i27 & 512) != 0 ? 2 : 1;
                        if ((i27 & 1024) != 0) {
                            i28 += 2;
                        }
                        i16 = i28;
                    } else {
                        i16 = 1;
                    }
                    int i29 = s4Var.f140984c + 1;
                    s4Var.f140984c = i29;
                    if (i29 % 100 == 0) {
                        int length = this.f140941d.length;
                    }
                    if (iGetDecodeVideoData > 0 && i17 > 0) {
                        if (i26 >= 0) {
                            String strD = s4Var.f140982a.d(i26);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkVideoMgr", "yuemwang: nGetVideoData mid : " + i26 + " user: " + strD + "  size:" + i19 + "x" + i18, null);
                            boolean z17 = iGetDecodeVideoData == 1 && i19 == 0 && i18 < 3;
                            if (strD != null) {
                                if (z17) {
                                    r83.i.f343381a.b(2);
                                    com.tencent.mm.plugin.multitalk.model.e3.sa().q().b(strD, this.f140941d, i19, i18, 0, i16);
                                } else if (i19 > 480) {
                                    r83.i.f343381a.b(1);
                                    com.tencent.mm.plugin.multitalk.model.e3.sa().q().a(strD, t4.E(this.f140941d, i17), i19, i18, 0, i16);
                                } else {
                                    int[] iArrE = t4.E(this.f140941d, i17);
                                    com.tencent.mm.plugin.multitalk.model.p3 p3VarQ = com.tencent.mm.plugin.multitalk.model.e3.sa().q();
                                    int i36 = OpenGlRender.B;
                                    p3VarQ.c(strD, iArrE, i19, i18, 0, 4);
                                }
                            }
                        }
                    }
                    return;
                }
                int i37 = i19 * i18 * 4;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkVideoMgr", "realloc buffer, new size: " + i37, null);
                this.f140941d = new byte[i37];
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Multitalk.ILinkVideoMgr", e16, "timer task crash", new Object[0]);
                return;
            }
        }
    }
}
