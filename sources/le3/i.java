package le3;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class i implements t6 {

    /* renamed from: a */
    public final /* synthetic */ Pattern f297993a;

    public i(j jVar, Pattern pattern) {
        this.f297993a = pattern;
    }

    @Override // com.tencent.mm.vfs.t6
    public boolean accept(r6 r6Var) {
        return this.f297993a.matcher(r6Var.getName()).matches();
    }
}
