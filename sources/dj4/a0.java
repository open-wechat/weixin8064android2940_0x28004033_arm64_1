package dj4;

import com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes13.dex */
public class a0 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f211968h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c0 f211969i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(c0 c0Var, long j16, Boolean bool, int i16) {
        super(j16, bool);
        this.f211969i = c0Var;
        this.f211968h = i16;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        c0 c0Var = this.f211969i;
        int i16 = c0Var.f211983d;
        int i17 = this.f211968h;
        boolean z16 = false;
        if (i17 == i16 && c0Var.e(i17) != null) {
            ((BaseSearchWebViewUI) c0Var.f211988i).t9();
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
