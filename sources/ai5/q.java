package ai5;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import ph5.n0;

/* loaded from: classes6.dex */
public abstract class q extends p {
    public static File d(File file, File target, boolean z16, int i16, int i17, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        if ((i17 & 4) != 0) {
            i16 = 8192;
        }
        kotlin.jvm.internal.o.g(file, "<this>");
        kotlin.jvm.internal.o.g(target, "target");
        if (!file.exists()) {
            throw new t(file, null, "The source file doesn't exist.", 2, null);
        }
        if (target.exists()) {
            if (!z16) {
                throw new c(file, target, "The destination file already exists.");
            }
            if (!target.delete()) {
                throw new c(file, target, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (!file.isDirectory()) {
            File parentFile = target.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(target);
                try {
                    a.a(fileInputStream, fileOutputStream, i16);
                    b.a(fileOutputStream, null);
                    b.a(fileInputStream, null);
                } finally {
                }
            } finally {
            }
        } else if (!target.mkdirs()) {
            throw new e(file, target, "Failed to create target directory.");
        }
        return target;
    }

    public static final boolean e(File file) {
        kotlin.jvm.internal.o.g(file, "<this>");
        j jVar = new j(new l(file, m.f3723e));
        while (true) {
            boolean z16 = true;
            while (jVar.hasNext()) {
                File file2 = (File) jVar.next();
                if (!file2.delete() && file2.exists()) {
                    z16 = false;
                } else {
                    if (z16) {
                        break;
                    }
                    z16 = false;
                }
            }
            return z16;
        }
    }

    public static final d f(d dVar) {
        File file = dVar.f3704a;
        List<File> list = dVar.f3705b;
        ArrayList arrayList = new ArrayList(list.size());
        for (File file2 : list) {
            String name = file2.getName();
            if (!kotlin.jvm.internal.o.b(name, ".")) {
                if (!kotlin.jvm.internal.o.b(name, "..")) {
                    arrayList.add(file2);
                } else if (arrayList.isEmpty() || kotlin.jvm.internal.o.b(((File) n0.g0(arrayList)).getName(), "..")) {
                    arrayList.add(file2);
                } else {
                    arrayList.remove(arrayList.size() - 1);
                }
            }
        }
        return new d(file, arrayList);
    }

    public static final File g(File file, String relative) {
        File file2;
        kotlin.jvm.internal.o.g(file, "<this>");
        kotlin.jvm.internal.o.g(relative, "relative");
        File file3 = new File(relative);
        String path = file3.getPath();
        kotlin.jvm.internal.o.f(path, "getPath(...)");
        if (n.a(path) > 0) {
            return file3;
        }
        String string = file.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        if ((string.length() == 0) || wk5.n0.B(string, File.separatorChar, false, 2, null)) {
            file2 = new File(string + file3);
        } else {
            file2 = new File(string + File.separatorChar + file3);
        }
        return file2;
    }

    public static final String h(File file, File base) throws IOException {
        String string;
        kotlin.jvm.internal.o.g(file, "<this>");
        kotlin.jvm.internal.o.g(base, "base");
        d dVarF = f(n.b(file));
        d dVarF2 = f(n.b(base));
        if (kotlin.jvm.internal.o.b(dVarF.f3704a, dVarF2.f3704a)) {
            List list = dVarF2.f3705b;
            int size = list.size();
            List list2 = dVarF.f3705b;
            int size2 = list2.size();
            int iMin = Math.min(size2, size);
            int i16 = 0;
            while (i16 < iMin && kotlin.jvm.internal.o.b(list2.get(i16), list.get(i16))) {
                i16++;
            }
            StringBuilder sb6 = new StringBuilder();
            int i17 = size - 1;
            if (i16 <= i17) {
                while (!kotlin.jvm.internal.o.b(((File) list.get(i17)).getName(), "..")) {
                    sb6.append("..");
                    if (i17 != i16) {
                        sb6.append(File.separatorChar);
                    }
                    if (i17 != i16) {
                        i17--;
                    }
                }
                string = null;
            }
            if (i16 < size2) {
                if (i16 < size) {
                    sb6.append(File.separatorChar);
                }
                List listP = n0.P(list2, i16);
                String separator = File.separator;
                kotlin.jvm.internal.o.f(separator, "separator");
                n0.d0(listP, sb6, separator, null, null, 0, null, null, 124, null);
            }
            string = sb6.toString();
        } else {
            string = null;
        }
        if (string != null) {
            return string;
        }
        throw new IllegalArgumentException("this and base files have different roots: " + file + " and " + base + '.');
    }
}
