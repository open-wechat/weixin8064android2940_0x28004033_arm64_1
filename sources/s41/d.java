package s41;

import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import ng.w;

/* loaded from: classes8.dex */
public final class d implements w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f351738a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MagicBrush f351739b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f351740c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f351741d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f351742e;

    public d(h hVar, MagicBrush magicBrush, l lVar, int i16, j0 j0Var) {
        this.f351738a = hVar;
        this.f351739b = magicBrush;
        this.f351740c = lVar;
        this.f351741d = i16;
        this.f351742e = j0Var;
    }

    @Override // ng.w
    public void onPrepared() {
        if (this.f351738a.f351761s) {
            return;
        }
        this.f351739b.f30022f.j(new c(this.f351740c, this.f351741d, this.f351742e), false);
    }
}
