package fg2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import wq4.dy3;

/* loaded from: classes9.dex */
public final class i implements l62.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f229067a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f229068b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f229069c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f229070d;

    public i(i0 i0Var, int i16, long j16, View view) {
        this.f229067a = i0Var;
        this.f229068b = i16;
        this.f229069c = j16;
        this.f229070d = view;
    }

    @Override // l62.d
    public void a(dy3 info) throws JSONException {
        kotlin.jvm.internal.o.g(info, "info");
        i0 i0Var = this.f229067a;
        String strT = i0Var.t();
        StringBuilder sb6 = new StringBuilder("checkAutoPlay pos:");
        int i16 = this.f229068b;
        sb6.append(i16);
        sb6.append(" liveId=");
        sb6.append(this.f229069c);
        sb6.append(" charge_live liveFreeTimeManager callback freeTomeToWatch=");
        sb6.append(info.getInteger(1));
        m2.j(strT, sb6.toString(), null);
        if (info.getInteger(1) <= 0) {
            i0Var.J(i16);
            i0Var.h(i16, this.f229070d);
        }
    }
}
