package com.tencent.mm.sdk.coroutines;

import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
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
import us4.p;
import us4.q;
import zk5.w;
import zk5.z;
import zs4.b;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/sdk/coroutines/SequenceLifecycleScope;", "Lkotlinx/coroutines/x0;", "Landroidx/lifecycle/v;", "Lus4/i;", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "Landroidx/lifecycle/y;", "owner", "<init>", "(Ljava/lang/String;Landroidx/lifecycle/y;)V", "wechat-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SequenceLifecycleScope implements x0, v, i {

    /* renamed from: d */
    public final String f181871d;

    /* renamed from: e */
    public final g f181872e;

    /* renamed from: f */
    public final w f181873f;

    public SequenceLifecycleScope(String name, y yVar) {
        o.g(name, "name");
        this.f181871d = name;
        m2.j("MicroMsg.Mvvm.SequenceLifecycleScope", hashCode() + " onCreate", null);
        if (yVar != null) {
            b.g(new us4.o(yVar, this));
        }
        g gVarA = h.a(new p(this));
        this.f181872e = gVarA;
        w wVarA = z.a(Integer.MAX_VALUE, null, null, 6, null);
        l.d(this, (e2) ((n) gVarA).getValue(), null, new q(wVarA, null), 2, null);
        this.f181873f = wVarA;
    }

    @Override // us4.i
    public q2 a(z0 start, di5.p block) {
        o.g(start, "start");
        o.g(block, "block");
        o0 o0Var = p1.f293214a;
        q2 q2VarC = l.c(this, b0.f293133a, z0.LAZY, block);
        ((zk5.o) this.f181873f).g(q2VarC);
        return q2VarC;
    }

    @Override // us4.i
    public q2 b(z0 start, di5.p block) {
        o.g(start, "start");
        o.g(block, "block");
        q2 q2VarC = l.c(this, (e2) ((n) this.f181872e).getValue(), z0.LAZY, block);
        ((zk5.o) this.f181873f).g(q2VarC);
        return q2VarC;
    }

    @Override // kotlinx.coroutines.x0
    /* renamed from: getCoroutineContext */
    public th5.l getF7257e() {
        return (e2) ((n) this.f181872e).getValue();
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) throws IOException {
        o.g(source, "source");
        o.g(event, "event");
        if (event == m.ON_DESTROY) {
            m2.j("MicroMsg.Mvvm.SequenceLifecycleScope", hashCode() + " onDestroy", null);
            zk5.x0.a(this.f181873f, null, 1, null);
            ((e2) ((n) this.f181872e).getValue()).close();
        }
    }

    public /* synthetic */ SequenceLifecycleScope(String str, y yVar, int i16, kotlin.jvm.internal.i iVar) {
        this(str, (i16 & 2) != 0 ? null : yVar);
    }
}
