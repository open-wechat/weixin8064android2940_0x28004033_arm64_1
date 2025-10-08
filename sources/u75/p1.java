package u75;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class p1 implements pp4.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f371112a;

    public p1(Context context) {
        this.f371112a = context;
    }

    @Override // pp4.b0
    public final void onRequestPermissionsResult(int i16, String[] strArr, int[] grantResults) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        if (!(!(grantResults.length == 0)) || grantResults[0] == 0) {
            return;
        }
        Context context = this.f371112a;
        String string = context.getResources().getString(R.string.hhn);
        Context context2 = this.f371112a;
        tw4.e1.B(context, string, context2.getResources().getString(R.string.gv_), context2.getResources().getString(R.string.kct), context2.getResources().getString(R.string.f46425vi), false, new n1(context2), o1.f371072d);
    }
}
