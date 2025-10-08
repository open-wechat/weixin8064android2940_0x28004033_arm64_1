package gq2;

import com.tencent.mm.plugin.fingerprint.ui.WalletOpenTouchPayApi31UI;

/* loaded from: classes7.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ WalletOpenTouchPayApi31UI f255408d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(WalletOpenTouchPayApi31UI walletOpenTouchPayApi31UI) {
        super(0);
        this.f255408d = walletOpenTouchPayApi31UI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f255408d.getIntent().getIntExtra("key_enter_scene", 0));
    }
}
