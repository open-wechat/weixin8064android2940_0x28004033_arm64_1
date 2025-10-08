package tr2;

import android.util.Size;
import androidx.lifecycle.k0;
import com.tencent.mm.sdk.platformtools.m2;
import rr2.g;

/* loaded from: classes13.dex */
public final class a implements k0 {

    /* renamed from: d */
    public final /* synthetic */ c f366728d;

    public a(c cVar) {
        this.f366728d = cVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        b bVar;
        Size size = (Size) obj;
        if (size == null || (bVar = this.f366728d.f366730e) == null) {
            return;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        g gVar = (g) bVar;
        m2.j("MicroMsg.FlutterVoipMgr", "onSurfaceTextureSizeChanged: width=" + width + ", height=" + height, null);
        gVar.f348735a.j(gVar.f348736b, width, height, gVar.f348737c);
    }
}
