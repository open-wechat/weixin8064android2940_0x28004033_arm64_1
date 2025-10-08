package cv;

import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.biz.BizShareInfo;

/* loaded from: classes7.dex */
public final class u1 implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMActivity f206333a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BizShareInfo f206334b;

    public u1(MMActivity mMActivity, BizShareInfo bizShareInfo) {
        this.f206333a = mMActivity;
        this.f206334b = bizShareInfo;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f206334b.getUrl());
        intent.putExtra("hide_option_menu", true);
        oq4.l.j(this.f206333a, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
