package fg2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import wq4.dy3;

/* loaded from: classes9.dex */
public final class v implements l62.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f229181a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f229182b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f229183c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f229184d;

    public v(i0 i0Var, int i16, long j16, View view) {
        this.f229181a = i0Var;
        this.f229182b = i16;
        this.f229183c = j16;
        this.f229184d = view;
    }

    @Override // l62.d
    public void a(dy3 info) throws JSONException {
        kotlin.jvm.internal.o.g(info, "info");
        i0 i0Var = this.f229181a;
        String strT = i0Var.t();
        StringBuilder sb6 = new StringBuilder("checkCustomAutoPlay pos:");
        int i16 = this.f229182b;
        sb6.append(i16);
        sb6.append(" liveId=");
        sb6.append(this.f229183c);
        sb6.append(" charge_live liveFreeTimeManager callback freeTomeToWatch=");
        sb6.append(info.getInteger(1));
        m2.j(strT, sb6.toString(), null);
        if (info.getInteger(1) <= 0) {
            i0Var.J(i16);
            i0Var.h(i16, this.f229184d);
        }
    }
}
