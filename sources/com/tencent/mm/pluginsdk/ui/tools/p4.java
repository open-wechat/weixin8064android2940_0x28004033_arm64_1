package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes6.dex */
public class p4 extends oc0.v {

    /* renamed from: b */
    public final /* synthetic */ MiniQBReaderUI f181383b;

    public p4(MiniQBReaderUI miniQBReaderUI) {
        this.f181383b = miniQBReaderUI;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Integer num = (Integer) obj;
        if (this.f317779a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "openReadFile, ignore ret = %d", num);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "openReadFile, ret = %d", num);
        MiniQBReaderUI miniQBReaderUI = this.f181383b;
        com.tencent.mm.xwebutil.i.g(miniQBReaderUI, miniQBReaderUI.f180954h, miniQBReaderUI.f180955i, num.intValue());
        if (num.intValue() != 0) {
            miniQBReaderUI.finish();
        }
    }
}
