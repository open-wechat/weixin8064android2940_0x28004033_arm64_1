package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.widget.r6;
import com.tencent.mm.plugin.webview.ui.tools.widget.v6;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f172830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f172831e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f172832f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f172833g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r6 f172834h;

    public f2(Context context, LinkedList linkedList, String str, String str2, r6 r6Var) {
        this.f172830d = context;
        this.f172831e = linkedList;
        this.f172832f = str;
        this.f172833g = str2;
        this.f172834h = r6Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Context context = this.f172830d;
        new v6(context).a(this.f172831e, this.f172832f, this.f172833g, context.getString(R.string.l8l), this.f172834h);
    }
}
