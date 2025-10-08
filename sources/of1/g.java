package of1;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.audio.BizAudioFlutterActivity;
import io.flutter.embedding.android.FlutterView;
import kotlin.jvm.internal.q;

/* loaded from: classes9.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f319266d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity appCompatActivity) {
        super(0);
        this.f319266d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f319266d;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.plugin.audio.BizAudioFlutterActivity");
        FrameLayout frameLayoutL6 = ((BizAudioFlutterActivity) appCompatActivity).L6();
        if (frameLayoutL6.getChildCount() > 0) {
            View childAt = frameLayoutL6.getChildAt(0);
            if (childAt instanceof FlutterView) {
                return (FlutterView) childAt;
            }
        }
        return null;
    }
}
