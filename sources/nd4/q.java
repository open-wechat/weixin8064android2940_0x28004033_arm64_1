package nd4;

import com.tencent.mm.sdk.platformtools.m2;
import dh.t0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import rg.k1;
import yg.c1;

/* loaded from: classes11.dex */
public final class q implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f310492a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f310493b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c1 f310494c;

    public q(int i16, JSONObject jSONObject, c1 c1Var) {
        this.f310492a = i16;
        this.f310493b = jSONObject;
        this.f310494c = c1Var;
    }

    @Override // dh.t0
    public void accept(Object obj) throws JSONException {
        int i16;
        m2.j("MicroMsg.VoIPProfileReport", "dump looper tasks:", null);
        Set setEntrySet = ((Map) obj).entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator it = setEntrySet.iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Object value = ((Map.Entry) next).getValue();
            kotlin.jvm.internal.o.f(value, "<get-value>(...)");
            Iterable iterable = (Iterable) value;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it5 = iterable.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    } else if (kotlin.jvm.internal.o.b(((f4.d) it5.next()).f225778a, k1.class)) {
                        i16 = 1;
                        break;
                    }
                }
            }
            if (i16 != 0) {
                arrayList.add(next);
            }
        }
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            Object next2 = it6.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            Map.Entry entry = (Map.Entry) next2;
            if (i16 < this.f310492a) {
                x.a(this.f310493b, String.valueOf(i16), new p(entry, this.f310494c, i16));
            }
            i16 = i17;
        }
    }
}
