package vm2;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.Html5Info;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;
import pp2.l9;

/* loaded from: classes2.dex */
public final class e0 implements l9 {

    /* renamed from: a */
    public final /* synthetic */ h0 f384647a;

    public e0(h0 h0Var) {
        this.f384647a = h0Var;
    }

    @Override // pp2.l9
    public boolean a(long j16, long j17, String str, Object obj, int i16) {
        if (kotlin.jvm.internal.o.b(str, "videoDidSelect")) {
            h0 h0Var = this.f384647a;
            h0Var.getClass();
            if (obj instanceof JSONObject) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    m2.j("FinderTencentVideoWidget", "[videoDidSelect] data:" + obj, null);
                    FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
                    finderJumpInfo.setBusiness_type(((JSONObject) obj).optInt("businessType"));
                    finderJumpInfo.setWording(((JSONObject) obj).optString("wording"));
                    finderJumpInfo.setIcon_url(((JSONObject) obj).optString("iconUrl"));
                    finderJumpInfo.setJumpinfo_type(((JSONObject) obj).optInt("jumpType", 0));
                    JSONObject jSONObjectOptJSONObject = ((JSONObject) obj).optJSONObject("html5Info");
                    String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("url") : null;
                    Html5Info html5Info = new Html5Info();
                    html5Info.setUrl(strOptString);
                    finderJumpInfo.setHtml5_info(html5Info);
                    finderJumpInfo.getStyle().add(h0Var.l(5, 2, (JSONObject) obj));
                    finderJumpInfo.getStyle().add(h0Var.l(6, 2, (JSONObject) obj));
                    h0Var.f384641f = finderJumpInfo;
                    h0Var.h(finderJumpInfo);
                    Result.m311constructorimpl(oh5.f0.f319900a);
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
            }
        }
        return false;
    }
}
