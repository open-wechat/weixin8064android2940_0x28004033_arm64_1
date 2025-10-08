package mr2;

import android.content.res.Resources;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;

/* loaded from: classes7.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFlutterViewActivity f306332d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(MMFlutterViewActivity mMFlutterViewActivity) {
        super(0);
        this.f306332d = mMFlutterViewActivity;
    }

    @Override // di5.a
    public Object invoke() {
        Integer num;
        MMFlutterViewActivity mMFlutterViewActivity = this.f306332d;
        FrameLayout frameLayout = new FrameLayout(mMFlutterViewActivity);
        Resources resources = mMFlutterViewActivity.getResources();
        FlutterPageStyle flutterPageStyle = mMFlutterViewActivity.f129113h;
        frameLayout.setBackgroundColor(resources.getColor((flutterPageStyle == null || (num = flutterPageStyle.f64131r) == null) ? R.color.a08 : num.intValue()));
        return frameLayout;
    }
}
