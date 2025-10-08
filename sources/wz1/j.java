package wz1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;
import vz1.d2;

/* loaded from: classes10.dex */
public final class j extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d2 f418262d;

    /* renamed from: e */
    public final /* synthetic */ int f418263e;

    /* renamed from: f */
    public final /* synthetic */ int f418264f;

    /* renamed from: g */
    public final /* synthetic */ String f418265g;

    /* renamed from: h */
    public final /* synthetic */ k f418266h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(d2 d2Var, int i16, int i17, String str, k kVar) {
        super(0);
        this.f418262d = d2Var;
        this.f418263e = i16;
        this.f418264f = i17;
        this.f418265g = str;
        this.f418266h = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("updateDelInfo() called with: itemid = ");
        d2 d2Var = this.f418262d;
        sb6.append(d2Var.field_id);
        sb6.append(", delType = ");
        int i16 = this.f418263e;
        sb6.append(i16);
        sb6.append(", delFlag = ");
        int i17 = this.f418264f;
        sb6.append(i17);
        sb6.append(", callMsg = ");
        String str = this.f418265g;
        sb6.append(str);
        m2.j("MicroMsg.FavDelMgr", sb6.toString(), null);
        this.f418266h.d(d2Var, str, i16, i17);
        return f0.f319900a;
    }
}
