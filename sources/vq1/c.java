package vq1;

import android.os.Bundle;
import kotlin.Metadata;
import wq4.he5;
import wq4.y14;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lvq1/c;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-data-report_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class c implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        int i16;
        byte[] byteArray;
        Bundle bundle = (Bundle) obj;
        if (bundle == null || (i16 = bundle.getInt("other_process_add_msg_id")) <= 0 || (byteArray = bundle.getByteArray("other_process_add_msg")) == null) {
            return;
        }
        y14 y14Var = new y14();
        y14Var.parseFrom(byteArray);
        i iVar = i.f385456d;
        he5 itemData = y14Var.f414829e;
        kotlin.jvm.internal.o.f(itemData, "itemData");
        iVar.c(i16, itemData);
        s sVarA = k.f385462a.a(i16);
        if (sVarA != null) {
            sVarA.e(y14Var);
        }
    }
}
