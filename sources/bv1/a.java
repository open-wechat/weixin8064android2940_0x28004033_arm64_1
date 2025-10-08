package bv1;

import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import oh5.f0;
import wq4.if0;

/* loaded from: classes4.dex */
public final class a implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f18229a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f18230b;

    public a(c cVar, l lVar) {
        this.f18229a = cVar;
        this.f18230b = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        boolean z16;
        com.tencent.mm.modelbase.f cgiBack = (com.tencent.mm.modelbase.f) obj;
        o.g(cgiBack, "cgiBack");
        int i16 = cgiBack.f66520a;
        c cVar = this.f18229a;
        if (i16 == 0 && cgiBack.f66521b == 0) {
            if0 if0Var = (if0) cgiBack.f66523d;
            cVar.getClass();
            m2.j("MicroMsg.CgiEmojiTextSpam", "CgiTextAntiSpam " + if0Var.f401525d + ' ' + if0Var.f401526e + ' ' + if0Var.f401527f, null);
            z16 = if0Var.f401525d;
        } else {
            cVar.getClass();
            m2.s("MicroMsg.CgiEmojiTextSpam", "CgiTextAntiSpam error " + cgiBack.f66520a + ' ' + cgiBack.f66521b, null);
            z16 = false;
        }
        l lVar = this.f18230b;
        if (lVar == null) {
            return null;
        }
        lVar.invoke(Boolean.valueOf(z16));
        return f0.f319900a;
    }
}
