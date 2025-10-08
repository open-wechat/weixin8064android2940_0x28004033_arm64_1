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
import x25.m;

/* loaded from: classes.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f301291d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f301292e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar, m mVar, Continuation continuation) {
        super(2, continuation);
        this.f301291d = iVar;
        this.f301292e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f301291d, this.f301292e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i iVar = this.f301291d;
        LayoutInflater layoutInflaterB = ad.b(iVar.getActivity());
        m mVar = this.f301292e;
        View viewInflate = layoutInflaterB.inflate(R.layout.bik, (ViewGroup) mVar.f419623c, false);
        ((TextView) viewInflate.findViewById(R.id.f40569ci2)).setText(iVar.getString(R.string.f45890fj));
        viewInflate.setOnClickListener(new a(iVar));
        di5.l lVar = mVar.f419622b;
        lVar.invoke(viewInflate);
        View viewInflate2 = ad.b(iVar.getActivity()).inflate(R.layout.bik, (ViewGroup) mVar.f419623c, false);
        ((TextView) viewInflate2.findViewById(R.id.f40569ci2)).setText(iVar.getString(R.string.mdy));
        viewInflate2.setOnClickListener(new b(iVar));
        lVar.invoke(viewInflate2);
        return f0.f319900a;
    }
}
