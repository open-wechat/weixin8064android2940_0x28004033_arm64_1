package jx4;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import ej.m;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import nt0.w1;
import oh5.l;
import ph5.c1;

/* loaded from: classes6.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f284608d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar) {
        super(0);
        this.f284608d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        l[] lVarArr = new l[7];
        j jVar = this.f284608d;
        int i16 = 1;
        lVarArr[0] = new l("has_forward_yuanbao", Integer.valueOf(jVar.f284611b != null ? 1 : 0));
        lVarArr[1] = new l("has_install_yuanbao", Integer.valueOf(jVar.f284614e ? 1 : 0));
        m mVar = jVar.f284611b;
        lVarArr[2] = new l("yuanbao_user_state", Integer.valueOf(mVar == null ? 0 : mVar.f221733i ? 2 : 1));
        String str = jVar.f284612c;
        lVarArr[3] = new l("chat_username", str == null ? "" : str);
        String str2 = jVar.f284610a;
        lVarArr[4] = new l("share_session_id", str2 != null ? str2 : "");
        if (x8.K0(str)) {
            i16 = 0;
        } else if (d3.E4(str)) {
            i16 = 2;
        } else if (o.b(str, w1.s())) {
            i16 = 4;
        } else if (o.b(str, "filehelper")) {
            i16 = 3;
        }
        lVarArr[5] = new l("enter_source", Integer.valueOf(i16));
        lVarArr[6] = new l("share_type", 4);
        return c1.j(lVarArr);
    }
}
