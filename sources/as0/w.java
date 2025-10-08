package as0;

import android.content.res.Resources;
import com.tencent.mm.R;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f8895d;

    public w(y yVar) {
        this.f8895d = yVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
        float fFloatValue = ((Number) obj).floatValue();
        y yVar = this.f8895d;
        f0 f0VarC3 = yVar.C3();
        String string = yVar.getResources().getString(R.string.gvx, new Integer(fi5.d.b(fFloatValue * 100)));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        f0VarC3.d(string);
        return oh5.f0.f319900a;
    }
}
