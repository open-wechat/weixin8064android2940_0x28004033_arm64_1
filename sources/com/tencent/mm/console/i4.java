package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.feature.finder.live.k5;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.LinkedList;
import qb2.nc;
import wq4.sz3;
import zd2.x6;

/* loaded from: classes3.dex */
public class i4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        ((k5) ((s00.z0) bv4.n0.c(s00.z0.class))).getClass();
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderLiveShellService", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        try {
            lf0.e eVar = new lf0.e(intent.getStringExtra("stream_data"));
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = ((x6) nc.f334681a.i(x6.class)).f444335i;
            for (int i16 = 0; i16 < eVar.length(); i16++) {
                String strOptString = eVar.k(i16).optString("stream_id");
                for (int i17 = 0; i17 < linkedList2.size(); i17++) {
                    if (((sz3) linkedList2.get(i17)).f410319e.equals(strOptString)) {
                        linkedList.add((sz3) linkedList2.get(i17));
                    }
                }
            }
            ((x6) nc.f334681a.i(x6.class)).f444337n.postValue(linkedList);
        } catch (lf0.f unused) {
        }
    }
}
