package nd4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f310437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f310438e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f310439f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, int i16, float f16) {
        super(1);
        this.f310437d = str;
        this.f310438e = i16;
        this.f310439f = f16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject subJson = (JSONObject) obj;
        kotlin.jvm.internal.o.g(subJson, "$this$subJson");
        subJson.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.f310437d);
        subJson.put("tid", this.f310438e);
        subJson.put("cpuLoad", Float.valueOf(this.f310439f));
        return oh5.f0.f319900a;
    }
}
