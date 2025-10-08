package q40;

import android.content.Context;
import com.tencent.mm.plugin.location.model.LocationInfo;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LocationInfo f333011d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f333012e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r40.m0 f333013f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b1 f333014g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(LocationInfo locationInfo, Context context, r40.m0 m0Var, b1 b1Var) {
        super(1);
        this.f333011d = locationInfo;
        this.f333012e = context;
        this.f333013f = m0Var;
        this.f333014g = b1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        iy4.a aVar = new iy4.a();
        tn4.b bVar = new tn4.b();
        LocationInfo locationInfo = this.f333011d;
        String strB = x03.w.b(locationInfo);
        kotlin.jvm.internal.o.f(strB, "getLocationContent(...)");
        bVar.fromXml(strB);
        aVar.m(bVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(username);
        Context context = this.f333012e;
        final u0 u0Var = new u0(context, this.f333014g, username, locationInfo);
        com.tencent.mm.ui.widget.dialog.g gVar = new com.tencent.mm.ui.widget.dialog.g(u0Var) { // from class: q40.a1

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ di5.q f332931a;

            {
                kotlin.jvm.internal.o.g(u0Var, "function");
                this.f332931a = u0Var;
            }

            @Override // com.tencent.mm.ui.widget.dialog.g
            public final /* synthetic */ void a(boolean z16, String str, int i16) {
                this.f332931a.invoke(Boolean.valueOf(z16), str, Integer.valueOf(i16));
            }
        };
        ds2.t tVar = new ds2.t();
        tVar.f215825a = gVar;
        ((b45.b0) ((ds2.a0) bv4.n0.c(ds2.a0.class))).da(context, aVar, arrayList, tVar);
        di5.l lVar = this.f333013f.f341898f;
        if (lVar != null) {
            lVar.invoke(username);
        }
        return oh5.f0.f319900a;
    }
}
