package bi2;

import org.json.JSONException;
import org.json.JSONObject;
import sf2.j5;
import y00.j0;

/* loaded from: classes9.dex */
public final class e implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f16312a;

    public e(x xVar) {
        this.f16312a = xVar;
    }

    @Override // y00.j0
    public void a(j5 feed, JSONObject jsonObject, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
        bh2.l.f15935a.c(feed, this.f16312a.f16354d, jsonObject, i16);
    }
}
