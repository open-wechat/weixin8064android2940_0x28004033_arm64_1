package t42;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class q6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361186d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(c75.s0 s0Var) {
        super(1);
        this.f361186d = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        BaseFinderFeed baseFinderFeed;
        BaseFinderFeed baseFinderFeed2;
        b52.h observer = (b52.h) obj;
        kotlin.jvm.internal.o.g(observer, "observer");
        y42.l0 l0Var = observer.f12658g;
        long itemId = 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", "onJumpViewUnFocus feedId=".concat(ah0.v.t((l0Var == null || (baseFinderFeed2 = l0Var.f429616f) == null) ? 0L : baseFinderFeed2.getItemId())), null);
        c75.s0 s0Var = this.f361186d;
        Object obj2 = s0Var.f20435i;
        BaseFinderFeed baseFinderFeed3 = obj2 instanceof BaseFinderFeed ? (BaseFinderFeed) obj2 : null;
        if (baseFinderFeed3 != null && j42.i0.y(baseFinderFeed3.getFeedObject().getFeedObject(), false)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", "onJumpViewUnFocus feedId=".concat(ah0.v.t(baseFinderFeed3.getItemId())), null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("hasObserver", String.valueOf(true));
            y42.l0 l0Var2 = observer.f12658g;
            Object obj3 = l0Var2 != null ? l0Var2.f429618h : null;
            y42.j0 j0Var = obj3 instanceof y42.j0 ? (y42.j0) obj3 : null;
            long j16 = j0Var != null ? j0Var.f429667i : 0L;
            if (l0Var2 != null && (baseFinderFeed = l0Var2.f429616f) != null) {
                itemId = baseFinderFeed.getItemId();
            }
            long j17 = itemId;
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            com.tencent.mm.plugin.finder.viewmodel.component.x1 x1Var = (com.tencent.mm.plugin.finder.viewmodel.component.x1) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.x1.class);
            if (x1Var != null) {
                x1Var.B3(j17, "onJumpViewUnFocus", jSONObject, j16);
            }
        }
        y42.l0 l0Var3 = observer.f12658g;
        View view = observer.f12655d;
        if (l0Var3 != null && view != null) {
            l0Var3.A = false;
            s0Var.itemView.setTag(R.id.eid, Boolean.FALSE);
            observer.v(s0Var, view, l0Var3);
        }
        return oh5.f0.f319900a;
    }
}
