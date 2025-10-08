package ai5;

import java.io.File;

/* loaded from: classes14.dex */
public final class h extends k {

    /* renamed from: b */
    public boolean f3711b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, File rootFile) {
        super(rootFile);
        kotlin.jvm.internal.o.g(rootFile, "rootFile");
    }

    @Override // ai5.k
    public File a() {
        if (this.f3711b) {
            return null;
        }
        this.f3711b = true;
        return this.f3718a;
    }
}
