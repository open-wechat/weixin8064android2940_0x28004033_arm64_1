package gc;

import android.content.Intent;
import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import oh5.f0;

/* loaded from: classes8.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f237196e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter, Intent intent) {
        super(1);
        this.f237195d = wxaLiteAppWidgetAdapter;
        this.f237196e = intent;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        rc.c.c("LiteApp.WxaLiteAppWidgetAdapter", "closeWindow result: " + zBooleanValue + '}', new Object[0]);
        if (!zBooleanValue) {
            WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter = this.f237195d;
            wxaLiteAppWidgetAdapter.f27503q.setResult(-1, this.f237196e);
            wxaLiteAppWidgetAdapter.f27503q.finish();
        }
        return f0.f319900a;
    }
}
