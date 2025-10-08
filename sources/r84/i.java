package r84;

import android.app.Service;
import com.tencent.unit_rc.WeakPtr;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class i extends i84.h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Service context, WeakPtr weakPtr) {
        super(context, g74.a.f236589f, weakPtr);
        o.g(context, "context");
    }

    @Override // i84.h
    public int c() {
        return 4097;
    }

    @Override // i84.h
    public int[] d() {
        Integer[] numArr = {0, 1, 2};
        int[] iArr = new int[3];
        for (int i16 = 0; i16 < 3; i16++) {
            iArr[i16] = numArr[i16].intValue();
        }
        return iArr;
    }
}
