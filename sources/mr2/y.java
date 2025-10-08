package mr2;

import com.tencent.mm.plugin.flutter.ui.MegaVideoFlutterActivity;

/* loaded from: classes6.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MegaVideoFlutterActivity f306367d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(MegaVideoFlutterActivity megaVideoFlutterActivity) {
        super(0);
        this.f306367d = megaVideoFlutterActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f306367d.getIntent().getBooleanExtra("megavideo_openFormMultiTask", false));
    }
}
