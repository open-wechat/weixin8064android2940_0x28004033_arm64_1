package com.tencent.mm.plugin.base.stub;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.base.stub.WXEntryActivity;
import java.io.IOException;

/* loaded from: classes9.dex */
public class d1 extends sg0.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f88308d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f88309e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WXEntryActivity.EntryReceiver f88310f;

    public d1(WXEntryActivity.EntryReceiver entryReceiver, Context context, Intent intent) {
        this.f88310f = entryReceiver;
        this.f88308d = context;
        this.f88309e = intent;
    }

    @Override // sg0.t
    public void b() throws IOException {
        WXEntryActivity.EntryReceiver.a(this.f88310f, this.f88308d, this.f88309e);
    }
}
