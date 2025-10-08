package com.tencent.mm.plugin.multitalk.ilinkservice;

import com.tencent.wxmm.v2conference;

/* loaded from: classes13.dex */
public abstract class q4 implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public byte[] f140951d = new byte[1];

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f140952e;

    public q4(s4 s4Var) {
        this.f140952e = s4Var;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "iLinkVideoMgr.DecodeTimerTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        s4 s4Var = this.f140952e;
        while (true) {
            try {
                synchronized (s4Var) {
                    z16 = s4Var.f140987f;
                }
                if (!z16) {
                    return;
                }
                i4 i4Var = i4.INSTANCE;
                byte[] bArr = this.f140951d;
                i4Var.getClass();
                v2conference v2conferenceVar = g0.f140784c;
                int iGetDecodeVideoData = v2conferenceVar.GetDecodeVideoData(bArr, 0);
                int i16 = v2conferenceVar.field_remoteImgLength;
                int i17 = v2conferenceVar.field_remoteImgHeight;
                int i18 = v2conferenceVar.field_remoteImgWidth;
                int i19 = v2conferenceVar.field_remoteImgMember;
                if (iGetDecodeVideoData != -100) {
                    int i26 = s4Var.f140983b + 1;
                    s4Var.f140983b = i26;
                    if (i26 % 100 == 0) {
                        int length = this.f140951d.length;
                    }
                    if (iGetDecodeVideoData > 0 && i16 > 0 && i17 > 0 && i18 > 0) {
                        if (i19 >= 0) {
                            String strD = s4Var.f140982a.d(i19);
                            int[] iArrE = t4.E(this.f140951d, i16);
                            if (strD != null) {
                                com.tencent.mm.plugin.multitalk.model.e3.sa().q().c(strD, iArrE, i18, i17, 0, 90);
                            }
                        }
                    }
                    return;
                }
                int i27 = i18 * i17 * 4;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkVideoMgr", "realloc buffer, new size: " + i27, null);
                this.f140951d = new byte[i27];
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Multitalk.ILinkVideoMgr", e16, "timer task crash", new Object[0]);
                return;
            }
        }
    }
}
