package p64;

import android.widget.TextView;

/* loaded from: classes9.dex */
public final class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f325417d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CharSequence f325418e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CharSequence f325419f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f325420g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.q f325421h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f325422i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ CharSequence f325423m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ TextView f325424n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.l f325425o;

    public r1(x1 x1Var, CharSequence charSequence, CharSequence charSequence2, int i16, di5.q qVar, di5.l lVar, CharSequence charSequence3, TextView textView, di5.l lVar2) {
        this.f325417d = x1Var;
        this.f325418e = charSequence;
        this.f325419f = charSequence2;
        this.f325420g = i16;
        this.f325421h = qVar;
        this.f325422i = lVar;
        this.f325423m = charSequence3;
        this.f325424n = textView;
        this.f325425o = lVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        di5.l lVar = this.f325422i;
        CharSequence charSequence = this.f325423m;
        TextView textView = this.f325424n;
        CharSequence charSequence2 = this.f325418e;
        CharSequence charSequence3 = this.f325419f;
        di5.q qVar = this.f325421h;
        di5.l lVar2 = this.f325425o;
        x1 x1Var = this.f325417d;
        x1.h(lVar, charSequence, textView, charSequence2, charSequence3, qVar, lVar2, x1Var.a(x1Var.f325480a, charSequence2, charSequence3, this.f325420g, qVar));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder(">>>>>performance: ");
        sb6.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        sb6.append("ms");
    }
}
