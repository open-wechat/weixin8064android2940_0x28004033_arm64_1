package pv;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.mmdata.rpt.BizMyBizListReportStruct;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.p3;
import com.tencent.pigeon.biz.Conversation;
import com.tencent.pigeon.biz.ConversationListApi;
import com.tencent.pigeon.biz.ConversationListCallbackApi;
import gl.d4;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.ArrayList;
import java.util.Iterator;
import vj.r6;

/* loaded from: classes7.dex */
public final class f implements FlutterPlugin, ActivityAware, ConversationListApi, ht4.x0 {

    /* renamed from: d, reason: collision with root package name */
    public Activity f330863d;

    /* renamed from: e, reason: collision with root package name */
    public ConversationListCallbackApi f330864e;

    /* renamed from: f, reason: collision with root package name */
    public final c f330865f = new c(this);

    public static final Conversation a(f fVar, Cursor cursor) {
        fVar.getClass();
        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
        d3Var.convertFrom(cursor);
        ak1.a aVar = new ak1.a();
        aVar.convertFrom(cursor);
        return new Conversation(d3Var.h1(), d3Var.S0(), aVar.field_digest, Long.valueOf(aVar.field_updateTime), Long.valueOf(d3Var.l1()), Boolean.valueOf((d3Var.getType() & 2048) != 0), Long.valueOf(d3Var.getCreateTime()));
    }

    public static final Cursor b(f fVar, int i16, int i17, int i18) {
        fVar.getClass();
        StringBuilder sb6 = new StringBuilder();
        sb6.append("select rcontact.username, rcontact.nickname, rcontact.verifyFlag, bizinfo.type, rcontact.type, rcontact.createTime, rcontact.lvbuff, BizFollowedContactDigest.updateTime, BizFollowedContactDigest.digest from rcontact left join bizinfo on rcontact.username = bizinfo.username left join BizFollowedContactDigest on rcontact.username = BizFollowedContactDigest.bizUsername");
        fVar.d(sb6);
        fVar.c(sb6);
        if (i16 >= 0) {
            sb6.append(" order by ");
            sb6.append(" case when (rcontact.type & 2048) != 0 then 1 else 0 end desc, ");
            if (i16 == 0) {
                sb6.append("BizFollowedContactDigest.updateTime desc ");
            } else {
                sb6.append("createTime desc ");
            }
        }
        sb6.append(" LIMIT ");
        sb6.append(i18);
        sb6.append(" OFFSET ");
        sb6.append(i17);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        Cursor cursorA = rg0.j1.u().f345459f.a(string, null, 2);
        kotlin.jvm.internal.o.d(cursorA);
        return cursorA;
    }

