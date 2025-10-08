package com.tencent.mm.plugin.multitalk.model;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import com.tencent.rtmp.TXLiveConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.ll3;
import wq4.ml3;
import wq4.nl3;

/* loaded from: classes13.dex */
public class g0 {
    public static final int A;
    public static final String[] B;

    /* renamed from: y, reason: collision with root package name */
    public static int f141156y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f141157z;

    /* renamed from: a, reason: collision with root package name */
    public int f141158a;

    /* renamed from: b, reason: collision with root package name */
    public final String f141159b;

    /* renamed from: c, reason: collision with root package name */
    public vn.i1 f141160c;

    /* renamed from: d, reason: collision with root package name */
    public MediaFormat f141161d;

    /* renamed from: e, reason: collision with root package name */
    public int f141162e;

    /* renamed from: f, reason: collision with root package name */
    public int f141163f;

    /* renamed from: g, reason: collision with root package name */
    public int f141164g;

    /* renamed from: h, reason: collision with root package name */
    public int f141165h;

    /* renamed from: i, reason: collision with root package name */
    public final int f141166i;

    /* renamed from: j, reason: collision with root package name */
    public int f141167j;

    /* renamed from: k, reason: collision with root package name */
    public int f141168k;

    /* renamed from: l, reason: collision with root package name */
    public byte[] f141169l;

    /* renamed from: m, reason: collision with root package name */
    public long f141170m;

    /* renamed from: n, reason: collision with root package name */
    public long f141171n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f141172o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f141173p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.plugin.voip.model.x f141174q;

    /* renamed from: r, reason: collision with root package name */
    public int f141175r;

    /* renamed from: s, reason: collision with root package name */
    public int f141176s;

    /* renamed from: t, reason: collision with root package name */
    public int f141177t;

    /* renamed from: u, reason: collision with root package name */
    public int f141178u;

    /* renamed from: v, reason: collision with root package name */
    public int f141179v;

    /* renamed from: w, reason: collision with root package name */
    public final f0 f141180w;

    /* renamed from: x, reason: collision with root package name */
    public int f141181x;

    static {
        vj0.b.D();
        f141157z = 18;
        A = 19;
        B = new String[]{"OMX.qcom.", "OMX.Exynos.", "OMX.hisi", "OMX.MTK", "OMX.sprd", "c2.exynos", "c2.qti", "c2.mtk", "c2.unisoc"};
    }

