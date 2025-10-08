package cx4;

import com.tencent.mm.repairer.config.chatting.RepairerConfigDiffImg;
import com.tencent.mm.repairer.config.chatting.RepairerConfigDiffVideo;
import java.util.Set;
import kotlin.jvm.internal.o;
import ph5.p1;
import qy1.d;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final Set f206760b;

    /* renamed from: a, reason: collision with root package name */
    public final Set f206761a;

    static {
        Set setC = p1.c(486539313, 318767153, 39, 23, 13, 33);
        if (d.g().c(new RepairerConfigDiffVideo()) == 0) {
            setC.add(43);
        }
        if (d.g().c(new RepairerConfigDiffImg()) == 0) {
            setC.add(3);
        }
        f206760b = setC;
    }

    public a(Set noCompareSet) {
        o.g(noCompareSet, "noCompareSet");
        this.f206761a = noCompareSet;
    }

    public String toString() {
        return this.f206761a.toString();
    }
}
