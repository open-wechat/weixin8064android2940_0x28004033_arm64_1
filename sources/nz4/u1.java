package nz4;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.ui.chatting.uic.file.FileQBUIC;

/* loaded from: classes6.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FileQBUIC f315762d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jy4.o f315763e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(FileQBUIC fileQBUIC, jy4.o oVar) {
        super(0);
        this.f315762d = fileQBUIC;
        this.f315763e = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
        FileQBUIC fileQBUIC = this.f315762d;
        Activity context = fileQBUIC.getContext();
        jy4.o oVar = this.f315763e;
        String str = oVar.f284768e;
        ((as.a) vVar).getClass();
        Intent intentB = com.tencent.mm.pluginsdk.ui.tools.f.b(context, str, oVar.f284769f);
        intentB.setPackage(oVar.f284766c);
        ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).sa(fileQBUIC.getContext(), intentB);
        return oh5.f0.f319900a;
    }
}
