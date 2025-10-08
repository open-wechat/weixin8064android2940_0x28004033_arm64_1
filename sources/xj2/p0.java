package xj2;

import android.content.Context;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import dz0.pa;
import java.lang.ref.WeakReference;
import md2.k4;
import qb2.nc;
import wq4.al2;

/* loaded from: classes3.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final FinderLiveReplayPluginLayout f424210a;

    /* renamed from: b, reason: collision with root package name */
    public final String f424211b;

    /* renamed from: c, reason: collision with root package name */
    public tb2.e f424212c;

    public p0(FinderLiveReplayPluginLayout layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        this.f424210a = layout;
        this.f424211b = "FinderLiveReplayPluginLayoutHelper";
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(xj2.p0 r27, boolean r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 793
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xj2.p0.a(xj2.p0, boolean, boolean):void");
    }

    public final androidx.lifecycle.c1 b(Class bu5) {
        kotlin.jvm.internal.o.g(bu5, "bu");
        tb2.e eVar = this.f424212c;
        if (eVar != null) {
            return eVar.a(bu5);
        }
        return null;
    }

    public final void c(tb2.e liveBuContext, boolean z16, boolean z17) {
        xd2.q qVar;
        xd2.q qVar2;
        kotlin.jvm.internal.o.g(liveBuContext, "liveBuContext");
        this.f424212c = liveBuContext;
        al2 al2Var = new al2();
        nc ncVar = nc.f334681a;
        xd2.n nVar = nc.D;
        int i16 = 0;
        al2Var.set(7, Integer.valueOf((nVar == null || (qVar2 = nVar.f422707c) == null) ? 0 : qVar2.f422755k));
        xd2.n nVar2 = nc.D;
        if (nVar2 != null && (qVar = nVar2.f422707c) != null) {
            i16 = qVar.f422755k;
        }
        al2Var.set(5, Integer.valueOf(i16));
        k4 k4Var = k4.f304092a;
        StringBuilder sb6 = new StringBuilder("checkFinderObject liveBuContext:");
        sb6.append(liveBuContext.hashCode());
        sb6.append(",objectId:");
        dk2.j jVar = (dk2.j) b(dk2.j.class);
        sb6.append(jVar != null ? Long.valueOf(jVar.D3()) : null);
        sb6.append(",forRestar:");
        sb6.append(z16);
        sb6.append(",playTransition:");
        sb6.append(z17);
        String string = sb6.toString();
        String str = this.f424211b;
        k4Var.M2(str, string);
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        Context context = this.f424210a.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) context;
        dk2.j jVar2 = (dk2.j) b(dk2.j.class);
        long jD3 = jVar2 != null ? jVar2.D3() : 0L;
        dk2.j jVar3 = (dk2.j) b(dk2.j.class);
        String str2 = "";
        if (jVar3 != null) {
            FinderObject finderObject = ((zd2.v0) jVar3.business(zd2.v0.class)).f444180m;
            String objectNonceId = finderObject != null ? finderObject.getObjectNonceId() : null;
            if (objectNonceId != null) {
                str2 = objectNonceId;
            }
        }
        pa.o5(paVar, mMActivity, jD3, str2, 0, 2, "", true, null, null, 0L, null, false, false, null, al2Var, false, 0, new l0(new WeakReference(this), str, z16, z17), 114560, null);
    }
}
