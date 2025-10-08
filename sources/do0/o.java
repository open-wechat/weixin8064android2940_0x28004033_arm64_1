package do0;

import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import org.json.JSONArray;
import ph5.c0;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONArray f215153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(JSONArray jSONArray) {
        super(2);
        this.f215153d = jSONArray;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        JSONArray jSONArray = this.f215153d;
        String strOptString = jSONArray.optJSONObject(iIntValue).optString(MimeTypes.BASE_TYPE_TEXT);
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        String strOptString2 = jSONArray.optJSONObject(iIntValue2).optString(MimeTypes.BASE_TYPE_TEXT);
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        return c0.i(strOptString, strOptString2);
    }
}
