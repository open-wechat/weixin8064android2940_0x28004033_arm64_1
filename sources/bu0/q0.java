package bu0;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.pigeon.biz.PersonalCenterJumpInfo;
import com.tencent.pigeon.biz.PersonalCenterJumpPhotoInfo;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PersonalCenterJumpInfo f17919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j11.z0 f17920e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f17921f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(PersonalCenterJumpInfo personalCenterJumpInfo, j11.z0 z0Var, Context context) {
        super(1);
        this.f17919d = personalCenterJumpInfo;
        this.f17920e = z0Var;
        this.f17921f = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        j11.w0 w0Var = new j11.w0();
        PersonalCenterJumpInfo personalCenterJumpInfo = this.f17919d;
        Long scene = personalCenterJumpInfo.getScene();
        w0Var.f275967k = scene != null ? (int) scene.longValue() : 0;
        w0Var.f275954c = iIntValue;
        w0Var.f275968l = personalCenterJumpInfo.getSceneNote();
        w0Var.f275952b = personalCenterJumpInfo.getAppId();
        w0Var.f275960f = personalCenterJumpInfo.getEnterPath();
        w0Var.K = this.f17920e;
        List<PersonalCenterJumpPhotoInfo> imgInfoList = personalCenterJumpInfo.getImgInfoList();
        Long picFromScene = personalCenterJumpInfo.getPicFromScene();
        long jLongValue = picFromScene != null ? picFromScene.longValue() : 0L;
        String wxaData = personalCenterJumpInfo.getWxaData();
        if (wxaData == null) {
            wxaData = "";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("personalCenterWxaDataKey", wxaData);
        w0Var.f275965i = v0.f17957a.b(imgInfoList, jLongValue, jSONObject);
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(this.f17921f, w0Var);
        return oh5.f0.f319900a;
    }
}
