package nd4;

import com.tencent.mm.sdk.platformtools.m2;
import dh.t0;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import yg.c1;

/* loaded from: classes11.dex */
public final class n implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f310479a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f310480b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c1 f310481c;

    public n(int i16, JSONObject jSONObject, c1 c1Var) {
        this.f310479a = i16;
        this.f310480b = jSONObject;
        this.f310481c = c1Var;
    }

    @Override // dh.t0
    public void accept(Object obj) throws JSONException {
        m2.j("MicroMsg.VoIPProfileReport", "dump all tasks:", null);
        int i16 = 0;
        for (Object obj2 : ((Map) obj).entrySet()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            Map.Entry entry = (Map.Entry) obj2;
            if (i16 < this.f310479a) {
                x.a(this.f310480b, String.valueOf(i16), new m(entry, this.f310481c, i16));
            }
            i16 = i17;
        }
    }
}
