package io1;

import com.tencent.mm.vfs.k6;
import com.tencent.mm.vfs.l6;
import com.tencent.mm.vfs.x1;

/* loaded from: classes10.dex */
public final class y implements x, l6 {

    /* renamed from: a, reason: collision with root package name */
    public long f271694a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f271695b;

    public y(w wVar) {
        this.f271695b = wVar;
    }

    @Override // io1.x
    public void a(boolean z16) {
        w wVar = this.f271695b;
        if (wVar != null) {
            wVar.b(z16, this.f271694a, 0);
        }
    }

    @Override // io1.x
    public void b(k6 entry) {
        kotlin.jvm.internal.o.g(entry, "entry");
        if ((entry.f199718a & 16384) == 0) {
            return;
        }
        x1 x1Var = entry.f199720c;
        x1Var.b(false);
        this.f271694a = this.f271694a + x1Var.f199920d + 1;
    }

    @Override // com.tencent.mm.vfs.l6
    public boolean c(int i16, String str, x1 entry) {
        kotlin.jvm.internal.o.g(entry, "entry");
        return (str == null && (i16 & 8192) == 0) || (i16 & 16384) != 0;
    }
}
