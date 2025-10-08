package b12;

import com.tencent.mm.sdk.platformtools.m2;
import i40.d0;
import i40.f0;

/* loaded from: classes7.dex */
public class o implements f0 {

    /* renamed from: a */
    public final /* synthetic */ d0 f10922a;

    public o(p pVar, d0 d0Var) {
        this.f10922a = d0Var;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("MicroMsg.FavItemLogic", "[handleLiteAppItem] fail appId = " + this.f10922a.f266620a, null);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.FavItemLogic", "[handleLiteAppItem] success appId = " + this.f10922a.f266620a, null);
    }
}
