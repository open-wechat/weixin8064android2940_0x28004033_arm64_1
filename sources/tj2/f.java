package tj2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import hp2.q0;
import java.util.LinkedList;
import oh5.f0;

/* loaded from: classes3.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f365010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f365011e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l lVar, q0 q0Var, long j16) {
        super(0);
        this.f365010d = lVar;
        this.f365011e = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        l lVar = this.f365010d;
        hp2.o oVarC3 = lVar.C3();
        AppCompatActivity activity = lVar.getActivity();
        d dVar = lVar.f365023i;
        if (dVar == null || (string = dVar.b().getText().toString()) == null) {
            string = "";
        }
        oVarC3.b(activity, string, this.f365011e, null, null, new LinkedList(), 2L, "");
        m2.j("Finder.QAPostMainUIC", "ready to post", null);
        ah0.v.V(new h(lVar));
        return f0.f319900a;
    }
}
