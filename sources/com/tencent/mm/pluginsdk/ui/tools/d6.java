package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes7.dex */
public final class d6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ QBFileShareProxyUI f181131d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(QBFileShareProxyUI qBFileShareProxyUI) {
        super(0);
        this.f181131d = qBFileShareProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f181131d.getIntent().getStringExtra("forward_msg_talker");
        if (stringExtra != null) {
            return stringExtra;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QBFileShareProxyUI", "forward_msg_talker null?", null);
        return "";
    }
}
