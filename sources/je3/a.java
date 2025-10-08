package je3;

import com.tencent.mars.smc.IDKey;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import ql3.f;
import sg0.x;

/* loaded from: classes8.dex */
public class a extends x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f279576d;

    public a(b bVar) {
        this.f279576d = bVar;
    }

    @Override // sg0.t
    public void b() {
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey();
        iDKey.SetID(1313);
        iDKey.SetKey(z.f182626k ? 1 : 0);
        iDKey.SetValue(1L);
        arrayList.add(iDKey);
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(1313);
        this.f279576d.getClass();
        iDKey2.SetKey(a3.q() ? z.f182626k ? 12 : 2 : a3.m() ? z.f182626k ? 13 : 3 : a3.v() ? z.f182626k ? 14 : 4 : -1);
        iDKey2.SetValue(1L);
        arrayList.add(iDKey2);
        f.INSTANCE.b(arrayList, false);
    }
}
