package ju2;

import bv4.n0;
import com.tencent.mm.pluginsdk.ui.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import mj0.n;

/* loaded from: classes9.dex */
public class e implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f284305a;

    public e(g gVar) {
        this.f284305a = gVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, n nVar, Object obj) {
        ArrayList arrayList = new ArrayList();
        g gVar = this.f284305a;
        arrayList.addAll(gVar.f284308d);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                t1 t1Var = (t1) ((WeakReference) it.next()).get();
                if (t1Var != null) {
                    du2.h hVarFa = ((bu2.d) ((du2.g) n0.c(du2.g.class))).fa((String) gVar.b(t1Var.f180886m).first);
                    if (hVarFa != null) {
                        String str = ((hu2.e) hVarFa).field_avatarURL;
                        boolean z16 = x8.f182599a;
                        if (str == null) {
                            str = "";
                        }
                        if (str.equals(((a) aVar.f356742a).f284300d)) {
                            t1Var.U(t1Var.f180886m);
                        }
                    }
                } else {
                    it.remove();
                }
            } catch (Exception e16) {
                m2.n("GameChatRoom.ChatRoomAvatarInterceptor", e16, "", new Object[0]);
            }
        }
    }
}
