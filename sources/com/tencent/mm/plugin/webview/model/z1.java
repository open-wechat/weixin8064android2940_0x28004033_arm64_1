package com.tencent.mm.plugin.webview.model;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.vi5;

/* loaded from: classes6.dex */
public class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f173161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f173162e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f173163f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f173164g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Dialog f173165h;

    public z1(h2 h2Var, Context context, Bundle bundle, int i16, Dialog dialog) {
        this.f173161d = h2Var;
        this.f173162e = context;
        this.f173163f = bundle;
        this.f173164g = i16;
        this.f173165h = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        h2 webviewDelegate = this.f173161d;
        if (((com.tencent.mm.plugin.webview.core.n2) webviewDelegate).f171866c != null) {
            b3 b3Var = ((com.tencent.mm.plugin.webview.core.n2) webviewDelegate).f171866c;
            b3Var.getClass();
            Context ct5 = this.f173162e;
            kotlin.jvm.internal.o.g(ct5, "ct");
            Bundle resp = this.f173163f;
            kotlin.jvm.internal.o.g(resp, "resp");
            kotlin.jvm.internal.o.g(webviewDelegate, "webviewDelegate");
            if (ct5 instanceof MutableContextWrapper) {
                ct5 = ((MutableContextWrapper) ct5).getBaseContext();
                kotlin.jvm.internal.o.f(ct5, "getBaseContext(...)");
            }
            if (ct5 instanceof Activity) {
                int i16 = b3Var.f172755b;
                int i17 = this.f173164g;
                if (i16 != i17 && b3Var.f172754a != null) {
                    b3Var.c();
                }
                b3Var.f172755b = i17;
                if (b3Var.f172754a == null) {
                    String strC = ((com.tencent.mm.plugin.webview.core.n2) webviewDelegate).c();
                    WeakReference weakReference = new WeakReference(ct5);
                    Dialog dialog = this.f173165h;
                    b3Var.f172754a = new a3(b3Var, weakReference, dialog != null ? new WeakReference(dialog) : null, strC);
                }
                a3 a3Var = b3Var.f172754a;
                kotlin.jvm.internal.o.d(a3Var);
                int i18 = 0;
                if (!(a3Var.f172732e == null)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthMultiAccountMgr", "[showDialogQueue] repeat call", null);
                    return;
                }
                b3Var.f172756c = new WeakReference(webviewDelegate);
                a3 a3Var2 = b3Var.f172754a;
                if (a3Var2 != null) {
                    a3Var2.f172732e = resp;
                    Serializable serializable = resp.getSerializable("scope_list");
                    kotlin.jvm.internal.o.e(serializable, "null cannot be cast to non-null type java.util.ArrayList<kotlin.ByteArray>");
                    LinkedList linkedListA = i2.a((ArrayList) serializable);
                    a3Var2.f172730c = linkedListA;
                    a3Var2.f172737j.getClass();
                    if (!x8.L0(linkedListA) && linkedListA.size() != 1) {
                        Iterator it = linkedListA.iterator();
                        int i19 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            int i26 = i19 + 1;
                            if (i19 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            if (kotlin.jvm.internal.o.b(((vi5) next).f412557d, "snsapi_userinfo")) {
                                i18 = i19;
                                break;
                            }
                            i19 = i26;
                        }
                        if (i18 > 0) {
                            linkedListA.addFirst(linkedListA.remove(i18));
                        }
                    }
                    a3Var2.b();
                }
            }
        }
    }
}
