package com.tencent.mm.plugin.gif;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Arrays;

/* loaded from: classes9.dex */
public class p implements a {

    /* renamed from: a */
    public long f133714a = 0;

    /* renamed from: b */
    public final String f133715b;

    /* renamed from: c */
    public final int f133716c;

    /* renamed from: d */
    public final int f133717d;

    /* renamed from: e */
    public final long f133718e;

    public p(String str, int i16, int i17, long j16) {
        this.f133715b = str;
        this.f133716c = i16;
        this.f133717d = i17;
        this.f133718e = j16;
        m2.j("MicroMsg.MMGifEncoder", "create MMGifEncoder, width: %s, height: %s, frameDurationMs: %s, outputPath: %s", Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16), str);
    }

    @Override // com.tencent.mm.plugin.gif.a
    public boolean a(byte[] bArr, long j16) {
        if (this.f133714a != 0 && !x8.M0(bArr)) {
            int length = bArr.length;
            int i16 = this.f133716c;
            int i17 = this.f133717d;
            if (length == i16 * i17 * 4) {
                if (j16 < 0) {
                    j16 = this.f133718e;
                }
                int iNativeAddGifEncodeRgbaFrame = MMWXGFJNI.nativeAddGifEncodeRgbaFrame(this.f133714a, i16, i17, bArr, j16);
                if (iNativeAddGifEncodeRgbaFrame >= 0) {
                    return true;
                }
                m2.e("MicroMsg.MMGifEncoder", "add rgba frame failed: %s", Integer.valueOf(iNativeAddGifEncodeRgbaFrame));
                return false;
            }
        }
        m2.j("MicroMsg.MMGifEncoder", "add rgba frame failed, frame size or encoder ptr is not match", null);
        return false;
    }

    @Override // com.tencent.mm.plugin.gif.a
    public boolean b() {
        long j16 = this.f133714a;
        if (j16 != 0) {
            byte[] bArrNativeFinishGifEncode = MMWXGFJNI.nativeFinishGifEncode(j16);
            if (bArrNativeFinishGifEncode == null || bArrNativeFinishGifEncode.length <= 0) {
                m2.j("MicroMsg.MMGifEncoder", "finish encode error, buf: %s", Arrays.toString(bArrNativeFinishGifEncode));
            } else {
                m2.j("MicroMsg.MMGifEncoder", "encoder buffer size: %s", Integer.valueOf(bArrNativeFinishGifEncode.length));
                String str = this.f133715b;
                if (!x8.K0(str)) {
                    w6.T(str, bArrNativeFinishGifEncode, 0, bArrNativeFinishGifEncode.length);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.gif.a
    public boolean init() {
        long jNativeInitGifEncode = MMWXGFJNI.nativeInitGifEncode(this.f133716c, this.f133717d, this.f133718e);
        this.f133714a = jNativeInitGifEncode;
        if (jNativeInitGifEncode != 0) {
            m2.j("MicroMsg.MMGifEncoder", "successfully init wxam encoder: %s", Long.valueOf(jNativeInitGifEncode));
            return true;
        }
        g0.INSTANCE.y(852, 11);
        m2.e("MicroMsg.MMGifEncoder", "init gif encoder failed! %s", Long.valueOf(this.f133714a));
        return false;
    }
}
