package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class gf implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jf f430735d;

    public gf(jf jfVar) {
        this.f430735d = jfVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String str = (String) obj;
        if (str != null) {
            this.f430735d.Q3(str);
        }
        return oh5.f0.f319900a;
    }
}
