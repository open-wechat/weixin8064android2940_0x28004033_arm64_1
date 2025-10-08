package bw;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCString;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lbw/a;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Landroid/os/Bundle;", "<init>", "()V", "feature-chatbot_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class a implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString data = (IPCString) obj;
        kotlin.jvm.internal.o.g(data, "data");
        List listAa = ((g) ((f1) bv4.n0.c(f1.class))).aa(data.f64406d);
        Bundle bundle = new Bundle();
        bundle.setClassLoader(a.class.getClassLoader());
        bundle.putParcelableArrayList("agreements", new ArrayList<>(listAa));
        return bundle;
    }
}
