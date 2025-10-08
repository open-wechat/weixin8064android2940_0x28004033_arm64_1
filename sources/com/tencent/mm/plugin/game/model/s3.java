package com.tencent.mm.plugin.game.model;

import android.os.Bundle;
import com.tencent.mm.plugin.game.model.NotifyGameWebviewOperationListener;

/* loaded from: classes6.dex */
public class s3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f132004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f132005e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f132006f;

    public s3(NotifyGameWebviewOperationListener.a aVar, Bundle bundle, boolean z16, com.tencent.mm.ipcinvoker.r rVar) {
        this.f132004d = bundle;
        this.f132005e = z16;
        this.f132006f = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        NotifyGameWebviewOperationListener.d(this.f132004d, this.f132005e, this.f132006f);
    }
}
