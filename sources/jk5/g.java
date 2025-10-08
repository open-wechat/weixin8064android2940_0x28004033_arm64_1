package jk5;

import java.util.concurrent.ConcurrentMap;

/* loaded from: classes14.dex */
public class g extends i implements a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(u uVar, ConcurrentMap concurrentMap, d dVar) {
        super(uVar, concurrentMap, null);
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
        String str = i16 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i16 != 3 ? 3 : 2];
        if (i16 == 1) {
            objArr[0] = "map";
        } else if (i16 == 2) {
            objArr[0] = "computation";
        } else if (i16 != 3) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
        }
        if (i16 != 3) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
        } else {
            objArr[1] = "computeIfAbsent";
        }
        if (i16 == 2) {
            objArr[2] = "computeIfAbsent";
        } else if (i16 != 3) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i16 == 3) {
            throw new IllegalStateException(str2);
        }
    }

    public Object g(Object obj, di5.a aVar) throws Throwable {
        if (aVar == null) {
            a(2);
            throw null;
        }
        if (aVar == null) {
            i.a(2);
            throw null;
        }
        Object objInvoke = invoke(new l(obj, aVar));
        if (objInvoke != null) {
            return objInvoke;
        }
        a(3);
        throw null;
    }
}
