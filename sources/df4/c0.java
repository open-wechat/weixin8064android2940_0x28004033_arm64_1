package df4;

import android.app.Activity;
import wq4.a05;
import wq4.fy4;

/* loaded from: classes10.dex */
public final class c0 implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f210948a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f210949b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f210950c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a05 f210951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ af4.n f210952e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f210953f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ af4.o f210954g;

    public c0(String str, i0 i0Var, Activity activity, a05 a05Var, af4.n nVar, String str2, af4.o oVar) {
        this.f210948a = str;
        this.f210949b = i0Var;
        this.f210950c = activity;
        this.f210951d = a05Var;
        this.f210952e = nVar;
        this.f210953f = str2;
        this.f210954g = oVar;
    }

    @Override // df4.b
    public void a(fy4 fy4Var) {
        af4.o oVar = this.f210954g;
        if (fy4Var == null) {
            if (oVar != null) {
                oVar.a(4, 10000, "");
                return;
            }
            return;
        }
        if (fy4Var.f399496e == 3) {
            String str = this.f210948a;
            if (!(str == null || str.length() == 0)) {
                this.f210949b.d(this.f210950c, this.f210951d, "release", this.f210952e, this.f210953f);
                return;
            }
        }
        if (oVar != null) {
            oVar.a(4, 10000, "");
        }
    }
}
