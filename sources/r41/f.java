package r41;

import com.tencent.mm.plugin.appbrand.canvas.widget.DrawCanvasArg;

/* loaded from: classes8.dex */
public class f implements e21.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f341923a;

    /* renamed from: b */
    public final /* synthetic */ int f341924b;

    /* renamed from: c */
    public final /* synthetic */ g f341925c;

    public f(g gVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f341925c = gVar;
        this.f341923a = lVar;
        this.f341924b = i16;
    }

    @Override // e21.a
    public void a(DrawCanvasArg drawCanvasArg) {
        this.f341923a.a(this.f341924b, this.f341925c.o("ok"));
    }
}
