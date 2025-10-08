package qg;

import android.system.ErrnoException;
import android.system.Os;
import android.system.StructStat;
import java.io.File;
import java.io.FileFilter;

/* loaded from: classes10.dex */
public class g implements FileFilter {

    /* renamed from: a */
    public final /* synthetic */ long[] f336633a;

    public g(h hVar, long[] jArr) {
        this.f336633a = jArr;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) throws ErrnoException {
        try {
            StructStat structStatLstat = Os.lstat(file.getAbsolutePath());
            long[] jArr = this.f336633a;
            jArr[0] = jArr[0] + 1;
            jArr[1] = jArr[1] + (structStatLstat.st_blocks * structStatLstat.st_blksize);
        } catch (ErrnoException e16) {
            vi.j.d("Matrix.WarmUpDelegate", e16, "", new Object[0]);
        }
        return false;
    }
}
