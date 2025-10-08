package r25;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import gl.f2;
import java.util.ArrayList;
import java.util.Iterator;
import lt4.d0;
import lt4.i0;
import ph5.b0;

/* loaded from: classes.dex */
public final class i extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final AppCompatActivity f341704d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f341705e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f341706f;

    public i(AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f341704d = activity;
        this.f341705e = oh5.h.a(f.f341699d);
        this.f341706f = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0112  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.coroutines.Continuation, kotlinx.coroutines.z0] */
    @Override // qb3.a, qb3.f
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public kotlinx.coroutines.flow.j a(us4.i r23, qb3.c r24) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r25.i.a(us4.i, qb3.c):kotlinx.coroutines.flow.j");
    }

    @Override // qb3.f
    public void onCreate() {
        ArrayList arrayList = this.f341706f;
        arrayList.clear();
        i0 i0Var = f2.K;
        lt4.a aVar = f2.L;
        d0 d0VarG = i0Var.g(b0.c(aVar));
        d0VarG.f300465d = aVar.p("'%@kefu.openim'");
        d0VarG.f300467f = b0.c(new zu4.f());
        Iterator it = d0VarG.a().l(((ug0.l) ((oh5.n) this.f341705e).getValue()).L2()).iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        m2.j("MicroMsg.OpenImKeFuDataSource", "onCreate  contactListSize=" + arrayList.size(), null);
    }
}
