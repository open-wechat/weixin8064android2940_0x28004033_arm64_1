package cy0;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes2.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f206810d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f206811e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f206812f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f206813g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(View view, u uVar, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f206810d = view;
        this.f206811e = uVar;
        this.f206812f = str;
        this.f206813g = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f206810d, this.f206811e, this.f206812f, this.f206813g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s sVar = (s) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        sVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MMPAGView mMPAGView = (MMPAGView) this.f206810d;
        if (mMPAGView.getVisibility() != 0) {
            mMPAGView.setVisibility(0);
        }
        this.f206811e.getClass();
        StringBuilder sb6 = new StringBuilder("[playPag-real] start tag = ");
        String str = this.f206812f;
        sb6.append(str);
        sb6.append(" path:");
        String str2 = this.f206813g;
        sb6.append(str2);
        sb6.append(' ');
        m2.j("Micro.PagTargetDispatcher", sb6.toString(), null);
        mMPAGView.g();
        m2.j("Micro.PagTargetDispatcher", "[playPag-real] end tag = " + str + " path:" + str2 + ' ', null);
        return f0.f319900a;
    }
}
