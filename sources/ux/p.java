package ux;

import android.app.Activity;
import android.content.Intent;
import android.os.Looper;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.midas.api.request.APMidasDirectRequest;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.EcsGiftNotifyEvent;
import com.tencent.mm.plugin.address.ui.WalletAddAddressUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.pigeon.ecs.EcsAddressStruct;
import com.tencent.pigeon.ecs.EcsAppPayInfo;
import com.tencent.pigeon.ecs.EcsAppPayResult;
import com.tencent.pigeon.ecs.EcsGiftStatusInfoForUpdate;
import com.tencent.pigeon.ecs.EcsNativeApi;
import com.tencent.pigeon.ecs.EcsNativeGiftResendResult;
import com.tencent.pigeon.ecs.EcsNativeRouterRequest;
import com.tencent.pigeon.ecs.EcsNativeRouterResponse;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gf5.b6;
import gf5.d6;
import gf5.e6;
import gf5.x5;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONException;
import org.json.JSONObject;
import urgen.ur_E2DE.UR_1344;

/* loaded from: classes12.dex */
public final class p implements EcsNativeApi, ActivityAware, FlutterPlugin {

    /* renamed from: d */
    public Activity f376637d;

    public final void a(long j16, String str, String str2, di5.l lVar) {
        Result.Companion companion = Result.INSTANCE;
        lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new EcsNativeRouterResponse(Long.valueOf(j16), str, str2))));
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void addNewAddress(boolean z16, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        Activity activity = this.f376637d;
        if (activity == null) {
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("activity is null")))));
        } else {
            bz.h hVarA = bz.h.f18670b.a(activity);
            hVarA.a().add(new vx.b(callback));
            oq4.l.n(activity, "address", ".ui.WalletAddAddressUI", null, 4360);
        }
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void callAppPay(EcsAppPayInfo payInfo, di5.l callback) {
        kotlin.jvm.internal.o.g(payInfo, "payInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        String payPackage = payInfo.getPayPackage();
        String orderId = payInfo.getOrderId();
        if (x8.K0(payPackage) || x8.K0(orderId)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EcsGiftFlutterPlugin", "callAppPay error, payPackage or orderId is empty", null);
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(new EcsAppPayResult(-1L, "payPackage or orderId invalid", null, 4, null))));
            return;
        }
        gc0.p pVar = (gc0.p) bv4.n0.c(gc0.p.class);
        Activity activity = this.f376637d;
        m mVar = new m(orderId, callback);
        com.tencent.mm.feature.wxpay.m mVar2 = (com.tencent.mm.feature.wxpay.m) pVar;
        mVar2.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPayMidasFeatureService", "midasDirectPay", null);
        if (activity == null || x8.K0(payPackage)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPayMidasFeatureService", "midasDirectPay activity or payInfo invalid", null);
            mVar.a(-1, "activity or payInfo invalid");
        } else {
            APMidasDirectRequest aPMidasDirectRequest = new APMidasDirectRequest();
            aPMidasDirectRequest.payInfo = payPackage;
            APMidasPayAPI.directWxPay(activity, aPMidasDirectRequest, new com.tencent.mm.feature.wxpay.l(mVar2, mVar, payPackage));
        }
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void editAddress(EcsAddressStruct address, boolean z16, di5.l callback) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(address, "address");
        kotlin.jvm.internal.o.g(callback, "callback");
        Activity activity = this.f376637d;
        if (activity != null) {
            bz.h.f18670b.a(activity).a().add(new vx.c(callback, address));
            vr.q1 q1Var = (vr.q1) bv4.n0.c(vr.q1.class);
            Long addressId = address.getAddressId();
            int iLongValue = addressId != null ? (int) addressId.longValue() : 0;
            ((m01.b) q1Var).getClass();
            Intent intent = new Intent();
            intent.setClass(activity, WalletAddAddressUI.class);
            intent.putExtra("address_id", iLongValue);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4361);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/address/app/AddrFeatureService", "launchEditAddressUIForResult", "(Landroid/app/Activity;II)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("activity is null")))));
        }
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void enableGiftPageSwipe() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftFlutterPlugin", "enableGiftPageSwipe", null);
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void getAllAddress(boolean z16, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ((m01.b) ((vr.q1) bv4.n0.c(vr.q1.class))).aa(new vx.d(callback));
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public String getEcsGiftImgCacheDirectory() {
        String strValueOf = String.valueOf((String) ((oh5.n) ((d1) ((ox.x1) bv4.n0.c(ox.x1.class))).f376532d).getValue());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftFlutterPlugin", "getEcsGiftImgCacheDirectory, dir: ".concat(strValueOf), null);
        return strValueOf;
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public String getSearchtExtraSessionData() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void launchSearch(String extData, di5.l callback) {
        kotlin.jvm.internal.o.g(extData, "extData");
        kotlin.jvm.internal.o.g(callback, "callback");
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void markBoxUnwrap(String str, long j16) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftFlutterPlugin", "markBoxUnwrap, giftMsgId is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftFlutterPlugin", "markBoxUnwrap, giftMsgId:" + str + ", sendType:" + j16, null);
        int i16 = (int) j16;
        if (i16 == 0 || i16 == 1) {
            wx.f fVarA = wx.d.f417803a.a();
            kotlin.jvm.internal.o.d(str);
            fVarA.R0(str, true);
            return;
        }
        wx.f fVarA2 = wx.d.f417803a.a();
        kotlin.jvm.internal.o.d(str);
        fVarA2.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgRecordStorage", "updateOrInsertHasMsgClicked, isInsertNew:true", null);
        if (fVarA2.O0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgRecordStorage", "updateOrInsertHasMsgClicked, is insert new is true, update directly", null);
            fVarA2.R0(str, true);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgRecordStorage", "updateOrInsertHasMsgClicked, is insert new is true, insert new", null);
            fVarA2.G0(str, 0L, "", true, "");
        }
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void nativeRouter(EcsNativeRouterRequest request, di5.l callback) throws JSONException {
        Activity activity;
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftFlutterPlugin", "nativeRouter", null);
        if (x8.K0(request.getParams())) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EcsGiftFlutterPlugin", "nativeRouter error, params invalid", null);
            a(-1L, "", "", callback);
            return;
        }
        try {
            String params = request.getParams();
            kotlin.jvm.internal.o.d(params);
            JSONObject jSONObject = new JSONObject(params);
            int i16 = jSONObject.getInt("recipientType");
            Long type = request.getType();
            x5 x5VarDa = type != null ? ((d1) ((ox.x1) bv4.n0.c(ox.x1.class))).da(type.longValue(), i16) : null;
            if (x5VarDa == null || (activity = this.f376637d) == null) {
                return;
            }
            np.a aVar = new np.a(activity);
            aVar.c(jSONObject);
            aVar.d(jSONObject);
            Long type2 = request.getType();
            tx.a[] aVarArr = tx.a.f367896d;
            if (type2 != null && type2.longValue() == 7) {
                b6 b6VarC = aVar.f313046b.c();
                b6VarC.f238489e = true;
                b6VarC.f238497p[2] = true;
            } else {
                aVar.f313047c = new n(this, callback);
            }
            ((hy.e) ((np.m) bv4.n0.c(np.m.class))).aa(aVar, x5VarDa, new o(request, this, callback));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.EcsGiftFlutterPlugin", e16, "", new Object[0]);
            a(1L, "", "", callback);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f376637d = binding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftFlutterPlugin", "onAttachedToEngine", null);
        EcsNativeApi.Companion companion = EcsNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        EcsNativeApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f376637d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f376637d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftFlutterPlugin", "onDetachedFromEngine", null);
        EcsNativeApi.Companion companion = EcsNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        EcsNativeApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void onEcsGiftResendCompleted(EcsNativeGiftResendResult result) {
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(result, "result");
        q qVar = (q) ((z2) bv4.n0.c(z2.class));
        qVar.getClass();
        qVar.f376642e.getClass();
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("Ecs.Gift.Live.EcsGiftInLiveMonitor", "onFinishResend, seqId: " + result.getSeqId() + ", errCode: " + result.getErrCode(), null);
        try {
            Result.Companion companion = Result.INSTANCE;
            oh5.l[] lVarArr = new oh5.l[4];
            w0[] w0VarArr = w0.f376667d;
            lVarArr[0] = new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, String.valueOf(1));
            lVarArr[1] = new oh5.l(TPReportKeys.Common.COMMON_STEP, "resend_end");
            String seqId = result.getSeqId();
            if (seqId == null) {
                seqId = "";
            }
            lVarArr[2] = new oh5.l("seqId", seqId);
            lVarArr[3] = new oh5.l("errCode", String.valueOf(result.getErrCode()));
            String string = new JSONObject(ph5.c1.j(lVarArr)).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            String strR = wk5.i0.r(string, ";", ",", false);
            int i16 = et1.y.f223837d;
            et1.x xVar = (et1.x) UR_1344.UR_1332();
            if (xVar != null) {
                UR_1344.UR_A921(((et1.y) xVar).getCppPointer(), 30, 1, strR);
                f0Var = oh5.f0.f319900a;
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            com.tencent.mm.sdk.platformtools.m2.n("Ecs.Gift.Live.EcsGiftInLiveMonitor", thM314exceptionOrNullimpl, "onFinishResend", new Object[0]);
        }
        String seqId2 = result.getSeqId();
        if (seqId2 != null) {
            s.e.a(qVar.f376641d.get(seqId2));
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f376637d = binding.getActivity();
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void openUrl(String str) {
        if (x8.K0(str)) {
            return;
        }
        Activity activity = this.f376637d;
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.j(activity, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void publishEcsGiftOpenEvent(long j16, String eventId, String str, di5.l callback) {
        kotlin.jvm.internal.o.g(eventId, "eventId");
        kotlin.jvm.internal.o.g(callback, "callback");
        ox.q1 q1Var = (ox.q1) bv4.n0.c(ox.q1.class);
        e6 e6VarA = e6.a((int) j16);
        kotlin.jvm.internal.o.f(e6VarA, "forNumber(...)");
        d6 d6Var = new d6();
        d6Var.f239211f = str;
        d6Var.f239213h[3] = true;
        ((d) q1Var).da(eventId, e6VarA, d6Var);
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void publishEscGiftNotifyEvent(long j16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftFlutterPlugin", "publishEscGiftNotifyEvent, eventType:" + j16, null);
        EcsGiftNotifyEvent ecsGiftNotifyEvent = new EcsGiftNotifyEvent();
        ecsGiftNotifyEvent.f51445g.f213483a = (int) j16;
        ecsGiftNotifyEvent.b(Looper.getMainLooper());
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void selectAddress(boolean z16, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        Activity activity = this.f376637d;
        if (activity == null) {
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new Throwable("selectAddress activity null")))));
            return;
        }
        bz.h hVarA = bz.h.f18670b.a(activity);
        hVarA.a().add(new vx.e(callback));
        Intent intent = new Intent();
        intent.putExtra("pageTitle", R.string.nca);
        intent.putExtra("launch_from_ecs_gift", true);
        intent.putExtra("KEY_ITEM_SHOW_EDIT", true);
        oq4.l.o(activity, "address", ".ui.WalletSelectAddrUI", intent, 4359, false);
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void selectContact(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void sendLocalGiftMessage(String str, String str2, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void updateEcsGiftMsgStatus(String giftMsgId, EcsGiftStatusInfoForUpdate statusInfo, di5.l callback) {
        kotlin.jvm.internal.o.g(giftMsgId, "giftMsgId");
        kotlin.jvm.internal.o.g(statusInfo, "statusInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        o0 o0Var = (o0) ((ox.r1) bv4.n0.c(ox.r1.class));
        o0Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).h(new m0(statusInfo, giftMsgId, o0Var), "MicroMsg.EcsGiftMsgService");
    }
}
