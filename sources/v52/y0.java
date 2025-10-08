package v52;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import wq4.jp1;
import wq4.mx3;
import wq4.zg0;

/* loaded from: classes9.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderObject f378732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f378733e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f378734f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f1 f378735g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Intent f378736h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ zg0 f378737i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Intent f378738m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ zb5.d0 f378739n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f378740o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(FinderObject finderObject, boolean z16, Context context, f1 f1Var, Intent intent, zg0 zg0Var, Intent intent2, zb5.d0 d0Var, com.tencent.mm.modelbase.f fVar) {
        super(0);
        this.f378732d = finderObject;
        this.f378733e = z16;
        this.f378734f = context;
        this.f378735g = f1Var;
        this.f378736h = intent;
        this.f378737i = zg0Var;
        this.f378738m = intent2;
        this.f378739n = d0Var;
        this.f378740o = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        String description;
        f1 f1Var = this.f378735g;
        FinderObject finderObject = this.f378732d;
        if (finderObject != null) {
            boolean z16 = this.f378733e;
            Context context = this.f378734f;
            if (!z16 || !ed2.h.f220512a.c(context, finderObject)) {
                String username = finderObject.getUsername();
                if ((username == null || username.length() == 0) || !kotlin.jvm.internal.o.b(finderObject.getUsername(), np2.c.e(context))) {
                    com.tencent.mm.sdk.platformtools.m2.j(f1Var.f378465d, "enterLiveC1 visitor", null);
                    this.f378735g.ma(this.f378734f, this.f378738m, ph5.b0.c(finderObject), 0, this.f378737i, this.f378739n);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(f1Var.f378465d, "enterLiveC1 anchor", null);
                    s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
                    Intent intent = this.f378736h;
                    Context context2 = this.f378734f;
                    long id6 = finderObject.getId();
                    jp1 liveInfo = finderObject.getLiveInfo();
                    Long lValueOf = Long.valueOf(liveInfo != null ? liveInfo.getLong(0) : 0L);
                    String objectNonceId = finderObject.getObjectNonceId();
                    String str = objectNonceId == null ? "" : objectNonceId;
                    FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                    String str2 = (objectDesc == null || (description = objectDesc.getDescription()) == null) ? "" : description;
                    String sessionBuffer = finderObject.getSessionBuffer();
                    mx3 mx3Var = (mx3) this.f378737i.getCustom(6);
                    ((com.tencent.mm.feature.finder.live.v4) x0Var).Ta(intent, context2, id6, lValueOf, str, str2, "", sessionBuffer, (mx3Var == null || (string = mx3Var.getString(8)) == null) ? "" : string);
                }
            }
        } else {
            String str3 = f1Var.f378465d;
            StringBuilder sb6 = new StringBuilder("enterLiveC1 error ");
            com.tencent.mm.modelbase.f fVar = this.f378740o;
            sb6.append(fVar.f66520a);
            sb6.append(", ");
            sb6.append(fVar.f66521b);
            com.tencent.mm.sdk.platformtools.m2.s(str3, sb6.toString(), null);
            zb5.d0 d0Var = this.f378739n;
            if (d0Var != null) {
                d0Var.onFailed(-1);
            }
        }
        return oh5.f0.f319900a;
    }
}
