package j52;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.hp1;

/* loaded from: classes.dex */
public final class l3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f277084d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s3 f277085e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f277086f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f277087g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f277088h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f277089i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f277090m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f277091n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f277092o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ xd2.b f277093p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ di5.l f277094q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(s3 s3Var, String str, Context context, long j16, long j17, boolean z16, boolean z17, boolean z18, xd2.b bVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f277085e = s3Var;
        this.f277086f = str;
        this.f277087g = context;
        this.f277088h = j16;
        this.f277089i = j17;
        this.f277090m = z16;
        this.f277091n = z17;
        this.f277092o = z18;
        this.f277093p = bVar;
        this.f277094q = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l3(this.f277085e, this.f277086f, this.f277087g, this.f277088h, this.f277089i, this.f277090m, this.f277091n, this.f277092o, this.f277093p, this.f277094q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objC3;
        Object objI;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f277084d;
        s3 s3Var = this.f277085e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f277084d = 1;
            objC3 = s3.C3(s3Var, this.f277086f, this);
            if (objC3 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objI = obj;
                ((Boolean) objI).booleanValue();
                s3 s3Var2 = this.f277085e;
                Context context = this.f277087g;
                long j16 = this.f277088h;
                long j17 = this.f277089i;
                boolean z16 = this.f277090m;
                boolean z17 = this.f277091n;
                boolean z18 = this.f277092o;
                s3.D3(s3Var2, context, j16, j17, z16, z17, z18, false, new k3(s3Var2, context, j16, j17, this.f277093p, z16, z17, z18, this.f277094q));
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
            objC3 = obj;
        }
        hp1 hp1Var = (hp1) objC3;
        if (hp1Var != null) {
            long j18 = this.f277088h;
            long j19 = this.f277089i;
            this.f277084d = 2;
            s3Var.getClass();
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            us4.n nVar = new us4.n(rVar);
            ma5.g gVarJ = new rb2.f1(j18, j19, 8, rb2.f1.f343955u.d(hp1Var)).j();
            gVarJ.K(new j2(nVar, this.f277087g, false, s3Var));
            Activity context2 = s3Var.getContext();
            gVarJ.m(context2 instanceof MMActivity ? (MMActivity) context2 : null);
            objI = rVar.i();
            if (objI == aVar) {
                return aVar;
            }
            ((Boolean) objI).booleanValue();
        }
        s3 s3Var22 = this.f277085e;
        Context context3 = this.f277087g;
        long j162 = this.f277088h;
        long j172 = this.f277089i;
        boolean z162 = this.f277090m;
        boolean z172 = this.f277091n;
        boolean z182 = this.f277092o;
        s3.D3(s3Var22, context3, j162, j172, z162, z172, z182, false, new k3(s3Var22, context3, j162, j172, this.f277093p, z162, z172, z182, this.f277094q));
        return oh5.f0.f319900a;
    }
}
