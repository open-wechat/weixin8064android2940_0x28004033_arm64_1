package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.MiniQBReaderUI;

/* loaded from: classes6.dex */
public class l4 implements n70.a0 {

    /* renamed from: a */
    public final /* synthetic */ MiniQBReaderUI.AnonymousClass1 f181317a;

    public l4(MiniQBReaderUI.AnonymousClass1 anonymousClass1) {
        this.f181317a = anonymousClass1;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        MiniQBReaderUI miniQBReaderUI = MiniQBReaderUI.this;
        co.a.makeText(miniQBReaderUI, miniQBReaderUI.getString(R.string.jzm, mt4.c.c(str2)), 1).show();
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        MiniQBReaderUI miniQBReaderUI = MiniQBReaderUI.this;
        co.a.makeText(miniQBReaderUI, miniQBReaderUI.getString(R.string.jzl), 1).show();
    }
}
