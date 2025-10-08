package pq;

import ah0.v;
import android.content.Context;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.u5;
import com.tencent.mm.pluginsdk.ui.k0;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes7.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f329743d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f329744e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f329745f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, di5.l lVar, Context context) {
        super(0);
        this.f329743d = gVar;
        this.f329744e = lVar;
        this.f329745f = context;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f329744e;
        g gVar = this.f329743d;
        try {
            u5 u5Var = gVar.f329749d;
            ChatFooterPanel chatFooterPanel = gVar.f329748c;
            if (u5Var != null) {
                chatFooterPanel.setCallback(u5Var);
            }
            k0 k0Var = gVar.f329750e;
            if (k0Var != null) {
                chatFooterPanel.setOnTextOperationListener(k0Var);
            }
            v.V(new a(gVar, new e(gVar, this.f329745f, lVar)));
        } catch (Exception e16) {
            m2.e("MicroMsg.BizEmoticonContext", "showEmoticonPanel error: " + e16.getMessage(), null);
            lVar.invoke(Boolean.FALSE);
        }
        return f0.f319900a;
    }
}
