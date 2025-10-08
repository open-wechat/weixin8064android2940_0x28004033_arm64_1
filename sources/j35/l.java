package j35;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ t f276554d;

    /* renamed from: e */
    public final /* synthetic */ x25.m f276555e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(t tVar, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f276554d = tVar;
        this.f276555e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f276554d, this.f276555e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l lVar = (l) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        lVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        t tVar = this.f276554d;
        LayoutInflater layoutInflaterB = ad.b(tVar.getActivity());
        x25.m mVar = this.f276555e;
        View viewInflate = layoutInflaterB.inflate(R.layout.ccg, (ViewGroup) mVar.f419623c, false);
        kotlin.jvm.internal.o.d(viewInflate);
        mVar.f419622b.invoke(viewInflate);
        String str = (String) ((oh5.n) tVar.f276580n).getValue();
        if (str != null) {
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str != null) {
                TextView textView = (TextView) viewInflate.findViewById(R.id.o_g);
                textView.setVisibility(0);
                textView.setText(str);
            }
        }
        return oh5.f0.f319900a;
    }
}
