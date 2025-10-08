package sk0;

import di5.l;
import j23.i;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import s65.a1;

/* loaded from: classes8.dex */
public final class d extends bk0.c {
    @Override // l23.c0
    public String f() {
        return "insertFrameSet";
    }

    @Override // bk0.c
    public void y(JSONObject data, i coverViewDelegate, l callback) {
        o.g(data, "data");
        o.g(coverViewDelegate, "coverViewDelegate");
        o.g(callback, "callback");
        a1.f(new c(this, data, callback));
    }
}
