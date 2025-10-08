package uq2;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.flutter.finder.live.ui.LiveFlutterActivity;
import kotlin.jvm.internal.q;

/* loaded from: classes9.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LiveFlutterActivity f374826d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(LiveFlutterActivity liveFlutterActivity) {
        super(0);
        this.f374826d = liveFlutterActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return new FrameLayout(this.f374826d);
    }
}
