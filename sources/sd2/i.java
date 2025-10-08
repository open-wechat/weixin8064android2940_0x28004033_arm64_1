package sd2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f354882d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f354883e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f354884f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(r rVar, View view, long j16) {
        super(3);
        this.f354882d = rVar;
        this.f354883e = view;
        this.f354884f = j16;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        Context context;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d15.v performer = (d15.v) obj2;
        Intent intent = (Intent) obj3;
        kotlin.jvm.internal.o.g(performer, "performer");
        kotlin.jvm.internal.o.g(intent, "intent");
        r rVar = this.f354882d;
        View it = this.f354883e;
        kotlin.jvm.internal.o.f(it, "$it");
        long j16 = this.f354884f;
        View view = performer.f207552c;
        if (view == null || (context = view.getContext()) == null) {
            context = a3.f181960a;
        }
        Context context2 = context;
        kotlin.jvm.internal.o.d(context2);
        rVar.d(it, zBooleanValue, j16, context2, intent);
        return f0.f319900a;
    }
}
