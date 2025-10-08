package d95;

import com.hilive.mediasdk.SdkInfo;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.plugin.appbrand.jsapi.pay.j0;
import com.tencent.mm.plugin.appbrand.jsapi.wb;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.wcdb.FileUtils;
import com.tencent.wxmm.v2helper;

/* loaded from: classes13.dex */
public final class u {

    /* renamed from: k */
    public static final t f209343k = new t(null);

    /* renamed from: l */
    public static final short[] f209344l = {128, 96, 240, 160, 320, 240, 480, 360, 640, 480, 1280, 720, 1920, 1080};

    /* renamed from: m */
    public static final int[][] f209345m = {new int[]{32, 48, 64, 80, 96, 112, 128, 144, 160, 176, 192, 208, 224, 240, 256, 272, 288, 304, km.f31538e}, new int[]{48, 64, 96, 112, 144, 176, 192, 224, 240, 272, 288, km.f31538e, 336, com.tencent.mm.plugin.appbrand.jsapi.nfc.r.CTRL_INDEX, 384, v2helper.EMethodEhanceHeadsetEC, v2helper.EMethodSetSendToNetworkOn, FileUtils.S_IRWXU, 480}, new int[]{64, 96, 128, 160, 192, 224, 256, 288, km.f31538e, com.tencent.mm.plugin.appbrand.jsapi.nfc.r.CTRL_INDEX, 384, v2helper.EMethodEhanceHeadsetEC, FileUtils.S_IRWXU, 480, 512, 544, 576, SdkInfo.ErrCode.kErrCodeNotFound, 640}, new int[]{128, 192, 256, km.f31538e, 384, FileUtils.S_IRWXU, 512, 576, 640, 704, 768, 832, y61.h.CTRL_INDEX, TAVPlayer.VIDEO_PLAYER_HEIGHT, 1024, 1088, a51.e.CTRL_INDEX, j0.CTRL_INDEX, 1280}, new int[]{192, 288, 384, 480, 576, 672, 768, p61.i.CTRL_INDEX, TAVPlayer.VIDEO_PLAYER_HEIGHT, u51.s.CTRL_INDEX, a51.e.CTRL_INDEX, 1248, 1344, 1440, wb.CTRL_INDEX, 1632, 1728, 1824, 1920}};

    /* renamed from: n */
    public static final short[] f209346n = {75, 56, 100, 50};

    /* renamed from: a */
    public final int f209347a;

    /* renamed from: b */
    public final int f209348b;

    /* renamed from: c */
    public final short f209349c;

    /* renamed from: d */
    public final byte f209350d;

    /* renamed from: e */
    public final byte f209351e;

    /* renamed from: f */
    public final byte f209352f;

    /* renamed from: g */
    public final boolean f209353g;

    /* renamed from: h */
    public final boolean f209354h;

    /* renamed from: i */
    public final boolean f209355i;

    /* renamed from: j */
    public final byte f209356j;

    public u(int i16, int i17, short s16, byte b16, byte b17, byte b18, boolean z16, boolean z17, boolean z18, byte b19, kotlin.jvm.internal.i iVar) {
        this.f209347a = i16;
        this.f209348b = i17;
        this.f209349c = s16;
        this.f209350d = b16;
        this.f209351e = b17;
        this.f209352f = b18;
        this.f209353g = z16;
        this.f209354h = z17;
        this.f209355i = z18;
        this.f209356j = b19;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return uVar.f209347a == this.f209347a && uVar.f209348b == this.f209348b && uVar.f209349c == this.f209349c;
    }

    public int hashCode() {
        return (((((((((((((((((this.f209347a * 31) + this.f209348b) * 31) + this.f209349c) * 31) + this.f209350d) * 31) + (this.f209351e & 255)) * 31) + this.f209352f) * 31) + Boolean.hashCode(this.f209353g)) * 31) + Boolean.hashCode(this.f209354h)) * 31) + Boolean.hashCode(this.f209355i)) * 31) + this.f209356j;
    }

    public String toString() {
        return "QoSParams(width=" + this.f209347a + ", height=" + this.f209348b + ", kbps=" + ((int) this.f209349c) + ", fps=" + ((int) this.f209350d) + ", iPeriod=" + ((Object) String.valueOf(this.f209351e & 255)) + ", codecType=" + ((int) this.f209352f) + ", hwEnable=" + this.f209353g + ", skipFrame=" + this.f209354h + ", requestI=" + this.f209355i + ", resvd=" + ((int) this.f209356j) + ')';
    }
}
