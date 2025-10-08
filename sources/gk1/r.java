package gk1;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import rd5.t0;

@cv4.b
/* loaded from: classes.dex */
public final class r extends bv4.w implements rl.m {

    /* renamed from: d, reason: collision with root package name */
    public static final String f247881d = q7.b("biz_draft");

    public final boolean aa(String str) {
        return (str.length() == 0) || ym5.l.d("personalCenter", str);
    }

    public boolean da(int i16, String sceneSubPath) {
        kotlin.jvm.internal.o.g(sceneSubPath, "sceneSubPath");
        if (aa(sceneSubPath)) {
            return fa().contains(i16 == 1 ? "article_draft_key" : "picture_draft_key");
        }
        String strGa = ga(i16, sceneSubPath);
        z7 z7VarA = z7.a(strGa);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            z7 z7VarA2 = z7.a(strGa.concat("/LocalDraft"));
            String str2 = z7VarA2.f199965f;
            if (str2 != null) {
                String strK2 = e8.k(str2, false, false);
                if (!str2.equals(strK2)) {
                    z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                }
            }
            z2 z2VarO2 = b3Var.o(z7VarA2, null);
            if (!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b)) {
                return true;
            }
        }
        return false;
    }

    public final r4 fa() {
        r4 r4VarH = r4.H(rg0.m.i() + "_personal_center_draft_mmkv_name");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return r4VarH;
    }

    public final String ga(int i16, String str) {
        byte[] bytes = str.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strA = com.tencent.mm.sdk.platformtools.z2.a(Base64.encodeToString(bytes, 10));
        m2.j("BizPersonalDraftFeatureService", "scenePath is " + strA, null);
        return f247881d + '/' + (i16 == 1 ? "Article" : "Picture") + '/' + strA;
    }

    public void ma(int i16, String sceneSubPath, di5.l draftDataCallback) {
        kotlin.jvm.internal.o.g(sceneSubPath, "sceneSubPath");
        kotlin.jvm.internal.o.g(draftDataCallback, "draftDataCallback");
        m2.j("BizPersonalDraftFeatureService", "read draft draftType: " + i16 + ", scene: " + sceneSubPath, null);
        if (!aa(sceneSubPath)) {
            ((t0) t0.f344539d).h(new p(ga(i16, sceneSubPath), draftDataCallback), "BizPersonalDraftFile");
        } else {
            String strT = fa().t(i16 == 1 ? "article_draft_key" : "picture_draft_key", "");
            kotlin.jvm.internal.o.f(strT, "decodeString(...)");
            draftDataCallback.invoke(strT);
        }
    }
}
