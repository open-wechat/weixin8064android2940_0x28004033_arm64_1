package com.tencent.mm.plugin.multitask;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class g1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f141626d;

    public g1(i1 i1Var) {
        this.f141626d = i1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        String str = this.f141626d.f141636d;
        StringBuilder sb6 = new StringBuilder("updateTaskInfoByBitmap invoker callback result:");
        sb6.append(bundle != null ? bundle.getBoolean("result") : false);
        m2.j(str, sb6.toString(), null);
    }
}
