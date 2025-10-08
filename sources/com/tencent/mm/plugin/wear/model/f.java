package com.tencent.mm.plugin.wear.model;

import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemBuffer;
import com.google.android.gms.wearable.Wearable;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class f extends gh4.c {

    /* renamed from: d */
    public final /* synthetic */ g f171386d;

    public f(g gVar) {
        this.f171386d = gVar;
    }

    @Override // gh4.d
    public String b() {
        return "SyncFileTask";
    }

    @Override // gh4.c
    public void c() {
        g gVar = this.f171386d;
        if (gVar.f171389f.c() != null) {
            bh4.a aVar = (bh4.a) gVar.f171389f.c();
            aVar.getClass();
            DataItemBuffer dataItemBuffer = (DataItemBuffer) Wearable.DataApi.getDataItems(aVar.b()).await();
            Iterator<DataItem> it = dataItemBuffer.iterator();
            while (it.hasNext()) {
                DataItem next = it.next();
                String string = next.getUri().toString();
                if (string.startsWith("/wechat")) {
                    m2.j("MicroMsg.Wear.GlobalConnection", "delete data item %s", string);
                    Wearable.DataApi.deleteDataItems(aVar.b(), next.getUri());
                }
            }
            dataItemBuffer.release();
        }
        gVar.f171388e.a(20009);
        gVar.f171388e.a(20017);
    }
}
