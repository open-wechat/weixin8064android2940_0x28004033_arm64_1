package com.tencent.mm.plugin.flash;

import android.graphics.Color;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.flash.view.FaceFlashReflectMask;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;
import jq2.j$$b;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import rd5.u0;

/* loaded from: classes13.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f129025d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FaceFlashPreviewLayout f129026e;

    public j(FaceFlashPreviewLayout faceFlashPreviewLayout, HashMap map) {
        this.f129026e = faceFlashPreviewLayout;
        this.f129025d = map;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        if (this.f129025d.containsKey(StateEvent.Name.UI_TIPS)) {
            String str = (String) this.f129025d.get(StateEvent.Name.UI_TIPS);
            FaceFlashPreviewLayout faceFlashPreviewLayout = this.f129026e;
            TextView textView = faceFlashPreviewLayout.f128825f;
            if (textView != null && textView.getVisibility() == 4 && faceFlashPreviewLayout.K.contains(str)) {
                m2.j("MicroMsg.FaceFlashManager", "showTopBusinessTips match tips: %s", str);
                faceFlashPreviewLayout.f128825f.setVisibility(0);
            }
            m2.j("MicroMsg.FaceFlashManager", "onFrameworkEvent tips:%s isVerifying:%s,prepareVerifying:%s", str, Boolean.valueOf(this.f129026e.f128841y), Boolean.valueOf(this.f129026e.f128840x));
            FaceFlashPreviewLayout faceFlashPreviewLayout2 = this.f129026e;
            if (faceFlashPreviewLayout2.f128839w == YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTREFLECT_TYPE || (!faceFlashPreviewLayout2.f128841y && !faceFlashPreviewLayout2.f128840x)) {
                faceFlashPreviewLayout2.f128836t.a(faceFlashPreviewLayout2.f128824e, str);
            }
        }
        if (this.f129025d.containsKey(StateEvent.Name.UI_ACTION)) {
            m2.j("MicroMsg.FaceFlashManager", "onFrameworkEvent actions:" + this.f129025d.get(StateEvent.Name.UI_ACTION), null);
            if (Objects.equals(this.f129025d.get(StateEvent.Name.UI_ACTION), StateEvent.ActionValue.NET_REQ)) {
                lq2.c.d().f53383m = System.currentTimeMillis();
                FaceFlashPreviewLayout faceFlashPreviewLayout3 = this.f129026e;
                faceFlashPreviewLayout3.G = 0L;
                faceFlashPreviewLayout3.f128823d.setProgress(0.0f);
                this.f129026e.g();
                this.f129026e.f128834r.a();
                this.f129026e.f128829m.setVisibility(4);
                FaceFlashPreviewLayout faceFlashPreviewLayout4 = this.f129026e;
                faceFlashPreviewLayout4.f(faceFlashPreviewLayout4.f128824e, is4.a.r(faceFlashPreviewLayout4.getContext(), R.string.net_reporting));
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f129026e.f128828i.getLayoutParams();
                layoutParams.topMargin = (int) (this.f129026e.f128823d.getCircleY() - (is4.a.h(this.f129026e.f128835s, R.dimen.f37212wq) / 2));
                this.f129026e.f128828i.setLayoutParams(layoutParams);
                this.f129026e.f128828i.setVisibility(0);
                this.f129026e.f128831o.setBackgroundColor(Color.parseColor("#80000000"));
                View view = this.f129026e.f128831o;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/flash/FaceFlashPreviewLayout$8", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/flash/FaceFlashPreviewLayout$8", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (Objects.equals(this.f129025d.get(StateEvent.Name.UI_ACTION), StateEvent.ActionValue.STAGE_NOTPASS)) {
                FaceFlashPreviewLayout faceFlashPreviewLayout5 = this.f129026e;
                int i16 = faceFlashPreviewLayout5.C + 1;
                faceFlashPreviewLayout5.C = i16;
                m2.j("MicroMsg.FaceFlashManager", "STAGE_NOTPASS %s", Integer.valueOf(i16));
                FaceFlashPreviewLayout faceFlashPreviewLayout6 = this.f129026e;
                if (faceFlashPreviewLayout6.C > 10) {
                    if (faceFlashPreviewLayout6.f128840x && faceFlashPreviewLayout6.A) {
                        m2.j("MicroMsg.FaceFlashManager", "prepareVerifying and out rect time:%s", Integer.valueOf(faceFlashPreviewLayout6.B));
                        FaceFlashPreviewLayout faceFlashPreviewLayout7 = this.f129026e;
                        int i17 = faceFlashPreviewLayout7.B + 1;
                        faceFlashPreviewLayout7.B = i17;
                        if (i17 >= 4) {
                            YtSDKKitFramework.getInstance().fireEvent(YtSDKKitFramework.YtFrameworkFireEventType.YT_EVENT_TRIGGER_CANCEL_LIVENESS, null);
                            this.f129026e.g();
                            this.f129026e.f128834r.a();
                            lq2.c.b().B = 6;
                            FaceFlashPreviewLayout faceFlashPreviewLayout8 = this.f129026e;
                            faceFlashPreviewLayout8.f128833q.R6(((jq2.e) faceFlashPreviewLayout8.f128836t).f(is4.a.r(faceFlashPreviewLayout8.getContext(), R.string.f47111c71), 90031).toString());
                        }
                    }
                    FaceFlashPreviewLayout faceFlashPreviewLayout9 = this.f129026e;
                    if (!faceFlashPreviewLayout9.f128841y && faceFlashPreviewLayout9.A) {
                        faceFlashPreviewLayout9.f128830n.setVisibility(4);
                        View view2 = this.f129026e.f128831o;
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(4);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/flash/FaceFlashPreviewLayout$8", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/flash/FaceFlashPreviewLayout$8", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        this.f129026e.setOnClickListener(null);
                        this.f129026e.e(mq2.a.c(this.f129026e.f128835s, (String) this.f129025d.get(StateEvent.Name.UI_TIPS)));
                        this.f129026e.f128840x = false;
                    }
                    this.f129026e.A = false;
                }
            } else if (Objects.equals(this.f129025d.get(StateEvent.Name.UI_ACTION), StateEvent.ActionValue.STAGE_PASS)) {
                lq2.c.l("faceRecognized");
                FaceFlashPreviewLayout faceFlashPreviewLayout10 = this.f129026e;
                faceFlashPreviewLayout10.C = 0;
                faceFlashPreviewLayout10.A = true;
                if (!faceFlashPreviewLayout10.f128840x) {
                    faceFlashPreviewLayout10.f128840x = true;
                    YtSDKKitFramework.YtSDKKitFrameworkWorkMode ytSDKKitFrameworkWorkMode = faceFlashPreviewLayout10.f128839w;
                    YtSDKKitFramework.YtSDKKitFrameworkWorkMode ytSDKKitFrameworkWorkMode2 = YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_LIPREAD_TYPE;
                    if (ytSDKKitFrameworkWorkMode == ytSDKKitFrameworkWorkMode2 && faceFlashPreviewLayout10.f128829m.getChildCount() == 0) {
                        FaceFlashPreviewLayout faceFlashPreviewLayout11 = this.f129026e;
                        faceFlashPreviewLayout11.f128829m.setNumbers(((jq2.i) faceFlashPreviewLayout11.f128836t).F);
                        this.f129026e.f128829m.measure(0, 0);
                        int circleY = ((int) this.f129026e.f128823d.getCircleY()) - (this.f129026e.f128829m.getMeasuredHeight() / 2);
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f129026e.f128829m.getLayoutParams();
                        layoutParams2.width = ((int) ((this.f129026e.getWidth() * FaceFlashReflectMask.f129059q) * 2.0f)) - is4.a.h(this.f129026e.f128835s, R.dimen.f36526d7);
                        layoutParams2.topMargin = circleY;
                        this.f129026e.f128829m.setLayoutParams(layoutParams2);
                    }
                    FaceFlashPreviewLayout faceFlashPreviewLayout12 = this.f129026e;
                    faceFlashPreviewLayout12.f(faceFlashPreviewLayout12.f128824e, is4.a.r(faceFlashPreviewLayout12.getContext(), R.string.fl_pose_incorrect));
                    FaceFlashPreviewLayout faceFlashPreviewLayout13 = this.f129026e;
                    faceFlashPreviewLayout13.f128836t.b(faceFlashPreviewLayout13.f128824e);
                    if (faceFlashPreviewLayout13.f128839w == ytSDKKitFrameworkWorkMode2) {
                        faceFlashPreviewLayout13.f128831o.setBackgroundColor(Color.parseColor("#99000000"));
                        View view3 = faceFlashPreviewLayout13.f128831o;
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/flash/FaceFlashPreviewLayout", "dealFaceStatePass", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/flash/FaceFlashPreviewLayout", "dealFaceStatePass", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        faceFlashPreviewLayout13.f128830n.setVisibility(0);
                        lq2.c.m(6);
                        faceFlashPreviewLayout13.setOnClickListener(new i(faceFlashPreviewLayout13));
                    }
                    if (faceFlashPreviewLayout13.f128840x) {
                        m2.j("MicroMsg.FaceFlashManager", "start face verity.", null);
                        lq2.c.m(3);
                        lq2.c.j("sdkVerify");
                        YtSDKKitFramework.YtSDKKitFrameworkWorkMode ytSDKKitFrameworkWorkMode3 = faceFlashPreviewLayout13.f128839w;
                        if (ytSDKKitFrameworkWorkMode3 != ytSDKKitFrameworkWorkMode2) {
                            if (ytSDKKitFrameworkWorkMode3 == YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTREFLECT_TYPE) {
                                lq2.c.m(7);
                            } else if (ytSDKKitFrameworkWorkMode3 == YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_REFLECT_TYPE) {
                                lq2.c.m(5);
                            }
                            lq2.c.b().f53407t = System.currentTimeMillis();
                            YtSDKKitFramework.getInstance().fireEvent(YtSDKKitFramework.YtFrameworkFireEventType.YT_EVENT_TRIGGER_BEGIN_LIVENESS, null);
                            faceFlashPreviewLayout13.f128841y = true;
                            faceFlashPreviewLayout13.f128837u.e();
                        }
                    } else {
                        m2.j("MicroMsg.FaceFlashManager", "prepareVerifying = false ,face not in rect.", null);
                    }
                }
            }
        }
        if (this.f129025d.containsKey(StateEvent.Name.PROCESS_RESULT) && this.f129026e.getVisibility() == 0) {
            m2.j("MicroMsg.FaceFlashManager", "onFrameworkEvent result:" + this.f129025d.get(StateEvent.Name.PROCESS_RESULT), null);
            this.f129026e.N.cancel();
            this.f129026e.g();
            this.f129026e.f128841y = false;
            if (!Objects.equals(this.f129025d.get(StateEvent.Name.PROCESS_RESULT), StateEvent.ProcessResult.SUCCEED)) {
                if (!Objects.equals(this.f129025d.get(StateEvent.Name.PROCESS_RESULT), StateEvent.ProcessResult.FAILED)) {
                    m2.j("MicroMsg.FaceFlashManager", "onFrameworkEvent result:UNKNOWN ,param:%s", this.f129025d);
                    this.f129026e.f128833q.R6((String) this.f129025d.get(StateEvent.Name.MESSAGE));
                    return;
                }
                HashMap map = this.f129025d;
                lq2.c.k("sdkResult", Integer.valueOf(map.containsKey(StateEvent.Name.ERROR_CODE) ? ((Integer) map.get(StateEvent.Name.ERROR_CODE)).intValue() : -1));
                m2.j("MicroMsg.FaceFlashManager", "onFrameworkEvent result:FAILED ,param:%s", this.f129025d);
                if (mq2.a.g(this.f129025d, StateEvent.Name.ERROR_CODE, ErrorCode.YT_SDK_VERIFY_TIMEOUT)) {
                    mq2.a.i(this.f129025d, is4.a.r(this.f129026e.f128835s, R.string.f47117c81));
                } else if (mq2.a.g(this.f129025d, StateEvent.Name.ERROR_CODE, ErrorCode.YT_SDK_NETWORK_ERROR)) {
                    mq2.a.i(this.f129025d, is4.a.r(this.f129026e.f128835s, R.string.net_fetch_failed));
                } else if (mq2.a.g(this.f129025d, StateEvent.Name.ERROR_CODE, 4194304) && this.f129025d.containsKey(StateEvent.Name.MESSAGE)) {
                    try {
                        JSONObject jSONObject = new JSONObject(this.f129025d.get(StateEvent.Name.MESSAGE).toString());
                        if ((jSONObject.optString("errormsg").equals(StringCode.FL_NO_FACE) || jSONObject.optString("errormsg").equals(StringCode.FL_INCOMPLETE_FACE)) && !this.f129026e.H) {
                            lq2.c.b().f53399l++;
                            this.f129026e.f128834r.f129043a.getClass();
                            YtSDKKitFramework.getInstance().reset();
                            this.f129026e.a();
                            FaceFlashPreviewLayout faceFlashPreviewLayout14 = this.f129026e;
                            faceFlashPreviewLayout14.f(faceFlashPreviewLayout14.f128824e, is4.a.r(faceFlashPreviewLayout14.getContext(), R.string.fl_pose_not_in_rect));
                            return;
                        }
                    } catch (Exception unused) {
                        m2.e("MicroMsg.FaceFlashManagerError", "get message error,message:%s", this.f129025d.get(StateEvent.Name.MESSAGE));
                    }
                }
                mq2.a.h(this.f129026e.getContext(), this.f129025d);
                this.f129026e.f128833q.R6((String) this.f129025d.get(StateEvent.Name.MESSAGE));
                return;
            }
            lq2.c.j("sdkResult");
            m2.j("MicroMsg.FaceFlashManager", "onFrameworkEvent result:SUCCEED ,param:%s", this.f129025d);
            final jq2.j jVar = this.f129026e.f128837u;
            synchronized (jVar) {
                try {
                    if (jVar.f282138b) {
                        m2.j("MicroMsg.FaceFlashManagerRecorder", "sendRequestUploadVideoAfterStop wait for stop finish", null);
                        jVar.f282145i = new Runnable() { // from class: jq2.j$$a
                            @Override // java.lang.Runnable
                            public final void run() {
                                j jVar2 = jVar;
                                jVar2.f282147k.postToWorker(new j$$b(jVar2, "sendRequestUploadVideoAfterStop runnable exec"));
                            }
                        };
                    } else {
                        jVar.f282147k.postToWorker(new j$$b(jVar, "sendRequestUploadVideoAfterStop directly"));
                    }
                } finally {
                }
            }
            FaceFlashPreviewLayout faceFlashPreviewLayout15 = this.f129026e;
            FaceFlashUI faceFlashUI = faceFlashPreviewLayout15.f128833q;
            String str2 = (String) this.f129025d.get(StateEvent.Name.MESSAGE);
            m2.j("MicroMsg.FaceFlashManager", "[%s]FaceFlashActivity showSuccessLayout", Integer.valueOf(faceFlashUI.hashCode()));
            FaceFlashPreviewLayout faceFlashPreviewLayout16 = faceFlashUI.f128855e;
            if (faceFlashPreviewLayout16.f128838v.isShowing()) {
                faceFlashPreviewLayout16.f128838v.dismiss();
            }
            faceFlashUI.f128860m = str2;
            lq2.c.g(str2);
            faceFlashUI.Q6(is4.a.d(faceFlashUI.getContext(), R.color.f35552f5));
            try {
                JSONObject jSONObject2 = new JSONObject(str2);
                if (jSONObject2.optBoolean("selfHandle", false)) {
                    try {
                        faceFlashUI.M6(new JSONObject(str2));
                    } catch (Exception e16) {
                        m2.n("MicroMsg.FaceFlashManager", e16, "", new Object[0]);
                    }
                } else {
                    faceFlashUI.f128855e.setVisibility(8);
                    faceFlashUI.f128855e.b();
                    faceFlashUI.f128856f.setVisibility(0);
                    faceFlashUI.f128856f.a();
                    u0 u0Var = t0.f344539d;
                    u uVar = new u(faceFlashUI, jSONObject2);
                    t0 t0Var = (t0) u0Var;
                    t0Var.getClass();
                    t0Var.z(uVar, 1000L, false);
                }
                z = true;
            } catch (JSONException e17) {
                m2.n("MicroMsg.FaceFlashManagerError", e17, "parse face success result error.%s", str2);
            }
            faceFlashPreviewLayout15.f128842z = z;
        }
    }
}
