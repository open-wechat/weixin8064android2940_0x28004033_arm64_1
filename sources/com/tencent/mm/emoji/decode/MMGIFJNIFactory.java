package com.tencent.mm.emoji.decode;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.gif.MMGIFException;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import rp.b;
import rp.d;
import rp.e;
import rp.f;
import rp.g;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/emoji/decode/MMGIFJNIFactory;", "", "()V", "Companion", "plugin-emojisdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MMGIFJNIFactory {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "MicroMsg.MMGIFJNIFactory";

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\b\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ-\u0010\b\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\b\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bJ\"\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eR\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/emoji/decode/MMGIFJNIFactory$Companion;", "", "Lrp/d;", "decoder", "Landroid/graphics/Bitmap;", "decodeThumbInternal", "", "md5", "getDecoder", "Lcom/tencent/mm/storage/emotion/EmojiInfo;", "emojiInfo", "", "bytes", "cacheKey", "", "isWxEmoji", "([BLjava/lang/String;Ljava/lang/Boolean;)Lrp/d;", "isValid", "decodeThumb", "byteArray", "TAG", "Ljava/lang/String;", "<init>", "()V", "plugin-emojisdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        private final Bitmap decodeThumbInternal(d decoder) {
            if (!isValid(decoder)) {
                return null;
            }
            decoder.c();
            Bitmap frame = decoder.getFrame();
            decoder.destroy();
            return frame;
        }

        public static /* synthetic */ d getDecoder$default(Companion companion, byte[] bArr, String str, Boolean bool, int i16, Object obj) {
            if ((i16 & 2) != 0) {
                str = "";
            }
            return companion.getDecoder(bArr, str, bool);
        }

        public final Bitmap decodeThumb(EmojiInfo emojiInfo) {
            o.g(emojiInfo, "emojiInfo");
            d decoder = getDecoder(emojiInfo);
            if (!isValid(decoder)) {
                return null;
            }
            decoder.c();
            Bitmap frame = decoder.getFrame();
            decoder.destroy();
            return frame;
        }

        public final d getDecoder(String md52) {
            o.g(md52, "md5");
            EmojiInfo emojiInfoX1 = r4.f().c().X1(md52);
            return emojiInfoX1 == null ? new b() : getDecoder(emojiInfoX1);
        }

        public final boolean isValid(d decoder) {
            return (decoder == null || (decoder instanceof b)) ? false : true;
        }

        public final d getDecoder(byte[] bytes) {
            return getDecoder(bytes, null, null);
        }

        public final d getDecoder(byte[] bytes, String cacheKey, Boolean isWxEmoji) {
            d eVar;
            if (bytes != null) {
                try {
                    if (y1.h(bytes)) {
                        if (cacheKey != null && !o.b(cacheKey, "")) {
                            eVar = new g(bytes, cacheKey, isWxEmoji != null ? isWxEmoji.booleanValue() : false);
                        } else {
                            eVar = new g(bytes, "", false);
                        }
                    } else if (y1.d(bytes)) {
                        eVar = new f(bytes);
                    } else {
                        eVar = new e(bytes);
                    }
                } catch (MMGIFException e16) {
                    m2.n(MMGIFJNIFactory.TAG, e16, "decode bytes error", new Object[0]);
                    if (e16.getErrorCode() == 103) {
                        eVar = new e(bytes);
                    }
                }
            } else {
                eVar = null;
            }
            return eVar == null ? new b() : eVar;
        }

        public final Bitmap decodeThumb(byte[] byteArray) {
            return decodeThumbInternal(getDecoder(byteArray));
        }

        public final Bitmap decodeThumb(byte[] byteArray, String cacheKey, boolean isWxEmoji) {
            o.g(cacheKey, "cacheKey");
            return decodeThumbInternal(getDecoder(byteArray, cacheKey, Boolean.valueOf(isWxEmoji)));
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0059 A[Catch: MMGIFException -> 0x0068, TRY_LEAVE, TryCatch #0 {MMGIFException -> 0x0068, blocks: (B:36:0x0008, B:38:0x000e, B:43:0x0019, B:45:0x001f, B:46:0x0034, B:48:0x0046, B:50:0x004c, B:51:0x0052, B:53:0x0059), top: B:65:0x0008 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final rp.d getDecoder(com.tencent.mm.storage.emotion.EmojiInfo r7) {
            /*
                r6 = this;
                java.lang.Class<qt1.s> r0 = qt1.s.class
                java.lang.String r1 = "emojiInfo"
                kotlin.jvm.internal.o.g(r7, r1)
                r1 = 0
                int r2 = r7.field_catalog     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                r3 = 18
                if (r2 == r3) goto L59
                ht4.e0 r3 = com.tencent.mm.storage.emotion.EmojiInfo.f183366z2     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                r3 = 50
                if (r2 == r3) goto L59
                r3 = 49
                if (r2 != r3) goto L19
                goto L59
            L19:
                boolean r2 = r7.N1()     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                if (r2 == 0) goto L34
                rp.f r2 = new rp.f     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                java.lang.String r4 = r7.getName()     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                java.io.InputStream r3 = nt1.e.a(r3, r4)     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                java.lang.String r4 = "getEmojiFile(...)"
                kotlin.jvm.internal.o.f(r3, r4)     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                r2.<init>(r3)     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                goto L66
            L34:
                bv4.m r2 = bv4.n0.c(r0)     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                qt1.s r2 = (qt1.s) r2     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                gz.g r2 = (gz.g) r2     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                uo4.b r2 = r2.fa()     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                byte[] r2 = r2.z(r7)     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                if (r2 == 0) goto La1
                boolean r3 = com.tencent.mm.sdk.platformtools.y1.h(r2)     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                if (r3 == 0) goto L52
                rp.h r3 = new rp.h     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                r3.<init>(r2)     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                goto L57
            L52:
                rp.f r3 = new rp.f     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                r3.<init>(r2)     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
            L57:
                r1 = r3
                goto La1
            L59:
                rp.e r2 = new rp.e     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                r4 = 300(0x12c, float:4.2E-43)
                android.graphics.Bitmap r3 = r7.g0(r3, r4)     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
                r2.<init>(r3)     // Catch: com.tencent.mm.plugin.gif.MMGIFException -> L68
            L66:
                r1 = r2
                goto La1
            L68:
                r2 = move-exception
                java.lang.String r3 = com.tencent.mm.emoji.decode.MMGIFJNIFactory.access$getTAG$cp()
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "decode error: "
                r4.<init>(r5)
                int r5 = r2.getErrorCode()
                r4.append(r5)
                java.lang.String r4 = r4.toString()
                com.tencent.mm.sdk.platformtools.m2.s(r3, r4, r1)
                int r2 = r2.getErrorCode()
                r3 = 103(0x67, float:1.44E-43)
                if (r2 != r3) goto La1
                bv4.m r0 = bv4.n0.c(r0)
                qt1.s r0 = (qt1.s) r0
                gz.g r0 = (gz.g) r0
                uo4.b r0 = r0.fa()
                byte[] r7 = r0.z(r7)
                if (r7 == 0) goto La1
                rp.e r1 = new rp.e
                r1.<init>(r7)
            La1:
                if (r1 != 0) goto La9
                rp.b r7 = new rp.b
                r7.<init>()
                return r7
            La9:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.emoji.decode.MMGIFJNIFactory.Companion.getDecoder(com.tencent.mm.storage.emotion.EmojiInfo):rp.d");
        }
    }
}
