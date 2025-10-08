package w11;

import com.tencent.mm.plugin.appbrand.canvas.widget.DrawCanvasArg;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONArray f388291d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e21.a f388292e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f388293f;

    public d(g gVar, JSONArray jSONArray, e21.a aVar) {
        this.f388293f = gVar;
        this.f388291d = jSONArray;
        this.f388292e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        DrawCanvasArg drawCanvasArg = this.f388293f.f388300f;
        this.f388293f.f388300f = null;
        g gVar = this.f388293f;
        gVar.f388299e = this.f388291d;
        gVar.f388309r = true;
        gVar.f388298d = true;
        e21.a aVar = this.f388292e;
        if (aVar != null) {
            aVar.a(drawCanvasArg);
        }
        g gVar2 = this.f388293f;
        if (gVar2.f388308q != 0) {
            System.nanoTime();
            gVar2.f388308q = 0L;
        }
    }
}
