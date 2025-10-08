package com.tencent.xweb;

import android.app.Activity;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class r implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ int f204517a;

    /* renamed from: b */
    public final /* synthetic */ hg5.y f204518b;

    /* renamed from: c */
    public final /* synthetic */ String f204519c;

    /* renamed from: d */
    public final /* synthetic */ String f204520d;

    /* renamed from: e */
    public final /* synthetic */ String f204521e;

    /* renamed from: f */
    public final /* synthetic */ boolean f204522f;

    /* renamed from: g */
    public final /* synthetic */ j f204523g;

    /* renamed from: h */
    public final /* synthetic */ HashMap f204524h;

    /* renamed from: i */
    public final /* synthetic */ q1 f204525i;

    /* renamed from: j */
    public final /* synthetic */ Activity f204526j;

    /* renamed from: k */
    public final /* synthetic */ ViewGroup f204527k;

    /* renamed from: l */
    public final /* synthetic */ o1 f204528l;

    /* renamed from: m */
    public final /* synthetic */ ValueCallback f204529m;

    public r(int i16, hg5.y yVar, String str, String str2, String str3, boolean z16, j jVar, HashMap map, q1 q1Var, Activity activity, ViewGroup viewGroup, o1 o1Var, ValueCallback valueCallback) {
        this.f204517a = i16;
        this.f204518b = yVar;
        this.f204519c = str;
        this.f204520d = str2;
        this.f204521e = str3;
        this.f204522f = z16;
        this.f204523g = jVar;
        this.f204524h = map;
        this.f204525i = q1Var;
        this.f204526j = activity;
        this.f204527k = viewGroup;
        this.f204528l = o1Var;
        this.f204529m = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        t.c(((Integer) obj).intValue(), this.f204517a, this.f204518b, this.f204519c, this.f204520d, this.f204521e, this.f204522f, this.f204523g, this.f204524h, this.f204525i, this.f204526j, this.f204527k, this.f204528l, this.f204529m);
    }
}
