package cy0;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.libpag.PAGView;

/* loaded from: classes2.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f206805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f206806e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f206807f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f206808g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(View view, u uVar, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f206805d = view;
        this.f206806e = uVar;
        this.f206807f = str;
        this.f206808g = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f206805d, this.f206806e, this.f206807f, this.f206808g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q qVar = (q) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        qVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        PAGView pAGView = (PAGView) this.f206805d;
        if (pAGView.getVisibility() != 0) {
            pAGView.setVisibility(0);
        }
        this.f206806e.getClass();
        StringBuilder sb6 = new StringBuilder("[playPag-real] start tag = ");
        String str = this.f206807f;
        sb6.append(str);
        sb6.append(" path:");
        String str2 = this.f206808g;
        sb6.append(str2);
        sb6.append(' ');
        m2.j("Micro.PagTargetDispatcher", sb6.toString(), null);
        pAGView.play();
        m2.j("Micro.PagTargetDispatcher", "[playPag-real] end tag = " + str + " path:" + str2 + ' ', null);
        return f0.f319900a;
    }
}
