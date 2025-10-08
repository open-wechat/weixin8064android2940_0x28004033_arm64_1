package av;

import com.tencent.mm.plugin.appbrand.jsapi.biz.JsApiChooseBizPoi$BizPoiResponse;
import com.tencent.mm.plugin.appbrand.jsapi.biz.JsApiChooseBizPoi$BizPoiTaskResponse;
import com.tencent.pigeon.biz.BizPoiSelectCallbackType;
import com.tencent.pigeon.biz.BizPoiSelectResult;
import yt.g3;

/* loaded from: classes11.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f9387d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(g3 g3Var) {
        super(1);
        this.f9387d = g3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.ipcinvoker.r rVar;
        BizPoiSelectResult ret = (BizPoiSelectResult) obj;
        kotlin.jvm.internal.o.g(ret, "ret");
        g3 g3Var = this.f9387d;
        if (g3Var != null && (rVar = ((com.tencent.mm.plugin.appbrand.jsapi.biz.g) g3Var).f75479a) != null) {
            rVar.a(new JsApiChooseBizPoi$BizPoiResponse(2, null, new JsApiChooseBizPoi$BizPoiTaskResponse(Boolean.valueOf(ret.getType() == BizPoiSelectCallbackType.CANCEL), ret.getIgnorePoi(), ret.getPoiId(), ret.getName(), ret.getAddress(), ret.getLatitude(), ret.getLongitude(), ret.getDistrictId(), ret.getContent())));
        }
        return oh5.f0.f319900a;
    }
}
