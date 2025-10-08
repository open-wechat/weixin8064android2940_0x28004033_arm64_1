package bk0;

import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class c extends e {
    @Override // bk0.e
    public void v(JSONObject data, j23.i coverViewDelegate) {
        o.g(data, "data");
        o.g(coverViewDelegate, "coverViewDelegate");
        super.v(data, coverViewDelegate);
        y(data, coverViewDelegate, new b(this, data, coverViewDelegate));
    }

    public abstract void y(JSONObject jSONObject, j23.i iVar, di5.l lVar);
}
