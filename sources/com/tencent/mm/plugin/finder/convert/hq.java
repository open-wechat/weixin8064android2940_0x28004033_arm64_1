package com.tencent.mm.plugin.finder.convert;

import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class hq implements nt0.y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97966a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f97967b;

    public hq(c75.s0 s0Var, String str) {
        this.f97966a = s0Var;
        this.f97967b = str;
    }

    @Override // nt0.y7
    public final void a(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PrivateMsgNotifyConvert", "[getNow] username=" + str + " succ=" + z16, null);
        x05.a.b((ImageView) this.f97966a.n(R.id.jsx), this.f97967b);
    }
}
