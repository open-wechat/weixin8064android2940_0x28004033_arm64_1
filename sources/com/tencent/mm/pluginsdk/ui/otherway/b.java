package com.tencent.mm.pluginsdk.ui.otherway;

import android.os.Bundle;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/otherway/b;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "<init>", "()V", "ui-appchooser_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class b implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        ArrayList<String> stringArrayList = bundle != null ? bundle.getStringArrayList("name_list") : null;
        ArrayList<String> arrayList = new ArrayList<>();
        if (stringArrayList != null) {
            for (String str : stringArrayList) {
                String strAa = ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).aa(str);
                if (strAa != null) {
                    str = strAa;
                }
                arrayList.add(str);
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("pin_yin_list", arrayList);
        return bundle2;
    }
}
