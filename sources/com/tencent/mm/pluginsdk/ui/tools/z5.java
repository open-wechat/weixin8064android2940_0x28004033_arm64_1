package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes7.dex */
public final class z5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ QBFileShareProxyUI f181546d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(QBFileShareProxyUI qBFileShareProxyUI) {
        super(0);
        this.f181546d = qBFileShareProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f181546d.getIntent().getStringExtra("file_path");
        if (stringExtra != null) {
            return stringExtra;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QBFileShareProxyUI", "filePath null?", null);
        return "";
    }
}
