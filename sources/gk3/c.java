package gk3;

import di5.l;

/* loaded from: classes10.dex */
public interface c extends l {
    @Override // di5.l
    default Object invoke(Object obj) {
        return ((f) this).d(((Number) obj).longValue());
    }
}
