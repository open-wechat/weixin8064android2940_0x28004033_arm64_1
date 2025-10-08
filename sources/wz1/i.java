package wz1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import oh5.f0;
import vz1.d2;

/* loaded from: classes10.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ List f418257d;

    /* renamed from: e */
    public final /* synthetic */ int f418258e;

    /* renamed from: f */
    public final /* synthetic */ int f418259f;

    /* renamed from: g */
    public final /* synthetic */ String f418260g;

    /* renamed from: h */
    public final /* synthetic */ k f418261h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(List list, int i16, int i17, String str, k kVar) {
        super(0);
        this.f418257d = list;
        this.f418258e = i16;
        this.f418259f = i17;
        this.f418260g = str;
        this.f418261h = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("updateDelInfo() called with: items = ");
        List list = this.f418257d;
        sb6.append(list.size());
        sb6.append(", delType = ");
        int i16 = this.f418258e;
        sb6.append(i16);
        sb6.append(", delFlag = ");
        int i17 = this.f418259f;
        sb6.append(i17);
        sb6.append(", callMsg = ");
        String str = this.f418260g;
        sb6.append(str);
        m2.j("MicroMsg.FavDelMgr", sb6.toString(), null);
        k kVar = this.f418261h;
        kVar.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kVar.d((d2) it.next(), str, i16, i17);
        }
        return f0.f319900a;
    }
}
