package fz2;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;

/* loaded from: classes12.dex */
public final class d implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f234313a;

    /* renamed from: b, reason: collision with root package name */
    public final KidsWatchHeadComponent f234314b;

    /* renamed from: c, reason: collision with root package name */
    public final ProgressBar f234315c;

    public d(RelativeLayout relativeLayout, KidsWatchHeadComponent kidsWatchHeadComponent, RelativeLayout relativeLayout2, ProgressBar progressBar) {
        this.f234313a = relativeLayout;
        this.f234314b = kidsWatchHeadComponent;
        this.f234315c = progressBar;
    }

    @Override // q5.a
    public View h() {
        return this.f234313a;
    }
}
