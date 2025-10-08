package w31;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.address.AddressSelectorContract$SelectRequest;

/* loaded from: classes.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f388750d;

    /* renamed from: e */
    public final /* synthetic */ Context f388751e;

    /* renamed from: f */
    public final /* synthetic */ AddressSelectorContract$SelectRequest f388752f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f388753g;

    /* renamed from: h */
    public final /* synthetic */ di5.a f388754h;

    public i(l lVar, Context context, AddressSelectorContract$SelectRequest addressSelectorContract$SelectRequest, di5.l lVar2, di5.a aVar) {
        this.f388750d = lVar;
        this.f388751e = context;
        this.f388752f = addressSelectorContract$SelectRequest;
        this.f388753g = lVar2;
        this.f388754h = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f388750d.da(this.f388751e, this.f388752f, this.f388753g, this.f388754h);
    }
}
