package pv;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.pigeon.biz.BizNotificationTabInfo;
import com.tencent.pigeon.biz.NotifyMsg;
import com.tencent.pigeon.biz.NotifyMsgApi;
import com.tencent.pigeon.biz.NotifyMsgCallbackApi;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class z0 implements NotifyMsgApi, FlutterPlugin, ActivityAware {

    /* renamed from: d, reason: collision with root package name */
    public Activity f331039d;

    /* renamed from: e, reason: collision with root package name */
    public NotifyMsgCallbackApi f331040e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.storage.f1 f331041f = new y0(this);

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.pigeon.biz.NotifyMsg a(com.tencent.mm.storage.y0 r28) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pv.z0.a(com.tencent.mm.storage.y0):com.tencent.pigeon.biz.NotifyMsg");
    }

    @Override // com.tencent.pigeon.biz.NotifyMsgApi
    public void addContact(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        qo4.a aVar = new qo4.a();
        aVar.f338459g = false;
        aVar.f338460h = false;
        ((xp4.o) ((xp4.p) ((qo4.m1) bv4.n0.c(qo4.m1.class))).aa(this.f331039d, username, 268, new w0(this, username), aVar)).f();
    }

    @Override // com.tencent.pigeon.biz.NotifyMsgApi
    public void addToPreload(String url, long j16, long j17, String brandUserName, di5.l callback) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(brandUserName, "brandUserName");
        kotlin.jvm.internal.o.g(callback, "callback");
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).c(url, (int) j16, (int) j17, brandUserName, new Object[0]);
    }

    public final List b(List list) {
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a((com.tencent.mm.storage.y0) it.next()));
        }
        return arrayList;
    }

    @Override // com.tencent.pigeon.biz.NotifyMsgApi
    public boolean canUseStyleV2WhenMsgVersion(long j16) {
        com.tencent.mm.pluginsdk.model.c cVar = com.tencent.mm.pluginsdk.model.c.f178957a;
        return r4.M("brandService").getBoolean("k_personalCenterMessageListUseStyleV2_V" + ((int) j16), true);
    }

    @Override // com.tencent.pigeon.biz.NotifyMsgApi
    public BizNotificationTabInfo getNotificationTabInfo() {
        return gk1.n.f247871a.d();
    }

    @Override // com.tencent.pigeon.biz.NotifyMsgApi
    public List getNotifyMsgList(long j16, long j17, long j18) {
        if (j16 != 1) {
            return j17 > 0 ? b(bu0.x2.Sa().g1((int) j18, j17)) : b(bu0.x2.Sa().d1((int) j18));
        }
        com.tencent.mm.storage.n1 n1VarSa = bu0.x2.Sa();
        return b(n1VarSa.R0(n1VarSa.f183627d.l("BizTimeLineSingleMsgInfo", null, "status!=?", new String[]{"4"}, null, null, "createTime DESC ")));
    }

    @Override // com.tencent.pigeon.biz.NotifyMsgApi
    public long getNotifyUnReadCount() {
        return bu0.x2.Sa().m1();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f331039d = binding.getActivity();
        com.tencent.mm.storage.n1 n1VarSa = bu0.x2.Sa();
        n1VarSa.f183628e.a(this.f331041f, Looper.getMainLooper());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        NotifyMsgApi.Companion companion = NotifyMsgApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        NotifyMsgApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f331040e = new NotifyMsgCallbackApi(binaryMessenger2, null, 2, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f331039d = null;
        com.tencent.mm.storage.n1 n1VarSa = bu0.x2.Sa();
        n1VarSa.f183628e.j(this.f331041f);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f331039d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        NotifyMsgApi.Companion companion = NotifyMsgApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        NotifyMsgApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f331040e = null;
    }

    @Override // com.tencent.pigeon.biz.NotifyMsgApi
    public void onItemClick(NotifyMsg msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.storage.y0 y0Var = new com.tencent.mm.storage.y0();
        y0Var.field_talker = msg.getTalker();
        Long msgId = msg.getMsgId();
        kotlin.jvm.internal.o.d(msgId);
        y0Var.field_msgId = msgId.longValue();
        Long dataType = msg.getDataType();
        y0Var.field_type = dataType != null ? (int) dataType.longValue() : 0;
        y0Var.field_content = msg.getMsgContent();
        Long createTime = msg.getCreateTime();
        y0Var.field_createTime = createTime != null ? createTime.longValue() : 0L;
        if (y0Var.field_msgId != 0) {
            String str = y0Var.field_content;
            if (str == null || str.length() == 0) {
                return;
            }
            if (y0Var.I0()) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", y0Var.y0().f183593f);
                intent.putExtra("geta8key_username", y0Var.y0().f183588a);
                intent.putExtra("geta8key_scene", 56);
                oq4.l.j(this.f331039d, "webview", ".ui.tools.WebViewUI", intent, null);
                return;
            }
            if (com.tencent.mm.storage.d2.a(y0Var)) {
                Context context = this.f331039d;
                if (context == null) {
                    context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                }
                kotlin.jvm.internal.o.d(context);
                com.tencent.mm.storage.d2.r(y0Var, context);
                com.tencent.mm.storage.d2.n(y0Var);
                com.tencent.mm.storage.d2.k(y0Var);
                return;
            }
            long j16 = y0Var.field_msgId;
            if (j16 > 0) {
                if (sn0.g0.U0.o(y0Var.field_talker, j16, true).getMsgId() == 0) {
                    Activity activity = this.f331039d;
                    tw4.e1.S(activity, activity != null ? activity.getString(R.string.ali) : null);
                    return;
                }
                Intent intent2 = new Intent();
                intent2.putExtra("Chat_User", y0Var.field_talker);
                intent2.putExtra("finish_direct", true);
                intent2.putExtra("from_global_search", true);
                intent2.putExtra("msg_local_id", y0Var.field_msgId);
                intent2.putExtra("specific_chat_from_scene", 9);
                intent2.putExtra("preChatTYPE", 13);
                oq4.l.u(this.f331039d, ".ui.chatting.ChattingUI", intent2, null);
            }
        }
    }

    @Override // com.tencent.pigeon.biz.NotifyMsgApi
    public boolean onItemDelete(NotifyMsg msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        Long msgId = msg.getMsgId();
        if (msgId == null) {
            return false;
        }
        return bu0.x2.Sa().G0(msgId.longValue(), true, true);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f331039d = binding.getActivity();
    }

    @Override // com.tencent.pigeon.biz.NotifyMsgApi
    public void setHasRead(List list) {
        com.tencent.mm.storage.n1 n1VarSa = bu0.x2.Sa();
        n1VarSa.getClass();
        if (list == null || list.isEmpty()) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        for (int i16 = 0; i16 < list.size(); i16++) {
            if (i16 > 0) {
                sb6.append(",");
            }
            sb6.append(list.get(i16));
        }
        n1VarSa.f183627d.i("BizTimeLineSingleMsgInfo", "update BizTimeLineSingleMsgInfo set status = 4 where msgId IN (" + sb6.toString() + ")");
        com.tencent.mm.storage.d1 d1Var = new com.tencent.mm.storage.d1();
        d1Var.f183308a = com.tencent.mm.storage.e1.UPDATE;
        n1VarSa.x0(d1Var);
    }
}
