package l72;

import kotlin.jvm.internal.q;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f296369d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(JSONObject jSONObject) {
        super(0);
        this.f296369d = jSONObject;
    }

    @Override // di5.a
    public Object invoke() {
        String string = this.f296369d.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }
}
