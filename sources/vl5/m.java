package vl5;

import java.io.IOException;
import java.util.List;

/* loaded from: classes14.dex */
public class m extends ql5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f384518e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f384519f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(z zVar, String str, Object[] objArr, int i16, List list) {
        super(str, objArr);
        this.f384519f = zVar;
        this.f384518e = i16;
    }

    @Override // ql5.b
    public void a() {
        this.f384519f.f384560p.getClass();
        try {
            this.f384519f.A.k(this.f384518e, b.CANCEL);
            synchronized (this.f384519f) {
                this.f384519f.C.remove(Integer.valueOf(this.f384518e));
            }
        } catch (IOException unused) {
        }
    }
}
