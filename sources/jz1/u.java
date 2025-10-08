package jz1;

import bv4.n0;
import com.tencent.mm.modelsimple.k0;

/* loaded from: classes11.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f284877d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f284878e;

    public u(v vVar, int i16) {
        this.f284878e = vVar;
        this.f284877d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((nt.a) ((ot.e) n0.c(ot.e.class))).getClass();
        new k0(this.f284877d).doScene(this.f284878e.dispatcher(), new t(this));
    }
}
