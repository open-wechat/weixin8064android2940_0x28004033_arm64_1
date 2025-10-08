package ik4;

import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class e {
    public e(kotlin.jvm.internal.i iVar) {
    }

    public final x a(int i16) {
        WeakReference weakReference = (WeakReference) ((HashMap) ((oh5.n) x.f270688i).getValue()).get(Integer.valueOf(i16));
        if (weakReference != null) {
            return (x) weakReference.get();
        }
        return null;
    }
}
