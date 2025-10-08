package com.tencent.mm.app.plugin;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.e1;

/* loaded from: classes7.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f51048d;

    public c(e eVar) {
        this.f51048d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.AddContact", "startShowLoading", null);
        e eVar = this.f51048d;
        Context context = eVar.f51051e;
        eVar.f51052f = e1.P(context, context.getString(R.string.f46545yv), eVar.f51051e.getString(R.string.f46576zq), true, true, new b(this));
    }
}
