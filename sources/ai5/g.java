package ai5;

import java.io.File;

/* loaded from: classes14.dex */
public final class g extends f {

    /* renamed from: b */
    public boolean f3706b;

    /* renamed from: c */
    public File[] f3707c;

    /* renamed from: d */
    public int f3708d;

    /* renamed from: e */
    public boolean f3709e;

    /* renamed from: f */
    public final /* synthetic */ j f3710f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, File rootDir) {
        super(rootDir);
        kotlin.jvm.internal.o.g(rootDir, "rootDir");
        this.f3710f = jVar;
    }

    @Override // ai5.k
    public File a() {
        boolean z16 = this.f3709e;
        File file = this.f3718a;
        j jVar = this.f3710f;
        if (!z16 && this.f3707c == null) {
            jVar.f3717g.getClass();
            File[] fileArrListFiles = file.listFiles();
            this.f3707c = fileArrListFiles;
            if (fileArrListFiles == null) {
                jVar.f3717g.getClass();
                this.f3709e = true;
            }
        }
        File[] fileArr = this.f3707c;
        if (fileArr != null) {
            int i16 = this.f3708d;
            kotlin.jvm.internal.o.d(fileArr);
            if (i16 < fileArr.length) {
                File[] fileArr2 = this.f3707c;
                kotlin.jvm.internal.o.d(fileArr2);
                int i17 = this.f3708d;
                this.f3708d = i17 + 1;
                return fileArr2[i17];
            }
        }
        if (this.f3706b) {
            jVar.f3717g.getClass();
            return null;
        }
        this.f3706b = true;
        return file;
    }
}
