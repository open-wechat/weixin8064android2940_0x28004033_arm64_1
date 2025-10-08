package bl0;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.jvm.internal.o;
import oh5.h0;
import ph5.n0;
import wk5.i0;

/* loaded from: classes8.dex */
public abstract class b {
    public static final String a(Object target, String rootPath, String frameSetName) {
        o.g(target, "target");
        o.g(rootPath, "rootPath");
        o.g(frameSetName, "frameSetName");
        return a.a(b(target, rootPath), frameSetName);
    }

    public static final String b(Object target, String path) {
        o.g(target, "target");
        o.g(path, "path");
        int iHashCode = (target.hashCode() + path.hashCode()) / 2;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i0.r(path, "-", "_", false));
        sb6.append('_');
        wk5.a.a(16);
        sb6.append(h0.b(iHashCode & KeyboardMap.kValueMask, 16));
        return sb6.toString();
    }

    public static final String c(String bizName) {
        o.g(bizName, "bizName");
        String str = (String) n0.X(wk5.n0.b0(bizName, new String[]{"-"}, false, 0, 6, null));
        return str == null ? bizName : str;
    }
}
