package pa1;

import android.text.TextUtils;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.appstorage.w1;
import com.tencent.mm.plugin.appbrand.jsapi.file.h3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;

/* loaded from: classes8.dex */
public class a extends na1.e {
    @Override // na1.a
    public int a() {
        return 9;
    }

    @Override // na1.e
    public String b(lf0.g gVar, na1.d dVar) {
        w1 storageSpaceStatistics;
        t1 fileSystem = dVar.f309527b.getFileSystem();
        if (fileSystem != null && (storageSpaceStatistics = fileSystem.getStorageSpaceStatistics()) != null) {
            m2.j("FileSizeChangeEvent", "[execute] reqArgs:" + gVar, null);
            lf0.g gVarB = gVar.b("info");
            if (gVarB == null) {
                return dVar.c(null);
            }
            String strOptString = gVarB.optString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
            long jOptLong = gVarB.optLong("sizeDiff", -1L);
            String strOptString2 = gVarB.optString("event", "");
            if (TextUtils.isEmpty(strOptString) || jOptLong == -1) {
                return dVar.c(null);
            }
            ((h3) storageSpaceStatistics).g(new File(strOptString).getPath(), jOptLong, strOptString2);
            return dVar.c(null);
        }
        return dVar.b(1);
    }
}
