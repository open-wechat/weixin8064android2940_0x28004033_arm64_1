package jr0;

/* loaded from: classes6.dex */
public final class c7 implements com.tencent.maas.camstudio.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f282502a;

    public c7(di5.l lVar) {
        this.f282502a = lVar;
    }

    @Override // com.tencent.maas.camstudio.t
    public final void onProgress(float f16) {
        di5.l lVar = this.f282502a;
        if (lVar != null) {
            lVar.invoke(Float.valueOf(f16));
        }
    }
}
