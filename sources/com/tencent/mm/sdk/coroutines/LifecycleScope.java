package com.tencent.mm.sdk.coroutines;

import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.z0;
import oh5.g;
import oh5.h;
import oh5.n;
import us4.i;
import us4.j;
import us4.k;
import zs4.b;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B%\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rJ\b\u0010\u0005\u001a\u00020\u0004H\u0007\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/sdk/coroutines/LifecycleScope;", "Lkotlinx/coroutines/x0;", "Landroidx/lifecycle/x;", "Lus4/i;", "Loh5/f0;", "onDestroy", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "Landroidx/lifecycle/y;", "owner", "", "threadCount", "<init>", "(Ljava/lang/String;Landroidx/lifecycle/y;I)V", "wechat-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class LifecycleScope implements x0, x, i {

    /* renamed from: d */
    public final String f181868d;

    /* renamed from: e */
    public final int f181869e;

    /* renamed from: f */
    public final g f181870f;

    public LifecycleScope(String name, y yVar, int i16) {
        o.g(name, "name");
        this.f181868d = name;
        this.f181869e = i16;
        if (yVar != null) {
            b.g(new j(yVar, this));
        }
        this.f181870f = h.a(new k(this));
    }

    public static e1 e(LifecycleScope lifecycleScope, z0 start, p block, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            start = z0.DEFAULT;
        }
        lifecycleScope.getClass();
        o.g(start, "start");
        o.g(block, "block");
        return l.a(lifecycleScope, (e2) ((n) lifecycleScope.f181870f).getValue(), start, block);
    }

    @Override // us4.i
    public q2 a(z0 start, p block) {
        o.g(start, "start");
        o.g(block, "block");
        o0 o0Var = p1.f293214a;
        return l.c(this, b0.f293133a, start, block);
    }

    @Override // us4.i
    public q2 b(z0 start, p block) {
        o.g(start, "start");
        o.g(block, "block");
        return l.c(this, (e2) ((n) this.f181870f).getValue(), start, block);
    }

    @Override // kotlinx.coroutines.x0
    /* renamed from: getCoroutineContext */
    public th5.l getF7257e() {
        return (e2) ((n) this.f181870f).getValue();
    }

    @l0(m.ON_DESTROY)
    public final void onDestroy() {
        m2.j("MicroMsg.Mvvm.LifecycleScope", "onDestroy", null);
        ((e2) ((n) this.f181870f).getValue()).close();
    }

    public /* synthetic */ LifecycleScope(String str, y yVar, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(str, (i17 & 2) != 0 ? null : yVar, (i17 & 4) != 0 ? 1 : i16);
    }
}
