package vl5;

import java.io.IOException;

/* loaded from: classes14.dex */
public class l extends ql5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f384516e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(z zVar, String str, Object... objArr) {
        super(str, objArr);
        this.f384516e = zVar;
    }

    @Override // ql5.b
    public void a() {
        z zVar = this.f384516e;
        zVar.getClass();
        try {
            zVar.A.j(false, 2, 0);
        } catch (IOException unused) {
            zVar.b();
        }
    }
}
