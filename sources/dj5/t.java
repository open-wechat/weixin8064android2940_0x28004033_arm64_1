package dj5;

/* loaded from: classes14.dex */
public abstract class t {
    public static /* synthetic */ void a(int i16) {
        String str = (i16 == 4 || i16 == 5 || i16 == 6 || i16 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 4 || i16 == 5 || i16 == 6 || i16 == 7) ? 2 : 3];
        switch (i16) {
            case 1:
                objArr[0] = "valueParameters";
                break;
            case 2:
                objArr[0] = "typeParameters";
                break;
            case 3:
                objArr[0] = "signatureErrors";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                break;
            default:
                objArr[0] = "returnType";
                break;
        }
        if (i16 == 4) {
            objArr[1] = "getReturnType";
        } else if (i16 == 5) {
            objArr[1] = "getValueParameters";
        } else if (i16 == 6) {
            objArr[1] = "getTypeParameters";
        } else if (i16 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
        } else {
            objArr[1] = "getErrors";
        }
        if (i16 != 4 && i16 != 5 && i16 != 6 && i16 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i16 != 4 && i16 != 5 && i16 != 6 && i16 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }
}
