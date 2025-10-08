package j52;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.Iterator;
import wq4.dt1;
import wq4.ns0;
import wq4.qt1;

/* loaded from: classes.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ us4.n f277040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f277041e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f277042f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f277043g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s3 f277044h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(us4.n nVar, com.tencent.mm.modelbase.f fVar, Context context, boolean z16, s3 s3Var) {
        super(0);
        this.f277040d = nVar;
        this.f277041e = fVar;
        this.f277042f = context;
        this.f277043g = z16;
        this.f277044h = s3Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        ns0 ns0Var;
        com.tencent.mm.modelbase.f fVar = this.f277041e;
        this.f277040d.a(Boolean.valueOf(m82.g.d(fVar)));
        if (m82.g.d(fVar)) {
            Iterator it = ((dt1) fVar.f66523d).getList(1).iterator();
            while (true) {
                if (!it.hasNext()) {
                    ns0Var = null;
                    break;
                }
                ns0Var = (ns0) it.next();
                if (ns0Var.getInteger(0) == 15) {
                    break;
                }
            }
            if (ns0Var != null) {
                int integer = ns0Var.getInteger(1);
                Context context = this.f277042f;
                if (integer == 0) {
                    com.tencent.mm.protobuf.g byteString = ns0Var.getByteString(3);
                    if (byteString != null) {
                        if (!(byteString.f181696a.length > 0)) {
                            byteString = null;
                        }
                        if (byteString != null) {
                            qt1 qt1Var = new qt1();
                            qt1Var.parseFrom(byteString.g());
                            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "#executeUpload finally done. new remain: " + qt1Var.getInteger(0), null);
                            if (this.f277043g) {
                                String string = this.f277044h.getContext().getResources().getString(R.string.f47655e65);
                                kotlin.jvm.internal.o.f(string, "getString(...)");
                                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                                b4Var.f198353c = string;
                                b4Var.b(R.raw.check_mark_regular);
                                b4Var.c();
                            }
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "#executeUpload fail: " + ns0Var.getInteger(1), null);
                    int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                    com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context);
                    b4Var2.f198353c = ns0Var.getString(2);
                    b4Var2.c();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
