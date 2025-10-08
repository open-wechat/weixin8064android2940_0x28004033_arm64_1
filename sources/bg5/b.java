package bg5;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes6.dex */
public class b implements FilenameFilter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15738a;

    public b(String str) {
        this.f15738a = str;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return (str.startsWith("java_") || str.startsWith("NativeCrash_")) && str.contains(this.f15738a.replace(':', '_')) && (str.contains("xweb_sandbox_crash") || str.contains("xweb_gpu_crash") || str.contains("xweb_render_crash"));
    }
}
