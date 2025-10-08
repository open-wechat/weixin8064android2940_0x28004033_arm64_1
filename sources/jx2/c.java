package jx2;

import android.content.Intent;
import com.tencent.mm.plugin.gwallet.GWalletQueryProvider;
import java.util.Objects;
import kx2.j;

/* loaded from: classes11.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GWalletQueryProvider f284478a;

    public c(GWalletQueryProvider gWalletQueryProvider) {
        this.f284478a = gWalletQueryProvider;
    }

    public void a(j jVar, Intent intent) {
        Objects.toString(jVar);
        GWalletQueryProvider gWalletQueryProvider = this.f284478a;
        gWalletQueryProvider.f133775g = true;
        gWalletQueryProvider.f133776h = intent.getStringArrayListExtra("RESPONSE_QUERY_DETAIL_INFO");
        gWalletQueryProvider.f133778m = intent.getIntExtra("RESPONSE_CODE", 0);
    }
}
