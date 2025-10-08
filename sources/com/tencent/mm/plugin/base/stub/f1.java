package com.tencent.mm.plugin.base.stub;

import com.tencent.mm.plugin.base.stub.WXEntryActivity;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.IOException;

/* loaded from: classes9.dex */
public class f1 implements ds.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f88327a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WXEntryActivity.EntryReceiver f88328b;

    public f1(WXEntryActivity.EntryReceiver entryReceiver, com.tencent.mm.pluginsdk.model.app.m mVar) {
        this.f88328b = entryReceiver;
        this.f88327a = mVar;
    }

    @Override // ds.h0
    public void a(com.tencent.mm.pluginsdk.model.app.m mVar) throws IOException {
        if (mVar == null) {
            mVar = this.f88327a;
        }
        q3 q3Var = WXEntryActivity.EntryReceiver.f88285f;
        this.f88328b.b(mVar);
    }
}
