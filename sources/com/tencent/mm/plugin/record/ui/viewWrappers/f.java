package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.content.Context;
import com.tencent.mm.R;
import rd5.t0;

/* loaded from: classes13.dex */
public class f implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f146291a;

    public f(g gVar) {
        this.f146291a = gVar;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        Context context = this.f146291a.f146292d.f146294d;
        co.a.makeText(context, context.getString(R.string.f46985bm2, mt4.c.c(str2)), 1).show();
        ((t0) t0.f344539d).g(new e(this, str2));
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        Context context = this.f146291a.f146292d.f146294d;
        co.a.makeText(context, context.getString(R.string.ccq), 1).show();
    }
}
