package com.tencent.mm.plugin.ilink.net_change;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class g implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f133962d;

    public g(String str) {
        this.f133962d = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        m2.j("MicroMsg.NetworkChangeSubProcessImpl", "hy: %s invokeAsync result: %s", this.f133962d, String.valueOf((Bundle) obj));
    }
}
