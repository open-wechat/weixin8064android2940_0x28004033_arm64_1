package ng3;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.tencent.mm.plugin.profile.ui.tab.view.ProfileLiveNotifyTextLayout;

/* loaded from: classes2.dex */
public final class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ProfileLiveNotifyTextLayout f311151d;

    /* renamed from: e */
    public final /* synthetic */ View f311152e;

    /* renamed from: f */
    public final /* synthetic */ View f311153f;

    public c0(ProfileLiveNotifyTextLayout profileLiveNotifyTextLayout, View view, View view2) {
        this.f311151d = profileLiveNotifyTextLayout;
        this.f311152e = view;
        this.f311153f = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        int iB = is4.a.b(this.f311151d.getContext(), 24);
        View view = this.f311152e;
        view.getHitRect(rect);
        rect.left -= iB;
        rect.top -= iB;
        rect.right += iB;
        rect.bottom += iB;
        this.f311153f.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
