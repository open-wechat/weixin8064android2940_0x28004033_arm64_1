package qo4;

import android.view.View;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes3.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f338526d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f338527e;

    public j1(MMFragmentActivity mMFragmentActivity, View view) {
        this.f338526d = mMFragmentActivity;
        this.f338527e = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMFragmentActivity mMFragmentActivity = this.f338526d;
        mMFragmentActivity.getWindow().getDecorView().setSystemUiVisibility(mMFragmentActivity.getWindow().getDecorView().getSystemUiVisibility() | 256);
        int iC = eo.a.c(mMFragmentActivity);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FullScreenHelper", "setFullScreenAfterSetContentView to contentView, height: %s", Integer.valueOf(iC));
        View view = this.f338527e;
        if (view != null) {
            view.setPadding(0, iC, 0, 0);
        }
    }
}
