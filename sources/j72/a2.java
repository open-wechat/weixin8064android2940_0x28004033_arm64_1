package j72;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.o00;
import zd2.r4;

/* loaded from: classes3.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f278103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c2 f278104e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f278105f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d2 f278106g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f278107h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextView f278108i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f278109m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(m82.h hVar, Continuation continuation, c2 c2Var, String str, d2 d2Var, String str2, TextView textView, View view) {
        super(2, continuation);
        this.f278103d = hVar;
        this.f278104e = c2Var;
        this.f278105f = str;
        this.f278106g = d2Var;
        this.f278107h = str2;
        this.f278108i = textView;
        this.f278109m = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f278103d, continuation, this.f278104e, this.f278105f, this.f278106g, this.f278107h, this.f278108i, this.f278109m);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        a2 a2Var = (a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c2 c2Var = this.f278104e;
        r4 r4Var = (r4) c2Var.f278132b.business(r4.class);
        d2 d2Var = this.f278106g;
        o00 o00VarF3 = r4Var.F3(this.f278105f, new Integer(d2Var.f278147d.getInteger(0)));
        d2Var.f278147d.set(2, 1);
        if (o00VarF3 != null) {
            d2Var.f278147d.set(3, Integer.valueOf(o00VarF3.getInteger(3)));
        } else {
            o00 o00Var = d2Var.f278147d;
            o00Var.set(3, Integer.valueOf(o00Var.getInteger(3) + 1));
        }
        m2.j(c2Var.f278133c, "vote " + d2Var.f278151h + ", " + d2Var.f278147d.getInteger(0) + ", voteId:" + this.f278107h + ", succ", null);
        this.f278104e.d(this.f278105f, this.f278108i, this.f278109m, this.f278107h, true);
        return oh5.f0.f319900a;
    }
}
