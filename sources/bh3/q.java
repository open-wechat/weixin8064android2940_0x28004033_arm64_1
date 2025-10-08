package bh3;

import android.content.Intent;

/* loaded from: classes6.dex */
public class q implements yt4.l0 {

    /* renamed from: a */
    public final /* synthetic */ Intent f16081a;

    /* renamed from: b */
    public final /* synthetic */ r f16082b;

    public q(r rVar, Intent intent) {
        this.f16082b = rVar;
        this.f16081a = intent;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) {
        if (bool.booleanValue()) {
            oq4.l.v(this.f16082b.f16098a.f16103d.getContext(), "com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI", this.f16081a, 6);
        }
    }
}
