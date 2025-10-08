package mr2;

import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;

/* loaded from: classes7.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFlutterViewActivity f306331d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MMFlutterViewActivity mMFlutterViewActivity) {
        super(0);
        this.f306331d = mMFlutterViewActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (FlutterPageStyle) this.f306331d.getIntent().getParcelableExtra("page_style");
    }
}
