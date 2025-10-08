package kg0;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;

/* loaded from: classes6.dex */
public class f implements t6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f289154a;

    public f(a aVar) {
        this.f289154a = aVar;
    }

    @Override // com.tencent.mm.vfs.t6
    public boolean accept(r6 r6Var) {
        String name = r6Var.getName();
        if (!name.endsWith(".zst")) {
            return false;
        }
        a aVar = this.f289154a;
        return name.contains(aVar.f289149c) && name.contains(aVar.f289148b) && name.contains(aVar.f289150d);
    }
}
