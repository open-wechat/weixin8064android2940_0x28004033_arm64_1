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
public final class g implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f256443a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o3 f256444b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Continuation f256445c;

    public g(l lVar, o3 o3Var, Continuation continuation) {
        this.f256443a = lVar;
        this.f256444b = o3Var;
        this.f256445c = continuation;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        l lVar = this.f256443a;
        lVar.f256437b = true;
        this.f256444b.z();
        StringBuilder sb6 = new StringBuilder("reportRefuseClick ");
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
        map.put("view_id", "yuanbao_private_refuse");
        ((kq1.a) ((v) n0.c(v.class))).lc("view_clk", map, 34004);
        Result.Companion companion = Result.INSTANCE;
        this.f256445c.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }
}
