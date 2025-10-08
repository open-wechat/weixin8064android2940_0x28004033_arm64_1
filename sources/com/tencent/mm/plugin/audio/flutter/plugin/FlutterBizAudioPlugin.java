package com.tencent.mm.plugin.audio.flutter.plugin;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.biz_audio.BizAudioApi;
import com.tencent.pigeon.biz_audio.BizAudioArticleInfo;
import com.tencent.pigeon.biz_audio.BizStarSnapInfo;
import com.tencent.pigeon.biz_base.BizArticleInfo;
import di5.l;
import gf5.fz;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kf1.v0;
import kf1.w0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.y0;
import qv.e;
import qv.f;
import rg0.j1;
import rj1.f0;
import sj1.u;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/audio/flutter/plugin/FlutterBizAudioPlugin;", "Lcom/tencent/pigeon/biz_audio/BizAudioApi;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Landroidx/lifecycle/v;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FlutterBizAudioPlugin implements BizAudioApi, FlutterPlugin, ActivityAware, v {

    /* renamed from: d, reason: collision with root package name */
    public Activity f86973d;

    @Override // com.tencent.pigeon.biz_audio.BizAudioApi
    public void addToPreload(String url, long j16, long j17, String str) {
        o.g(url, "url");
        ((f0) ((u) j1.s(u.class))).c(url, (int) j16, (int) j17, str, new Object[0]);
    }

    @Override // com.tencent.pigeon.biz_audio.BizAudioApi
    public void addToStar(byte[] listenItemData, boolean z16, BizStarSnapInfo bizStarSnapInfo, l callback) {
        o.g(listenItemData, "listenItemData");
        o.g(callback, "callback");
        try {
            fz from = new fz().parseFrom(listenItemData);
            e eVar = new e(new f(this.f86973d));
            o.d(from);
            eVar.c0(from, z16, null, null, new v0(callback));
        } catch (Exception e16) {
            m2.e("FlutterBizAudioPlugin", "addToStar Exception=" + e16, null);
        }
    }

    @Override // com.tencent.pigeon.biz_audio.BizAudioApi
    public void containsInStar(List listenId, l callback) {
        o.g(listenId, "listenId");
        o.g(callback, "callback");
        l0 l0Var = (l0) n0.c(l0.class);
        ArrayList arrayList = new ArrayList();
        Iterator it = listenId.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
            multiTaskInfo.field_id = str;
            multiTaskInfo.field_type = 24;
            if (((p1) l0Var).sa(multiTaskInfo)) {
                arrayList.add(str);
            }
        }
        m2.j("FlutterBizAudioPlugin", "containsInStar check " + arrayList.size(), null);
        callback.invoke(Result.m310boximpl(Result.m311constructorimpl(arrayList)));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        androidx.lifecycle.o lifecycle;
        o.g(binding, "binding");
        m2.j("FlutterBizAudioPlugin", "onAttachedToActivity", null);
        Activity activity = binding.getActivity();
        this.f86973d = activity;
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity == null || (lifecycle = mMActivity.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        BizAudioApi.Companion companion = BizAudioApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizAudioApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        androidx.lifecycle.o lifecycle;
        StringBuilder sb6 = new StringBuilder("onDetachedFromActivity ");
        Activity activity = this.f86973d;
        sb6.append(activity != null ? Boolean.valueOf(activity.isFinishing()) : null);
        m2.j("FlutterBizAudioPlugin", sb6.toString(), null);
        Activity activity2 = this.f86973d;
        MMActivity mMActivity = activity2 instanceof MMActivity ? (MMActivity) activity2 : null;
        if (mMActivity != null && (lifecycle = mMActivity.getLifecycle()) != null) {
            lifecycle.c(this);
        }
        this.f86973d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f86973d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        BizAudioApi.Companion companion = BizAudioApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizAudioApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        this.f86973d = binding.getActivity();
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) {
        o.g(source, "source");
        o.g(event, "event");
        m2.j("FlutterBizAudioPlugin", "onStateChanged() event = " + event, null);
    }

    @Override // com.tencent.pigeon.biz_audio.BizAudioApi
    public void openUrl(BizAudioArticleInfo info) {
        o.g(info, "info");
        kotlinx.coroutines.l.d(y0.b(), null, null, new w0(null), 3, null);
        cv.w0 w0Var = cv.w0.f206343a;
        BizArticleInfo bizArticleInfo = new BizArticleInfo(info.getMsgId(), info.getSvrId(), info.getPos(), info.getPosInCard(), info.getOpenScene(), info.getSubScene(), info.getUrl(), info.getItemShowType(), info.getUserName(), info.getNickName(), info.getTitle(), info.getCoverUrl(), info.getBizFinderEnterId(), info.getRankSessionId(), info.getMsgLocalId(), info.getBizSessionId(), info.getJumpPaths(), info.getHideShareMenu());
        Context context = this.f86973d;
        if (context == null) {
            context = a3.f181960a;
        }
        o.d(context);
        w0Var.n(bizArticleInfo, context);
    }

    @Override // com.tencent.pigeon.biz_audio.BizAudioApi
    public void removeStar(byte[] listenItemData, l callback) {
        o.g(listenItemData, "listenItemData");
        o.g(callback, "callback");
        if (((p1) ((l0) n0.c(l0.class))).da()) {
            try {
                fz from = new fz().parseFrom(listenItemData);
                e eVar = new e(new f(this.f86973d));
                String listenId = from.getListenId();
                o.f(listenId, "getListenId(...)");
                eVar.d0(listenId, this.f86973d);
                Result.Companion companion = Result.INSTANCE;
                callback.invoke(Result.m310boximpl(Result.m311constructorimpl(oh5.f0.f319900a)));
            } catch (Exception e16) {
                m2.e("FlutterBizAudioPlugin", "removeStar Exception=" + e16, null);
            }
        }
    }
}
