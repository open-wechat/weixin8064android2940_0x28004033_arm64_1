package y42;

import android.content.Context;
import org.json.JSONObject;
import wq4.bb2;

/* loaded from: classes9.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f429646d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f429647e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f429648f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ bb2 f429649g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(Context context, l0 l0Var, JSONObject jSONObject, bb2 bb2Var) {
        super(2);
        this.f429646d = context;
        this.f429647e = l0Var;
        this.f429648f = jSONObject;
        this.f429649g = bb2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Context targetContext = (Context) obj;
        String audioPath = (String) obj2;
        kotlin.jvm.internal.o.g(targetContext, "targetContext");
        kotlin.jvm.internal.o.g(audioPath, "audioPath");
        t2.f429717a.h(this.f429646d, this.f429647e, audioPath, this.f429648f, this.f429649g);
        return oh5.f0.f319900a;
    }
}
