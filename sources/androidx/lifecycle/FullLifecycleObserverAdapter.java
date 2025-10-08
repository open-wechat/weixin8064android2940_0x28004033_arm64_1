package androidx.lifecycle;

/* loaded from: classes11.dex */
class FullLifecycleObserverAdapter implements v {

    /* renamed from: d, reason: collision with root package name */
    public final h f7253d;

    /* renamed from: e, reason: collision with root package name */
    public final v f7254e;

    public FullLifecycleObserverAdapter(h hVar, v vVar) {
        this.f7253d = hVar;
        this.f7254e = vVar;
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y yVar, m mVar) {
        int i16 = i.f7306a[mVar.ordinal()];
        h hVar = this.f7253d;
        switch (i16) {
            case 1:
                hVar.onCreate(yVar);
                break;
            case 2:
                hVar.onStart(yVar);
                break;
            case 3:
                hVar.onResume(yVar);
                break;
            case 4:
                hVar.onPause(yVar);
                break;
            case 5:
                hVar.onStop(yVar);
                break;
            case 6:
                hVar.onDestroy(yVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        v vVar = this.f7254e;
        if (vVar != null) {
            vVar.onStateChanged(yVar, mVar);
        }
    }
}
