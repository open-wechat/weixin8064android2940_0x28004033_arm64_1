package com.tencent.mm.plugin.finder.webview;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.sdk.platformtools.m2;
import dl.s3;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class r0 implements com.tencent.mm.plugin.scanner.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f128725a;

    public r0(n1 n1Var) {
        this.f128725a = n1Var;
    }

    @Override // com.tencent.mm.plugin.scanner.e0
    public void a(ArrayList arrayList, ImageQBarDataBean imageQBarDataBean, boolean z16) {
        n1 n1Var = this.f128725a;
        n1Var.b(4, imageQBarDataBean);
        DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
        Activity activity = (Activity) n1Var.c();
        s3 s3Var = dealQBarStrEvent.f51426g;
        s3Var.f214054b = activity;
        s3Var.f214053a = imageQBarDataBean.f149281d;
        s3Var.f214055c = imageQBarDataBean.f149282e;
        s3Var.f214056d = imageQBarDataBean.f149283f;
        s3Var.f214065m = imageQBarDataBean.f149289o;
        s3Var.f214061i = 40;
        s3Var.f214071s = imageQBarDataBean.f149288n;
        s3Var.f214070r = imageQBarDataBean.f149287m;
        s3Var.f214069q = imageQBarDataBean.f149292r;
        Bundle bundle = new Bundle();
        s3Var.f214064l = bundle;
        m2.j("MicroMsg.WebViewLongClickHelper", "addStatInfo4AppBrand, from h5", null);
        bundle.putInt("LaunchCodeScene_ScanScene", 3);
        dealQBarStrEvent.e();
        com.tencent.mm.plugin.scanner.c0.f149383a.b(n1Var.f128708k.longValue(), z16 ? 1 : 2, arrayList, imageQBarDataBean, n1Var.f128709l.longValue(), 1, n1Var.d());
        n1Var.b(4, imageQBarDataBean);
        n1Var.f128698a.clear();
    }

    @Override // com.tencent.mm.plugin.scanner.e0
    public void b(ArrayList arrayList) {
        com.tencent.mm.plugin.scanner.c0 c0Var = com.tencent.mm.plugin.scanner.c0.f149383a;
        n1 n1Var = this.f128725a;
        c0Var.b(n1Var.f128708k.longValue(), 3, arrayList, null, n1Var.f128709l.longValue(), 1, n1Var.d());
        n1Var.f128698a.clear();
    }
}
