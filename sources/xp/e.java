package xp;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.emoji.decode.MMGIFJNIFactory;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.io.IOException;
import kotlin.jvm.internal.o;
import nt1.z;
import qt1.s;
import qt1.u;

/* loaded from: classes10.dex */
public final class e {
    public e(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(EmojiInfo emojiInfo) {
        Bitmap frame;
        byte[] bArrFa;
        o.g(emojiInfo, "emojiInfo");
        m2.j("MicroMsg.EmojiCoverFetcher", "createThumb: " + emojiInfo.getMd5(), null);
        MMGIFJNIFactory.Companion companion = MMGIFJNIFactory.INSTANCE;
        rp.d decoder = companion.getDecoder(emojiInfo);
        if (!companion.isValid(decoder)) {
            m2.s("MicroMsg.EmojiCoverFetcher", "createThumb: invalid decoder", null);
            decoder.destroy();
            return false;
        }
        if ((decoder instanceof rp.h) && decoder.d() == 1) {
            decoder.destroy();
            byte[] bArrZ = ((gz.g) ((s) n0.c(s.class))).fa().z(emojiInfo);
            frame = (bArrZ == null || (bArrFa = ((z) ((u) n0.c(u.class))).Fa(bArrZ, 6)) == null) ? null : x.C(bArrFa);
        } else {
            decoder.c();
            frame = decoder.getFrame();
            decoder.destroy();
        }
        if (frame == null) {
            m2.e("MicroMsg.EmojiCoverFetcher", "bitmap is null", null);
            return false;
        }
        try {
            x.z0(frame, 100, Bitmap.CompressFormat.PNG, emojiInfo.i0(), false);
            if ((frame.getWidth() > 120 || frame.getHeight() > 120) && (frame = x.N(frame, 120, 120, false, true)) == null) {
                return false;
            }
            vp.c.f385283a.b(emojiInfo.getMd5(), frame);
            return true;
        } catch (IOException e16) {
            m2.n("MicroMsg.EmojiCoverFetcher", e16, "saveBitmapToImage failed", new Object[0]);
            return false;
        }
    }
}
