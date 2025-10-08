package b12;

import com.tencent.mm.sdk.platformtools.m2;
import i40.d0;
import i40.f0;

/* loaded from: classes7.dex */
public class q implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f10925a;

    public q(d0 d0Var) {
        this.f10925a = d0Var;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("MicroMsg.FavItemLogic", "[handleLiteAppItem] fail appId = " + this.f10925a.f266620a, null);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.FavItemLogic", "[handleLiteAppItem] success appId = " + this.f10925a.f266620a, null);
    }
}
