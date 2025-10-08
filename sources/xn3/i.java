package xn3;

import java.util.ArrayList;
import kotlin.jvm.internal.m0;

/* loaded from: classes13.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f425546d;

    /* renamed from: e */
    public final /* synthetic */ ao3.l f425547e;

    public i(m mVar, ao3.l lVar) {
        this.f425546d = mVar;
        this.f425547e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f425546d;
        ArrayList arrayList = mVar.f425563e;
        m0.a(arrayList).remove(this.f425547e);
        m.l(mVar);
    }
}
