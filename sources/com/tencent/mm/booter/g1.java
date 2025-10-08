package com.tencent.mm.booter;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f60461d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f60462e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f60463f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(long j16, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2) {
        super(1);
        this.f60461d = j16;
        this.f60462e = c0Var;
        this.f60463f = c0Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a1 fixUp = (a1) obj;
        kotlin.jvm.internal.o.g(fixUp, "fixUp");
        long j16 = this.f60461d;
        long j17 = fixUp.f60388a;
        boolean z16 = true;
        long j18 = fixUp.f60389b;
        if (j16 >= j17 && j16 < j18 && !fixUp.a().contains(Long.valueOf(j16))) {
            if (fixUp.a().contains(Long.valueOf(j16))) {
                this.f60462e.f292771d = true;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.NotifyReceiver", "fixUp distinct: syncNum=" + j16 + ", fixUp=" + fixUp, null);
            } else {
                this.f60463f.f292771d = true;
                fixUp.a().add(Long.valueOf(j16));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.NotifyReceiver", "fixUp success: syncNum=" + j16 + ", fixUp=" + fixUp, null);
            }
        }
        ji5.n nVar = j18 <= Long.MIN_VALUE ? ji5.n.f280357g : new ji5.n(j17, j18 - 1);
        if (!(nVar instanceof Collection) || !((Collection) nVar).isEmpty()) {
            Iterator it = nVar.iterator();
            while (true) {
                if (!((ji5.m) it).f280355f) {
                    break;
                }
                if (!fixUp.a().contains(Long.valueOf(((ph5.y0) it).b()))) {
                    z16 = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z16);
    }
}
