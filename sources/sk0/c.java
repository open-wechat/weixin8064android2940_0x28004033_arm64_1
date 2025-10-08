package sk0;

import di5.l;
import kotlin.jvm.internal.q;
import l23.s;
import oh5.f0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f356932d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f356933e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f356934f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, JSONObject jSONObject, l lVar) {
        super(0);
        this.f356932d = dVar;
        this.f356933e = jSONObject;
        this.f356934f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        d dVar = this.f356932d;
        s sVar = (s) dVar.f295323a;
        if (sVar != null) {
            l lVar = this.f356934f;
            JSONObject jSONObject = this.f356933e;
            sVar.D(jSONObject, new b(lVar, dVar, jSONObject));
        }
        return f0.f319900a;
    }
}
