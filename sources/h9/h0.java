package h9;

import java.io.IOException;

/* loaded from: classes6.dex */
public final class h0 extends IOException {
    public h0(Throwable th6) {
        super("Unexpected " + th6.getClass().getSimpleName() + ": " + th6.getMessage(), th6);
    }
}
