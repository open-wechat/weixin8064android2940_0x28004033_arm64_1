package com.tencent.mm.smiley;

import android.graphics.Bitmap;
import com.tencent.mm.emoji.decode.MMGIFJNIFactory;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Iterator;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.u3;

/* loaded from: classes10.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final b0 f182735a = new b0();

    /* renamed from: b, reason: collision with root package name */
    public static e2 f182736b;

    /* renamed from: c, reason: collision with root package name */
    public static kotlinx.coroutines.x0 f182737c;

    /* renamed from: d, reason: collision with root package name */
    public static final kotlinx.coroutines.sync.d f182738d;

    /* renamed from: e, reason: collision with root package name */
    public static al4.e f182739e;

    /* renamed from: f, reason: collision with root package name */
    public static final s f182740f;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f182741g;

    static {
        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293214a);
        kotlinx.coroutines.y0.c(x0VarA, null);
        f182737c = x0VarA;
        f182738d = new kotlinx.coroutines.sync.k(true);
        f182740f = new s(0L, 0L, 0, 0L, 0L, 0L, 0L, 127, null);
        f182741g = true;
    }

    public static final al4.e a(b0 b0Var) {
        b0Var.getClass();
        m2.j("MicroMsg.EmojiOcrService", "createRecognizer", null);
        al4.e eVar = new al4.e();
        boolean zD = eVar.d(false);
        m2.j("MicroMsg.EmojiOcrService", "init ocr result: " + zD, null);
        if (zD) {
            return eVar;
        }
        return null;
    }

    public static final boolean b(b0 b0Var, EmojiInfo emojiInfo) {
        boolean z16;
        boolean z17;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        al4.e eVar;
        b0Var.getClass();
        String strX0 = emojiInfo.X0();
        try {
            rp.d decoder = MMGIFJNIFactory.INSTANCE.getDecoder(emojiInfo);
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            al4.e eVar2 = f182739e;
            if (eVar2 == null) {
                m2.e("MicroMsg.EmojiOcrService", "Unexpected recognizer", null);
            } else {
                m2.j("MicroMsg.EmojiOcrService", "[" + emojiInfo.getMd5() + "] create decoder in " + jCurrentTimeMillis3 + "ms for " + strX0, null);
                s sVar = f182740f;
                sVar.f182879d = Math.max(jCurrentTimeMillis3, sVar.f182879d);
                sVar.f182876a = sVar.f182876a + jCurrentTimeMillis3;
                sVar.f182878c = sVar.f182878c + 1;
                HashSet hashSet = new HashSet();
                try {
                    int iD = decoder.d();
                    int i16 = 0;
                    while (i16 < iD) {
                        try {
                            decoder.c();
                            Bitmap frame = decoder.getFrame();
                            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                            if (i16 % 5 != 0) {
                                eVar = eVar2;
                            } else {
                                try {
                                    t tVarC = f182735a.c(frame);
                                    long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis2;
                                    try {
                                        String strA = eVar2.a(tVarC.f182905a, tVarC.f182906b, tVarC.f182907c);
                                        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis;
                                        if (!(!(strA == null || strA.length() == 0))) {
                                            strA = null;
                                        }
                                        if (strA != null) {
                                            hashSet.add(strA);
                                        }
                                        eVar = eVar2;
                                        if (jCurrentTimeMillis6 > sVar.f182882g) {
                                            m2.s("MicroMsg.EmojiOcrService", "new longest cost emoji: " + emojiInfo.getMd5(), null);
                                        }
                                        sVar.f182876a += jCurrentTimeMillis4 + jCurrentTimeMillis5 + jCurrentTimeMillis6;
                                        sVar.f182880e = Math.max(jCurrentTimeMillis4, sVar.f182880e);
                                        sVar.f182881f = Math.max(jCurrentTimeMillis5, sVar.f182881f);
                                        sVar.f182882g = Math.max(jCurrentTimeMillis6, sVar.f182882g);
                                        sVar.f182877b++;
                                    } finally {
                                    }
                                } finally {
                                }
                            }
                            i16++;
                            eVar2 = eVar;
                        } finally {
                        }
                    }
                    decoder.destroy();
                    EmojiInfo emojiInfoX1 = r4.f().c().X1(emojiInfo.getMd5());
                    if (emojiInfoX1 != null) {
                        emojiInfoX1.field_meanings = ph5.n0.e0(hashSet, ",", null, null, 0, null, null, 62, null);
                        r4.f().c().P3(emojiInfoX1);
                        String str = emojiInfoX1.field_meanings;
                        if (str == null || str.length() == 0) {
                            z16 = true;
                            z17 = true;
                        } else {
                            z16 = true;
                            z17 = false;
                        }
                        return z17 ^ z16;
                    }
                    m2.e("MicroMsg.EmojiOcrService", "emoji is deleted: " + emojiInfo.field_md5, null);
                } catch (Throwable th6) {
                    decoder.destroy();
                    throw th6;
                }
            }
            return false;
        } finally {
        }
    }

    public final t c(Bitmap bitmap) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int length = bArrArray.length / 4;
        int i16 = length * 3;
        byte[] bArr = new byte[i16];
        Iterator it = ji5.p.l(0, length).iterator();
        while (it.hasNext()) {
            int iB = ((ph5.x0) it).b();
            int i17 = iB * 3;
            int i18 = iB * 4;
            bArr[i17] = bArrArray[i18];
            bArr[i17 + 1] = bArrArray[i18 + 1];
            bArr[i17 + 2] = bArrArray[i18 + 2];
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
        byteBufferAllocateDirect.put(bArr);
        return new t(byteBufferAllocateDirect, bitmap.getWidth(), bitmap.getHeight());
    }

    public final void d(boolean z16) {
        if (f182739e != null) {
            m2.s("MicroMsg.EmojiOcrService", "already started!", null);
            return;
        }
        m2.j("MicroMsg.EmojiOcrService", "start: " + z16, null);
        s sVar = f182740f;
        sVar.f182880e = 0L;
        sVar.f182881f = 0L;
        sVar.f182882g = 0L;
        sVar.f182876a = 0L;
        sVar.f182877b = 0L;
        sVar.f182878c = 0;
        sVar.f182879d = 0L;
        e2 e2VarA = u3.a(1, "emoji-ocr");
        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.y0.a(e2VarA);
        f182737c = x0VarA;
        f182736b = e2VarA;
        kotlinx.coroutines.l.d(x0VarA, null, null, new x(z16, null), 3, null);
    }

    public final void e(di5.a onCompeted) {
        kotlin.jvm.internal.o.g(onCompeted, "onCompeted");
        m2.j("MicroMsg.EmojiOcrService", "stop: " + kotlinx.coroutines.y0.h(f182737c), null);
        f182741g = true;
        if (f182736b != null) {
            kotlinx.coroutines.l.d(f182737c, null, null, new a0(onCompeted, null), 3, null);
        } else {
            m2.j("MicroMsg.EmojiOcrService", "the job has been already finished", null);
            onCompeted.invoke();
        }
    }
}
