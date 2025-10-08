package aw1;

import yv1.w0;

/* loaded from: classes10.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f10067d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10068e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10069f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f10070g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w0 f10071h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n f10072i;

    public m(n nVar, long j16, int i16, int i17, String str, w0 w0Var) {
        this.f10072i = nVar;
        this.f10067d = j16;
        this.f10068e = i16;
        this.f10069f = i17;
        this.f10070g = str;
        this.f10071h = w0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((a) this.f10072i.f10073e).c(this.f10067d, this.f10068e, this.f10069f, this.f10070g, this.f10071h);
    }

    public String toString() {
        return super.toString() + "|onTaskEnd";
    }
}
