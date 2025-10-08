package bl0;

import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes4.dex */
public abstract class a {
    public static final String a(String frameSetRootId, String frameSetName) {
        o.g(frameSetRootId, "frameSetRootId");
        o.g(frameSetName, "frameSetName");
        return frameSetRootId + '-' + frameSetName;
    }

    public static final String b(String frameSetId) {
        o.g(frameSetId, "frameSetId");
        return n0.l0(frameSetId, "-", frameSetId);
    }
}
