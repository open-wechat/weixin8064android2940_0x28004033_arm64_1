package jl5;

import java.io.IOException;

/* loaded from: classes13.dex */
public class b extends IOException {
    public static b a() {
        return new b("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}
