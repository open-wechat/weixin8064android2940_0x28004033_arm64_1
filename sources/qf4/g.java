package qf4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.a4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes10.dex */
public class g implements a4 {

    /* renamed from: a */
    public final /* synthetic */ int f336523a;

    /* renamed from: b */
    public final /* synthetic */ String f336524b;

    /* renamed from: c */
    public final /* synthetic */ MMActivity f336525c;

    public g(q qVar, int i16, String str, MMActivity mMActivity) {
        this.f336523a = i16;
        this.f336524b = str;
        this.f336525c = mMActivity;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.a4
    public void onClick(View view) {
        r1.t0(3, 1, x8.i1(), this.f336523a);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f336524b);
        intent.putExtra("showShare", false);
        r1.W(this.f336525c, intent);
    }
}
