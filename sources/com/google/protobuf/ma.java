package com.google.protobuf;

/* loaded from: classes11.dex */
public abstract class ma {
    public static String a(y yVar) {
        return b(new ja(yVar));
    }

    public static String b(la laVar) {
        StringBuilder sb6 = new StringBuilder(laVar.size());
        for (int i16 = 0; i16 < laVar.size(); i16++) {
            byte bA = laVar.a(i16);
            if (bA == 34) {
                sb6.append("\\\"");
            } else if (bA == 39) {
                sb6.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb6.append("\\a");
                        break;
                    case 8:
                        sb6.append("\\b");
                        break;
                    case 9:
                        sb6.append("\\t");
                        break;
                    case 10:
                        sb6.append("\\n");
                        break;
                    case 11:
                        sb6.append("\\v");
                        break;
                    case 12:
                        sb6.append("\\f");
                        break;
                    case 13:
                        sb6.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb6.append('\\');
                            sb6.append((char) (((bA >>> 6) & 3) + 48));
                            sb6.append((char) (((bA >>> 3) & 7) + 48));
                            sb6.append((char) ((bA & 7) + 48));
                            break;
                        } else {
                            sb6.append((char) bA);
                            break;
                        }
                }
            } else {
                sb6.append("\\\\");
            }
        }
        return sb6.toString();
    }
}
