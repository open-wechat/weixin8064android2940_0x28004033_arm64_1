package com.tencent.mm.plugin.appbrand.page;

import java.util.HashSet;
import java.util.List;

/* loaded from: classes6.dex */
public class q5 extends b3 {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Runnable f81931o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Runnable f81932p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(p5 p5Var, p5 p5Var2, List list, boolean z16, Runnable runnable, Runnable runnable2) {
        super(p5Var2, list, z16);
        this.f81931o = runnable;
        this.f81932p = runnable2;
        if (runnable != null) {
            ((HashSet) this.f81379i).add(runnable);
        }
        if (runnable2 != null) {
            ((HashSet) this.f81380m).add(runnable2);
        }
    }
}
