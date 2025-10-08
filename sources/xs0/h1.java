package xs0;

import android.content.res.Resources;
import com.tencent.mm.R;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f427378d;

    public h1(b2 b2Var) {
        this.f427378d = b2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
        float fFloatValue = ((Number) obj).floatValue();
        b2 b2Var = this.f427378d;
        as0.f0 f0VarT3 = b2Var.T3();
        String string = b2Var.getResources().getString(R.string.gvo, new Integer(fi5.d.b(fFloatValue * 100)));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        f0VarT3.d(string);
        return oh5.f0.f319900a;
    }
}
