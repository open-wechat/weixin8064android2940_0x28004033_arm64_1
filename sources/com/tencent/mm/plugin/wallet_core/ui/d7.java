package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.graphics.Color;
import android.text.TextPaint;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class d7 extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d */
    public final c7 f170207d;

    /* renamed from: e */
    public final boolean f170208e;

    public d7(String str, c7 c7Var) {
        this(2, c7Var);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        setColor(Color.parseColor(str), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a61));
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletPressableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        c7 c7Var = this.f170207d;
        if (c7Var != null) {
            c7Var.a(view);
            com.tencent.mm.wallet_core.ui.b0.e(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletPressableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0
    public void setColorConfig(int i16) {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        super.setColorConfig(i16);
        if (i16 == 7) {
            setColor(context.getResources().getColor(R.color.a5), context.getResources().getColor(R.color.FG_3));
        } else if (i16 == 5) {
            setColor(context.getResources().getColor(R.color.aaw), context.getResources().getColor(R.color.a61));
        } else if (i16 == 6) {
            setColor(context.getResources().getColor(R.color.ah), context.getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        if (this.f170208e) {
            oj.o0(textPaint, 0.8f);
        }
    }

    public d7(int i16, c7 c7Var) {
        super(i16, (xp4.l3) null);
        this.f170208e = false;
        this.f170207d = c7Var;
    }

    public d7(int i16, c7 c7Var, boolean z16) {
        super(i16, (xp4.l3) null);
        this.f170208e = false;
        this.f170207d = c7Var;
        this.f170208e = z16;
    }
}
