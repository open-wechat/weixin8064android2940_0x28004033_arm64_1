package om;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f320631d;

    public a(b bVar, String str) {
        this.f320631d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        rm.h hVar = new rm.h();
        String str = this.f320631d;
        hVar.field_chatroomname = str;
        hVar.field_queryState = 1;
        m2.j("ChatroomContactOnStorageChanged", "onNotifyChange username:%s result:%s", str, Boolean.valueOf(((nm.j) n0.c(nm.j.class)).ga().insert(hVar)));
    }
}
