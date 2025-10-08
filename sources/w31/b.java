package w31;

/* loaded from: classes.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final c a(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -987485392:
                    if (str.equals("province")) {
                        return c.f388742f;
                    }
                    break;
                case -934795532:
                    if (str.equals("region")) {
                        return c.f388744h;
                    }
                    break;
                case 3053931:
                    if (str.equals("city")) {
                        return c.f388743g;
                    }
                    break;
                case 649134203:
                    if (str.equals("sub-district")) {
                        return c.f388745i;
                    }
                    break;
            }
        }
        return null;
    }
}
