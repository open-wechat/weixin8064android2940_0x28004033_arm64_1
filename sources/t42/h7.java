package t42;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class h7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f360972d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f360973e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        super(1);
        this.f360972d = s0Var;
        this.f360973e = baseFinderFeed;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        b52.h observer = (b52.h) obj;
        kotlin.jvm.internal.o.g(observer, "observer");
        y42.u2 u2Var = observer.f12662n;
        String simpleName = u2Var == null ? "null" : u2Var.getClass().getSimpleName();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("viewEventHandler", simpleName);
        y42.l0 l0Var = observer.f12658g;
        Object obj2 = l0Var != null ? l0Var.f429618h : null;
        y42.j0 j0Var = obj2 instanceof y42.j0 ? (y42.j0) obj2 : null;
        long j16 = j0Var != null ? j0Var.f429667i : 0L;
        Context context = this.f360972d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.x1 x1Var = (com.tencent.mm.plugin.finder.viewmodel.component.x1) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.x1.class);
        if (x1Var != null) {
            x1Var.B3(this.f360973e.getItemId(), "observer.onPause", jSONObject, j16);
        }
        return oh5.f0.f319900a;
    }
}
