package at4;

import com.tencent.mm.sdk.platformtools.i2;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class h extends g {

    /* renamed from: a */
    public final Object f9180a;

    /* renamed from: b */
    public final /* synthetic */ i f9181b;

    public h(i iVar, Object obj) {
        this.f9181b = iVar;
        this.f9180a = obj;
    }

    @Override // at4.g
    public String getLogTag() {
        this.f9181b.getClass();
        return "MicroMsg.Mvvm.NetSceneObserverOwner";
    }

    @Override // at4.g
    public void removeObserver(a observer) {
        o.g(observer, "observer");
        super.removeObserver(observer);
        ((au0.i) this.f9181b).getClass();
        ((Number) this.f9180a).intValue();
        i2.c((au0.e) observer);
    }
}
