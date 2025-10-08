package com.tencent.mm.wallet_core.ui;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import xp4.l3;

/* loaded from: classes4.dex */
public class a0 extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d */
    public final z f200749d;

    /* renamed from: e */
    public boolean f200750e;

    /* renamed from: f */
    public long f200751f;

    public a0(z zVar, boolean z16) {
        super(7, (l3) null);
        this.f200749d = zVar;
        this.f200750e = z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wallet_core/ui/TextLinkClickableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f200749d;
        if (zVar != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z16 = jCurrentTimeMillis - this.f200751f < 1000;
            this.f200751f = jCurrentTimeMillis;
            if (z16) {
                ie0.a.h(this, "com/tencent/mm/wallet_core/ui/TextLinkClickableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
                return;
            } else {
                zVar.onClick(view);
                b0.e(view);
            }
        }
        ie0.a.h(this, "com/tencent/mm/wallet_core/ui/TextLinkClickableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0
    public void setColorConfig(int i16) {
        Context context = a3.f181960a;
        super.setColorConfig(i16);
        if (i16 == 7) {
            setColor(context.getResources().getColor(R.color.a5), context.getResources().getColor(R.color.FG_3));
        } else if (i16 == 6) {
            setColor(context.getResources().getColor(R.color.ah), context.getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        if (this.f200750e) {
            oj.o0(textPaint, 0.8f);
        }
    }

    public a0(int i16, z zVar) {
        super(i16, (l3) null);
        this.f200750e = true;
        this.f200749d = zVar;
    }

    public a0(int i16, int i17, z zVar) {
        super(i16, i17);
        this.f200750e = true;
        this.f200749d = zVar;
    }
}
