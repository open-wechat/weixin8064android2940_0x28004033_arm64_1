package cw2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes6.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ de5.c f206576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f206577e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f206578f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f206579g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f206580h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(de5.c cVar, kotlin.jvm.internal.h0 h0Var, String str, String str2, Context context) {
        super(1);
        this.f206576d = cVar;
        this.f206577e = h0Var;
        this.f206578f = str;
        this.f206579g = str2;
        this.f206580h = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        this.f206576d.cancel(false);
        r3 r3Var = (r3) this.f206577e.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (!(str == null || str.length() == 0)) {
            m2.j("GameLife.PluginGameLife", "[startChattingUI] sessionId=" + str, null);
            com.tencent.mm.game.report.e.f64196a.d(this.f206578f);
            Intent intent = new Intent();
            intent.putExtra("Chat_Self", this.f206579g);
            intent.putExtra("Chat_User", str);
            intent.putExtra("finish_direct", true);
            oq4.l.u(this.f206580h, ".ui.chatting.ChattingUI", intent, null);
        }
        return oh5.f0.f319900a;
    }
}
