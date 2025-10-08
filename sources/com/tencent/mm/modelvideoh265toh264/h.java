package com.tencent.mm.modelvideoh265toh264;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class h implements om0.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f67574a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f67575b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ VideoTransPara f67576c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f67577d;

    public h(String str, String str2, VideoTransPara videoTransPara, long j16) {
        this.f67574a = str;
        this.f67575b = str2;
        this.f67576c = videoTransPara;
        this.f67577d = j16;
    }

    @Override // om0.m
    public void b(String str) throws Throwable {
        m2.j("MicroMsg.TransferUtil", "mediaCodecRemuxer remux onFinish", null);
        if (!x8.K0(str)) {
            j.e(0, this.f67577d);
            Object obj = j.f67578a;
            synchronized (obj) {
                try {
                    obj.notifyAll();
                    j.f67579b = true;
                } catch (Exception e16) {
                    m2.n("MicroMsg.TransferUtil", e16, "wait mediaCodecRemuxer error", new Object[0]);
                }
            }
            return;
        }
        m2.e("MicroMsg.TransferUtil", "MediaCodecRemuxer remux failed, ret path is null, retry x264", null);
        g0.INSTANCE.idkeyStat(354L, 244L, 1L, false);
        try {
            j.c(this.f67574a, this.f67575b, this.f67576c, this.f67577d);
        } catch (Exception unused) {
            m2.j("MicroMsg.TransferUtil", "fallbackTransferWithVideoTransfer error!!!", null);
            j.e(-1, this.f67577d);
        }
        Object obj2 = j.f67578a;
        synchronized (obj2) {
            try {
                obj2.notifyAll();
                j.f67579b = true;
            } catch (Exception e17) {
                m2.n("MicroMsg.TransferUtil", e17, "wait mediaCodecRemuxer error", new Object[0]);
            }
        }
    }
}
