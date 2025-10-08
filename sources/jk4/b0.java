package jk4;

import com.google.android.gms.measurement.AppMeasurement;
import java.util.List;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f280680d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(List list) {
        super(1);
        this.f280680d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject it = (JSONObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f280680d.add(c1.j(new oh5.l("query", it.optString("hotword")), new oh5.l("req_business_type", Integer.valueOf(it.optInt("businesstype"))), new oh5.l(AppMeasurement.Param.TIMESTAMP, Integer.valueOf(it.optInt(AppMeasurement.Param.TIMESTAMP)))));
        return oh5.f0.f319900a;
    }
}
