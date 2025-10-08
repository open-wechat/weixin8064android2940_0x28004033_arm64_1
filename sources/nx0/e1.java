package nx0;

import java.util.ArrayList;
import wq4.ta3;

/* loaded from: classes7.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f315019d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f315020e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f315021f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f315022g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g0 f315023h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ta3 f315024i;

    public e1(ArrayList arrayList, int i16, int i17, String str, g0 g0Var, ta3 ta3Var) {
        this.f315019d = arrayList;
        this.f315020e = i16;
        this.f315021f = i17;
        this.f315022g = str;
        this.f315023h = g0Var;
        this.f315024i = ta3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        ArrayList<mx0.w> arrayList = this.f315019d;
        if (arrayList != null) {
            for (mx0.w wVar : arrayList) {
                mx0.i0 i0Var = new mx0.i0();
                i0Var.f307449a = this.f315020e;
                i0Var.f307450b = this.f315021f;
                i0Var.f307451c = this.f315022g;
                i0Var.f307452d = this.f315023h;
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                ta3 ta3Var = this.f315024i;
                i0Var.f307453e = ta3Var != null ? ta3Var.f410606e : 3;
                if (ta3Var == null || (str = ta3Var.f410607f) == null) {
                    str = "";
                }
                i0Var.f307454f = str;
                wVar.a(i0Var);
            }
        }
    }
}
