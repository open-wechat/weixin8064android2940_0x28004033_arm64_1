package u75;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m1 implements pp4.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f371049a;

    public m1(Context context) {
        this.f371049a = context;
    }

    @Override // pp4.b0
    public final void onRequestPermissionsResult(int i16, String[] strArr, int[] grantResults) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        if (!(!(grantResults.length == 0)) || grantResults[0] == 0) {
            return;
        }
        Context context = this.f371049a;
        String string = context.getResources().getString(R.string.hh8);
        Context context2 = this.f371049a;
        tw4.e1.B(context, string, context2.getResources().getString(R.string.f46760aq2), context2.getResources().getString(R.string.kct), context2.getResources().getString(R.string.f46425vi), false, new k1(context2), l1.f371040d);
    }
}
