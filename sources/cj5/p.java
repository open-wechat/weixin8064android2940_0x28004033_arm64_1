package cj5;

/* loaded from: classes14.dex */
public abstract class p {
    public static /* synthetic */ void a(int i16) {
        Object[] objArr = new Object[3];
        if (i16 == 1 || i16 == 2) {
            objArr[0] = "companionObject";
        } else if (i16 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i16 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i16 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i16 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }
}
