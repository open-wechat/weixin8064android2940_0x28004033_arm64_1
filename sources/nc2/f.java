package nc2;

import android.content.Context;
import androidx.lifecycle.j0;
import com.tencent.mm.R;
import di5.l;
import i62.b0;
import i62.u;
import i62.w;
import i62.y;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import qp2.j;
import wq4.kx1;
import wq4.qa1;
import zd2.x0;

/* loaded from: classes.dex */
public final class f implements h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f309894a;

    /* renamed from: b, reason: collision with root package name */
    public final String f309895b;

    /* renamed from: c, reason: collision with root package name */
    public final j0 f309896c;

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f309897d;

    /* renamed from: e, reason: collision with root package name */
    public yk2.a f309898e;

    public f(Context context) {
        o.g(context, "context");
        this.f309894a = context;
        this.f309895b = "FinderLiveAnchorPromoteModel";
        this.f309896c = new j0();
        this.f309897d = new LinkedList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0286 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(wq4.lx1 r22, di5.l r23) {
        /*
            Method dump skipped, instructions count: 1102
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nc2.f.b(wq4.lx1, di5.l):void");
    }

    public void c(kx1 info, l lVar) {
        o.g(info, "info");
        int i16 = y.f267368u;
        yk2.a aVar = this.f309898e;
        if (aVar == null) {
            o.o("presenter");
            throw null;
        }
        tb2.e liveData = aVar.U2();
        o.g(liveData, "liveData");
        long j16 = ((x0) liveData.a(x0.class)).f444313m;
        long j17 = ((x0) liveData.a(x0.class)).f444317q.getLong(0);
        qa1 qa1Var = new qa1();
        qa1Var.set(0, Long.valueOf(info.getLong(0)));
        y yVar = new y(new w(j16, j17, 2, new com.tencent.mm.protobuf.g(qa1Var.toByteArray())));
        j.r(yVar, this.f309894a, null, 0L, 6, null);
        yVar.j().K(new c(this, info, lVar));
    }

    public void d(Context context, kx1 item) {
        o.g(context, "context");
        o.g(item, "item");
        yk2.a aVar = this.f309898e;
        if (aVar == null) {
            o.o("presenter");
            throw null;
        }
        long j16 = ((x0) aVar.U2().a(x0.class)).f444313m;
        yk2.a aVar2 = this.f309898e;
        if (aVar2 == null) {
            o.o("presenter");
            throw null;
        }
        b0 b0Var = new b0(j16, ((x0) aVar2.U2().a(x0.class)).f444317q.getLong(0), item, 0, 8, null);
        b0Var.q(context, context.getResources().getString(R.string.f9y), 500L);
        b0Var.j().K(new d(this, item));
    }

    public void e(Runnable runnable) {
        yk2.a aVar = this.f309898e;
        if (aVar == null) {
            o.o("presenter");
            throw null;
        }
        long j16 = ((x0) aVar.U2().a(x0.class)).f444313m;
        yk2.a aVar2 = this.f309898e;
        if (aVar2 == null) {
            o.o("presenter");
            throw null;
        }
        u uVar = new u(j16, ((x0) aVar2.U2().a(x0.class)).f444317q.getLong(0));
        j.r(uVar, this.f309894a, null, 0L, 6, null);
        uVar.j().K(new e(this, runnable));
    }
}
