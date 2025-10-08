package wl3;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.k;
import oh5.f0;

/* loaded from: classes9.dex */
public final class c implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f393461d;

    public c(j jVar) {
        this.f393461d = jVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ((g3) this.f393461d.f393476f).i(new a((ArrayList) obj, 2));
        return f0.f319900a;
    }
}
