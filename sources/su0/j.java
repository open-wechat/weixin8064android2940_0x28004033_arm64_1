package su0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class j implements ns4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f358997a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f358998b;

    public j(g gVar, String str) {
        this.f358998b = gVar;
        this.f358997a = str;
    }

    @Override // ns4.c, ns4.b
    /* renamed from: b */
    public void a(int i16, int i17, String str, ns4.c cVar) {
        g gVar = this.f358998b;
        gVar.f358981a = false;
        String str2 = this.f358997a;
        if (i16 == 0 && i17 == 0) {
            if (!((ArrayList) gVar.f358984d).isEmpty() && gVar.f358988h.e()) {
                gVar.f358988h.c(500L, 500L);
            }
            m2.j("MicroMsg.ActionCallbackFunc", "getChatRoomInfoDetail onResult %s %s", Boolean.valueOf(p.da().e0(str2)), str2);
            gVar.k(str2, true);
            return;
        }
        m2.e("MicroMsg.ActionCallbackFunc", "tryStartNetscene onSceneEnd openRoom errType:" + i16 + " errCode:" + i17 + " will retry", null);
        gVar.f358988h.c(10000L, 10000L);
        gVar.k(str2, false);
    }
}
