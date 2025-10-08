package mr2;

import com.tencent.mm.plugin.flutter.ui.MegaVideoFlutterActivity;

/* loaded from: classes6.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MegaVideoFlutterActivity f306366d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(MegaVideoFlutterActivity megaVideoFlutterActivity) {
        super(0);
        this.f306366d = megaVideoFlutterActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f306366d.getIntent().getBooleanExtra("is_force_land_scape", false));
    }
}
