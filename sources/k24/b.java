package k24;

import di5.l;
import kotlin.jvm.internal.o;
import mf1.k;

/* loaded from: classes7.dex */
public final class b extends k {

    /* renamed from: k, reason: collision with root package name */
    public final l f285848k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f285849l;

    public b(l onStartRecord) {
        o.g(onStartRecord, "onStartRecord");
        this.f285848k = onStartRecord;
    }

    @Override // mf1.h
    public void n(int i16) {
        super.n(i16);
        if (this.f285849l) {
            return;
        }
        this.f285849l = true;
        this.f285848k.invoke(Boolean.TRUE);
    }
}
