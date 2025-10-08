package mr2;

import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;

/* loaded from: classes12.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFlutterViewActivity f306335d;

    public m(MMFlutterViewActivity mMFlutterViewActivity) {
        this.f306335d = mMFlutterViewActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MMFlutterViewActivity mMFlutterViewActivity = this.f306335d;
        if (mMFlutterViewActivity.f129118p) {
            mMFlutterViewActivity.O6();
        }
    }
}
