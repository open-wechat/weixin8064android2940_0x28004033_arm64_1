package q4;

import android.util.Pair;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class l extends ArrayList {

    /* renamed from: d, reason: collision with root package name */
    public final Class f332910d;

    /* renamed from: e, reason: collision with root package name */
    public final Class f332911e;

    public l(Class cls, Class cls2) {
        this.f332910d = cls;
        this.f332911e = cls2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q d() {
        int size = size();
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.f332910d, size);
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) this.f332911e, size);
        for (int i16 = 0; i16 < size; i16++) {
            objArr[i16] = ((Pair) get(i16)).first;
            objArr2[i16] = ((Pair) get(i16)).second;
        }
        return new q(objArr, objArr2);
    }
}
