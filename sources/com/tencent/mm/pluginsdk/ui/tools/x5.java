package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes7.dex */
public final class x5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ QBFileShareProxyUI f181507d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(QBFileShareProxyUI qBFileShareProxyUI) {
        super(0);
        this.f181507d = qBFileShareProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f181507d.getIntent().getStringExtra("file_ext");
        if (stringExtra != null) {
            return stringExtra;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QBFileShareProxyUI", "fileExt null?", null);
        return "";
    }
}
