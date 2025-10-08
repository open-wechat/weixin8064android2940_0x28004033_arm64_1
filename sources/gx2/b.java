package gx2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f256780d;

    public b(String str) {
        this.f256780d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zX0;
        j jVarAa = ((cx2.e) n0.c(cx2.e.class)).aa();
        String str = this.f256780d;
        a aVarC = jVarAa.c(str);
        if (aVarC == null) {
            m2.j("MicroMsg.groupsolitaire.GroupSolitatireHelp", "deleteExpireGroupSolitatire() chatRoomGroupSolitatire == null", null);
            return;
        }
        List listG0 = ((cx2.e) n0.c(cx2.e.class)).fa().G0(str, 1, aVarC.f256776b);
        boolean zX02 = false;
        if (((ArrayList) listG0).size() > 0) {
            zX0 = ((cx2.e) n0.c(cx2.e.class)).fa().x0(str, 1, aVarC.f256776b);
            if (aVarC.f256775a) {
                ((cx2.e) n0.c(cx2.e.class)).da().f(listG0, 2);
            } else {
                ((cx2.e) n0.c(cx2.e.class)).da().f(listG0, 1);
            }
        } else {
            zX0 = false;
        }
        List listG02 = ((cx2.e) n0.c(cx2.e.class)).fa().G0(str, 0, aVarC.f256778d);
        if (((ArrayList) listG02).size() > 0) {
            zX02 = ((cx2.e) n0.c(cx2.e.class)).fa().x0(str, 0, aVarC.f256778d);
            if (aVarC.f256777c) {
                ((cx2.e) n0.c(cx2.e.class)).da().f(listG02, 2);
            } else {
                ((cx2.e) n0.c(cx2.e.class)).da().f(listG02, 1);
            }
        }
        m2.j("MicroMsg.groupsolitaire.GroupSolitatireHelp", "deleteExpireGroupSolitatire() activeResult:%s unActiveResult:%s", Boolean.valueOf(zX0), Boolean.valueOf(zX02));
    }
}
