package l00;

import android.content.Context;
import bv4.m;
import k00.f;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public interface e extends m {
    static int W4(e eVar, Context context, String finderUserName, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkUserState");
        }
        if ((i16 & 2) != 0) {
            finderUserName = "";
        }
        f fVar = (f) eVar;
        fVar.getClass();
        o.g(context, "context");
        o.g(finderUserName, "finderUserName");
        if (finderUserName.length() == 0) {
            finderUserName = np2.c.e(context);
        }
        return fVar.fa(finderUserName);
    }
}
