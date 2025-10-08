package ho4;

/* loaded from: classes2.dex */
public class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f263800a;

    /* renamed from: b, reason: collision with root package name */
    public final int f263801b;

    public i0(String requestScene, int i16) {
        kotlin.jvm.internal.o.g(requestScene, "requestScene");
        this.f263800a = requestScene;
        this.f263801b = i16;
    }

    public boolean equals(Object obj) {
        i0 i0Var = obj instanceof i0 ? (i0) obj : null;
        return i0Var != null && kotlin.jvm.internal.o.b(i0Var.f263800a, this.f263800a) && i0Var.f263801b == this.f263801b;
    }

    public int hashCode() {
        return this.f263800a.hashCode() + this.f263801b;
    }

    public String toString() {
        return "IPluginAudioFocusManager.RequestScene(requestScene:" + this.f263800a + ",featureFlag:" + this.f263801b + ')';
    }
}
