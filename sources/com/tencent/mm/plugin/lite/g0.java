package com.tencent.mm.plugin.lite;

import com.tencent.mm.plugin.lite.logic.MMLiteAppScheduleData;
import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String[] f134968d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f134969e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f134970f;

    public g0(w wVar, String[] strArr, String str, CountDownLatch countDownLatch) {
        this.f134968d = strArr;
        this.f134969e = str;
        this.f134970f = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        String string;
        z0.r().getClass();
        MMLiteAppScheduleData mMLiteAppScheduleData = (MMLiteAppScheduleData) r4.H("liteapp_schedule_data").q(this.f134969e, MMLiteAppScheduleData.class);
        if (mMLiteAppScheduleData == null) {
            string = "{}";
        } else {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("interval", mMLiteAppScheduleData.f135268d);
                jSONObject2.put("repeat", mMLiteAppScheduleData.f135269e);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, mMLiteAppScheduleData.f135270f);
                jSONObject3.put("payload", mMLiteAppScheduleData.f135271g);
                jSONObject2.put("action", jSONObject3);
                jSONObject2.put("forceDispatch", mMLiteAppScheduleData.f135272h);
                jSONObject2.put("aliveDurationSeconds", mMLiteAppScheduleData.f135273i);
                jSONObject.put("scheduleOption", jSONObject2);
                jSONObject.put("lastTriggerTime", mMLiteAppScheduleData.f135274m);
            } catch (JSONException e16) {
                m2.e("LiteApp.MMLiteAppScheduleData", "toJasonString JSONException" + e16.toString(), null);
            }
            string = jSONObject.toString();
        }
        this.f134968d[0] = string;
        this.f134970f.countDown();
    }
}
