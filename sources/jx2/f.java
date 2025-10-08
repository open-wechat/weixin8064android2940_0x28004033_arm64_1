package jx2;

import android.content.Intent;
import com.tencent.mm.plugin.gwallet.GWalletUI;
import java.util.Objects;
import kx2.j;

/* loaded from: classes11.dex */
public class f implements kx2.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f284481a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f284482b;

    public f(g gVar, boolean z16) {
        this.f284482b = gVar;
        this.f284481a = z16;
    }

    @Override // kx2.h
    public void a(j jVar, Intent intent) {
        Objects.toString(jVar);
        Objects.toString(intent);
        Intent intent2 = new Intent("com.tencent.mm.gwallet.ACTION_CONSUME_RESPONSE");
        if (this.f284481a) {
            intent2.putExtra("RESPONSE_CODE", 100000001);
        } else {
            intent2.putExtra("RESPONSE_CODE", 0);
        }
        GWalletUI gWalletUI = this.f284482b.f284483a;
        int i16 = GWalletUI.f133779f;
        gWalletUI.setResult(-1, intent2);
        gWalletUI.finish();
    }
}
