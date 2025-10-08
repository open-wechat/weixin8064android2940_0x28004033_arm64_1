package vl5;

import java.io.IOException;
import java.util.List;

/* loaded from: classes14.dex */
public class n extends ql5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f384522e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f384523f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(z zVar, String str, Object[] objArr, int i16, List list, boolean z16) {
        super(str, objArr);
        this.f384523f = zVar;
        this.f384522e = i16;
    }

    @Override // ql5.b
    public void a() {
        this.f384523f.f384560p.getClass();
        try {
            this.f384523f.A.k(this.f384522e, b.CANCEL);
            synchronized (this.f384523f) {
                this.f384523f.C.remove(Integer.valueOf(this.f384522e));
            }
        } catch (IOException unused) {
        }
    }
}
