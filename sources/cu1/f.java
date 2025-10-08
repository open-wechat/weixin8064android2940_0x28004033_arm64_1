package cu1;

import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes10.dex */
public abstract class f {

    /* renamed from: a */
    public static final /* synthetic */ int f206118a = 0;

    static {
        wu0.f fVar = new wu0.f();
        fVar.f417280a = true;
        fVar.f417288i = 1;
        fVar.f417298s = false;
        fVar.a();
    }

    public static wu0.g a(String str, String str2, int i16, Object... objArr) {
        if (x8.K0(str2)) {
            m2.s("MicroMsg.emoji.EmojiImageLoaderManager", "get emoji loader options failed. path is null.", null);
            return null;
        }
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417285f = str2;
        fVar.f417290k = i16;
        fVar.f417289j = i16;
        fVar.f417304y = objArr;
        return fVar.a();
    }

    public static wu0.g b(String str, String str2) {
        Object[] objArr = new Object[0];
        String strO = EmojiLogic.o(ru1.m.g(), str, str2);
        if (x8.K0(strO)) {
            m2.s("MicroMsg.emoji.EmojiImageLoaderManager", "get emoji loader options failed. path is null.", null);
            return null;
        }
        wu0.f fVar = new wu0.f();
        fVar.f417280a = true;
        fVar.f417281b = true;
        fVar.f417285f = strO;
        fVar.f417304y = objArr;
        return fVar.a();
    }

    public static wu0.g c(String str, String str2, boolean z16, Object... objArr) {
        String strE = j1.u().e();
        String strO = EmojiLogic.o(ru1.m.g(), str, str2);
        if (x8.K0(strO)) {
            m2.s("MicroMsg.emoji.EmojiImageLoaderManager", "get emoji loader options failed. path is null.", null);
            return null;
        }
        wu0.f fVar = new wu0.f();
        fVar.f417280a = true;
        fVar.f417281b = true;
        fVar.f417285f = strO;
        fVar.f417286g = strE;
        fVar.f417304y = objArr;
        return fVar.a();
    }
}
