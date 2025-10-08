package fd;

import com.tencent.mm.sdk.platformtools.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class m implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f227839d;

    public m(n nVar) {
        this.f227839d = nVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        n nVar = this.f227839d;
        ((ArrayList) nVar.f227840g).clear();
        r rVar = nVar.f227842i;
        if (rVar != null) {
            List list = nVar.f227840g;
            jd.t tVar = (jd.t) rVar;
            tVar.getClass();
            try {
                tVar.f279304b.U(((hd.a) tVar.f279303a).y(), list);
            } catch (Exception unused) {
            }
        }
        List list2 = nVar.f227840g;
        StringBuilder sb6 = nVar.f227841h;
        sb6.setLength(0);
        Iterator it = ((ArrayList) list2).iterator();
        while (it.hasNext()) {
            u uVar = (u) it.next();
            sb6.append(uVar.f227857a);
            sb6.append(": ");
            sb6.append(uVar.f227858b);
            sb6.append("\n");
        }
        nVar.setText(sb6);
        return true;
    }
}
