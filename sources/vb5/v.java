package vb5;

import android.view.ViewGroup;
import java.util.List;
import kotlin.coroutines.Continuation;
import zk2.h2;

/* loaded from: classes3.dex */
public interface v {

    /* renamed from: a */
    public static final t f380896a = t.f380891a;

    static /* synthetic */ Object a(v vVar, String str, List list, boolean z16, ViewGroup viewGroup, int i16, di5.a aVar, Continuation continuation, int i17, Object obj) {
        if (obj == null) {
            return ((h2) vVar).c(str, list, z16, viewGroup, i16, (i17 & 32) != 0 ? null : aVar, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showBox");
    }
}
