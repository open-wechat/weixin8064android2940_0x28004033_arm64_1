package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;

/* loaded from: classes.dex */
public final class la extends jj4.a implements com.tencent.mm.ui.v9 {

    /* renamed from: d, reason: collision with root package name */
    public static final la f176205d = new la();

    /* renamed from: e, reason: collision with root package name */
    public static gj4.j f176206e;

    /* renamed from: f, reason: collision with root package name */
    public static gj4.y2 f176207f;

    /* renamed from: g, reason: collision with root package name */
    public static String f176208g;

    /* renamed from: h, reason: collision with root package name */
    public static String f176209h;

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (msg.f247333a.isEmpty()) {
            env.f247399d.c(msg.f247558c, "sendRedCoverAppMsg:fail missing arguments", null);
            return false;
        }
        f176206e = env;
        f176207f = msg;
        String str = (String) msg.f247333a.get("receiveuri");
        f176208g = (String) msg.f247333a.get("session_id");
        f176209h = (String) msg.f247333a.get("cover_id");
        Context context = env.f247396a;
        if (context instanceof MMActivity) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) context;
            mMActivity.mmSetOnActivityResultCallback(this);
            d90.e1 e1Var = (d90.e1) bv4.n0.c(d90.e1.class);
            String string = env.f247396a.getString(R.string.gkc);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            ((c90.r0) e1Var).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MvvmSelectContactFeatureService", "createSendRedCoverAppMsgRecentConversationIntent title:".concat(string), null);
            Intent intent = new Intent(mMActivity, (Class<?>) MvvmContactListUI.class);
            intent.putExtra("titile", string);
            d05.j0.a(intent, d35.j4.class);
            d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.r0.class);
            d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.a0.class);
            d05.j0.a(intent, com.tencent.mm.ui.mvvm.uic.conversation.recent.d1.class);
            d05.j0.a(intent, d35.l3.class);
            d05.j0.a(intent, d35.w2.class);
            d05.j0.a(intent, d35.l2.class);
            intent.putExtra("KEY_IS_HIDE_FORWARD_TO_WEWORK", true);
            intent.putExtra("KSendRedCoverAppMsgRequestUrl", str);
            intent.putExtra("KSendRedCoverAppMsgSessionId", f176208g);
            intent.putExtra("KSendRedCoverAppMsgCoverId", f176209h);
            intent.putExtra("QSRPRecentConversationDataSourceIsBlockOpenIM", true);
            ((com.tencent.mm.feature.wxpay.j) ((gc0.n) bv4.n0.c(gc0.n.class))).getClass();
            ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).getClass();
            d05.j0.a(intent, h13.j.class);
            d05.j0.a(intent, h13.b.class);
            mMActivity.startActivityForResult(intent, 217);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return com.tencent.mm.plugin.appbrand.jsapi.sensor.z.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return com.tencent.mm.plugin.appbrand.jsapi.ic.NAME;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i17 != -1 || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("KEY_FINISH_ACTIVITY_REASON");
        if (kotlin.jvm.internal.o.b(stringExtra, "KEY_FINISH_ACTIVITY_FOR_SEND_APPMSG_SUCCESS")) {
            gj4.j jVar = f176206e;
            if (jVar != null) {
                Context context = jVar.f247396a;
                tw4.u7.h(context, context.getString(R.string.iid));
                gj4.y2 y2Var = f176207f;
                jVar.f247399d.c(y2Var != null ? y2Var.f247558c : null, "sendRedCoverAppMsg:ok ", null);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.o.b(stringExtra, "KEY_FINISH_ACTIVITY_FOR_BACK_PRESSED")) {
            gj4.j jVar2 = f176206e;
            if (jVar2 != null) {
                gj4.y2 y2Var2 = f176207f;
                jVar2.f247399d.c(y2Var2 != null ? y2Var2.f247558c : null, "sendRedCoverAppMsg:cancel ", null);
                return;
            }
            return;
        }
        gj4.j jVar3 = f176206e;
        if (jVar3 != null) {
            gj4.y2 y2Var3 = f176207f;
            jVar3.f247399d.c(y2Var3 != null ? y2Var3.f247558c : null, "sendRedCoverAppMsg:fail ", null);
        }
    }
}
