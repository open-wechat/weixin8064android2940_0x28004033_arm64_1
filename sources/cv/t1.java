package cv;

import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.biz.BizShareInfo;
import tw4.u7;

/* loaded from: classes7.dex */
public final class t1 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ BizShareInfo f206327a;

    /* renamed from: b */
    public final /* synthetic */ String f206328b;

    /* renamed from: c */
    public final /* synthetic */ MMActivity f206329c;

    public t1(BizShareInfo bizShareInfo, String str, MMActivity mMActivity) {
        this.f206327a = bizShareInfo;
        this.f206328b = str;
        this.f206329c = mMActivity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        e2 e2Var;
        BizShareInfo bizShareInfo;
        WXMediaMessage wXMediaMessageA;
        if (!z16 || (wXMediaMessageA = e2.a((e2Var = e2.f206205a), (bizShareInfo = this.f206327a))) == null) {
            return;
        }
        String str2 = this.f206328b;
        e2.b(e2Var, wXMediaMessageA, str2, bizShareInfo, str);
        MMActivity mMActivity = this.f206329c;
        u7.h(mMActivity, js4.m.a(mMActivity).getString(R.string.yi));
        ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().g(str2);
    }
}
