package com.tencent.mm.plugin.performance.watchdogs;

import android.os.Process;
import com.tencent.matrix.util.StatusInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f144234d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar) {
        super(0);
        this.f144234d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        Long lValueOf = Long.valueOf(StatusInfo.f34539o.a(Process.myPid()).f34543g);
        long jLongValue = lValueOf.longValue();
        m2.j(this.f144234d.f144250c, "rss = " + jLongValue, null);
        return lValueOf;
    }
}
