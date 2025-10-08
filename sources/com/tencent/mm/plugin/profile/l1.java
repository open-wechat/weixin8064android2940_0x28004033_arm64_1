package com.tencent.mm.plugin.profile;

import android.content.Intent;
import com.tencent.mm.storage.d3;
import nt0.n8;

@cv4.b
/* loaded from: classes7.dex */
public class l1 extends bv4.w {

    /* renamed from: e, reason: collision with root package name */
    public static d3 f144839e;

    /* renamed from: f, reason: collision with root package name */
    public static Boolean f144840f;

    /* renamed from: g, reason: collision with root package name */
    public static Boolean f144841g;

    /* renamed from: d, reason: collision with root package name */
    public gg3.a f144842d = null;

    public static int aa(Intent intent) {
        if (intent != null) {
            return intent.getIntExtra("CONTACT_INFO_UI_SOURCE", 0);
        }
        return 0;
    }

    public static gg3.a da() {
        rg0.j1.b().c();
        l1 l1Var = (l1) bv4.n0.c(l1.class);
        if (l1Var.f144842d == null && rg0.j1.a()) {
            synchronized (l1.class) {
                if (l1Var.f144842d == null) {
                    l1Var.f144842d = new gg3.a(n8.b().t());
                }
            }
        }
        return l1Var.f144842d;
    }

    public static void fa(Intent intent, int i16, int i17, String str) {
        ((rd5.t0) rd5.t0.f344539d).j(new k1(intent, i16, i17, str), 100L);
    }
}
