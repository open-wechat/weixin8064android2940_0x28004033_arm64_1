package ec4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.xeffect.effect.IStickerDecoder;
import com.tencent.mm.xeffect.effect.IStickerDecoderFactory;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class d implements IStickerDecoderFactory {

    /* renamed from: a, reason: collision with root package name */
    public final Context f220460a;

    public d() {
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        this.f220460a = context;
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoderFactory
    public IStickerDecoder getDecoder(byte[] bytes) {
        o.g(bytes, "bytes");
        return new c("test");
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoderFactory
    public IStickerDecoder getDecoder(String path) {
        String strOptString;
        o.g(path, "path");
        try {
            strOptString = new JSONObject(path).optString("scheme");
        } catch (Exception unused) {
        }
        if (o.b(strOptString, MimeTypes.BASE_TYPE_TEXT)) {
            return new b(this.f220460a, path);
        }
        if (o.b(strOptString, "emoji")) {
            return new c(path);
        }
        return new a();
    }
}
