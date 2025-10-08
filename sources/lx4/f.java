package lx4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import x25.l0;
import x25.m;

/* loaded from: classes.dex */
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f301297d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f301298e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f301299f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l0 f301300g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, m mVar, String str, l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f301297d = iVar;
        this.f301298e = mVar;
        this.f301299f = str;
        this.f301300g = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f301297d, this.f301298e, this.f301299f, this.f301300g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i iVar = this.f301297d;
        LayoutInflater layoutInflaterB = ad.b(iVar.getActivity());
        m mVar = this.f301298e;
        View viewInflate = layoutInflaterB.inflate(R.layout.bik, (ViewGroup) mVar.f419623c, false);
        ((TextView) viewInflate.findViewById(R.id.f40569ci2)).setText(this.f301299f);
        viewInflate.setOnClickListener(new e(iVar, this.f301300g));
        mVar.f419622b.invoke(viewInflate);
        return f0.f319900a;
    }
}
