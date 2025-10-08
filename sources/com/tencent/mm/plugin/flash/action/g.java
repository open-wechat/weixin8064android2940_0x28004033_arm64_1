package com.tencent.mm.plugin.flash.action;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CronetLogic.CronetTaskResult f128939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f128940e;

    public g(h hVar, CronetLogic.CronetTaskResult cronetTaskResult) {
        this.f128940e = hVar;
        this.f128939d = cronetTaskResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "GetFaceCheckLiveType use http response", null);
        h hVar = this.f128940e;
        de5.b bVar = hVar.f128945a.f128879p0;
        if (bVar != null) {
            bVar.b();
        }
        CronetLogic.CronetTaskResult cronetTaskResult = this.f128939d;
        String dataString = cronetTaskResult.getDataString();
        if (cronetTaskResult.statusCode != 200 || cronetTaskResult.errorCode != 0) {
            hVar.f128945a.f128871f.setVisibility(8);
            FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = hVar.f128945a;
            faceFlashActionPreviewLayout.f128881r.R6(faceFlashActionPreviewLayout.d(90037, is4.a.r(faceFlashActionPreviewLayout.getContext(), R.string.c7q)));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(dataString);
            int iOptInt = jSONObject.optInt("errcode");
            String strOptString = jSONObject.optString("msg");
            lq2.c.k("rspVerify", Integer.valueOf(iOptInt));
            lq2.c.c().f53420j = iOptInt;
            if (iOptInt == 0) {
                int iOptInt2 = jSONObject.getJSONObject("data").optInt(TPReportKeys.LiveExKeys.LIVE_EX_LIVE_TYPE);
                m2.j("MicroMsg.FaceFlashActionPreviewLayout", "GetFaceCheckLiveType use http ret_code: %s, ret_msg: %s, liveType: %s", Integer.valueOf(iOptInt), strOptString, Integer.valueOf(iOptInt2));
                hVar.f128945a.b(iOptInt2);
            } else {
                m2.j("MicroMsg.FaceFlashActionPreviewLayout", "GetFaceCheckLiveType use http ret_code: %s, ret_msg: %s", Integer.valueOf(iOptInt), strOptString);
                hVar.f128945a.f128871f.setVisibility(8);
                FaceFlashActionPreviewLayout faceFlashActionPreviewLayout2 = hVar.f128945a;
                faceFlashActionPreviewLayout2.f128881r.R6(faceFlashActionPreviewLayout2.d(iOptInt, strOptString));
            }
        } catch (JSONException unused) {
            m2.e("MicroMsg.FaceFlashActionPreviewLayout", "GetFaceCheckLiveType use http JSON error!", null);
            hVar.f128945a.f128871f.setVisibility(8);
            FaceFlashActionPreviewLayout faceFlashActionPreviewLayout3 = hVar.f128945a;
            faceFlashActionPreviewLayout3.f128881r.R6(faceFlashActionPreviewLayout3.d(90037, is4.a.r(faceFlashActionPreviewLayout3.getContext(), R.string.c7q)));
        }
    }
}
