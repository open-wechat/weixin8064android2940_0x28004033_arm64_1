package lz0;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.f0;

/* loaded from: classes8.dex */
public class a implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e65.b f301424a;

    /* renamed from: b */
    public final /* synthetic */ b f301425b;

    public a(b bVar, e65.b bVar2) {
        this.f301425b = bVar;
        this.f301424a = bVar2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.AAQueryListInteractor", "on AAQueryList finish, errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        e65.b bVar = this.f301424a;
        if (i16 != 0 || fVar.f66521b != 0) {
            bVar.a(Boolean.FALSE);
            g0.INSTANCE.idkeyStat(407L, 31L, 1L, false);
            return null;
        }
        f0 f0Var = (f0) fVar.f66523d;
        m2.j("MicroMsg.AAQueryListInteractor", "on AAQueryList finish, retcode: %s, retmsg: %s", Integer.valueOf(f0Var.f398674d), f0Var.f398675e);
        int i17 = f0Var.f398674d;
        if (i17 != 0) {
            if (i17 <= 0 || !x8.K0(f0Var.f398675e)) {
                bVar.a(Boolean.FALSE);
                g0.INSTANCE.idkeyStat(407L, 32L, 1L, false);
                return null;
            }
            bVar.a(f0Var.f398675e);
            g0.INSTANCE.idkeyStat(407L, 32L, 1L, false);
            return null;
        }
        LinkedList linkedList = f0Var.f398676f;
        m2.j("MicroMsg.AAQueryListInteractor", "on AAQueryList finish get success, return record size: %s", Integer.valueOf(linkedList.size()));
        int size = linkedList.size();
        b bVar2 = this.f301425b;
        bVar2.f301426q += size;
        String str = f0Var.f398678h;
        bVar2.f301427r = str;
        bVar2.f301428s = f0Var.f398679i;
        bVar2.f301429t = f0Var.f398680m;
        bVar2.f301430u = f0Var.f398681n;
        if (x8.K0(str) || x8.K0(bVar2.f301430u)) {
            bVar2.f301431v = false;
        } else {
            bVar2.f301431v = true;
        }
        bVar.c(linkedList, f0Var.f398677g, Boolean.valueOf(bVar2.f301431v));
        g0.INSTANCE.idkeyStat(407L, 30L, 1L, false);
        return null;
    }
}
