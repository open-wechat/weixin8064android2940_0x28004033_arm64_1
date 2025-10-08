package com.tencent.xweb;

import android.app.Activity;
import android.webkit.ValueCallback;
import android.widget.TextView;
import com.tencent.xwebsdk.R;
import gg5.w3;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class o implements hg5.o {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f204336a;

    /* renamed from: b */
    public final /* synthetic */ WeakReference f204337b;

    /* renamed from: c */
    public final /* synthetic */ String f204338c;

    /* renamed from: d */
    public final /* synthetic */ WeakReference f204339d;

    /* renamed from: e */
    public final /* synthetic */ hg5.y f204340e;

    /* renamed from: f */
    public final /* synthetic */ int f204341f;

    /* renamed from: g */
    public final /* synthetic */ String f204342g;

    /* renamed from: h */
    public final /* synthetic */ String f204343h;

    /* renamed from: i */
    public final /* synthetic */ boolean f204344i;

    /* renamed from: j */
    public final /* synthetic */ j f204345j;

    /* renamed from: k */
    public final /* synthetic */ HashMap f204346k;

    /* renamed from: l */
    public final /* synthetic */ q1 f204347l;

    /* renamed from: m */
    public final /* synthetic */ o1 f204348m;

    /* renamed from: n */
    public final /* synthetic */ ValueCallback f204349n;

    /* renamed from: o */
    public final /* synthetic */ Activity f204350o;

    /* renamed from: p */
    public final /* synthetic */ boolean f204351p;

    public o(WeakReference weakReference, WeakReference weakReference2, String str, WeakReference weakReference3, hg5.y yVar, int i16, String str2, String str3, boolean z16, j jVar, HashMap map, q1 q1Var, o1 o1Var, ValueCallback valueCallback, Activity activity, boolean z17) {
        this.f204336a = weakReference;
        this.f204337b = weakReference2;
        this.f204338c = str;
        this.f204339d = weakReference3;
        this.f204340e = yVar;
        this.f204341f = i16;
        this.f204342g = str2;
        this.f204343h = str3;
        this.f204344i = z16;
        this.f204345j = jVar;
        this.f204346k = map;
        this.f204347l = q1Var;
        this.f204348m = o1Var;
        this.f204349n = valueCallback;
        this.f204350o = activity;
        this.f204351p = z17;
    }

    @Override // hg5.o
    public void a() {
        w3.f("FileReaderXWeb", "onXWalkPluginUpdateStarted");
    }

    @Override // hg5.o
    public void b(int i16) {
        w3.f("FileReaderXWeb", "onXWalkPluginUpdateProgress " + i16);
        Activity activity = (Activity) this.f204336a.get();
        TextView textView = (TextView) this.f204337b.get();
        if (activity == null || activity.isDestroyed() || textView == null) {
            return;
        }
        textView.setText(activity.getString(R.string.xweb_file_reader_plugin_downloading) + i16 + "%");
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x01a3  */
    @Override // hg5.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(int r32) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.o.c(int):void");
    }
}
