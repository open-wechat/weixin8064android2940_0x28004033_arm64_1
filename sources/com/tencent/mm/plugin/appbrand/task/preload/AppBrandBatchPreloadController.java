package com.tencent.mm.plugin.appbrand.task.preload;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityPreloadOpenRateStatisStruct;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.preload.IAppBrandBatchPreloadController;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.plugin.appbrand.task.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b(dependencies = {PluginAppBrand.class, h9.class})
/* loaded from: classes8.dex */
public class AppBrandBatchPreloadController extends bv4.w implements IAppBrandBatchPreloadController {
    private static final String TAG = "MicroMsg.Predownload.AppBrandBatchPreloadController";
    private int mBusinessScene = 0;
    private boolean mIsGameEnv = false;

    public static class a implements com.tencent.mm.ipcinvoker.j {
        private a() {
        }

        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
            m2.j(AppBrandBatchPreloadController.TAG, "IPC_PreloadNextGame.invoke()", null);
            s0.B().O(LuggageServiceType.f29143f, r5.f83594r);
        }
    }

    public static class b implements com.tencent.mm.ipcinvoker.j {
        private b() {
        }

        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
            TaskParamsCallPredownload taskParamsCallPredownload = (TaskParamsCallPredownload) obj;
            if (taskParamsCallPredownload == null) {
                m2.e(AppBrandBatchPreloadController.TAG, "invoke in mm, NULL data", null);
            } else {
                x3.h(new e(this, taskParamsCallPredownload));
                rVar.a(null);
            }
        }
    }

    private void dealPreload(k kVar, PreloadAppInfo preloadAppInfo) {
        int iOrdinal = kVar.ordinal();
        if (iOrdinal == 0) {
            preloadMiniProgramEnv(preloadAppInfo.appType, PRELOAD_ENV_LEVEL.LOW_LEVEL, true);
            return;
        }
        if (iOrdinal == 1) {
            preloadMiniProgramEnv(preloadAppInfo.appType, PRELOAD_ENV_LEVEL.MIDDLE_LEVEL, true);
            predownloadPlugins(preloadAppInfo);
        } else {
            if (iOrdinal != 2) {
                return;
            }
            preloadMiniProgramEnv(preloadAppInfo.appType, PRELOAD_ENV_LEVEL.HIGH_LEVEL, true);
            predownloadAllPackages(preloadAppInfo);
        }
    }

    private void predownloadAllPackages(PreloadAppInfo preloadAppInfo) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new TaskParamsCallPredownload(preloadAppInfo.appId, preloadAppInfo.appType, preloadAppInfo.path, this.mBusinessScene, false, ""), b.class, new d(this));
    }

    private void predownloadPlugins(PreloadAppInfo preloadAppInfo) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new TaskParamsCallPredownload(preloadAppInfo.appId, preloadAppInfo.appType, preloadAppInfo.path, this.mBusinessScene, true, ""), b.class, new c(this));
    }

    private void preloadMiniProgramEnv(int i16, PRELOAD_ENV_LEVEL preload_env_level, boolean z16) {
        v0 v0Var;
        v0 v0Var2 = v0.NIL;
        v0 v0Var3 = v0.WAGAME;
        if (i16 == 1004) {
            v0Var = v0Var3;
        } else {
            if (i16 == 1000) {
                v0Var2 = v0.WASERVICE;
            }
            v0Var = v0Var2;
        }
        if (!d31.m.a() && this.mIsGameEnv && v0Var == v0Var3) {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, IPCVoid.f64407d, a.class, null);
            return;
        }
        if (!com.tencent.mm.plugin.appbrand.task.q.b(v0Var)) {
            if (com.tencent.mm.plugin.appbrand.task.q.m(v0Var)) {
                m2.j(TAG, "preloadMiniProgramEnv alreadyExist", null);
                return;
            } else {
                m2.j(TAG, "preloadMiniProgramEnv fail internal error", null);
                return;
            }
        }
        boolean z17 = v0Var == v0Var3;
        w wVar = x.f83949a;
        int i17 = z17 ? 1539 : 1144;
        g0 g0Var = g0.INSTANCE;
        r5 r5Var = r5.f83599w;
        g0Var.y(i17, 49);
        com.tencent.mm.plugin.appbrand.task.q.j(v0Var, new com.tencent.mm.plugin.appbrand.task.preload.b(this, i17), z16, null, r5Var, 2);
    }

    @Override // com.tencent.mm.plugin.appbrand.preload.IAppBrandBatchPreloadController
    public String preload(JSONObject jSONObject, boolean z16) {
        int i16;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        this.mIsGameEnv = z16;
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("openParams"));
            int iOptInt = jSONObject2.optInt("visitScene");
            this.mBusinessScene = jSONObject2.optInt("businessScene");
            int iOptInt2 = jSONObject2.optInt("innerScene");
            if (this.mBusinessScene == 0) {
                return "fail:mBusinessScene illegal";
            }
            JSONArray jSONArray = new JSONArray(jSONObject.optString("preloadList"));
            if (jSONArray.length() <= 0) {
                m2.s(TAG, "preloadList is empty", null);
                return "fail:preloadList is empty";
            }
            if (j.f83932a == null) {
                synchronized (j.class) {
                    if (j.f83932a == null) {
                        j.f83932a = new j();
                    }
                }
            }
            Map mapA = j.f83932a.a(this.mBusinessScene, iOptInt2);
            if ((mapA == null || mapA.size() <= 0) && (i16 = this.mBusinessScene) != 1) {
                m2.e(TAG, "predictRate null businessScene:%d,innerScene:%d", Integer.valueOf(i16), Integer.valueOf(iOptInt2));
                return "fail:mBusinessScene predictRate error!";
            }
            if (this.mBusinessScene == 1) {
                fFloatValue = 0.0f;
                if (mapA == null || mapA.size() <= 0) {
                    m2.e(TAG, "inner predictRate null businessScene:%d,innerScene:%d", Integer.valueOf(this.mBusinessScene), Integer.valueOf(iOptInt2));
                    fFloatValue2 = 1.0f;
                    fFloatValue3 = 1.0f;
                } else {
                    fFloatValue2 = ((Float) mapA.get(1)).floatValue();
                    fFloatValue3 = ((Float) mapA.get(2)).floatValue();
                }
            } else {
                fFloatValue = ((Float) mapA.get(0)).floatValue();
                fFloatValue2 = ((Float) mapA.get(1)).floatValue();
                fFloatValue3 = ((Float) mapA.get(2)).floatValue();
            }
            m2.j(TAG, "mVisitScene:%d,mBusinessScene:%d,mInnerScene:%d,mLowLevelRate:%f,middleLevelRate:%f,highLevelRate:%f", Integer.valueOf(iOptInt), Integer.valueOf(this.mBusinessScene), Integer.valueOf(iOptInt2), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2), Float.valueOf(fFloatValue3));
            ArrayList arrayList = new ArrayList();
            for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i17);
                PreloadAppInfo preloadAppInfo = new PreloadAppInfo();
                preloadAppInfo.openRate = (float) jSONObjectOptJSONObject.optDouble("openRate");
                preloadAppInfo.appId = jSONObjectOptJSONObject.optString("appId");
                preloadAppInfo.appType = jSONObjectOptJSONObject.optInt("appType");
                preloadAppInfo.path = jSONObjectOptJSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
                WeAppQualityPreloadOpenRateStatisStruct weAppQualityPreloadOpenRateStatisStruct = new WeAppQualityPreloadOpenRateStatisStruct();
                weAppQualityPreloadOpenRateStatisStruct.f59732d = iOptInt;
                weAppQualityPreloadOpenRateStatisStruct.f59733e = this.mBusinessScene;
                weAppQualityPreloadOpenRateStatisStruct.f59734f = iOptInt2;
                weAppQualityPreloadOpenRateStatisStruct.f59735g = weAppQualityPreloadOpenRateStatisStruct.b("AppId", preloadAppInfo.appId, true);
                weAppQualityPreloadOpenRateStatisStruct.f59736h = preloadAppInfo.appType;
                weAppQualityPreloadOpenRateStatisStruct.f59738j = weAppQualityPreloadOpenRateStatisStruct.b("openRate", String.valueOf(preloadAppInfo.openRate), true);
                weAppQualityPreloadOpenRateStatisStruct.f59737i = weAppQualityPreloadOpenRateStatisStruct.b(ConstantsKinda.INTENT_LITEAPP_PATH, preloadAppInfo.path, true);
                weAppQualityPreloadOpenRateStatisStruct.k();
                float f16 = preloadAppInfo.openRate;
                if (f16 < fFloatValue) {
                    m2.j(TAG, "preloadAppInfo.openRate:%f < mLowLevelRate:%f", Float.valueOf(f16), Float.valueOf(fFloatValue));
                } else {
                    arrayList.add(preloadAppInfo);
                }
            }
            if (arrayList.size() <= 0) {
                return "ok";
            }
            Collections.sort(arrayList, new com.tencent.mm.plugin.appbrand.task.preload.a(this));
            PreloadAppInfo preloadAppInfo2 = (PreloadAppInfo) arrayList.get(0);
            m2.j(TAG, "high preloadAppInfo openRate:%f,appid:%s", Float.valueOf(preloadAppInfo2.openRate), preloadAppInfo2.appId);
            float f17 = preloadAppInfo2.openRate;
            if (f17 >= fFloatValue3) {
                dealPreload(k.HIGH_LEVEL, preloadAppInfo2);
                return "ok";
            }
            if (f17 >= fFloatValue2) {
                dealPreload(k.MIDDLE_LEVEL, preloadAppInfo2);
                return "ok";
            }
            dealPreload(k.LOW_LEVEL, preloadAppInfo2);
            return "ok";
        } catch (JSONException e16) {
            m2.e(TAG, "parse data error:%s", e16);
            return "fail:params error!";
        }
    }

    public static class TaskParamsCallPredownload implements Parcelable {
        public static final Parcelable.Creator<TaskParamsCallPredownload> CREATOR = new f();

        /* renamed from: d, reason: collision with root package name */
        public final String f83916d;

        /* renamed from: e, reason: collision with root package name */
        public final String f83917e;

        /* renamed from: f, reason: collision with root package name */
        public final int f83918f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f83919g;

        /* renamed from: h, reason: collision with root package name */
        public final int f83920h;

        /* renamed from: i, reason: collision with root package name */
        public final String f83921i;

        public TaskParamsCallPredownload(String str, int i16, String str2, int i17, boolean z16, String str3) {
            this.f83916d = str;
            this.f83920h = i16;
            this.f83917e = str2;
            this.f83918f = i17;
            this.f83919g = z16;
            this.f83921i = str3;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f83916d);
            parcel.writeInt(this.f83920h);
            parcel.writeString(this.f83917e);
            parcel.writeInt(this.f83918f);
            parcel.writeInt(this.f83919g ? 1 : 0);
            parcel.writeString(this.f83921i);
        }

        public TaskParamsCallPredownload(Parcel parcel) {
            this.f83916d = parcel.readString();
            this.f83920h = parcel.readInt();
            this.f83917e = parcel.readString();
            this.f83918f = parcel.readInt();
            this.f83919g = parcel.readInt() == 1;
            this.f83921i = parcel.readString();
        }
    }
}
