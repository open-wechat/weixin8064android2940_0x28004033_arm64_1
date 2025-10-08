package m92;

import androidx.recyclerview.widget.c2;
import c75.s;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import xd2.p;

/* loaded from: classes3.dex */
public final class k extends WxRecyclerAdapter implements m {
    public final ArrayList H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(s itemConvertFactory, ArrayList userDataList) {
        super(itemConvertFactory, userDataList, false);
        o.g(itemConvertFactory, "itemConvertFactory");
        o.g(userDataList, "userDataList");
        this.H = userDataList;
    }

    @Override // m92.m
    public ArrayList b() {
        return this.H;
    }

    @Override // m92.m
    public void c(p micUser) {
        o.g(micUser, "micUser");
        int iE = e(micUser);
        if (iE != -1) {
            this.H.remove(iE);
            notifyItemRemoved(iE);
        }
    }

    @Override // m92.m
    public int e(p data) {
        o.g(data, "data");
        Iterator it = this.H.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            p pVar = ((ga2.j) it.next()).f236972d;
            if (x8.D0(pVar != null ? pVar.f422721c : null, data.f422721c)) {
                return i16;
            }
            i16++;
        }
        return -1;
    }

    @Override // m92.m
    public c2 f() {
        return this;
    }
}
