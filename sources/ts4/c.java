package ts4;

import com.tencent.mm.sdk.platformtools.a8;

/* loaded from: classes8.dex */
public abstract class c extends a8 {

    /* renamed from: c, reason: collision with root package name */
    public final Object f366862c;

    public c(int i16) {
        super(i16);
        this.f366862c = new Object();
    }

    @Override // com.tencent.mm.sdk.platformtools.a8
    public Object a() {
        Object objA;
        synchronized (this.f366862c) {
            objA = super.a();
        }
        return objA;
    }

    @Override // com.tencent.mm.sdk.platformtools.a8
    public boolean b(Object obj) {
        boolean zB;
        synchronized (this.f366862c) {
            zB = super.b(obj);
        }
        return zB;
    }
}
