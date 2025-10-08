package com.tencent.mm.plugin.wenote.multitask;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import kotlin.Metadata;
import wq4.r30;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/wenote/multitask/g;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class g implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            boolean z16 = bundle.getBoolean("isFromMultiTask");
            String string = bundle.getString("eventData");
            String str = string == null ? "" : string;
            String string2 = bundle.getString("multiTaskId");
            int i16 = bundle.getInt("eventType");
            r30 r30Var = new r30();
            try {
                byte[] byteArray = bundle.getByteArray("commonMultiTaskData");
                if (byteArray != null) {
                    r30Var.parseFrom(byteArray);
                }
            } catch (Exception unused) {
            }
            i.f177939d.a(string2 == null ? "" : string2, r30Var, z16, i16, str);
        }
        return new IPCVoid();
    }
}
