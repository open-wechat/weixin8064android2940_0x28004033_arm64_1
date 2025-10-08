package b22;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes2.dex */
public interface p {
    default void a3() {
        if (o1()) {
            p1();
        } else {
            setNormalStyle();
        }
    }

    default boolean o1() {
        return !x8.K0(r1());
    }

    void p1();

    String r1();

    void setNormalStyle();
}
