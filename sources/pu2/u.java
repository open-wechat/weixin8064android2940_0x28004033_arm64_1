package pu2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.AdminInfo;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class u implements du2.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f330773a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f330774b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdminInfo f330775c;

    public u(x xVar, String str, AdminInfo adminInfo) {
        this.f330773a = xVar;
        this.f330774b = str;
        this.f330775c = adminInfo;
    }

    public void a(List users) {
        kotlin.jvm.internal.o.g(users, "users");
        x xVar = this.f330773a;
        fu2.b bVarB3 = xVar.B3();
        Boolean bool = Boolean.TRUE;
        ArrayList arrayList = new ArrayList(ph5.d0.q(users, 10));
        int i16 = 0;
        for (Object obj : users) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            hu2.g gVar = (hu2.g) obj;
            arrayList.add(i16 == 0 ? new fu2.c(new oh5.l(Boolean.TRUE, a3.f181960a.getString(R.string.f48049fl5)), gVar.y0(), false, 1, 4, null) : new fu2.c(null, gVar.y0(), false, 1, 5, null));
            i16 = i17;
        }
        xVar.f330780d.postValue(fu2.b.a(bVarB3, null, new oh5.l(bool, arrayList), null, null, 13, null));
    }
}
