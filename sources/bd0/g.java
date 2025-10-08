package bd0;

import io.flutter.Log;

/* loaded from: classes11.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f14266d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(di5.l lVar) {
        super(1);
        this.f14266d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Log.i("MicroMsg.CachedFlutterEngineGroup", "freeMemory finished");
        di5.l lVar = this.f14266d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zBooleanValue));
        }
        return oh5.f0.f319900a;
    }
}
