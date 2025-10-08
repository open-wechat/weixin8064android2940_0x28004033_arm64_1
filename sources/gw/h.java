package gw;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.HashMap;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import lq1.v;

/* loaded from: classes7.dex */
public final class h implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f256446a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o3 f256447b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Continuation f256448c;

    public h(l lVar, o3 o3Var, Continuation continuation) {
        this.f256446a = lVar;
        this.f256447b = o3Var;
        this.f256448c = continuation;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        l lVar = this.f256446a;
        lVar.f256437b = true;
        this.f256447b.z();
        StringBuilder sb6 = new StringBuilder("reportAgreeClick ");
        String str = lVar.f256458c;
        sb6.append(str);
        sb6.append(", ");
        int i16 = lVar.f256459d;
        sb6.append(i16);
        sb6.append(", ");
        String str2 = lVar.f256460e;
        sb6.append(str2);
        m2.j("MicroMsg.PrivacyAgreementDialog", sb6.toString(), null);
        HashMap map = new HashMap();
        map.put("chat_name", str);
        map.put("enter_type", Integer.valueOf(i16));
        map.put("enter_sessionid", str2);
        map.put("view_id", "yuanbao_private_agree");
        ((kq1.a) ((v) n0.c(v.class))).lc("view_clk", map, 34004);
        Result.Companion companion = Result.INSTANCE;
        this.f256448c.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
    }
}
