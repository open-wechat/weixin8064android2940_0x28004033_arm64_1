package gd;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;
import zc1.k0;

/* loaded from: classes8.dex */
public class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 100;
    public static final String NAME = "canvasToTempFilePath";

    /* renamed from: g, reason: collision with root package name */
    public static String f237498g = "";

    public static String C() {
        if (f237498g.isEmpty()) {
            f237498g = qy1.d.g().j("clicfg_wagame_disable_canvas_to_temp_file_path_compress_png", "0", true, true);
        }
        return f237498g;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0065 A[Catch: RuntimeException -> 0x001f, OutOfMemoryError -> 0x0022, TryCatch #15 {OutOfMemoryError -> 0x0022, RuntimeException -> 0x001f, blocks: (B:5:0x0015, B:14:0x0037, B:17:0x0041, B:21:0x0065, B:25:0x0079, B:18:0x0048), top: B:186:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096 A[Catch: RuntimeException -> 0x04bb, OutOfMemoryError -> 0x04bf, TRY_ENTER, TRY_LEAVE, TryCatch #14 {OutOfMemoryError -> 0x04bf, RuntimeException -> 0x04bb, blocks: (B:3:0x000d, B:11:0x0026, B:29:0x0096), top: B:167:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.appbrand.jsapi.file.v D(com.tencent.mm.plugin.appbrand.page.p5 r35, org.json.JSONObject r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 1328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gd.g.D(com.tencent.mm.plugin.appbrand.page.p5, org.json.JSONObject, boolean):com.tencent.mm.plugin.appbrand.jsapi.file.v");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        k0.a().postToWorker(new f(this, (t8) lVar, i16, jSONObject));
    }
}
