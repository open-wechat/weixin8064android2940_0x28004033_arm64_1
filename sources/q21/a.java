package q21;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f332532d;

    public a(b bVar) {
        this.f332532d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("DirectGame.AppBrandDirectGameCoverViewContainer", "destroy", null);
        b bVar = this.f332532d;
        bVar.setVisibility(8);
        ViewParent parent = bVar.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(bVar);
        }
    }
}
