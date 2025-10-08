package gc;

import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import oh5.f0;

/* loaded from: classes8.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237201d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter) {
        super(1);
        this.f237201d = wxaLiteAppWidgetAdapter;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            rc.c.c("LiteApp.WxaLiteAppWidgetAdapter", "flutter ui handle navigate back.", new Object[0]);
        } else {
            this.f237201d.f27503q.finish();
        }
        return f0.f319900a;
    }
}
