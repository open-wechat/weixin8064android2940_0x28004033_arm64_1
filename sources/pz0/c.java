package pz0;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lpz0/c;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "account-bind_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class c implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            String string = bundle.getString("key_wording_cfg", "");
            o.f(string, "getString(...)");
            b.f331885a = string;
        }
        if (rVar != null) {
            rVar.a(null);
        }
    }
}
