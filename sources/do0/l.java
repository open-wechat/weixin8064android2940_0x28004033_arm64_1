package do0;

import java.util.ArrayList;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f215146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f215147e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f215148f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(long j16, float f16, ArrayList arrayList) {
        super(1);
        this.f215146d = j16;
        this.f215147e = f16;
        this.f215148f = arrayList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject sentence = (JSONObject) obj;
        kotlin.jvm.internal.o.g(sentence, "sentence");
        String strOptString = sentence.optString("langid_lang");
        JSONArray jSONArrayOptJSONArray = sentence.optJSONArray("sents");
        kotlin.jvm.internal.o.d(strOptString);
        if (strOptString.length() > 0) {
            if (jSONArrayOptJSONArray != null) {
                kotlin.jvm.internal.o.d(jSONArrayOptJSONArray);
                ys4.c.d(jSONArrayOptJSONArray, new k(this.f215146d, this.f215147e, strOptString, this.f215148f));
            }
        }
        return f0.f319900a;
    }
}
