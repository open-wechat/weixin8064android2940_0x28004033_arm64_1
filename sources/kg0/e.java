package kg0;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;

/* loaded from: classes6.dex */
public class e implements t6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f289153a;

    public e(String str) {
        this.f289153a = str;
    }

    @Override // com.tencent.mm.vfs.t6
    public boolean accept(r6 r6Var) {
        return r6Var.getName().contains(this.f289153a);
    }
}
