package com.tencent.mm.plugin.scanner.view;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Arrays;

/* loaded from: classes9.dex */
public class a extends q3 {

    /* renamed from: a */
    public final /* synthetic */ CardHighLightEdgeView f150553a;

    public a(CardHighLightEdgeView cardHighLightEdgeView) {
        this.f150553a = cardHighLightEdgeView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        CardHighLightEdgeView cardHighLightEdgeView = this.f150553a;
        cardHighLightEdgeView.f150497i = jCurrentTimeMillis;
        cardHighLightEdgeView.f150492d = Arrays.copyOf(cardHighLightEdgeView.f150493e, 4);
        cardHighLightEdgeView.invalidate();
    }
}
