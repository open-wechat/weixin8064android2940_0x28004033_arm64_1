package gc;

import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import oh5.f0;

/* loaded from: classes12.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f237210e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter, boolean z16) {
        super(1);
        this.f237209d = wxaLiteAppWidgetAdapter;
        this.f237210e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x xVarC;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        rc.c.c("LiteApp.WxaLiteAppWidgetAdapter", "setForbidRightGestureEnable result: " + zBooleanValue + '}', new Object[0]);
        if (!zBooleanValue && (xVarC = this.f237209d.c()) != null) {
            MMFlutterViewActivity mMFlutterViewActivity = (MMFlutterViewActivity) xVarC;
            vq2.a aVar = mMFlutterViewActivity.f129123u;
            boolean z16 = this.f237210e;
            if (aVar != null) {
                aVar.f385503c = z16;
            }
            if (z16) {
                mMFlutterViewActivity.L5(false);
            } else {
                mMFlutterViewActivity.L5(aVar != null ? aVar.f385502b : true);
            }
        }
        return f0.f319900a;
    }
}
