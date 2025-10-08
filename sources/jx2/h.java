package jx2;

import android.content.Intent;
import com.tencent.mm.plugin.gwallet.GWalletUI;
import java.util.Objects;
import kx2.j;

/* loaded from: classes11.dex */
public class h implements kx2.h {

    /* renamed from: a */
    public final /* synthetic */ boolean f284484a;

    /* renamed from: b */
    public final /* synthetic */ GWalletUI f284485b;

    public h(GWalletUI gWalletUI, boolean z16) {
        this.f284485b = gWalletUI;
        this.f284484a = z16;
    }

    @Override // kx2.h
    public void a(j jVar, Intent intent) {
        Objects.toString(intent);
        if (intent == null) {
            intent = new Intent("com.tencent.mm.gwallet.ACTION_QUERY_RESPONSE");
            intent.putExtra("RESPONSE_CODE", jVar.a());
        } else {
            intent.setAction("com.tencent.mm.gwallet.ACTION_QUERY_RESPONSE");
        }
        if (!this.f284484a) {
            intent.putExtra("is_direct", false);
        }
        this.f284485b.sendBroadcast(intent);
    }
}
