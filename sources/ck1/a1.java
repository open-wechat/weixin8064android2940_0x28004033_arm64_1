package ck1;

import android.content.Intent;
import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizContactPlainListUI;

/* loaded from: classes7.dex */
public class a1 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f24430a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EnterpriseBizContactPlainListUI f24431b;

    public a1(EnterpriseBizContactPlainListUI enterpriseBizContactPlainListUI, String str) {
        this.f24431b = enterpriseBizContactPlainListUI;
        this.f24430a = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            EnterpriseBizContactPlainListUI enterpriseBizContactPlainListUI = this.f24431b;
            if (enterpriseBizContactPlainListUI.f88588g == 3) {
                Intent intent = enterpriseBizContactPlainListUI.getIntent();
                intent.putExtra("enterprise_biz_name", this.f24430a);
                enterpriseBizContactPlainListUI.setResult(-1, intent);
                enterpriseBizContactPlainListUI.finish();
            }
        }
    }
}
