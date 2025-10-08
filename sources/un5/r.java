package un5;

import java.util.Arrays;

/* loaded from: classes14.dex */
public class r extends rn5.r {

    /* renamed from: h, reason: collision with root package name */
    public boolean f374491h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ rn5.r f374492i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ s f374493m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, rn5.r rVar, rn5.r rVar2) {
        super(rVar, true);
        this.f374493m = sVar;
        this.f374492i = rVar2;
    }

    @Override // rn5.m
    public void a(Object obj) {
        if (this.f374491h) {
            return;
        }
        try {
            this.f374493m.f374494a.a(obj);
            this.f374492i.a(obj);
        } catch (Throwable th6) {
            sn5.f.d(th6, this, obj);
        }
    }

    @Override // rn5.m
    public void d() {
        if (this.f374491h) {
            return;
        }
        try {
            this.f374493m.f374494a.d();
            this.f374491h = true;
            this.f374492i.d();
        } catch (Throwable th6) {
            sn5.f.c(th6, this);
        }
    }

    @Override // rn5.m
    public void onError(Throwable th6) {
        rn5.r rVar = this.f374492i;
        sn5.f.b(th6);
        if (this.f374491h) {
            return;
        }
        this.f374491h = true;
        try {
            this.f374493m.f374494a.onError(th6);
            rVar.onError(th6);
        } catch (Throwable th7) {
            sn5.f.b(th7);
            rVar.onError(new sn5.e(Arrays.asList(th6, th7)));
        }
    }
}
