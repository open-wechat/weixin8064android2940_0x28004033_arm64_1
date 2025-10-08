package th4;

import android.content.Context;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.q;
import oh5.f0;
import qo4.o1;
import wq4.be3;
import wq4.ef0;
import xp4.j1;

/* loaded from: classes9.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f364587d;

    /* renamed from: e */
    public final /* synthetic */ be3 f364588e;

    /* renamed from: f */
    public final /* synthetic */ String f364589f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, be3 be3Var, String str) {
        super(0);
        this.f364587d = kVar;
        this.f364588e = be3Var;
        this.f364589f = str;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f364587d;
        kVar.getClass();
        be3 shareContent = this.f364588e;
        kotlin.jvm.internal.o.g(shareContent, "shareContent");
        if (shareContent.f395500n != null) {
            boolean z16 = x8.f182599a;
            kVar.f364606q = SystemClock.elapsedRealtime();
            o1 o1Var = (o1) n0.c(o1.class);
            Context context = kVar.getContext();
            ef0 ef0Var = kVar.f364598f;
            ((j1) o1Var).fa(context, ef0Var.f398158o, shareContent.f395500n.toByteArray(), null, ef0Var.f398160q, kVar.f364606q, null, new i(kVar, this.f364589f, shareContent));
        }
        return f0.f319900a;
    }
}
