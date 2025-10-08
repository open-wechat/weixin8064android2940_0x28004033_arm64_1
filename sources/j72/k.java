package j72;

import android.content.res.Resources;
import org.json.JSONException;
import wq4.ws1;
import wq4.ya4;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f278235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ya4 f278236e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(q qVar, ya4 ya4Var) {
        super(0);
        this.f278235d = qVar;
        this.f278236e = ya4Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        q qVar = this.f278235d;
        ws1 ws1Var = qVar.f278306e.f432085v;
        ya4 ya4Var = this.f278236e;
        if (ws1Var != null) {
            ws1Var.f413678n = ya4Var;
        }
        q.b(qVar, ya4Var);
        return oh5.f0.f319900a;
    }
}
