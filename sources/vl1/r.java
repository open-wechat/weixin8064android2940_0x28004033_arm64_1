package vl1;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.k5;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public final class r implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Pair f384267d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f384268e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f384269f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f384270g;

    public r(Pair pair, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, kotlin.jvm.internal.f0 f0Var3) {
        this.f384267d = pair;
        this.f384268e = f0Var;
        this.f384269f = f0Var2;
        this.f384270g = f0Var3;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        Pair pair = this.f384267d;
        x1 x1VarN = w6.n(xl1.h.D0((String) pair.second));
        String str = null;
        if (x1VarN == null) {
            m2.s("MicroMsg.CalcWxNewService", "File not exists when refreshing link: " + ((String) pair.second), null);
            kotlin.jvm.internal.f0 f0Var = this.f384268e;
            f0Var.f292775d = f0Var.f292775d + 1;
        }
        xl1.h hVar = new xl1.h();
        Object first = pair.first;
        kotlin.jvm.internal.o.f(first, "first");
        hVar.systemRowid = ((Number) first).longValue();
        hVar.field_diskSpace = x1VarN != null ? x1VarN.f199920d : 0L;
        if (x1VarN instanceof k5) {
            this.f384269f.f292775d++;
            str = ((k5) x1VarN).f199715h;
        } else if (x1VarN != null) {
            this.f384270g.f292775d++;
        }
        hVar.G0(str);
        return hVar;
    }
}
