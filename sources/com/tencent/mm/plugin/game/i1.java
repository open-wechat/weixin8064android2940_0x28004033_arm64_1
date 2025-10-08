package com.tencent.mm.plugin.game;

import android.content.Context;
import com.tencent.mm.app.l2;
import com.tencent.mm.opensdk.utils.Log;

@cv4.b
/* loaded from: classes6.dex */
public final class i1 extends bv4.w implements vt2.q1 {

    /* renamed from: f, reason: collision with root package name */
    public de5.c f131054f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f131055g;

    /* renamed from: d, reason: collision with root package name */
    public String f131052d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f131053e = "";

    /* renamed from: h, reason: collision with root package name */
    public boolean f131056h = true;

    /* renamed from: i, reason: collision with root package name */
    public final l2 f131057i = new e1(this);

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean aa(com.tencent.mm.plugin.game.i1 r13) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.i1.aa(com.tencent.mm.plugin.game.i1):boolean");
    }

    public static final void da(i1 i1Var) {
        String str = i1Var.f131052d;
        if (str == null || str.length() == 0) {
            return;
        }
        Log.i("MicroMsg.GameLiteAppStoreService", "releaseStore, AppId: " + i1Var.f131052d);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jd(i1Var.f131052d);
        i1Var.f131052d = "";
        i1Var.f131053e = "";
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Log.i("MicroMsg.GameLiteAppStoreService", "onAccountInitialized");
        super.onAccountInitialized(context);
        com.tencent.mm.app.x.INSTANCE.a(this.f131057i);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Log.i("MicroMsg.GameLiteAppStoreService", "onAccountReleased");
        ((rd5.t0) rd5.t0.f344539d).h(new g1(this), "GameLiteAppStoreService.SerialQueue");
        com.tencent.mm.app.x.INSTANCE.p(this.f131057i);
        super.onAccountReleased(context);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Log.i("MicroMsg.GameLiteAppStoreService", "onCreate");
        super.onCreate(context);
    }
}
