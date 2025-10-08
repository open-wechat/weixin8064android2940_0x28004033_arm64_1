package bk0;

import kotlin.jvm.internal.o;
import l23.z;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class a implements j23.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f16564a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16565b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f16566c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j23.i f16567d;

    public a(c cVar, Object obj, JSONObject jSONObject, j23.i iVar) {
        this.f16564a = cVar;
        this.f16565b = obj;
        this.f16566c = jSONObject;
        this.f16567d = iVar;
    }

    @Override // j23.g
    public void a(z errInfo, Object obj) {
        o.g(errInfo, "errInfo");
        c cVar = this.f16564a;
        cVar.t(errInfo);
        cVar.x(this.f16565b, this.f16566c, this.f16567d);
    }
}
