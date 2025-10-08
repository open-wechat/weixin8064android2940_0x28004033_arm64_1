package hh2;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.j5;
import wq4.ac2;
import wq4.d22;
import y00.j0;

/* loaded from: classes9.dex */
public final class i implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ch2.d f261648a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f261649b;

    public i(ch2.d dVar, z zVar) {
        this.f261648a = dVar;
        this.f261649b = zVar;
    }

    @Override // y00.j0
    public void a(j5 feed, JSONObject jsonObject, int i16) throws JSONException {
        d22 d22Var;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
        bh2.l lVar = bh2.l.f15935a;
        Context context = this.f261648a.f229072a;
        z zVar = this.f261649b;
        ac2 ac2Var = zVar.f261709s;
        lVar.a(context, i16, feed, jsonObject, (ac2Var == null || (d22Var = (d22) ac2Var.getCustom(12)) == null) ? 0 : d22Var.getInteger(0), (128 & 32) != 0 ? 0 : zVar.f261693c.f270040b, (128 & 64) != 0 ? 0 : zVar.e(), (128 & 128) != 0);
    }
}
