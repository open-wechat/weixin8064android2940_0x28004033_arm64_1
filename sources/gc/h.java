package gc;

import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import oh5.f0;

/* loaded from: classes12.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237199d;

    /* renamed from: e */
    public final /* synthetic */ boolean f237200e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter, boolean z16) {
        super(1);
        this.f237199d = wxaLiteAppWidgetAdapter;
        this.f237200e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x xVarC;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        rc.c.c("LiteApp.WxaLiteAppWidgetAdapter", "updatePopGestureEnableMessage ret: " + zBooleanValue, new Object[0]);
        if (!zBooleanValue && (xVarC = this.f237199d.c()) != null) {
            boolean z16 = !this.f237200e;
            MMFlutterViewActivity mMFlutterViewActivity = (MMFlutterViewActivity) xVarC;
            vq2.a aVar = mMFlutterViewActivity.f129123u;
            if (aVar != null) {
                aVar.f385502b = z16;
            }
            if (aVar != null && aVar.f385503c) {
                mMFlutterViewActivity.L5(false);
            } else {
                mMFlutterViewActivity.L5(z16);
            }
        }
        return f0.f319900a;
    }
}
