package xm2;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class n7 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f425086a;

    public n7(WeakReference weakVideoLayout) {
        kotlin.jvm.internal.o.g(weakVideoLayout, "weakVideoLayout");
        this.f425086a = weakVideoLayout;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) this.f425086a.get();
        if (finderVideoLayout != null) {
            if (bitmap != null) {
                String fTPPTag = finderVideoLayout.getFTPPTag();
                StringBuilder sb6 = new StringBuilder("[convert] mediaId=");
                m7 playInfo = finderVideoLayout.getPlayInfo();
                sb6.append(playInfo != null ? playInfo.f425062b : null);
                sb6.append(" thumb[");
                sb6.append(bitmap.getWidth());
                sb6.append(':');
                sb6.append(bitmap.getHeight());
                sb6.append("] view[");
                sb6.append(finderVideoLayout.getThumbView().getWidth());
                sb6.append(':');
                sb6.append(finderVideoLayout.getThumbView().getHeight());
                sb6.append("] size=");
                sb6.append(com.tencent.mm.sdk.platformtools.x8.e0(bitmap.getAllocationByteCount()));
                sb6.append(' ');
                com.tencent.mm.sdk.platformtools.m2.j(fTPPTag, sb6.toString(), null);
            } else {
                bitmap = null;
            }
            if (bitmap != null) {
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("Finder.VideoLayout", "thumb load completer,but video layout is null!", null);
    }
}
