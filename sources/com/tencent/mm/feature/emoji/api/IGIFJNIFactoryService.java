package com.tencent.mm.feature.emoji.api;

import android.graphics.Bitmap;
import com.tencent.mm.api.IEmojiInfo;
import kotlin.Metadata;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J$\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH&J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\bH&J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H&J/\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&\u00a2\u0006\u0004\b\u000e\u0010\u0010J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a8\u0006\u0011\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/mm/feature/emoji/api/IGIFJNIFactoryService;", "Lbv4/m;", "Lcom/tencent/mm/api/IEmojiInfo;", "emojiInfo", "Landroid/graphics/Bitmap;", "decodeThumb", "", "byteArray", "", "cacheKey", "", "isWxEmoji", "md5", "Lrp/d;", "getDecoder", "bytes", "([BLjava/lang/String;Ljava/lang/Boolean;)Lrp/d;", "emojisdk-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public interface IGIFJNIFactoryService extends bv4.m {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ rp.d getDecoder$default(IGIFJNIFactoryService iGIFJNIFactoryService, byte[] bArr, String str, Boolean bool, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDecoder");
        }
        if ((i16 & 2) != 0) {
            str = "";
        }
        return iGIFJNIFactoryService.getDecoder(bArr, str, bool);
    }

    Bitmap decodeThumb(IEmojiInfo emojiInfo);

    Bitmap decodeThumb(byte[] byteArray);

    Bitmap decodeThumb(byte[] byteArray, String cacheKey, boolean isWxEmoji);

    rp.d getDecoder(IEmojiInfo emojiInfo);

    rp.d getDecoder(String md52);

    rp.d getDecoder(byte[] bytes);

    rp.d getDecoder(byte[] bytes, String cacheKey, Boolean isWxEmoji);
}
