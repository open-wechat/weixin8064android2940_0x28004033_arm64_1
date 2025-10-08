package mx3;

import android.text.TextUtils;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.plugin.sns.storage.v2;
import com.tencent.mm.plugin.sns.storage.w2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.ua;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import wq4.ba3;

/* loaded from: classes4.dex */
public class p1 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f307627d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f307628e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q1 f307629f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f307630g;

    public p1(String str, int i16, q1 q1Var, String str2) {
        this.f307627d = str;
        this.f307628e = i16;
        this.f307629f = q1Var;
        this.f307630g = str2;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr$3");
        q1 q1Var = this.f307629f;
        String str3 = this.f307627d;
        if (i16 != 0 || i17 != 0) {
            m2.e("OpenCanvasMgr", "cgi fail pageid %s,preLoad %d, errType %d,errCode %d", str3, Integer.valueOf(this.f307628e), Integer.valueOf(i16), Integer.valueOf(i17));
            if (q1Var != null) {
                ((ua) q1Var).a(false, "");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr$3");
            return 0;
        }
        String strI = ((ba3) oVar.f66621b.f66604a).f395388d.i();
        m2.j("OpenCanvasMgr", "getCanvasInfo pageid %s ,xml %s", str3, strI);
        if (q1Var != null) {
            ((ua) q1Var).a(true, strI);
        }
        if (!TextUtils.isEmpty(strI)) {
            s1 s1VarB = s1.b();
            s1VarB.getClass();
            SnsMethodCalculate.markStartTimeMs("addUxCache", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
            if (!TextUtils.isEmpty(strI) && !TextUtils.isEmpty(str3)) {
                String str4 = this.f307630g;
                if (x8.K0(str4)) {
                    str2 = str3;
                } else {
                    str2 = str3 + str4;
                }
                ((HashMap) s1VarB.f307642e).put(str2, strI);
                v2 v2Var = new v2();
                v2Var.field_canvasId = str3;
                v2Var.field_canvasXml = strI;
                v2Var.field_canvasExt = str4;
                w2 w2Var = s1VarB.f307641d;
                w2Var.getClass();
                SnsMethodCalculate.markStartTimeMs("insertOrUpdate", "com.tencent.mm.plugin.sns.storage.UxCanvasInfoStorage");
                if (x8.K0(v2Var.field_canvasXml)) {
                    SnsMethodCalculate.markEndTimeMs("insertOrUpdate", "com.tencent.mm.plugin.sns.storage.UxCanvasInfoStorage");
                } else {
                    v2Var.field_createTime = System.currentTimeMillis();
                    if (!w2Var.insert(v2Var)) {
                        w2Var.update(v2Var, new String[0]);
                    }
                    SnsMethodCalculate.markEndTimeMs("insertOrUpdate", "com.tencent.mm.plugin.sns.storage.UxCanvasInfoStorage");
                }
            }
            SnsMethodCalculate.markEndTimeMs("addUxCache", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr$3");
        return 0;
    }
}
