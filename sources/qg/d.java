package qg;

import android.system.Os;
import android.system.StructStat;
import android.util.Pair;
import java.io.File;
import java.io.FileFilter;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class d implements FileFilter {

    /* renamed from: a */
    public final /* synthetic */ HashMap f336618a;

    public d(e eVar, HashMap map) {
        this.f336618a = map;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        HashMap map = this.f336618a;
        try {
            String name = file.getName();
            String absolutePath = file.getAbsolutePath();
            if (!name.contains("_malformed_") && !name.contains("_temp_")) {
                StructStat structStatLstat = Os.lstat(absolutePath);
                long jMax = Math.max(structStatLstat.st_atime, structStatLstat.st_mtime) * 1000;
                vi.j.c("Matrix.WarmUpDelegate", "File(%s) last access time %s", absolutePath, Long.valueOf(jMax));
                if (System.currentTimeMillis() - jMax > 259200000) {
                    file.delete();
                    vi.j.c("Matrix.WarmUpDelegate", "Delete long time no access file(%s)", absolutePath);
                } else if (jMax < System.currentTimeMillis()) {
                    int iLastIndexOf = name.lastIndexOf(46);
                    if (iLastIndexOf == -1) {
                        return false;
                    }
                    String strSubstring = name.substring(0, iLastIndexOf);
                    if (name.endsWith(".hash")) {
                        return false;
                    }
                    Pair pair = (Pair) map.get(strSubstring);
                    if (pair == null) {
                        map.put(strSubstring, new Pair(file, Long.valueOf(jMax)));
                    } else if (jMax > ((Long) pair.second).longValue()) {
                        if (System.currentTimeMillis() - ((Long) pair.second).longValue() >= 172800000) {
                            ((File) pair.first).delete();
                            vi.j.c("Matrix.WarmUpDelegate", "Delete file(%s) cause %s is newer(%s vs %s).", ((File) pair.first).getName(), name, pair.second, Long.valueOf(jMax));
                        }
                        map.put(strSubstring, new Pair(file, Long.valueOf(jMax)));
                    } else if (System.currentTimeMillis() - jMax >= 172800000) {
                        file.delete();
                        vi.j.c("Matrix.WarmUpDelegate", "Delete file(%s) cause %s is newer(%s vs %s).", name, ((File) pair.first).getName(), Long.valueOf(jMax), pair.second);
                    }
                } else if (jMax - System.currentTimeMillis() >= 604800000) {
                    file.delete();
                    vi.j.c("Matrix.WarmUpDelegate", "Delete future file(%s)", absolutePath);
                }
            } else if (System.currentTimeMillis() - file.lastModified() >= 172800000) {
                vi.j.c("Matrix.WarmUpDelegate", "Delete malformed and temp file %s", absolutePath);
                file.delete();
            }
        } catch (Throwable th6) {
            vi.j.d("Matrix.WarmUpDelegate", th6, "", new Object[0]);
        }
        return false;
    }
}
