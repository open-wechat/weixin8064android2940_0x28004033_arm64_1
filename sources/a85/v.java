package a85;

import com.hilive.mediasdk.SdkInfo;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.plugin.appbrand.jsapi.pay.j0;
import com.tencent.mm.plugin.appbrand.jsapi.wb;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.wcdb.FileUtils;
import com.tencent.wxmm.v2helper;

/* loaded from: classes13.dex */
public final class v {

    /* renamed from: k, reason: collision with root package name */
    public static final short[] f1627k = {128, 96, 240, 160, 320, 240, 480, 360, 640, 480, 1280, 720, 1920, 1080};

    /* renamed from: l, reason: collision with root package name */
    public static final int[][] f1628l = {new int[]{32, 48, 64, 80, 96, 112, 128, 144, 160, 176, 192, 208, 224, 240, 256, 272, 288, 304, km.f31538e}, new int[]{48, 64, 96, 112, 144, 176, 192, 224, 240, 272, 288, km.f31538e, 336, com.tencent.mm.plugin.appbrand.jsapi.nfc.r.CTRL_INDEX, 384, v2helper.EMethodEhanceHeadsetEC, v2helper.EMethodSetSendToNetworkOn, FileUtils.S_IRWXU, 480}, new int[]{64, 96, 128, 160, 192, 224, 256, 288, km.f31538e, com.tencent.mm.plugin.appbrand.jsapi.nfc.r.CTRL_INDEX, 384, v2helper.EMethodEhanceHeadsetEC, FileUtils.S_IRWXU, 480, 512, 544, 576, SdkInfo.ErrCode.kErrCodeNotFound, 640}, new int[]{128, 192, 256, km.f31538e, 384, FileUtils.S_IRWXU, 512, 576, 640, 704, 768, 832, y61.h.CTRL_INDEX, TAVPlayer.VIDEO_PLAYER_HEIGHT, 1024, 1088, a51.e.CTRL_INDEX, j0.CTRL_INDEX, 1280}, new int[]{192, 288, 384, 480, 576, 672, 768, p61.i.CTRL_INDEX, TAVPlayer.VIDEO_PLAYER_HEIGHT, u51.s.CTRL_INDEX, a51.e.CTRL_INDEX, 1248, 1344, 1440, wb.CTRL_INDEX, 1632, 1728, 1824, 1920}};

    /* renamed from: m, reason: collision with root package name */
    public static final short[] f1629m = {75, 56, 100, 50};

    /* renamed from: a, reason: collision with root package name */
    public final int f1630a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1631b;

    /* renamed from: c, reason: collision with root package name */
    public final short f1632c;

    /* renamed from: d, reason: collision with root package name */
    public final byte f1633d;

    /* renamed from: e, reason: collision with root package name */
    public final byte f1634e;

    /* renamed from: f, reason: collision with root package name */
    public final byte f1635f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1636g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f1637h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f1638i;

    /* renamed from: j, reason: collision with root package name */
    public final byte f1639j;

    public v(int i16, int i17, short s16, byte b16, byte b17, byte b18, boolean z16, boolean z17, boolean z18, byte b19, kotlin.jvm.internal.i iVar) {
        this.f1630a = i16;
        this.f1631b = i17;
        this.f1632c = s16;
        this.f1633d = b16;
        this.f1634e = b17;
        this.f1635f = b18;
        this.f1636g = z16;
        this.f1637h = z17;
        this.f1638i = z18;
        this.f1639j = b19;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return vVar.f1630a == this.f1630a && vVar.f1631b == this.f1631b && vVar.f1632c == this.f1632c;
    }

    public int hashCode() {
        return (((((((((((((((((this.f1630a * 31) + this.f1631b) * 31) + this.f1632c) * 31) + this.f1633d) * 31) + (this.f1634e & 255)) * 31) + this.f1635f) * 31) + Boolean.hashCode(this.f1636g)) * 31) + Boolean.hashCode(this.f1637h)) * 31) + Boolean.hashCode(this.f1638i)) * 31) + this.f1639j;
    }

    public String toString() {
        return "QoSParams(width=" + this.f1630a + ", height=" + this.f1631b + ", kbps=" + ((int) this.f1632c) + ", fps=" + ((int) this.f1633d) + ", iPeriod=" + ((Object) String.valueOf(this.f1634e & 255)) + ", codecType=" + ((int) this.f1635f) + ", hwEnable=" + this.f1636g + ", skipFrame=" + this.f1637h + ", requestI=" + this.f1638i + ", resvd=" + ((int) this.f1639j) + ')';
    }
}
