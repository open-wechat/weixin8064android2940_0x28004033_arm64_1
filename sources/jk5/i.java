package jk5;

import java.util.concurrent.ConcurrentMap;

/* loaded from: classes14.dex */
public abstract class i extends q {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(u uVar, ConcurrentMap concurrentMap, d dVar) {
        super(uVar, concurrentMap, new h());
        if (uVar == null) {
            a(0);
            throw null;
        }
        if (concurrentMap != null) {
        } else {
            a(1);
            throw null;
        }
    }

    public static /* synthetic */ void a(int i16) {
        Object[] objArr = new Object[3];
        if (i16 == 1) {
            objArr[0] = "map";
        } else if (i16 != 2) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = "computation";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
        if (i16 != 2) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "computeIfAbsent";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }
}
