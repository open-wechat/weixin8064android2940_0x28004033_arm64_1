package y62;

import com.tencent.mm.R;
import kotlin.coroutines.Continuation;
import wq4.hu1;

/* loaded from: classes3.dex */
public final class nu implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tu f431369d;

    public nu(tu tuVar) {
        this.f431369d = tuVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        hu1 hu1Var = (hu1) obj;
        tu tuVar = this.f431369d;
        if (tuVar.f431850n == null) {
            tuVar.f431850n = tuVar.F3(R.id.qs9);
            tu.N3(tuVar, hu1Var);
        } else {
            tu.N3(tuVar, hu1Var);
        }
        return oh5.f0.f319900a;
    }
}
