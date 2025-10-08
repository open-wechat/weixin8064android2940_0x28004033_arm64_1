package com.tencent.mm.plugin.webview.model;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.vi5;

/* loaded from: classes6.dex */
public final class j2 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f172921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f172922e;

    public j2(b3 b3Var, Activity activity) {
        this.f172921d = b3Var;
        this.f172922e = activity;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        b3 b3Var = this.f172921d;
        b3Var.getClass();
        Activity activity = this.f172922e;
        kotlin.jvm.internal.o.g(activity, "activity");
        a3 a3Var = b3Var.f172754a;
        if (a3Var == null || intent == null || i16 != 204) {
            return;
        }
        if (intent.getIntExtra(gl.d4.COL_ID, -1) == -1) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthMultiAccountMgr", "[OauthQueue.onActivityResult] START_CREATE_AVATAR_UI_REQUEST_CODE", null);
        u2 u2Var = a3Var.f172733f;
        if (u2Var != null) {
            int intExtra = intent.getIntExtra(gl.d4.COL_ID, -1);
            String stringExtra = intent.getStringExtra("nickname");
            String stringExtra2 = intent.getStringExtra("avatarurl");
            ArrayList arrayList = u2Var.f173069f;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((wd1.h1) it.next()).f390666f = false;
            }
            vi5 vi5Var = u2Var.f173068e;
            String str = vi5Var != null ? vi5Var.f412557d : null;
            kotlin.jvm.internal.o.d(stringExtra2);
            arrayList.add(new wd1.h1(0, stringExtra, "", str, null, true, stringExtra2, intExtra));
            vi5 vi5Var2 = u2Var.f173068e;
            kotlin.jvm.internal.o.d(vi5Var2);
            u2Var.a(vi5Var2, u2Var.f173066c, arrayList, u2Var.f173070g, u2Var.f173071h);
        }
    }
}
