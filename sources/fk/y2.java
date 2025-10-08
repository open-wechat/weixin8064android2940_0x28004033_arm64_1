package fk;

import org.json.JSONException;

/* loaded from: classes8.dex */
public class y2 implements com.tencent.mm.plugin.appbrand.jsruntime.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q0 f230175a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l3 f230176b;

    public y2(l3 l3Var, q0 q0Var) {
        this.f230176b = l3Var;
        this.f230175a = q0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.s
    public void a(String str, String str2) throws JSONException {
        this.f230176b.g(this.f230175a, str, str2);
    }
}
