package gi0;

import android.os.Environment;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;
import ii0.l;
import org.json.JSONException;
import org.json.JSONObject;
import vh0.p;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: a */
    public final TRTCCloud f247245a;

    /* renamed from: b */
    public final TRTCCloudDef.TRTCParams f247246b;

    /* renamed from: c */
    public int f247247c;

    /* renamed from: d */
    public int f247248d = 0;

    /* renamed from: e */
    public int f247249e = 0;

    /* renamed from: f */
    public int f247250f = 0;

    /* renamed from: g */
    public int f247251g = 0;

    /* renamed from: h */
    public int f247252h = 0;

    /* renamed from: i */
    public int f247253i = 0;

    /* renamed from: j */
    public int f247254j = 0;

    /* renamed from: k */
    public p f247255k = null;

    static {
        Environment.getExternalStorageDirectory().getPath();
    }

    public e(TRTCCloud tRTCCloud, TRTCCloudDef.TRTCParams tRTCParams, int i16) {
        this.f247245a = tRTCCloud;
        this.f247246b = tRTCParams;
        this.f247247c = tRTCParams == null ? 21 : tRTCParams.role;
    }

    public void a(boolean z16, boolean z17) {
        m2.j("MicroMsg.TRTCCloudManager", "enableAudioVolumeVadEvaluation " + z16 + " enableVad = " + z17, null);
        TRTCCloudDef.TRTCAudioVolumeEvaluateParams tRTCAudioVolumeEvaluateParams = new TRTCCloudDef.TRTCAudioVolumeEvaluateParams();
        tRTCAudioVolumeEvaluateParams.enableVadDetection = z17;
        this.f247245a.enableAudioVolumeEvaluation(z16, tRTCAudioVolumeEvaluateParams);
    }

    public int b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ProviderConstants.API_PATH, "getAudioRouteType");
            String strCallExperimentalAPI = this.f247245a.callExperimentalAPI(jSONObject.toString());
            if (strCallExperimentalAPI != null) {
                return new JSONObject(strCallExperimentalAPI).getInt("route_type");
            }
            return -1;
        } catch (JSONException unused) {
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(boolean r20) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gi0.e.c(boolean):void");
    }

    public void d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH, 64);
            jSONObject.put(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT, 64);
            jSONObject.put("videoBitrate", 5);
            jSONObject.put("minVideoBitrate", 1);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt(ProviderConstants.API_PATH, "setVideoEncodeParamEx");
            jSONObject2.put("params", jSONObject);
            m2.j("MicroMsg.TRTCCloudManager", "setSmallBitrate %s", jSONObject2.toString());
            this.f247245a.callExperimentalAPI(jSONObject2.toString());
        } catch (Exception e16) {
            m2.s("MicroMsg.TRTCCloudManager", "setSmallBitrate fail:%s", e16.getMessage());
        }
    }

    public void e(int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ProviderConstants.API_PATH, "setStereoCaptureStrategy");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("strategy", i16);
            jSONObject.put("params", jSONObject2);
            this.f247245a.callExperimentalAPI(jSONObject.toString());
        } catch (JSONException unused) {
        }
    }

    public void f(int i16) {
        m2.j("MicroMsg.TRTCCloudManager", "setSystemVolumeType: " + i16, null);
        this.f247245a.setSystemVolumeType(i16);
    }

    public void g(boolean z16) {
        c(z16);
        c cVar = b.f247236a;
        l lVarD = cVar.d();
        TRTCCloudDef.TRTCNetworkQosParam tRTCNetworkQosParam = new TRTCCloudDef.TRTCNetworkQosParam();
        tRTCNetworkQosParam.controlMode = lVarD.f270176o;
        tRTCNetworkQosParam.preference = lVarD.f270177p;
        TRTCCloud tRTCCloud = this.f247245a;
        tRTCCloud.setNetworkQosParam(tRTCNetworkQosParam);
        l lVarD2 = cVar.d();
        TRTCCloudDef.TRTCVideoEncParam tRTCVideoEncParam = new TRTCCloudDef.TRTCVideoEncParam();
        tRTCVideoEncParam.videoResolution = 100;
        tRTCVideoEncParam.videoFps = lVarD2.f270169e;
        tRTCVideoEncParam.videoBitrate = 100;
        tRTCVideoEncParam.videoResolutionMode = lVarD2.f270178q ? 1 : 0;
        tRTCCloud.enableEncSmallVideoStream(false, tRTCVideoEncParam);
        tRTCCloud.setPriorRemoteVideoStreamType(0);
        m2.j("MicroMsg.TRTCCloudManager", "setSmallSteam fps: " + tRTCVideoEncParam.videoFps, null);
    }

    public void h() {
        ie0.a.j(this.f247245a, "com/tencent/mm/live/core/core/trtc/sdkadapter/TRTCCloudManager", "startLocalAudio", "()V", "com/tencent/trtc/TRTCCloud", "startLocalAudio", "()V");
    }
}
