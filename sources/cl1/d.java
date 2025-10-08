package cl1;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f24619d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m mVar) {
        super(0);
        this.f24619d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        m mVar = this.f24619d;
        int iA = mVar.a();
        Context context = mVar.f24632a;
        int dimension = (int) context.getResources().getDimension(R.dimen.f36543dn);
        int dimension2 = (int) context.getResources().getDimension(R.dimen.f36550dv);
        int i16 = iA / dimension;
        if (i16 > 5) {
            i16 = 5;
        }
        while (true) {
            if (i16 > 1) {
                int i17 = i16 - 1;
                if (((iA - (i16 * dimension)) - (dimension2 * 2)) / i17 >= 8) {
                    break;
                }
                i16 = i17;
            } else if (i16 < 1) {
                i16 = 1;
            }
        }
        return Integer.valueOf(i16);
    }
}
