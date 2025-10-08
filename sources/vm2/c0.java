package vm2;

import android.util.Base64;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;
import rg0.j1;
import wq4.bx3;

/* loaded from: classes2.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final c0 f384644d = new c0();

    public c0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        d0 d0Var = h0.f384652i;
        bx3 bx3Var = new bx3();
        try {
            Result.Companion companion = Result.INSTANCE;
            a20 a20Var = a20.f118939a;
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("PostLinkVideoPageLiteapp");
            if (strD == null) {
                strD = "";
            }
            m2.j("FinderConfig", "FINDER_POST_LINK_VIDEO_PAGE_LITEAPP PostLinkVideoPageLiteapp: dynamic config chars = ".concat(strD), null);
            byte[] bArrDecode = Base64.decode(strD, 0);
            kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
            JSONObject jSONObject = new JSONObject(new String(bArrDecode, wk5.c.f393260a));
            bx3Var.f395971d = jSONObject.optString("appId");
            bx3Var.f395972e = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
            bx3Var.f395973f = jSONObject.optString("query");
            Result.m311constructorimpl(bx3Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        m2.j("FinderTencentVideoWidget", "appId:" + bx3Var.f395971d + " path:" + bx3Var.f395972e + " query:" + bx3Var.f395973f, null);
        return bx3Var;
    }
}