    public final void c(StringBuilder sb6) {
        ArrayList arrayList = (ArrayList) ph5.n0.T0(nt0.b2.g());
        arrayList.add("gh_9639b5a92773");
        if (!r0.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                sb6.append(" and ");
                sb6.append("rcontact");
                sb6.append(".");
                sb6.append(d4.COL_USERNAME);
                sb6.append(" != '");
                sb6.append(str);
                sb6.append("'");
            }
        }
    }

    public final void d(StringBuilder sb6) {
        sb6.append(" where (");
        sb6.append("rcontact");
        sb6.append(".");
        sb6.append("verifyFlag");
        sb6.append(" & ");
        com.tencent.mm.sdk.platformtools.u2 u2Var = com.tencent.mm.storage.d3.F2;
        sb6.append(8);
        sb6.append(") != 0 ");
        sb6.append(" and (");
        sb6.append("rcontact");
        sb6.append(".");
        sb6.append("type");
        sb6.append(" & ");
        sb6.append(1);
        sb6.append(") != 0 ");
        sb6.append(" and ");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("type");
        sb6.append(" = ");
        sb6.append(0);
    }

    @Override // com.tencent.pigeon.biz.ConversationListApi
    public void doSearch() {
        if (!com.tencent.mm.plugin.websearch.o1.g(0)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlutterBizConversationPlugin", "fts h5 template not avail", null);
            return;
        }
        ((com.tencent.mm.plugin.websearch.r1) ((mh4.b1) bv4.n0.c(mh4.b1.class))).fa(com.tencent.mm.sdk.platformtools.a3.f181960a, new a(this));
    }

    @Override // com.tencent.pigeon.biz.ConversationListApi
    public void enterChattingUI(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(username);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(username, true);
        kotlin.jvm.internal.o.f(d3VarN, "get(...)");
        BizMyBizListReportStruct bizMyBizListReportStruct = new BizMyBizListReportStruct();
        bizMyBizListReportStruct.f52700d = 1L;
        bizMyBizListReportStruct.f52701e = com.tencent.mm.storage.i1.f183472b;
        bizMyBizListReportStruct.f52702f = bizMyBizListReportStruct.b("bizusername", username, true);
        bizMyBizListReportStruct.f52703g = System.currentTimeMillis();
        bizMyBizListReportStruct.f52704h = d3VarN.z2() ? 1L : 0L;
        bizMyBizListReportStruct.k();
        Intent intent = new Intent();
        intent.putExtra("Chat_User", username);
        intent.putExtra("finish_direct", true);
        intent.putExtra("biz_click_item_unread_count", p3VarP != null ? p3VarP.g1() : 0);
        if (gk1.n.f247871a.b()) {
            intent.putExtra("KOpenArticleSceneFromScene", 244);
        } else {
            intent.putExtra("KOpenArticleSceneFromScene", 92);
        }
        intent.putExtra("specific_chat_from_scene", 6);
        if (this.f330863d != null) {
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.h(intent, this.f330863d);
        }
    }

    @Override // com.tencent.pigeon.biz.ConversationListApi
    public void enterProfile(String username, long j16) {
        kotlin.jvm.internal.o.g(username, "username");
        Intent intent = new Intent();
        intent.putExtra("Contact_User", username);
        intent.putExtra("Contact_Scene", (int) j16);
        Context context = this.f330863d;
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    @Override // com.tencent.pigeon.biz.ConversationListApi
    public void fetchDigest() {
        cv.w0.f206343a.b();
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        ConversationListCallbackApi conversationListCallbackApi;
        if ((y0Var instanceof h7) && (obj instanceof String)) {
            if (i16 == 5) {
                ak1.b bVarMa = rj1.z0.ma();
                String username = (String) obj;
                bVarMa.getClass();
                kotlin.jvm.internal.o.g(username, "username");
                bVarMa.delete("BizFollowedContactDigest", "bizUsername=?", new String[]{username});
            }
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n((String) obj, true);
            if (d3VarN == null || !d3VarN.q2() || (conversationListCallbackApi = this.f330864e) == null) {
                return;
            }
            conversationListCallbackApi.reloadData(new d(obj));
        }
    }

    @Override // com.tencent.pigeon.biz.ConversationListApi
    public long getConversationCount() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("select count(*) from rcontact left join bizinfo on rcontact.username = bizinfo.username left join BizFollowedContactDigest on rcontact.username = BizFollowedContactDigest.bizUsername");
        d(sb6);
        c(sb6);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        Cursor cursorA = rg0.j1.u().f345459f.a(string, null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    @Override // com.tencent.pigeon.biz.ConversationListApi
    public void getConversationListOrderByCreateTime(long j16, long j17, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new h.g(this, j16 < 0 ? 0 : (int) j16, j17, new ArrayList(), callback, null), 2, null);
    }

    @Override // com.tencent.pigeon.biz.ConversationListApi
    public void getConversationListOrderByUpdateTime(long j16, long j17, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new h.i(this, j16 < 0 ? 0 : (int) j16, j17, new ArrayList(), callback, null), 2, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f330863d = binding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        ConversationListApi.Companion companion = ConversationListApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        ConversationListApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f330864e = new ConversationListCallbackApi(binaryMessenger2, null, 2, null);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().a(this);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().a(this);
        rj1.z0.ma().add(this.f330865f);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f330863d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f330863d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        ConversationListApi.Companion companion = ConversationListApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        ConversationListApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f330864e = null;
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().e(this);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e(this);
        rj1.z0.ma().remove(this.f330865f);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f330863d = binding.getActivity();
    }

    @Override // com.tencent.pigeon.biz.ConversationListApi
    public void unSubscribeContact(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(username, true);
        vj.o oVarG1 = bu0.x2.Ka().g1(username);
        r6 r6Var = (r6) bv4.n0.c(r6.class);
        Activity activity = this.f330863d;
        e eVar = new e(username);
        ((f7) r6Var).getClass();
        com.tencent.mm.ui.tools.u0.b(oVarG1, activity, d3VarN, false, eVar, 2);
    }
}
