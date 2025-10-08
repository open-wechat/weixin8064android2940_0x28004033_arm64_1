package com.tencent.xweb;

import android.app.Activity;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class q implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ int f204495a;

    /* renamed from: b */
    public final /* synthetic */ hg5.y f204496b;

    /* renamed from: c */
    public final /* synthetic */ String f204497c;

    /* renamed from: d */
    public final /* synthetic */ String f204498d;

    /* renamed from: e */
    public final /* synthetic */ String f204499e;

    /* renamed from: f */
    public final /* synthetic */ boolean f204500f;

    /* renamed from: g */
    public final /* synthetic */ j f204501g;

    /* renamed from: h */
    public final /* synthetic */ HashMap f204502h;

    /* renamed from: i */
    public final /* synthetic */ q1 f204503i;

    /* renamed from: j */
    public final /* synthetic */ Activity f204504j;

    /* renamed from: k */
    public final /* synthetic */ ViewGroup f204505k;

    /* renamed from: l */
    public final /* synthetic */ o1 f204506l;

    /* renamed from: m */
    public final /* synthetic */ ValueCallback f204507m;

    public q(int i16, hg5.y yVar, String str, String str2, String str3, boolean z16, j jVar, HashMap map, q1 q1Var, Activity activity, ViewGroup viewGroup, o1 o1Var, ValueCallback valueCallback) {
        this.f204495a = i16;
        this.f204496b = yVar;
        this.f204497c = str;
        this.f204498d = str2;
        this.f204499e = str3;
        this.f204500f = z16;
        this.f204501g = jVar;
        this.f204502h = map;
        this.f204503i = q1Var;
        this.f204504j = activity;
        this.f204505k = viewGroup;
        this.f204506l = o1Var;
        this.f204507m = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        t.c(((Integer) obj).intValue(), this.f204495a, this.f204496b, this.f204497c, this.f204498d, this.f204499e, this.f204500f, this.f204501g, this.f204502h, this.f204503i, this.f204504j, this.f204505k, this.f204506l, this.f204507m);
    }
}
