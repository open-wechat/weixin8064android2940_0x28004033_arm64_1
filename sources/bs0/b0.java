package bs0;

import android.content.res.Resources;
import com.tencent.mm.R;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f17592d;

    public b0(d0 d0Var) {
        this.f17592d = d0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
        float fFloatValue = ((Number) obj).floatValue();
        d0 d0Var = this.f17592d;
        as0.f0 f0VarC3 = d0Var.C3();
        String string = d0Var.getResources().getString(R.string.gvx, new Integer(fi5.d.b(fFloatValue * 100)));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        f0VarC3.d(string);
        return oh5.f0.f319900a;
    }
}
