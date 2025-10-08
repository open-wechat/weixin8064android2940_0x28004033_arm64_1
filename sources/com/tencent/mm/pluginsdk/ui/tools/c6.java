package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes7.dex */
public final class c6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ QBFileShareProxyUI f181112d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(QBFileShareProxyUI qBFileShareProxyUI) {
        super(0);
        this.f181112d = qBFileShareProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f181112d.getIntent().getLongExtra("forward_msgid", 0L));
    }
}
