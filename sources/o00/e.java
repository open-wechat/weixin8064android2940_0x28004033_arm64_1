package o00;

import android.content.Context;
import bv4.m;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.y0;
import mp2.g;
import x00.h;

/* loaded from: classes2.dex */
public interface e extends m {
    static /* synthetic */ void jf(e eVar, Context context, byte[] bArr, Map map, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openFinderAudioPage");
        }
        if ((i16 & 2) != 0) {
            bArr = null;
        }
        if ((i16 & 4) != 0) {
            map = null;
        }
        ((g) eVar).da(context, bArr, map);
    }

    static void pd(e eVar, Context context, byte[] bArr, boolean z16, Map map, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openFinderAudioCollection");
        }
        byte[] bArr2 = (i16 & 2) != 0 ? null : bArr;
        if ((i16 & 8) != 0) {
            map = null;
        }
        g gVar = (g) eVar;
        gVar.getClass();
        o.g(context, "context");
        h hVarAa = gVar.aa();
        Map map2 = map == null ? new HashMap() : map;
        hVarAa.getClass();
        l.d(y0.b(), null, null, new x00.c(hVarAa, map2, context, z16, bArr2, null), 3, null);
    }
}
