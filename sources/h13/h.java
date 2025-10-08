package h13;

import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.report.service.g0;
import wq4.an5;
import wq4.bn5;

/* loaded from: classes.dex */
public final class h implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f258062a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f258063b;

    public h(j jVar, String str) {
        this.f258062a = jVar;
        this.f258063b = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        String str2 = this.f258063b;
        j jVar = this.f258062a;
        if (!z16) {
            g0.INSTANCE.c(29977, 3, jVar.f258067f, str2, jVar.f258066e);
            return;
        }
        g0.INSTANCE.c(29977, 4, jVar.f258067f, str2, jVar.f258066e);
        an5 an5Var = new an5();
        an5Var.f394924d = jVar.f258065d;
        an5Var.f394925e = str2;
        l lVar = new l();
        lVar.f66577d = 6446;
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendsharecovermsg";
        lVar.f66574a = an5Var;
        lVar.f66575b = new bn5();
        o oVarA = lVar.a();
        ((z30.i) ((x) n0.c(x.class))).aa(oVarA, new g(jVar, str2));
    }
}
