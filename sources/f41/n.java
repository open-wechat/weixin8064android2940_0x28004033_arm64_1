package f41;

/* loaded from: classes5.dex */
public final class n {
    public n(kotlin.jvm.internal.i iVar) {
    }

    public final int a(char c16) {
        if ('0' <= c16 && c16 < ':') {
            return c16 - '0';
        }
        char c17 = 'A';
        if (!('A' <= c16 && c16 < 'G')) {
            c17 = 'a';
            if (!('a' <= c16 && c16 < 'g')) {
                throw new IllegalArgumentException("invalid hex char '" + c16 + '\'');
            }
        }
        return (c16 - c17) + 10;
    }
}
