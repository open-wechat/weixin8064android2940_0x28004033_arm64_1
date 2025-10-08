package rj0;

import rj.j;

/* loaded from: classes9.dex */
public class f {

    /* renamed from: a */
    public final j f346458a;

    public f(int i16) {
        this.f346458a = new mn0.i(i16);
    }

    public final Object a(Object obj, Object obj2) {
        j jVar = this.f346458a;
        if (jVar != null) {
            return ((on0.f) jVar).put(obj, obj2);
        }
        throw new NullPointerException("mData == null");
    }

    public final synchronized String toString() {
        j jVar;
        jVar = this.f346458a;
        if (jVar == null) {
            throw new NullPointerException("mData == null");
        }
        return jVar.toString();
    }
}
