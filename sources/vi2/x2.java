package vi2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.td2;

/* loaded from: classes2.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382438d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hp2.q0 f382439e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f382440f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(PostMainUIC postMainUIC, hp2.q0 q0Var, kotlin.jvm.internal.g0 g0Var) {
        super(0);
        this.f382438d = postMainUIC;
        this.f382439e = q0Var;
        this.f382440f = g0Var;
    }

    @Override // di5.a
    public Object invoke() {
        PostMainUIC postMainUIC = this.f382438d;
        hp2.o oVarN3 = postMainUIC.N3();
        AppCompatActivity activity = postMainUIC.getActivity();
        String strG3 = postMainUIC.f4().G3();
        hp2.q0 q0Var = this.f382439e;
        ArrayList arrayListC = postMainUIC.f4().Q3().b().c();
        wm2.a aVar = postMainUIC.f115619s;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("activityWidget");
            throw null;
        }
        td2 activityEvent = aVar.f393570g.getActivityEvent();
        LinkedList linkedListM3 = postMainUIC.M3();
        long j16 = this.f382440f.f292780d;
        String str = (String) ((oh5.n) postMainUIC.M).getValue();
        kotlin.jvm.internal.o.f(str, "access$getVstId(...)");
        long jB = oVarN3.b(activity, strG3, q0Var, arrayListC, activityEvent, linkedListM3, j16, str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostUI", "ready to post", null);
        if (!postMainUIC.N3().R) {
            ah0.v.V(new g3(postMainUIC, jB, 0L));
        }
        return oh5.f0.f319900a;
    }
}
