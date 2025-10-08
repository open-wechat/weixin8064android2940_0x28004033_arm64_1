package gk1;

import android.content.Intent;
import com.tencent.mm.ui.v9;
import com.tencent.pigeon.biz.BizCallbackApi;

/* loaded from: classes12.dex */
public final class c implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f247852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizCallbackApi f247853e;

    public c(e eVar, BizCallbackApi bizCallbackApi) {
        this.f247852d = eVar;
        this.f247853e = bizCallbackApi;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == this.f247852d.f247859c && i17 == -1 && intent != null) {
            int intExtra = intent.getIntExtra("personalizedOperation", 0);
            BizCallbackApi bizCallbackApi = this.f247853e;
            if (bizCallbackApi != null) {
                bizCallbackApi.markPersonalizedChanged(intExtra, b.f247851d);
            }
        }
    }
}
