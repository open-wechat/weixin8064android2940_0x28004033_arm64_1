package dg2;

import bv4.n0;
import com.tencent.mm.plugin.finder.assist.z3;
import kotlin.jvm.internal.q;
import mz.m;
import nz.r;
import oh5.f0;
import yc2.q1;
import yc2.r1;

/* loaded from: classes2.dex */
public final class j extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ k f211144d;

    /* renamed from: e */
    public final /* synthetic */ String f211145e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, String str) {
        super(1);
        this.f211144d = kVar;
        this.f211145e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        z3 z3Var = z3.f97244a;
        k kVar = this.f211144d;
        if (zBooleanValue) {
            String strValueOf = String.valueOf(kVar.f211146m);
            ((m) ((r) n0.c(r.class))).getClass();
            String strC = fx1.b.c();
            r1 r1Var = r1.f434423e;
            z3Var.a(strValueOf, "", strC, "square_card_friend_like_avatar_half", this.f211145e);
        } else {
            String strValueOf2 = String.valueOf(kVar.f211146m);
            ((m) ((r) n0.c(r.class))).getClass();
            String strC2 = fx1.b.c();
            q1 q1Var = q1.f434282e;
            z3Var.b(strValueOf2, strC2, "square_card_friend_like_avatar_half", this.f211145e);
        }
        return f0.f319900a;
    }
}
