package xn3;

import com.tencent.mm.plugin.scanner.model.ScanProductInfo;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f425588d;

    /* renamed from: e */
    public final /* synthetic */ d0 f425589e;

    /* renamed from: f */
    public final /* synthetic */ ScanProductInfo f425590f;

    public v(w wVar, d0 d0Var, ScanProductInfo scanProductInfo) {
        this.f425588d = wVar;
        this.f425589e = d0Var;
        this.f425590f = scanProductInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar = this.f425588d.f425591g;
        d0 d0Var = this.f425589e;
        a0 a0Var = new a0(d0Var.f425522a, d0Var.f425523b, 1);
        ArrayList arrayList = a0Var.f425491d;
        z zVar = new z();
        zVar.f425606h = this.f425590f.getId();
        arrayList.add(zVar);
        qVar.d(a0Var, 1001, "convert yuv to jpg failed");
    }
}
