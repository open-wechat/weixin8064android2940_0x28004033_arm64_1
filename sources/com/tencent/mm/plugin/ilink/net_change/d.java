package com.tencent.mm.plugin.ilink.net_change;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class d implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f133959d;

    public d(String str) {
        this.f133959d = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        m2.j("MicroMsg.NetworkChangeSubProcessImpl", "hy: %s invokeAsync result: %s", this.f133959d, String.valueOf((Bundle) obj));
    }
}
