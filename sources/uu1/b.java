package uu1;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.tavkit.component.TAVExporter;
import eo4.e;
import hm0.c;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes10.dex */
public final class b extends c {

    /* renamed from: b, reason: collision with root package name */
    public static final b f375670b = new b();

    /* renamed from: c, reason: collision with root package name */
    public static boolean f375671c = true;

    @Override // hm0.c
    public int c(String key, int i16) {
        o.g(key, "key");
        if (a3.q()) {
            return x8.O(((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).b().d(key), i16);
        }
        String strD = ((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).b().d(key);
        m2.j("MicroMsg.EmojiCapture", "getDynamicConfig, key: %s, value: %s", key, strD);
        if (strD == null) {
            strD = "";
        }
        return x8.O(strD, i16);
    }

    @Override // hm0.c
    public Object d() {
        return new a(0, false, 0, 0, false, 31, null);
    }

    @Override // hm0.c
    public void e() {
        ((a) b()).f375666b = false;
        if (vs4.c.a()) {
            if (a3.q()) {
                ((a) b()).f375666b = j1.u().d().r(y2.USERINFO_EMOJI_SPRING_FESTIVAL_CROP_TYPE_INT, 1) == 0;
            } else {
                a aVar = (a) b();
                y2 y2Var = y2.USERINFO_EMOJI_SPRING_FESTIVAL_CROP_TYPE_INT;
                m2.j("MicroMsg.EmojiCapture", "getInt %s %s", y2Var, 1);
                m2.j("MicroMsg.EmojiCapture", "getConfigStorage, %s %s", y2Var, 1);
                Object objM = j1.u().d().m(y2Var, 1);
                m2.j("MicroMsg.EmojiCapture", "getInt %s %s and get val %s", y2Var, 1, objM);
                aVar.f375666b = (objM == null ? 1 : x8.O(objM.toString(), 1)) == 0;
            }
        }
        if (((a) b()).f375666b) {
            ((a) b()).f375665a = TAVExporter.VIDEO_EXPORT_WIDTH;
        } else {
            ((a) b()).f375665a = 1080;
        }
        m2.j("MicroMsg.EmojiCameraElementConfig", "config resolution:" + ((a) b()).f375665a + ", useCpuCrop:" + ((a) b()).f375666b, null);
    }
}
