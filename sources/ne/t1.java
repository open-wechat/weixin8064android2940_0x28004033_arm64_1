package ne;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f310658d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(LinkedList linkedList) {
        super(1);
        this.f310658d = linkedList;
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (it instanceof JSONObject) {
            String strOptString = ((JSONObject) it).optString("param_name");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            if (wk5.i0.w(strOptString, "wx_wxapp_expt_skyline", false)) {
                this.f310658d.add(it);
            }
        }
        return oh5.f0.f319900a;
    }
}
