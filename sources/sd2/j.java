package sd2;

import android.view.View;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f354885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f354886e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f354887f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(r rVar, View view, long j16) {
        super(0);
        this.f354885d = rVar;
        this.f354886e = view;
        this.f354887f = j16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        r rVar = this.f354885d;
        View it = this.f354886e;
        kotlin.jvm.internal.o.f(it, "$it");
        r.e(rVar, it, true, this.f354887f, null, null, 24, null);
        return f0.f319900a;
    }
}
