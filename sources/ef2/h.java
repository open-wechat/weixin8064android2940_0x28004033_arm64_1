package ef2;

import android.content.res.Resources;
import android.util.Size;
import com.tencent.mm.plugin.finder.megavideo.ui.FinderMegaVideoMiniView;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMegaVideoMiniView f220866d;

    public h(FinderMegaVideoMiniView finderMegaVideoMiniView) {
        this.f220866d = finderMegaVideoMiniView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar = FinderMegaVideoMiniView.f114121s;
        Resources resources = a3.f181960a.getResources();
        o.f(resources, "getResources(...)");
        FinderMegaVideoMiniView finderMegaVideoMiniView = this.f220866d;
        Size sizeA = cVar.a(resources, finderMegaVideoMiniView.getShapeType());
        finderMegaVideoMiniView.getPhotoIV().getLayoutParams().width = sizeA.getWidth();
        finderMegaVideoMiniView.getPhotoIV().getLayoutParams().height = sizeA.getHeight();
        finderMegaVideoMiniView.getPhotoIV().requestLayout();
    }
}
