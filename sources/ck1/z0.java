package ck1;

import android.content.Intent;
import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizContactPlainListUI;
import wq4.im;

/* loaded from: classes7.dex */
public class z0 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ im f24580a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EnterpriseBizContactPlainListUI f24581b;

    public z0(EnterpriseBizContactPlainListUI enterpriseBizContactPlainListUI, im imVar) {
        this.f24581b = enterpriseBizContactPlainListUI;
        this.f24580a = imVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            EnterpriseBizContactPlainListUI enterpriseBizContactPlainListUI = this.f24581b;
            Intent intent = enterpriseBizContactPlainListUI.getIntent();
            intent.putExtra("enterprise_biz_name", this.f24580a.f401714d);
            enterpriseBizContactPlainListUI.setResult(-1, intent);
            enterpriseBizContactPlainListUI.finish();
        }
    }
}
