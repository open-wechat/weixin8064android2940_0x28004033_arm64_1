package com.tencent.mm.plugin.game.model;

import android.os.Bundle;
import com.tencent.mm.plugin.game.model.NotifyGameWebviewOperationListener;
import com.tencent.mm.plugin.wepkg.model.BaseWepkgProcessTask;
import com.tencent.mm.plugin.wepkg.model.WepkgCrossProcessTask;

/* loaded from: classes6.dex */
public class u3 extends com.tencent.mm.plugin.wepkg.model.a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f132051b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f132052c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f132053d;

    public u3(NotifyGameWebviewOperationListener.a aVar, Bundle bundle, boolean z16, com.tencent.mm.ipcinvoker.r rVar) {
        this.f132051b = bundle;
        this.f132052c = z16;
        this.f132053d = rVar;
    }

    @Override // com.tencent.mm.plugin.wepkg.model.a
    public void a(BaseWepkgProcessTask baseWepkgProcessTask) {
        if ((baseWepkgProcessTask instanceof WepkgCrossProcessTask) && baseWepkgProcessTask.f178117f) {
            com.tencent.mm.plugin.wepkg.utils.n.d().postToWorker(new t3(this));
        }
    }
}
