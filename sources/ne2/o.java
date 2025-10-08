package ne2;

import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.regex.Pattern;
import ld2.g2;
import wq4.mm2;
import zd2.v0;

/* loaded from: classes.dex */
public final class o implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tb2.e f310770a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f310771b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f310772c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f310773d;

    public o(tb2.e eVar, int i16, boolean z16, int i17, p pVar) {
        this.f310770a = eVar;
        this.f310771b = z16;
        this.f310772c = i17;
        this.f310773d = pVar;
    }

    @Override // i62.f
    public void a(int i16, int i17, String str, int i18, mm2 mm2Var) {
        int i19 = this.f310772c;
        tb2.e eVar = this.f310770a;
        boolean z16 = this.f310771b;
        if (z16) {
            v0 v0Var = (v0) eVar.a(v0.class);
            Pattern pattern = ah0.v.f3296a;
            v0Var.n5(i19 & (-4194305));
        } else {
            v0 v0Var2 = (v0) eVar.a(v0.class);
            Pattern pattern2 = ah0.v.f3296a;
            v0Var2.n5(i19 | 4194304);
        }
        MMSwitchBtn mMSwitchBtn = this.f310773d.f310784x;
        if (mMSwitchBtn == null) {
            kotlin.jvm.internal.o.o("giftWallSwitchBtn");
            throw null;
        }
        mMSwitchBtn.setCheck(!z16);
        g2.f297647a.f("optGiftWall failed, flag:4194304", ((v0) eVar.a(v0.class)).f444195p);
    }

    @Override // i62.f
    public void c(int i16, long j16, mm2 mm2Var) {
        tb2.e eVar = this.f310770a;
        ((v0) eVar.a(v0.class)).n5(i16);
        ((v0) eVar.a(v0.class)).Y6(i16);
        g2.f297647a.f("optGiftWall succ, flag:4194304", ((v0) eVar.a(v0.class)).f444195p);
    }
}
