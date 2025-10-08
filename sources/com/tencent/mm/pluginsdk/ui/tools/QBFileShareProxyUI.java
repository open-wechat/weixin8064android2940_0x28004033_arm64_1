package com.tencent.mm.pluginsdk.ui.tools;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;

@tw4.a(7)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/tools/QBFileShareProxyUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class QBFileShareProxyUI extends MMActivity {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f180980n = 0;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f180981e = oh5.h.a(new h6(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f180982f = oh5.h.a(new y5(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f180983g = oh5.h.a(new z5(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f180984h = oh5.h.a(new x5(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f180985i = oh5.h.a(new c6(this));

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f180986m = oh5.h.a(new d6(this));

    public final String K6() {
        return (String) ((oh5.n) this.f180983g).getValue();
    }

    public final long L6() {
        return ((Number) ((oh5.n) this.f180985i).getValue()).longValue();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        f6 f6Var = new f6(this);
        g6 g6Var = new g6(this);
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        com.tencent.mm.storage.i8 i8VarK = sn0.g0.U0.k((String) ((oh5.n) this.f180986m).getValue(), L6());
        bn4.b bVar = new bn4.b();
        String strJ = i8VarK != null ? i8VarK.j() : null;
        if (strJ == null) {
            strJ = "";
        }
        bVar.fromXml(strJ);
        long jL = com.tencent.mm.vfs.w6.l(K6());
        if (jL <= 0) {
            bn4.a aVar = (bn4.a) bVar.getCustom(bVar.f17155e + 8);
            jL = aVar != null ? aVar.getLong(aVar.f437857d + 0) : 0L;
        }
        tx4.a aVar2 = new tx4.a();
        oh5.g gVar = this.f180982f;
        String str = (String) ((oh5.n) gVar).getValue();
        String str2 = (String) ((oh5.n) this.f180984h).getValue();
        bn4.b bVar2 = new bn4.b();
        if (str == null) {
            str = "";
        }
        int i16 = bVar2.f437858d;
        bVar2.set(i16 + 2, str);
        bn4.a aVar3 = new bn4.a();
        aVar3.M(str2 != null ? str2 : "");
        aVar3.set(aVar3.f437857d + 0, Long.valueOf(jL));
        bVar2.set(bVar2.f17155e + 8, aVar3);
        bVar2.set(i16 + 6, 6);
        qn4.c cVar = new qn4.c();
        cVar.r(bVar2);
        aVar2.m(cVar);
        aVar2.o(K6());
        kp4.g.f293499a.b((String) ((oh5.n) gVar).getValue(), 202);
        ds2.t tVar = new ds2.t();
        ds2.a0.D0.getClass();
        tVar.f215827c = ds2.y.f215832a;
        tVar.f215825a = f6Var;
        tVar.f215828d = g6Var;
        ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((b45.b0) a0Var).aa(context, aVar2, (String) ((oh5.n) this.f180981e).getValue(), tVar);
    }
}
