package com.tencent.mm.plugin.multitask;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class n1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f141662d;

    public n1(p1 p1Var) {
        this.f141662d = p1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        String str = this.f141662d.f141668d;
        StringBuilder sb6 = new StringBuilder("reportMultiTaskInfo invoker callback result:");
        sb6.append(bundle != null ? bundle.getBoolean("result") : false);
        m2.j(str, sb6.toString(), null);
    }
}
