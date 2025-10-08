package wc4;

import di5.l;
import eo.e;
import kotlin.jvm.internal.o;
import mf1.k;
import nf1.f;

/* loaded from: classes13.dex */
public final class b extends k {

    /* renamed from: k */
    public final l f390536k;

    /* renamed from: l */
    public e f390537l;

    /* renamed from: m */
    public boolean f390538m;

    public b(l onStartRecord) {
        o.g(onStartRecord, "onStartRecord");
        this.f390536k = onStartRecord;
        h();
        f.f310832h.h(this, "record");
    }

    public final void B(boolean z16) {
        if (!z16) {
            p("record");
            f.f310832h.m("record");
        }
        e eVar = this.f390537l;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // mf1.h
    public void n(int i16) {
        super.n(i16);
        if (this.f390538m) {
            return;
        }
        this.f390538m = true;
        p("record");
        f.f310832h.m("record");
        this.f390536k.invoke(Boolean.TRUE);
    }
}
