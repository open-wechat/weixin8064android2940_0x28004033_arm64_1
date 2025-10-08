package db5;

import java.util.List;

/* loaded from: classes14.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ r f209882a = new r();

    /* renamed from: b, reason: collision with root package name */
    public static final List f209883b = ph5.c0.i(1, 2, 4, 8, 16, 32);

    public final String a(int i16) {
        return i16 != 1 ? i16 != 2 ? i16 != 4 ? i16 != 8 ? i16 != 16 ? i16 != 32 ? "UNKNOWN" : "ROLLBACK" : "FLING" : "GESTURE" : "LOCATE" : "OFFSET" : "SCALE";
    }
}
