package w11;

import org.json.JSONArray;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONArray f388294d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e21.a f388295e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f388296f;

    public e(g gVar, JSONArray jSONArray, e21.a aVar) {
        this.f388296f = gVar;
        this.f388294d = jSONArray;
        this.f388295e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f388296f;
        gVar.f388309r = true;
        if (gVar.f388299e == null) {
            gVar.f388299e = this.f388294d;
        } else {
            for (int i16 = 0; i16 < this.f388294d.length(); i16++) {
                this.f388296f.f388299e.put(this.f388294d.opt(i16));
            }
        }
        this.f388296f.f388298d = true;
        e21.a aVar = this.f388295e;
        if (aVar != null) {
            aVar.a(null);
        }
    }
}
