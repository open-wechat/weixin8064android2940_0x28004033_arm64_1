package ec4;

import android.graphics.Bitmap;
import android.util.Size;
import bv4.n0;
import com.tencent.mm.emoji.decode.MMGIFJNIFactory;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.xeffect.effect.IStickerDecoder;
import cu1.h;
import gz.g;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import qt1.s;

/* loaded from: classes10.dex */
public final class c implements IStickerDecoder {

    /* renamed from: a, reason: collision with root package name */
    public final rp.d f220459a;

    public c(String value) {
        o.g(value, "value");
        new EmojiInfo();
        this.f220459a = new rp.b();
        try {
            EmojiInfo emojiInfoN = ((h) ((g) ((s) n0.c(s.class))).aa()).N(new JSONObject(value).optString("emoji_md5"));
            o.f(emojiInfoN, "getEmojiInfoFromMD5(...)");
            this.f220459a = MMGIFJNIFactory.INSTANCE.getDecoder(emojiInfoN);
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public void destroy() {
        this.f220459a.destroy();
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public long duration() {
        return 1073741824L;
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public Bitmap getFrame() {
        rp.d dVar = this.f220459a;
        dVar.c();
        return dVar.getFrame();
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public void seekTo(long j16) {
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public Size size() {
        rp.d dVar = this.f220459a;
        return new Size(dVar.e(), dVar.b());
    }
}
