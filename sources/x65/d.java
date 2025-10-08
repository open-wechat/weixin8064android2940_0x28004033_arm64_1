package x65;

import android.content.Context;
import kotlin.jvm.internal.o;
import qq4.q;

/* loaded from: classes13.dex */
public final class d extends e {

    /* renamed from: q1, reason: collision with root package name */
    public static final int[] f421172q1 = {-855310, -16777216, -707825, -17592, -16535286, -15172610, -7054596, -449092};

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, q presenter) {
        super(context, presenter);
        o.g(context, "context");
        o.g(presenter, "presenter");
    }

    @Override // x65.c
    public int e(int i16) {
        if (i16 < 0 || i16 >= 8) {
            return -65536;
        }
        return f421172q1[i16];
    }
}
