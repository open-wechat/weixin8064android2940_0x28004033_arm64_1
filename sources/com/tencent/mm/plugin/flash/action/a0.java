package com.tencent.mm.plugin.flash.action;

import android.content.Context;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes13.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f128917d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionPreviewLayout f128918e;

    public a0(FaceFlashActionPreviewLayout faceFlashActionPreviewLayout, HashMap map) {
        this.f128918e = faceFlashActionPreviewLayout;
        this.f128917d = map;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        q3 q3Var;
        if (this.f128917d.containsKey(StateEvent.Name.CAMERA_PARAM_CHANGE)) {
            m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onFrameworkEvent preview camera param change\uff1a%s", this.f128917d.get(StateEvent.Name.CAMERA_PARAM_CHANGE));
            Runnable runnable = (Runnable) this.f128917d.get(StateEvent.Name.CAMERA_PARAM_CHANGE);
            FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = this.f128918e;
            com.tencent.mm.plugin.flash.d0 d0Var = faceFlashActionPreviewLayout.f128880q;
            if (d0Var == null || (q3Var = d0Var.f129003c) == null) {
                faceFlashActionPreviewLayout.f128881r.R6(faceFlashActionPreviewLayout.d(90038, is4.a.r(faceFlashActionPreviewLayout.getContext(), R.string.c7m)));
            } else {
                m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onFrameworkEvent preview camera handle post to youtu sdk", null);
                q3Var.post(runnable);
            }
        }
        if (this.f128917d.containsKey(StateEvent.Name.UI_TIPS)) {
            m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onFrameworkEvent preview tips\uff1a%s\uff0cisVerifying\uff1a%s, prepareVerifying\uff1a%s", this.f128917d.get(StateEvent.Name.UI_TIPS), Boolean.valueOf(this.f128918e.A), Boolean.valueOf(this.f128918e.f128890z));
            FaceFlashActionPreviewLayout faceFlashActionPreviewLayout2 = this.f128918e;
            if ((faceFlashActionPreviewLayout2.f128886w == YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTREFLECT_TYPE && ((s0) faceFlashActionPreviewLayout2.f128884u).P) || (!faceFlashActionPreviewLayout2.A && !faceFlashActionPreviewLayout2.f128890z)) {
                m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onFrameworkEvent preview tips\uff1areal set text", null);
                if (this.f128918e.f128873h.getVisibility() == 0) {
                    FaceFlashActionPreviewLayout faceFlashActionPreviewLayout3 = this.f128918e;
                    faceFlashActionPreviewLayout3.f128884u.a(faceFlashActionPreviewLayout3.f128873h, (String) this.f128917d.get(StateEvent.Name.UI_TIPS));
                } else {
                    FaceFlashActionPreviewLayout faceFlashActionPreviewLayout4 = this.f128918e;
                    faceFlashActionPreviewLayout4.f128884u.a(faceFlashActionPreviewLayout4.f128872g, (String) this.f128917d.get(StateEvent.Name.UI_TIPS));
                }
            }
        }
        boolean z16 = true;
        if (this.f128917d.containsKey(StateEvent.Name.UI_ACTION)) {
            m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onFrameworkEvent acting:" + this.f128917d.get(StateEvent.Name.UI_ACTION), null);
            if (Objects.equals(this.f128917d.get(StateEvent.Name.UI_ACTION), StateEvent.ActionValue.NET_REQ)) {
                m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onFrameworkEvent acting \uff1anetwork_request ", null);
                FaceFlashActionPreviewLayout faceFlashActionPreviewLayout5 = this.f128918e;
                faceFlashActionPreviewLayout5.f128868J = 0L;
                faceFlashActionPreviewLayout5.f128870e.setProgress(0.0f);
                FaceFlashActionPreviewLayout faceFlashActionPreviewLayout6 = this.f128918e;
                faceFlashActionPreviewLayout6.W = jq2.l.f282157f;
                faceFlashActionPreviewLayout6.h();
                FaceFlashActionPreviewLayout faceFlashActionPreviewLayout7 = this.f128918e;
                faceFlashActionPreviewLayout7.i(faceFlashActionPreviewLayout7.W);
                this.f128918e.f128880q.g();
                this.f128918e.f128877o.setVisibility(4);
                FaceFlashActionPreviewLayout faceFlashActionPreviewLayout8 = this.f128918e;
                faceFlashActionPreviewLayout8.g(faceFlashActionPreviewLayout8.f128873h, is4.a.r(faceFlashActionPreviewLayout8.getContext(), R.string.net_reporting));
                this.f128918e.f128876n.setVisibility(4);
                this.f128918e.f128876n.postDelayed(new y(this), 200L);
            } else if (Objects.equals(this.f128917d.get(StateEvent.Name.UI_ACTION), StateEvent.ActionValue.STAGE_NOTPASS)) {
                FaceFlashActionPreviewLayout faceFlashActionPreviewLayout9 = this.f128918e;
                int i16 = faceFlashActionPreviewLayout9.D + 1;
                faceFlashActionPreviewLayout9.D = i16;
                m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onFrameworkEvent acting \uff1anot_pass\uff0cfaceOutRectFrames\uff1a%s", Integer.valueOf(i16));
                FaceFlashActionPreviewLayout faceFlashActionPreviewLayout10 = this.f128918e;
                if (faceFlashActionPreviewLayout10.D > 10) {
                    if (faceFlashActionPreviewLayout10.f128890z && faceFlashActionPreviewLayout10.B) {
                        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "prepareVerifying and out rect time:%s", Integer.valueOf(faceFlashActionPreviewLayout10.C));
                        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout11 = this.f128918e;
                        int i17 = faceFlashActionPreviewLayout11.C + 1;
                        faceFlashActionPreviewLayout11.C = i17;
                        if (i17 >= 4) {
                            YtSDKKitFramework.getInstance().fireEvent(YtSDKKitFramework.YtFrameworkFireEventType.YT_EVENT_TRIGGER_CANCEL_LIVENESS, null);
                            this.f128918e.h();
                            FaceFlashActionPreviewLayout faceFlashActionPreviewLayout12 = this.f128918e;
                            faceFlashActionPreviewLayout12.i(faceFlashActionPreviewLayout12.W);
                            this.f128918e.f128880q.g();
                            lq2.c.c().f53429s = 6;
                            FaceFlashActionPreviewLayout faceFlashActionPreviewLayout13 = this.f128918e;
                            faceFlashActionPreviewLayout13.f128881r.R6(((jq2.e) faceFlashActionPreviewLayout13.f128884u).f(is4.a.r(faceFlashActionPreviewLayout13.getContext(), R.string.f47111c71), 90031).toString());
                        }
                    }
                    FaceFlashActionPreviewLayout faceFlashActionPreviewLayout14 = this.f128918e;
                    if (!faceFlashActionPreviewLayout14.A && faceFlashActionPreviewLayout14.B) {
                        this.f128918e.f(mq2.a.c(faceFlashActionPreviewLayout14.f128883t, (String) this.f128917d.get(StateEvent.Name.UI_TIPS)));
                        this.f128918e.f128890z = false;
                    }
                    this.f128918e.B = false;
                }
            } else if (Objects.equals(this.f128917d.get(StateEvent.Name.UI_ACTION), StateEvent.ActionValue.STAGE_PASS)) {
                lq2.c.l("faceRecognized");
                m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onFrameworkEvent acting \uff1apass", null);
                FaceFlashActionPreviewLayout faceFlashActionPreviewLayout15 = this.f128918e;
                faceFlashActionPreviewLayout15.D = 0;
                faceFlashActionPreviewLayout15.B = true;
                if (!faceFlashActionPreviewLayout15.f128890z) {
                    faceFlashActionPreviewLayout15.f128890z = true;
                    if (faceFlashActionPreviewLayout15.f128886w == YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_LIPREAD_TYPE && faceFlashActionPreviewLayout15.f128877o.getChildCount() == 0) {
                        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout16 = this.f128918e;
                        faceFlashActionPreviewLayout16.f128877o.setNumbers(((jq2.i) faceFlashActionPreviewLayout16.f128884u).F);
                        this.f128918e.f128877o.measure(0, 0);
                        int circleY = ((int) this.f128918e.f128870e.getCircleY()) - (this.f128918e.f128877o.getMeasuredHeight() / 2);
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f128918e.f128877o.getLayoutParams();
                        layoutParams.width = ((int) ((this.f128918e.getWidth() * 0.27f) * 2.0f)) - is4.a.h(this.f128918e.f128883t, R.dimen.f36526d7);
                        layoutParams.topMargin = circleY;
                        this.f128918e.f128877o.setLayoutParams(layoutParams);
                    }
                    de5.c cVar = this.f128918e.G;
                    if (cVar != null) {
                        cVar.cancel(false);
                        this.f128918e.G = null;
                    }
                    FaceFlashActionPreviewLayout faceFlashActionPreviewLayout17 = this.f128918e;
                    faceFlashActionPreviewLayout17.g(faceFlashActionPreviewLayout17.f128872g, is4.a.r(faceFlashActionPreviewLayout17.getContext(), R.string.fl_pose_incorrect));
                    FaceFlashActionPreviewLayout faceFlashActionPreviewLayout18 = this.f128918e;
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    z zVar = new z(this);
                    long j16 = FaceFlashActionPreviewLayout.f128867y0;
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    faceFlashActionPreviewLayout18.G = t0Var.z(zVar, j16, false);
                }
            }
        }
        if (this.f128917d.containsKey(StateEvent.Name.PROCESS_RESULT) && this.f128918e.getVisibility() == 0) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - this.f128918e.M) / 1000;
            lq2.c.c().f53427q = AccUtil.INSTANCE.isAccessibilityEnabled() ? 1 : 0;
            lq2.c.c().f53428r = (int) jCurrentTimeMillis;
            m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onFrameworkEvent result:" + this.f128917d.get(StateEvent.Name.PROCESS_RESULT), null);
            this.f128918e.f128888x0.cancel();
            this.f128918e.h();
            if (x8.K0(this.f128918e.getFaceCheckResultSerialId())) {
                this.f128918e.W = jq2.l.f282156e;
            }
            FaceFlashActionPreviewLayout faceFlashActionPreviewLayout19 = this.f128918e;
            faceFlashActionPreviewLayout19.i(faceFlashActionPreviewLayout19.W);
            this.f128918e.f128880q.g();
            FaceFlashActionPreviewLayout faceFlashActionPreviewLayout20 = this.f128918e;
            faceFlashActionPreviewLayout20.A = false;
            if (faceFlashActionPreviewLayout20.N && faceFlashActionPreviewLayout20.W == jq2.l.f282157f) {
                Context context = faceFlashActionPreviewLayout20.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                j0 j0Var = (j0) zVar2.a((AppCompatActivity) context).a(j0.class);
                String faceCheckResultSerialId = this.f128918e.getFaceCheckResultSerialId();
                if (faceCheckResultSerialId == null) {
                    j0Var.getClass();
                } else if (j0Var.f128952e) {
                    LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
                    if (lifecycleScope != null) {
                        us4.i.d(lifecycleScope, null, new g0(j0Var, faceCheckResultSerialId, null), 1, null);
                    }
                } else {
                    m2.j("MicroMsg.FaceFlashActionRecordUIC", "no need to upload face video", null);
                }
            }
            if (!Objects.equals(this.f128917d.get(StateEvent.Name.PROCESS_RESULT), StateEvent.ProcessResult.SUCCEED)) {
                if (!Objects.equals(this.f128917d.get(StateEvent.Name.PROCESS_RESULT), StateEvent.ProcessResult.FAILED)) {
                    m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onFrameworkEvent result:UNKNOWN ,param:%s", this.f128917d);
                    this.f128918e.f128881r.R6((String) this.f128917d.get(StateEvent.Name.MESSAGE));
                    return;
                }
                HashMap map = this.f128917d;
                lq2.c.k("sdkResult", Integer.valueOf(map.containsKey(StateEvent.Name.ERROR_CODE) ? ((Integer) map.get(StateEvent.Name.ERROR_CODE)).intValue() : -1));
                m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onFrameworkEvent result:FAILED ,param:%s", this.f128917d);
                if (mq2.a.g(this.f128917d, StateEvent.Name.ERROR_CODE, ErrorCode.YT_SDK_VERIFY_TIMEOUT)) {
                    this.f128917d.put(StateEvent.Name.MESSAGE, is4.a.r(this.f128918e.f128883t, R.string.f47117c81));
                } else if (mq2.a.g(this.f128917d, StateEvent.Name.ERROR_CODE, ErrorCode.YT_SDK_NETWORK_ERROR)) {
                    this.f128917d.put(StateEvent.Name.MESSAGE, is4.a.r(this.f128918e.f128883t, R.string.net_fetch_failed));
                } else if (mq2.a.g(this.f128917d, StateEvent.Name.ERROR_CODE, ErrorCode.YT_SDK_MAKE_CAMERA_RISK_PARAMETERS_ERROR)) {
                    this.f128917d.put(StateEvent.Name.MESSAGE, is4.a.r(this.f128918e.f128883t, R.string.c7m));
                } else if (mq2.a.g(this.f128917d, StateEvent.Name.ERROR_CODE, 4194304) && this.f128917d.containsKey(StateEvent.Name.MESSAGE)) {
                    try {
                        JSONObject jSONObject = new JSONObject(this.f128917d.get(StateEvent.Name.MESSAGE).toString());
                        if (!jSONObject.optString("errormsg").equals(StringCode.FL_NO_FACE) && !jSONObject.optString("errormsg").equals(StringCode.FL_INCOMPLETE_FACE)) {
                            z16 = false;
                        }
                        if (z16 && !this.f128918e.K) {
                            m2.e("MicroMsg.FaceFlashActionPreviewLayout", "face not in range, reset", null);
                            lq2.c.c().f53423m++;
                            this.f128918e.c();
                            FaceFlashActionPreviewLayout faceFlashActionPreviewLayout21 = this.f128918e;
                            faceFlashActionPreviewLayout21.g(faceFlashActionPreviewLayout21.f128872g, is4.a.r(faceFlashActionPreviewLayout21.getContext(), R.string.fl_pose_not_in_rect));
                            return;
                        }
                    } catch (Exception unused) {
                        m2.e("MicroMsg.FaceFlashActionPreviewLayout", "get message error,message:%s", this.f128917d.get(StateEvent.Name.MESSAGE));
                    }
                }
                mq2.a.h(this.f128918e.getContext(), this.f128917d);
                this.f128918e.f128881r.R6((String) this.f128917d.get(StateEvent.Name.MESSAGE));
                return;
            }
            lq2.c.j("sdkResult");
            m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onFrameworkEvent result:SUCCEED ,param:%s", this.f128917d);
            this.f128918e.f128885v.d();
            FaceFlashActionUI faceFlashActionUI = this.f128918e.f128881r;
            String str = (String) this.f128917d.get(StateEvent.Name.MESSAGE);
            m2.j("MicroMsg.FaceFlashActionUI", "[%s]FaceFlashActivity showSuccessLayout", Integer.valueOf(faceFlashActionUI.hashCode()));
            faceFlashActionUI.f128908h = 90025;
            faceFlashActionUI.f128910m = str;
            lq2.c.k("msgVerify", "ok");
            try {
                lq2.c.h(new JSONObject(str).optInt(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, 0));
            } catch (JSONException e16) {
                m2.n("MicroMsg.FaceFlashManagerError", e16, "parse face fail result error.%s", str);
            }
            faceFlashActionUI.Q6(is4.a.d(faceFlashActionUI.getContext(), R.color.BW_0));
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                if (jSONObject2.optBoolean("selfHandle", false)) {
                    try {
                        faceFlashActionUI.M6(new JSONObject(str));
                    } catch (Exception e17) {
                        m2.n("MicroMsg.FaceFlashActionUI", e17, "", new Object[0]);
                    }
                } else if (mq2.a.f()) {
                    faceFlashActionUI.S6("ok");
                } else {
                    faceFlashActionUI.f128905e.setVisibility(8);
                    faceFlashActionUI.f128906f.setVisibility(0);
                    faceFlashActionUI.f128906f.setCircleY(faceFlashActionUI.f128905e.getCircleY());
                    FaceFlashActionProcessLayout faceFlashActionProcessLayout = faceFlashActionUI.f128906f;
                    if (faceFlashActionUI.f128905e.f128871f.getVisibility() != 0) {
                        z16 = false;
                    }
                    faceFlashActionProcessLayout.f128901p = z16;
                    faceFlashActionUI.f128906f.a(faceFlashActionUI.getContentView().getHeight());
                    rd5.u0 u0Var2 = rd5.t0.f344539d;
                    v0 v0Var = new v0(faceFlashActionUI, jSONObject2);
                    rd5.t0 t0Var2 = (rd5.t0) u0Var2;
                    t0Var2.getClass();
                    t0Var2.z(v0Var, 1500L, false);
                }
            } catch (JSONException e18) {
                m2.n("MicroMsg.FaceFlashManagerError", e18, "parse face success result error.%s", str);
            }
        }
    }
}
