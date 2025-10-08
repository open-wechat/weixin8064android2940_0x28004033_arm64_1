package urgen.ur_0025;

import com.tencent.mm.vfs.q7;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007\u00a8\u0006\u0005"}, d2 = {"Lurgen/ur_0025/URS_626A;", "", "()V", "UR_A266", "", "plugin-ting_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class URS_626A {
    public static final URS_626A INSTANCE = new URS_626A();

    private URS_626A() {
    }

    public static final String UR_A266() {
        String strB = q7.b("TingAudioCache");
        o.f(strB, "getMainPath(...)");
        return strB;
    }
}
