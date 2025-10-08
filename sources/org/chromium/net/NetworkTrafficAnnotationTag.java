package org.chromium.net;

import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public class NetworkTrafficAnnotationTag {
    private final int mHashCode;
    public static final NetworkTrafficAnnotationTag NO_TRAFFIC_ANNOTATION_YET = createComplete("undefined", "Nothing here yet.");
    public static final NetworkTrafficAnnotationTag MISSING_TRAFFIC_ANNOTATION = createComplete("undefined", "Function called without traffic annotation.");
    public static final NetworkTrafficAnnotationTag TRAFFIC_ANNOTATION_FOR_TESTS = createComplete("test", "Traffic annotation for unit, browser and other tests");

    private NetworkTrafficAnnotationTag(String str) {
        this.mHashCode = iterativeHash(str);
    }

    public static NetworkTrafficAnnotationTag createComplete(String str, String str2) {
        return new NetworkTrafficAnnotationTag(str);
    }

    public static int iterativeHash(String str) {
        long j16 = 0;
        for (int i16 = 0; i16 < str.getBytes(StandardCharsets.UTF_8).length; i16++) {
            j16 = ((j16 * 31) + r7[i16]) % 138003713;
        }
        return (int) j16;
    }

    public int getHashCode() {
        return this.mHashCode;
    }
}
