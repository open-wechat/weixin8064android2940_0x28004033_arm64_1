package ft;

import bv4.n0;
import com.tencent.mm.feature.finder.live.s5;
import com.tencent.mm.feature.finder.live.z5;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import di5.l;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import r53.i3;
import rg0.j1;
import s00.a1;
import wq4.ln2;

/* loaded from: classes7.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f233310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f233311e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ln2 f233312f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f233313g;

    public c(String str, String str2, ln2 ln2Var, l lVar) {
        this.f233310d = str;
        this.f233311e = str2;
        this.f233312f = ln2Var;
        this.f233313g = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f233310d, true);
        int i16 = (d3VarN == null || !d3VarN.o2()) ? 0 : 2;
        a1 a1Var = (a1) n0.c(a1.class);
        b bVar = new b(this.f233312f, this.f233313g);
        ((z5) a1Var).getClass();
        String anchorUsername = this.f233311e;
        o.g(anchorUsername, "anchorUsername");
        kotlinx.coroutines.l.d(h2.f293122d, null, null, new s5(bVar, anchorUsername, i16, null), 3, null);
    }
}
