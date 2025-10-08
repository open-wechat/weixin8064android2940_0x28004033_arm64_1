package qp4;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.HashSet;
import java.util.Set;
import r53.i3;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f338797d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f338798e;

    public b(c cVar, String str) {
        this.f338798e = cVar;
        this.f338797d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f338798e;
        String str = this.f338797d;
        cVar.getClass();
        d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
            return;
        }
        m2.j("MicroMsg.ContactBlackListHelper", "onContactStorageNotifyChange isBLackListContact: %s, isSnsBlack: %s,", Boolean.valueOf(d3VarN.r2()), Boolean.valueOf(d3VarN.A2()));
        Set set = c.f338800f;
        synchronized (set) {
            if (d3VarN.r2()) {
                ((HashSet) set).add(str);
            } else {
                ((HashSet) set).remove(str);
            }
        }
        Set set2 = c.f338801g;
        synchronized (set2) {
            if (d3VarN.A2()) {
                ((HashSet) set2).add(str);
            } else {
                ((HashSet) set2).remove(str);
            }
        }
    }
}
