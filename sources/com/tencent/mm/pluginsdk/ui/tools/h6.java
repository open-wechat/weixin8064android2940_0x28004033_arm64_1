package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes7.dex */
public final class h6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ QBFileShareProxyUI f181221d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(QBFileShareProxyUI qBFileShareProxyUI) {
        super(0);
        this.f181221d = qBFileShareProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f181221d.getIntent().getStringExtra("to_user");
        if (stringExtra != null) {
            return stringExtra;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QBFileShareProxyUI", "username null?", null);
        return "";
    }
}
