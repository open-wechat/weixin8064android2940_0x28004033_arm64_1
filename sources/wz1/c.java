package wz1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import oh5.f0;
import vz1.d2;

/* loaded from: classes10.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ List f418243d;

    /* renamed from: e */
    public final /* synthetic */ int f418244e;

    /* renamed from: f */
    public final /* synthetic */ int f418245f;

    /* renamed from: g */
    public final /* synthetic */ String f418246g;

    /* renamed from: h */
    public final /* synthetic */ e f418247h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(List list, int i16, int i17, String str, e eVar) {
        super(0);
        this.f418243d = list;
        this.f418244e = i16;
        this.f418245f = i17;
        this.f418246g = str;
        this.f418247h = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("updateDelInfo() called with: items = ");
        List list = this.f418243d;
        sb6.append(list.size());
        sb6.append(", delType = ");
        int i16 = this.f418244e;
        sb6.append(i16);
        sb6.append(", delFlag = ");
        int i17 = this.f418245f;
        sb6.append(i17);
        sb6.append(", callMsg = ");
        String str = this.f418246g;
        sb6.append(str);
        m2.j("MicroMsg.FavDelMgr", sb6.toString(), null);
        e eVar = this.f418247h;
        eVar.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            eVar.d((d2) it.next(), str, i16, i17);
        }
        return f0.f319900a;
    }
}
