package hm0;

import android.media.MediaCodecInfo;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.decoder.EncoderWriter;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oy1.e;

/* loaded from: classes13.dex */
public class d extends a {

    /* renamed from: b */
    public int f263309b;

    /* renamed from: c */
    public int f263310c;

    /* renamed from: d */
    public int f263311d;

    /* renamed from: e */
    public int f263312e;

    /* renamed from: f */
    public final int f263313f;

    /* renamed from: g */
    public int f263314g;

    /* renamed from: h */
    public final String f263315h;

    /* renamed from: i */
    public final boolean f263316i;

    /* renamed from: j */
    public boolean f263317j;

    /* renamed from: k */
    public int f263318k;

    /* renamed from: l */
    public int f263319l;

    /* renamed from: m */
    public final MediaCodecInfo f263320m;

    /* renamed from: n */
    public final String f263321n;

    public d(boolean z16) {
        this.f263313f = EncoderWriter.OUTPUT_VIDEO_COLOR_FORMAT;
        this.f263314g = 1;
        this.f263321n = "video/avc";
        m2.j("MicroMsg.VideoCodecConfig", "init, enableHevc:" + z16, null);
        if (z16) {
            MediaCodecInfo mediaCodecInfoA = a("video/hevc");
            this.f263320m = mediaCodecInfoA;
            if (mediaCodecInfoA == null) {
                m2.e("MicroMsg.VideoCodecConfig", "cannot found hevc codec info! fallback to select avc codec", null);
                this.f263320m = a("video/avc");
                this.f263321n = "video/avc";
                g0.INSTANCE.B(1280L, 61L, 1L);
            } else {
                StringBuilder sb6 = new StringBuilder("success select hevc codec:");
                sb6.append(mediaCodecInfoA != null ? mediaCodecInfoA.getName() : null);
                m2.j("MicroMsg.VideoCodecConfig", sb6.toString(), null);
                this.f263321n = "video/hevc";
                g0.INSTANCE.B(1280L, 60L, 1L);
            }
        } else {
            this.f263320m = a("video/avc");
            this.f263321n = "video/avc";
        }
        MediaCodecInfo mediaCodecInfo = this.f263320m;
        if (mediaCodecInfo == null) {
            g0.INSTANCE.B(1047L, 0L, 1L);
            this.f263316i = true;
            return;
        }
        o.d(mediaCodecInfo);
        String name = mediaCodecInfo.getName();
        this.f263315h = name;
        this.f263314g = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_media_iframe, 1);
        m2.j("MicroMsg.VideoCodecConfig", "codecInfo.name : " + name + "  iFrameInterval " + this.f263314g, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x01d0 A[Catch: Exception -> 0x01f4, TryCatch #0 {Exception -> 0x01f4, blocks: (B:210:0x01b7, B:212:0x01bd, B:214:0x01c3, B:216:0x01c9, B:218:0x01d0, B:219:0x01db, B:221:0x01e2, B:222:0x01ed), top: B:262:0x01b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x01db A[Catch: Exception -> 0x01f4, TryCatch #0 {Exception -> 0x01f4, blocks: (B:210:0x01b7, B:212:0x01bd, B:214:0x01c3, B:216:0x01c9, B:218:0x01d0, B:219:0x01db, B:221:0x01e2, B:222:0x01ed), top: B:262:0x01b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02ba  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.media.MediaFormat b() {
        /*
            Method dump skipped, instructions count: 817
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hm0.d.b():android.media.MediaFormat");
    }

    public String toString() {
        return "VideoCodecConfig(targetWidth=" + this.f263309b + ", targetHeight=" + this.f263310c + ", bitrate=" + this.f263311d + ", frameRate=" + this.f263312e + ", colorFormat=" + this.f263313f + ", iFrameInterval=" + this.f263314g + ", name=" + this.f263315h + ", initError=" + this.f263316i + ", forceCQ=" + this.f263317j + ", codecInfo=" + this.f263320m + ')';
    }

    public /* synthetic */ d(boolean z16, int i16, i iVar) {
        this((i16 & 1) != 0 ? false : z16);
    }
}
