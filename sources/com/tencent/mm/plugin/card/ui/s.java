package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import com.tencent.mm.plugin.card.sharecard.ui.CardConsumeSuccessUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f89772d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CardDetailUI f89773e;

    public s(CardDetailUI cardDetailUI, String str) {
        this.f89773e = cardDetailUI;
        this.f89772d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        CardDetailUI cardDetailUI = this.f89773e;
        String str = this.f89772d;
        int i16 = CardDetailUI.T;
        synchronized (cardDetailUI) {
            if (cardDetailUI.f89408y) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUI", "has start CardConsumeSuccessUI!", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "startConsumedSuccUI() ", null);
            cardDetailUI.f89408y = true;
            Intent intent = new Intent(cardDetailUI, (Class<?>) CardConsumeSuccessUI.class);
            intent.putExtra("KEY_CARD_ID", cardDetailUI.f89393g.g());
            intent.putExtra("KEY_CARD_CONSUMED_JSON", str);
            intent.putExtra("KEY_CARD_COLOR", cardDetailUI.f89393g.x0().f397571p);
            intent.putExtra("key_stastic_scene", cardDetailUI.C);
            intent.putExtra("key_from_scene", 0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(cardDetailUI, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardDetailUI", "startConsumedSuccUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            cardDetailUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(cardDetailUI, "com/tencent/mm/plugin/card/ui/CardDetailUI", "startConsumedSuccUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
