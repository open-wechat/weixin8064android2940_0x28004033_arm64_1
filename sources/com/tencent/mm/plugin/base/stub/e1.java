package com.tencent.mm.plugin.base.stub;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.base.stub.WXEntryActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;

/* loaded from: classes5.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f88323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f88324e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WXEntryActivity.EntryReceiver f88325f;

    public e1(WXEntryActivity.EntryReceiver entryReceiver, Context context, Intent intent) {
        this.f88325f = entryReceiver;
        this.f88323d = context;
        this.f88324e = intent;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        WXEntryActivity.EntryReceiver.a(this.f88325f, this.f88323d, this.f88324e);
        m2.j("MicroMsg.WXEntryActivity", "cost:%s", (System.currentTimeMillis() - jCurrentTimeMillis) + "");
    }
}
