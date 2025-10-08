package tk5;

/* loaded from: classes14.dex */
public final class b extends c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f365331a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean[] f365332b;

    public b(di5.l lVar, boolean[] zArr) {
        this.f365331a = lVar;
        this.f365332b = zArr;
    }

    @Override // tk5.e
    public Object a() {
        return Boolean.valueOf(this.f365332b[0]);
    }

    @Override // tk5.e
    public boolean b(Object obj) {
        boolean zBooleanValue = ((Boolean) this.f365331a.invoke(obj)).booleanValue();
        boolean[] zArr = this.f365332b;
        if (zBooleanValue) {
            zArr[0] = true;
        }
        return !zArr[0];
    }
}
