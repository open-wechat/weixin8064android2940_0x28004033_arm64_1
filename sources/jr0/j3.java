package jr0;

/* loaded from: classes6.dex */
public final class j3 implements com.tencent.maas.camstudio.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z7 f282650a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f282651b;

    public j3(z7 z7Var, String str) {
        this.f282650a = z7Var;
        this.f282651b = str;
    }

    @Override // com.tencent.maas.camstudio.t
    public final void onProgress(float f16) {
        di5.p pVar = this.f282650a.f283104p;
        if (pVar != null) {
            pVar.invoke(this.f282651b, Float.valueOf(f16));
        }
    }
}
