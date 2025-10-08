package bk0;

import kotlin.jvm.internal.o;
import l23.x;
import l23.z;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class h implements j23.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f16575a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16576b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f16577c;

    public h(i iVar, Object obj, JSONObject jSONObject) {
        this.f16575a = iVar;
        this.f16576b = obj;
        this.f16577c = jSONObject;
    }

    @Override // j23.g
    public void a(z errInfo, Object obj) {
        o.g(errInfo, "errInfo");
        boolean zB = o.b(errInfo, x.f295367a);
        i iVar = this.f16575a;
        if (zB) {
            iVar.getClass();
            Object view = this.f16576b;
            o.g(view, "view");
            JSONObject data = this.f16577c;
            o.g(data, "data");
        }
        iVar.t(errInfo);
    }
}