    public g0(int i16, int i17, int i18, int i19, int i26, String str) {
        this.f141158a = 0;
        this.f141159b = "video/avc";
        this.f141166i = 1;
        this.f141169l = null;
        this.f141170m = 0L;
        this.f141171n = 0L;
        LinkedList linkedList = new LinkedList();
        this.f141172o = linkedList;
        LinkedList linkedList2 = new LinkedList();
        this.f141173p = linkedList2;
        this.f141174q = null;
        this.f141175r = 0;
        this.f141176s = 8;
        this.f141177t = 0;
        this.f141178u = 0;
        this.f141179v = 0;
        this.f141181x = 0;
        com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "anlingao[multi_hw] MultiAvcEncoder width[%d], height[%d], framerate[%d], bitrate[%d], profileCfg[%d]", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i26), str);
        this.f141162e = i16;
        this.f141163f = i17;
        this.f141167j = i16;
        this.f141168k = i17;
        this.f141159b = str;
        this.f141164g = i18;
        this.f141165h = i19;
        this.f141166i = i26;
        f141156y = 0;
        this.f141170m = 0L;
        this.f141180w = new f0(this);
        this.f141160c = null;
        this.f141176s = 8;
        this.f141175r = 0;
        this.f141177t = 0;
        this.f141158a = 0;
        nl3 nl3Var = new nl3();
        nl3Var.f405738d = 1L;
        nl3Var.f405739e = 24;
        nl3Var.f405740f = 1L;
        nl3Var.f405741g = 24;
        nl3Var.f405742h = 0L;
        nl3Var.f405743i = 0;
        linkedList.add(nl3Var);
        linkedList2.add(0);
        this.f141169l = null;
        this.f141178u = 0;
        this.f141179v = 0;
        this.f141171n = 0L;
        try {
            d();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MultiAvcEncoder[HWEnc]", "mediacodec init error: " + e16.getMessage(), null);
            this.f141158a = 2003;
        }
    }

    public int a(int i16, boolean z16, boolean z17, boolean z18) {
        if (i16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MultiAvcEncoder[HWEnc]", "Error targetCodec: " + i16, null);
            return -1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "closecodec: targetCodec: " + i16 + "localClose: " + z16 + "remoteClose: " + z17 + "isEncoderTag: " + z18, null);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(6);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort((short) 2);
        byteBufferAllocate.putShort((short) i16);
        byteBufferAllocate.putShort((short) 0);
        return 1;
    }

    public int b(byte[] bArr, int i16, int i17, int i18) {
        byte[] bArr2;
        int i19;
        int i26;
        String str;
        int i27;
        long j16;
        ByteBuffer[] byteBufferArr;
        int iIntValue;
        int i28;
        int iIntValue2;
        int i29;
        int iD;
        e(this.f141165h);
        com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "anlingao[multi_hw] m_CapW[%d], m_CapH[%d], w[%d], h[%d], m_width[%d], m_height[%d]", Integer.valueOf(this.f141167j), Integer.valueOf(this.f141168k), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(this.f141162e), Integer.valueOf(this.f141163f));
        if (i16 != this.f141167j || i17 != this.f141168k) {
            this.f141167j = i16;
            this.f141168k = i17;
            this.f141169l = new byte[((i16 * i17) * 3) / 2];
        }
        if (this.f141169l == null) {
            this.f141169l = new byte[((this.f141167j * this.f141168k) * 3) / 2];
        }
        com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "anlingao[multi_hw] m_CapW[%d], m_CapH[%d], w[%d], h[%d], m_width[%d], m_height[%d]", Integer.valueOf(this.f141167j), Integer.valueOf(this.f141168k), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(this.f141162e), Integer.valueOf(this.f141163f));
        StringBuilder sb6 = new StringBuilder("steve: m_framerate: ");
        sb6.append(this.f141164g);
        sb6.append(", m_br_kbps:");
        sb6.append(this.f141165h);
        sb6.append(", format:");
        sb6.append(i18);
        sb6.append(", cSkipFlag:");
        f0 f0Var = this.f141180w;
        sb6.append((int) f0Var.f141147d);
        sb6.append(", m_width:");
        sb6.append(this.f141162e);
        sb6.append(", m_height:");
        sb6.append(this.f141163f);
        sb6.append(", w:");
        sb6.append(i16);
        sb6.append(", h:");
        sb6.append(i17);
        sb6.append(", rawFrame:");
        sb6.append(bArr);
        sb6.append(", yuv420sp:");
        sb6.append(this.f141169l);
        Object[] objArr = null;
        com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", sb6.toString(), null);
        byte b16 = f0Var.f141147d;
        String str2 = " error:";
        if (b16 != 0 || this.f141169l == null) {
            bArr2 = null;
            i19 = 0;
        } else {
            int i36 = this.f141167j;
            int i37 = this.f141168k;
            com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "anlingao[multi_hw] m_CapW[%d], m_CapH[%d], w[%d], h[%d], m_width[%d], m_height[%d]", Integer.valueOf(i36), Integer.valueOf(this.f141168k), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(this.f141162e), Integer.valueOf(this.f141163f));
            bArr2 = this.f141169l;
            int i38 = this.f141162e;
            int i39 = this.f141163f;
            this.f141181x = ((i38 * i39) * 3) >> 1;
            if (i38 == i36 && i39 == i37) {
                i19 = 0;
            } else {
                this.f141162e = i36;
                this.f141163f = i37;
                this.f141181x = ((i36 * i37) * 3) >> 1;
                try {
                    iD = d();
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MultiAvcEncoder[HWEnc]", "mediacodec init error: " + e16.getMessage(), null);
                    this.f141158a = 2003;
                    iD = -this.f141158a;
                }
                i19 = iD;
                if (i19 < 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MultiAvcEncoder[HWEnc]", "mediacodec init failed, stop HW encoding! ret: " + i19, null);
                    try {
                        f();
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MultiAvcEncoder[HWEnc]", " error:" + e17.toString(), null);
                    }
                    return i19;
                }
            }
            int i46 = f141156y;
        }
        if (bArr2 == null || this.f141160c == null) {
            int i47 = i19;
            int i48 = this.f141178u;
            this.f141178u = i48 + 1;
            if (i48 <= 5) {
                return i47;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MultiAvcEncoder[HWEnc]", " anlingao[multi_hw] ENUM_AVCEncNULLPointer: 2006", null);
            i26 = TXLiveConstants.PLAY_EVT_PLAY_END;
            this.f141158a = TXLiveConstants.PLAY_EVT_PLAY_END;
        } else {
            try {
                this.f141178u = 0;
                System.currentTimeMillis();
                ByteBuffer[] byteBufferArrK = this.f141160c.k();
                ByteBuffer[] byteBufferArrN = this.f141160c.n();
                int iF = this.f141160c.f(-1L);
                com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "anlingao[multi_hw] inputBufferIndex: " + iF, null);
                if (iF >= 0) {
                    long j17 = this.f141170m;
                    int iMin = Math.min(Math.max(this.f141164g, 15), 30);
                    if (j17 != 0) {
                        long j18 = this.f141171n;
                        if (j18 == 0) {
                            i27 = i19;
                            this.f141171n = 132L;
                            long j19 = this.f141171n;
                            com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "anlingao[multi_hw] pts: " + j19, null);
                            ByteBuffer byteBuffer = byteBufferArrK[iF];
                            byteBuffer.clear();
                            byteBuffer.put(bArr2, 0, this.f141181x);
                            this.f141160c.p(iF, 0, this.f141181x, j19, 0);
                            this.f141170m++;
                        } else {
                            i27 = i19;
                            this.f141171n = j18 + (1000000 / iMin);
                            long j192 = this.f141171n;
                            com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "anlingao[multi_hw] pts: " + j192, null);
                            ByteBuffer byteBuffer2 = byteBufferArrK[iF];
                            byteBuffer2.clear();
                            byteBuffer2.put(bArr2, 0, this.f141181x);
                            this.f141160c.p(iF, 0, this.f141181x, j192, 0);
                            this.f141170m++;
                        }
                    } else {
                        i27 = i19;
                        this.f141171n = 132L;
                        long j1922 = this.f141171n;
                        com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "anlingao[multi_hw] pts: " + j1922, null);
                        ByteBuffer byteBuffer22 = byteBufferArrK[iF];
                        byteBuffer22.clear();
                        byteBuffer22.put(bArr2, 0, this.f141181x);
                        this.f141160c.p(iF, 0, this.f141181x, j1922, 0);
                        this.f141170m++;
                    }
                } else {
                    i27 = i19;
                }
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                long j26 = 12000;
                int iG = this.f141160c.g(bufferInfo, j26);
                com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "anlingao[multi_hw] outputBufferIndex: " + iG, null);
                if (iG == -2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "steve: encoder output format changed: " + this.f141160c.o(), null);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "anlingao[multi_hw] outputBufferIndex: " + iG, null);
                int i49 = i27;
                while (iG >= 0) {
                    ByteBuffer byteBuffer3 = byteBufferArrN[iG];
                    byte[] bArr3 = new byte[bufferInfo.size];
                    byteBuffer3.get(bArr3);
                    com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "anlingao[multi_hw] bufferInfo.flags: " + bufferInfo.flags, objArr);
                    if (bufferInfo.flags == 2) {
                        ArrayList arrayList = new ArrayList();
                        String strG = g(bArr3);
                        String strG2 = g(new byte[]{0, 0, 0, 1});
                        int i56 = 0;
                        while (true) {
                            int iIndexOf = strG.indexOf(strG2, i56);
                            byteBufferArr = byteBufferArrN;
                            if (iIndexOf == -1) {
                                break;
                            }
                            int length = strG2.length() + iIndexOf;
                            arrayList.add(Integer.valueOf(iIndexOf / 2));
                            i56 = length;
                            byteBufferArrN = byteBufferArr;
                        }
                        ml3 ml3Var = new ml3();
                        if (arrayList.size() == 3 && this.f141159b.equalsIgnoreCase("video/hevc")) {
                            int iIntValue3 = ((Integer) arrayList.get(0)).intValue() + 4;
                            iIntValue2 = ((Integer) arrayList.get(1)).intValue() + 4;
                            int iIntValue4 = ((Integer) arrayList.get(2)).intValue() + 4;
                            str = str2;
                            int i57 = (iIntValue2 - iIntValue3) - 4;
                            int i58 = (iIntValue4 - iIntValue2) - 4;
                            try {
                                int i59 = bufferInfo.size - iIntValue4;
                                ml3Var.f405005g = new com.tencent.mm.protobuf.g(bArr3, iIntValue3, i57);
                                i28 = i59;
                                i29 = i58;
                                iIntValue = iIntValue4;
                            } catch (Exception e18) {
                                e = e18;
                                com.tencent.mm.sdk.platformtools.m2.e("MultiAvcEncoder[HWEnc]", str + e.toString(), null);
                                i26 = 2004;
                                this.f141158a = 2004;
                                return -i26;
                            }
                        } else {
                            str = str2;
                            if (arrayList.size() == 2) {
                                int iIntValue5 = ((Integer) arrayList.get(0)).intValue() + 4;
                                iIntValue = ((Integer) arrayList.get(1)).intValue() + 4;
                                i29 = (iIntValue - iIntValue5) - 4;
                                iIntValue2 = iIntValue5;
                                i28 = bufferInfo.size - iIntValue;
                            } else {
                                iIntValue = 0;
                                i28 = 0;
                                iIntValue2 = 0;
                                i29 = 0;
                            }
                        }
                        j16 = j26;
                        if (this.f141175r != 1 && this.f141174q.b(bArr3)) {
                            this.f141177t = this.f141174q.f166869a;
                            this.f141176s = 1;
                            com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "steve:B-frames exist in High Profile, reset to Baseline!!!,maxAllowedProfile:" + this.f141176s + ", checkCodeForBSlice:" + this.f141177t, null);
                            try {
                                return d();
                            } catch (Exception e19) {
                                com.tencent.mm.sdk.platformtools.m2.e("MultiAvcEncoder[HWEnc]", "mediacodec reinit error: " + e19.getMessage(), null);
                                this.f141158a = TXLiveConstants.PLAY_EVT_PLAY_PROGRESS;
                                return -this.f141158a;
                            }
                        }
                        ml3Var.f405002d = 4;
                        ml3Var.f405003e = new com.tencent.mm.protobuf.g(bArr3, iIntValue2, i29);
                        ml3Var.f405004f = new com.tencent.mm.protobuf.g(bArr3, iIntValue, i28);
                        int iH = h(ml3Var.toByteArray(), bufferInfo.flags, ml3Var.toByteArray().length);
                        if (iH < 0) {
                            return iH;
                        }
                    } else {
                        j16 = j26;
                        byteBufferArr = byteBufferArrN;
                        str = str2;
                        if (this.f141175r != 1 && this.f141174q.c(bArr3)) {
                            this.f141177t = this.f141174q.f166869a;
                            this.f141176s = 1;
                            com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "steve:B-frames exist in High Profile, reset to Baseline!!!,maxAllowedProfile:" + this.f141176s + ", checkCodeForBSlice:" + this.f141177t, null);
                            try {
                                return d();
                            } catch (Exception e26) {
                                com.tencent.mm.sdk.platformtools.m2.e("MultiAvcEncoder[HWEnc]", "mediacodec reinit error: " + e26.getMessage(), null);
                                this.f141158a = TXLiveConstants.PLAY_EVT_PLAY_PROGRESS;
                                return -this.f141158a;
                            }
                        }
                        int i66 = bufferInfo.flags;
                        if (i66 != 0 && i66 != 1) {
                            this.f141158a = TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION;
                            int i67 = -TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION;
                            com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "steve:unknown frame error!!! type:" + bufferInfo.flags + ", len:" + bufferInfo.size, null);
                            return i67;
                        }
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                        byteBufferAllocate.putInt(bufferInfo.size - 4);
                        System.arraycopy(byteBufferAllocate.order(ByteOrder.BIG_ENDIAN).array(), 0, bArr3, 0, 4);
                        System.currentTimeMillis();
                        ll3 ll3Var = new ll3();
                        ll3Var.f404201d = new com.tencent.mm.protobuf.g(bArr3, 0, bufferInfo.size);
                        ll3Var.f404202e = 1;
                        ll3Var.f404203f = this.f141172o;
                        LinkedList linkedList = this.f141173p;
                        linkedList.set(0, Integer.valueOf(bufferInfo.size));
                        ll3Var.f404204g = linkedList;
                        int iH2 = h(ll3Var.toByteArray(), bufferInfo.flags, ll3Var.toByteArray().length);
                        if (iH2 < 0) {
                            return iH2;
                        }
                    }
                    i49 = bufferInfo.flags;
                    f141156y++;
                    this.f141160c.s(iG, false);
                    long j27 = j16;
                    iG = this.f141160c.g(bufferInfo, j27);
                    j26 = j27;
                    byteBufferArrN = byteBufferArr;
                    str2 = str;
                    objArr = null;
                }
                return i49;
            } catch (Exception e27) {
                e = e27;
                str = str2;
            }
        }
        return -i26;
    }

    public void c() {
        f0 f0Var = this.f141180w;
        com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "anlingao[multi_hw] EMethodGetQosPara ret[%d], len[%d]", 0, Integer.valueOf(f0Var.f141149f.length));
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(f0Var.f141149f);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        f0Var.f141144a = byteBufferWrap.getShort();
        f0Var.f141145b = byteBufferWrap.get();
        byteBufferWrap.get();
        byteBufferWrap.get();
        byteBufferWrap.get();
        byteBufferWrap.get();
        byteBufferWrap.get();
        byteBufferWrap.get();
        byteBufferWrap.get();
        f0Var.f141146c = byteBufferWrap.get();
        byteBufferWrap.get();
        f0Var.f141147d = byteBufferWrap.get();
        f0Var.f141148e = byteBufferWrap.get();
        short s16 = f0Var.f141144a;
        if (this.f141165h != s16) {
            e(s16);
            com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "steve[QoS]: Update BR! frameID: " + f141156y + ", new_br: " + this.f141165h + ", tuneBR:" + ((int) s16), null);
            this.f141165h = s16;
        }
        if (1 == f0Var.f141148e && f141156y > 0) {
            if (this.f141160c != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("request-sync", 0);
                this.f141160c.v(bundle);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "steve[QoS]: Force I Frame! frameID: " + f141156y, null);
        }
        byte b16 = f0Var.f141145b;
        if (b16 != this.f141164g) {
            this.f141164g = b16;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01da A[Catch: Exception -> 0x0251, TryCatch #2 {Exception -> 0x0251, blocks: (B:75:0x01ab, B:77:0x01b1, B:79:0x01b5, B:81:0x01c3, B:91:0x01da, B:93:0x01de, B:96:0x01e4, B:99:0x01eb, B:100:0x021c, B:102:0x0241, B:104:0x0245), top: B:124:0x01ab }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int d() {
        /*
            Method dump skipped, instructions count: 735
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.g0.d():int");
    }

    public boolean e(int i16) {
        try {
            if (this.f141160c == null) {
                return false;
            }
            if (i16 <= 0) {
                i16 = 700;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("video-bitrate", i16 * 1000);
            this.f141160c.v(bundle);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MultiAvcEncoder[HWEnc]", "steve: setRates failed:" + e16, null);
            return false;
        }
    }

    public final void f() {
        try {
            vn.i1 i1Var = this.f141160c;
            if (i1Var != null) {
                i1Var.y();
                this.f141160c.q();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MultiAvcEncoder[HWEnc]", " error:" + e16.toString(), null);
        }
    }

    public String g(byte[] bArr) {
        String str = "";
        for (byte b16 : bArr) {
            String hexString = Integer.toHexString(b16 & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            str = str + hexString;
        }
        return str;
    }

    public int h(byte[] bArr, int i16, int i17) {
        if (bArr == null) {
            return 0;
        }
        int i18 = this.f141159b.equalsIgnoreCase("video/hevc") ? A : f141157z;
        int iB = i4.INSTANCE.B(bArr, this.f141162e, i16, i18 + 128);
        com.tencent.mm.sdk.platformtools.m2.j("MultiAvcEncoder[HWEnc]", "anlingao[multi_hw] ret[%d],  m_width[%d], m_height[%d], type[%d], format[%d]", Integer.valueOf(iB), Integer.valueOf(this.f141162e), Integer.valueOf(this.f141163f), Integer.valueOf(i16), Integer.valueOf(i18));
        if (iB >= 0) {
            this.f141179v = 0;
            return iB;
        }
        int i19 = this.f141179v;
        this.f141179v = i19 + 1;
        if (i19 <= 5) {
            return 0;
        }
        this.f141158a = 2008;
        int i26 = -2008;
        com.tencent.mm.sdk.platformtools.m2.e("MultiAvcEncoder[HWEnc]", "steve: hw send error for 5 times!! send ret = " + i26, null);
        return i26;
    }
}
