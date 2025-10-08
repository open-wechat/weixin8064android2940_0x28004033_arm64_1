package jk5;

import java.util.concurrent.ConcurrentMap;

/* loaded from: classes14.dex */
public class r extends q implements v {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u uVar, ConcurrentMap concurrentMap, di5.l lVar) {
        super(uVar, concurrentMap, lVar);
        if (uVar == null) {
            a(0);
            throw null;
        }
        if (concurrentMap == null) {
            a(1);
            throw null;
        }
        if (lVar != null) {
        } else {
            a(2);
            throw null;
        }
    }

    public static /* synthetic */ void a(int i16) {
        String str = i16 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i16 != 3 ? 3 : 2];
        if (i16 == 1) {
            objArr[0] = "map";
        } else if (i16 == 2) {
            objArr[0] = "compute";
        } else if (i16 != 3) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
        }
        if (i16 != 3) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
        } else {
            objArr[1] = "invoke";
        }
        if (i16 != 3) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i16 == 3) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // jk5.q, di5.l
    public Object invoke(Object obj) throws Throwable {
        Object objInvoke = super.invoke(obj);
        if (objInvoke != null) {
            return objInvoke;
        }
        a(3);
        throw null;
    }
}
