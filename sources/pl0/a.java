package pl0;

import android.content.Context;
import bv4.w;
import com.tencent.mm.sdk.platformtools.a3;
import wm0.i;
import wm0.o;
import wm0.p;
import ym0.j;

@cv4.b
/* loaded from: classes13.dex */
public final class a extends w implements p {
    public o aa(boolean z16, boolean z17, boolean z18, boolean z19, boolean z26) {
        if (z18) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            j jVar = new j(context);
            jVar.f437771w = z19;
            jVar.f437772x = z26;
            return jVar;
        }
        if (z17) {
            Context context2 = a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            return new wm0.j(context2);
        }
        Context context3 = a3.f181960a;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        return new i(context3);
    }
}
