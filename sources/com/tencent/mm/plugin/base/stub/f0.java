package com.tencent.mm.plugin.base.stub;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import com.tencent.mm.pluginsdk.model.app.p5;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes9.dex */
public class f0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WXCommProvider f88326a;

    public f0(WXCommProvider wXCommProvider) {
        this.f88326a = wXCommProvider;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        p5 p5Var;
        ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).getClass();
        if (System.currentTimeMillis() - p5.f178799i >= 600000) {
            m2.e("MicroMsg.AppUtil", "hy: get comm model time expired", null);
            p5Var = null;
        } else {
            p5Var = p5.f178798h;
        }
        if (p5Var != null) {
            m2.j("MicroMsg.WXCommProvider", "hy: has wxcomm query request. start to continue requesting", null);
            Cursor cursorB = this.f88326a.b(p5Var.f178800a, p5Var.f178801b, p5Var.f178802c, p5Var.f178803d, p5Var.f178804e, p5Var.f178805f, p5Var.f178806g);
            if (cursorB != null) {
                cursorB.close();
            }
            p5.f178798h = null;
            p5.f178799i = -1L;
        }
    }
}
