package com.tencent.mm.plugin.aa.ui;

import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class b4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f68389d;

    /* renamed from: e */
    public final /* synthetic */ String f68390e;

    /* renamed from: f */
    public final /* synthetic */ d4 f68391f;

    public b4(d4 d4Var, String str, String str2) {
        this.f68391f = d4Var;
        this.f68389d = str;
        this.f68390e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        d4 d4Var = this.f68391f;
        if (!d4Var.f68412a) {
            LaunchAAUI launchAAUI = d4Var.f68419h;
            launchAAUI.k7(d4Var.f68413b, d4Var.f68414c, d4Var.f68415d, d4Var.f68416e, d4Var.f68417f, launchAAUI.H, this.f68389d, this.f68390e);
            return;
        }
        LaunchAAUI launchAAUI2 = d4Var.f68419h;
        Context context = d4Var.f68413b;
        String str = d4Var.f68414c;
        int i16 = d4Var.f68415d;
        String str2 = d4Var.f68416e;
        double d16 = d4Var.f68417f;
        ArrayList arrayList = d4Var.f68418g;
        String str3 = this.f68389d;
        String str4 = this.f68390e;
        int i17 = LaunchAAUI.K1;
        launchAAUI2.k7(context, str, i16, str2, d16, arrayList, str3, str4);
    }
}
