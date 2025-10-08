package com.tencent.mm.modelvideoh265toh264;

import android.graphics.Point;
import android.media.MediaFormat;
import android.os.Message;
import com.tencent.mm.plugin.mmsight.segment.MP4MuxerJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class p extends q3 {

    /* renamed from: a */
    public Point f67600a;

    /* renamed from: b */
    public final /* synthetic */ r f67601b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, String str) {
        super(str);
        this.f67601b = rVar;
        this.f67600a = null;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int integer;
        int integer2;
        long j16;
        if (message.what == 1) {
            byte[] bArr = (byte[]) message.obj;
            boolean z16 = message.arg1 == 1;
            long j17 = message.arg2;
            r rVar = this.f67601b;
            if (rVar.f67619m != null) {
                g gVar = (g) rVar.f67625s;
                this.f67600a = new Point(gVar.f67565e.getInteger("width"), gVar.f67565e.getInteger("height"));
                MediaFormat mediaFormat = rVar.f67627u;
                if (mediaFormat != null) {
                    integer = mediaFormat.getInteger("width");
                    integer2 = rVar.f67627u.getInteger("height");
                } else {
                    integer = 0;
                    integer2 = 0;
                }
                e eVar = rVar.f67619m;
                Point point = this.f67600a;
                int i16 = point.x;
                int i17 = point.y;
                g gVar2 = (g) rVar.f67625s;
                m2.j("MicroMsg.MediaCodecTranscodeDecoder", "src color format: %s", Integer.valueOf(gVar2.f67573m));
                int i18 = gVar2.f67573m != 19 ? 1 : 2;
                eVar.getClass();
                if (z16 || bArr == null) {
                    eVar.c(eVar.f67558u, true, j17);
                } else {
                    int i19 = eVar.f67541d;
                    int i26 = eVar.f67540c;
                    boolean z17 = (i16 == i26 && i17 == i19) ? false : true;
                    if (eVar.f67558u == null) {
                        eVar.f67558u = new byte[((i26 * i19) * 3) >> 1];
                    }
                    if (eVar.f67558u.length != bArr.length) {
                        eVar.f67558u = new byte[bArr.length];
                    }
                    if (eVar.f67542e != 19 || z17) {
                        int i27 = i18;
                        j16 = j17;
                        MP4MuxerJNI.yuv420pTo420XXAndScaleLock(bArr, i27, eVar.f67558u, eVar.f67559v, integer, integer2, i16, i17, i26, i19);
                    } else {
                        System.arraycopy(bArr, 0, eVar.f67558u, 0, bArr.length);
                        j16 = j17;
                    }
                    eVar.f67544g++;
                    eVar.c(eVar.f67558u, false, j16);
                }
                c cVar = c.f67536d;
                synchronized (cVar) {
                    cVar.k(bArr);
                }
            }
        }
    }
}
