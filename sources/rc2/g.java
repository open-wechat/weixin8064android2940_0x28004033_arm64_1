package rc2;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.view.wb;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f344199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f344200e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, f0 f0Var) {
        super(0);
        this.f344199d = context;
        this.f344200e = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f344199d;
        wb wbVar = new wb(context);
        f0 f0Var = this.f344200e;
        wbVar.S = new a(f0Var);
        wbVar.T = new b(f0Var, wbVar);
        wbVar.U = new c(f0Var);
        wbVar.V = new e(f0Var, context);
        wbVar.W = new f(f0Var, wbVar);
        return wbVar;
    }
}
