package ax;

import android.content.Context;
import bv4.w;
import com.tencent.mars.cdn.CronetLogic;
import kotlin.jvm.internal.o;

@cv4.b
/* loaded from: classes6.dex */
public final class c extends w implements bx.e {
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        o.g(context, "context");
        super.onAccountInitialized(context);
        CronetLogic.setSimpleDnsCallback(b.f10195a);
    }
}
