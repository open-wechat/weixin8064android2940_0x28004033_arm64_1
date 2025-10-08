package qg;

import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.File;
import java.io.FileFilter;

/* loaded from: classes11.dex */
public class b implements FileFilter {

    /* renamed from: a */
    public final /* synthetic */ n f336598a;

    /* renamed from: b */
    public final /* synthetic */ c f336599b;

    public b(c cVar, n nVar) {
        this.f336599b = cVar;
        this.f336598a = nVar;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        String absolutePath = file.getAbsolutePath();
        if (file.exists()) {
            c cVar = this.f336599b;
            if (!m.b(cVar.f336602e, absolutePath, 0) && (absolutePath.endsWith(".so") || absolutePath.endsWith(ShareConstants.ODEX_SUFFIX) || absolutePath.endsWith(".oat") || absolutePath.endsWith(ShareConstants.DEX_SUFFIX))) {
                vi.j.c("Matrix.WarmUpDelegate", "Warming up so %s", absolutePath);
                if (!this.f336598a.a(absolutePath, 0)) {
                    cVar.f336602e.getClass();
                    p pVar = m.f336654h;
                    if (pVar != null) {
                        ((com.tencent.mm.plugin.performance.diagnostic.c) pVar).a(o.WarmUpFailed, absolutePath, 0);
                    }
                }
            }
        }
        return false;
    }
}
