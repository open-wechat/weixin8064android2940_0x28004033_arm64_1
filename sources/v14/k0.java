package v14;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import hu0.x1;
import java.security.NoSuchAlgorithmException;
import wq4.x16;

/* loaded from: classes4.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final k0 f377867a = new k0();

    public final String a(int i16, String str) {
        String strB;
        if (str == null) {
            strB = "story_local_video_" + i16;
        } else {
            strB = x1.b("storyvideo", i16, "story", str);
        }
        if (x8.K0(strB)) {
            return null;
        }
        return strB;
    }

    public final e24.o b(z14.h videoItem) {
        kotlin.jvm.internal.o.g(videoItem, "videoItem");
        boolean zA = videoItem.a();
        long j16 = videoItem.f441076b;
        if (zA) {
            e24.o oVar = new e24.o();
            oVar.field_storyId = j16;
            oVar.field_url = "";
            oVar.field_cacheSize = 0;
            oVar.field_totalSize = 0;
            oVar.field_filePath = "";
            return oVar;
        }
        String strC = c(videoItem.f441080f, videoItem.f441078d);
        String str = strC != null ? strC : "";
        if (!(str.length() == 0)) {
            String strS = w6.s(str);
            w6.v(strS);
            w6.u(strS);
        }
        v vVar = w.f377876t;
        e24.p pVarK = vVar.k();
        e24.o oVar2 = null;
        if (j16 == 0) {
            StringBuilder sb6 = new StringBuilder("Test get mediaId error ");
            sb6.append(j16);
            sb6.append(' ');
            boolean z16 = x8.f182599a;
            sb6.append(new c4());
            m2.j(e24.p.f218072f, sb6.toString(), null);
        } else {
            Cursor cursorJ = pVarK.f218073d.j("select * from StoryVideoCacheInfo  where storyId = '" + j16 + "' ", null);
            if (cursorJ != null) {
                if (cursorJ.moveToFirst()) {
                    e24.o oVar3 = new e24.o();
                    oVar3.convertFrom(cursorJ);
                    oVar2 = oVar3;
                }
                cursorJ.close();
            }
        }
        if (oVar2 == null) {
            oVar2 = new e24.o();
            oVar2.field_storyId = j16;
            oVar2.field_url = videoItem.f441080f.f413919f;
            oVar2.field_cacheSize = 0;
            oVar2.field_totalSize = 0;
            oVar2.field_filePath = strC;
            vVar.k().insert(oVar2);
        }
        String str2 = oVar2.field_filePath;
        if (str2 == null || str2.length() == 0) {
            oVar2.field_filePath = strC;
        }
        return oVar2;
    }

    public final String c(x16 x16Var, String str) throws NoSuchAlgorithmException {
        if (x16Var == null) {
            return null;
        }
        c0 c0Var = c0.f377846a;
        String str2 = x16Var.f413919f;
        String strI = "";
        if (str2 != null) {
            String strConcat = c0Var.a(str).concat("video/");
            byte[] bytes = str2.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            String strG = rj.k.g(bytes);
            if (strG != null) {
                strI = w6.i(strConcat + strG + ".v", true);
                kotlin.jvm.internal.o.d(strI);
            }
        }
        m2.j("MicroMsg.StoryVideoLogic", "get story video path %s", strI);
        return strI;
    }

    public final String d(x16 x16Var) {
        if (x16Var == null) {
            return null;
        }
        String str = x16Var.f413917d;
        if (str == null) {
            return "";
        }
        String strI = w6.i(w.f377876t.b() + str + ".v", true);
        kotlin.jvm.internal.o.d(strI);
        return strI.concat(".u");
    }
}
