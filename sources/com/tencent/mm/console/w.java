package com.tencent.mm.console;

import android.content.Context;
import com.tencent.mm.vfs.w6;

/* loaded from: classes9.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f61761d;

    public w(Context context) {
        this.f61761d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterable<com.tencent.mm.vfs.x1> iterableT = w6.t(vj0.b.h0(), false);
        if (iterableT != null) {
            for (com.tencent.mm.vfs.x1 x1Var : iterableT) {
                if (x1Var != null) {
                    x1Var.a();
                }
            }
        }
        ((rd5.t0) rd5.t0.f344539d).B(new a(this));
    }
}
