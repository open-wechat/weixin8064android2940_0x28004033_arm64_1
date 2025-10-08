package bq4;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.pluginsdk.model.c3;
import com.tencent.mm.pluginsdk.model.i0;
import com.tencent.mm.pluginsdk.ui.otherway.e0;
import com.tencent.mm.pluginsdk.ui.otherway.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.t1;
import rd5.t0;

/* loaded from: classes6.dex */
public final class m implements t1 {

    /* renamed from: a */
    public final /* synthetic */ s f17427a;

    /* renamed from: b */
    public final /* synthetic */ Context f17428b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.otherway.u f17429c;

    /* renamed from: d */
    public final /* synthetic */ String f17430d;

    public m(s sVar, Context context, com.tencent.mm.pluginsdk.ui.otherway.u uVar, String str) {
        this.f17427a = sVar;
        this.f17428b = context;
        this.f17429c = uVar;
        this.f17430d = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        Intent intentB;
        Intent intent;
        i0 i0Var;
        Intent intent2;
        if (z16) {
            s sVar = this.f17427a;
            Context context = this.f17428b;
            com.tencent.mm.pluginsdk.ui.otherway.u info = this.f17429c;
            String packageName = this.f17430d;
            sVar.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(info, "info");
            kotlin.jvm.internal.o.g(packageName, "packageName");
            v vVar = info.f180578d;
            if (vVar == null || (intentB = vVar.f180599o) == null) {
                intentB = com.tencent.mm.pluginsdk.ui.tools.f.b(context, sVar.f17411c, sVar.f17412d);
            }
            v vVar2 = info.f180578d;
            if (!kotlin.jvm.internal.o.b((vVar2 == null || (intent2 = vVar2.f180599o) == null) ? null : intent2.getAction(), "android.intent.action.SEND") || sVar.f17450f) {
                v vVar3 = info.f180578d;
                if (!kotlin.jvm.internal.o.b((vVar3 == null || (intent = vVar3.f180599o) == null) ? null : intent.getAction(), "android.intent.action.VIEW") || sVar.f17450f) {
                    intentB.setPackage(packageName);
                    m2.j(sVar.f17449e, "try open file: " + sVar.f17412d + ", " + sVar.f17411c + ", by: " + packageName, null);
                    ((as.a) ((bs.v) n0.c(bs.v.class))).sa(context, intentB);
                    e0.f180502a.a(packageName, sVar.f17411c);
                    a aVar = sVar.f17410b;
                    if (aVar != null) {
                        ((com.tencent.mm.pluginsdk.ui.otherway.t) aVar).i();
                    }
                } else {
                    int i16 = c4.f198366n;
                    b4 b4Var = new b4(context);
                    b4Var.f198357g = 2;
                    b4Var.f198355e = false;
                    ((t0) t0.f344539d).g(new r(sVar, context, packageName, b4Var.c()));
                }
            } else {
                int i17 = c4.f198366n;
                b4 b4Var2 = new b4(context);
                b4Var2.f198357g = 2;
                b4Var2.f198355e = false;
                ((t0) t0.f344539d).g(new p(sVar, context, packageName, b4Var2.c()));
            }
            c3 c3Var = this.f17427a.f17409a.f178988k;
            if (c3Var == null || (i0Var = c3Var.f178972c) == null) {
                return;
            }
            ((y60.f) i0Var).a(true, this.f17429c);
        }
    }
}
