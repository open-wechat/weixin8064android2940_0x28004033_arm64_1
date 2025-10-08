package m51;

import com.tencent.mm.plugin.appbrand.page.p5;
import java.lang.ref.WeakReference;
import nt0.k2;

/* loaded from: classes12.dex */
public abstract class a extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public boolean C() {
        return false;
    }

    public final void D(int i16, p5 p5Var) {
        if (p5Var == null) {
            return;
        }
        k2.d().c("AppBrandJsInput@" + i16, true).i("webview_reference", new WeakReference(p5Var));
    }

    public final void E(int i16, String str) {
        k2.d().c("AppBrandJsInput@" + i16, true).k("passing_data", str);
    }

    public final String F(int i16) {
        return k2.d().c("AppBrandJsInput@" + i16, true).f("passing_data", "");
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0161 A[Catch: Exception -> 0x019e, TryCatch #8 {Exception -> 0x019e, blocks: (B:173:0x0159, B:175:0x0161, B:177:0x0167, B:179:0x017e, B:178:0x0173), top: B:220:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0167 A[Catch: Exception -> 0x019e, TryCatch #8 {Exception -> 0x019e, blocks: (B:173:0x0159, B:175:0x0161, B:177:0x0167, B:179:0x017e, B:178:0x0173), top: B:220:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0173 A[Catch: Exception -> 0x019e, TryCatch #8 {Exception -> 0x019e, blocks: (B:173:0x0159, B:175:0x0161, B:177:0x0167, B:179:0x017e, B:178:0x0173), top: B:220:0x0159 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean G(ge1.g r9, org.json.JSONObject r10, com.tencent.mm.plugin.appbrand.page.p5 r11, int r12) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m51.a.G(ge1.g, org.json.JSONObject, com.tencent.mm.plugin.appbrand.page.p5, int):boolean");
    }
}
