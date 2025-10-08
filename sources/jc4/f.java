package jc4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class f implements p65.b {

    /* renamed from: d */
    public final /* synthetic */ g f279166d;

    public f(g gVar) {
        this.f279166d = gVar;
    }

    @Override // p65.a
    public void a(long j16) {
        g gVar = this.f279166d;
        if (gVar.f279194n) {
            Bundle bundle = new Bundle();
            bundle.putInt("EDIT_CROP_VIDEO_CURRENT_TIME_INT", (int) j16);
            gVar.f279188e.l(ui3.y.f373223l1, bundle);
        }
    }

    @Override // p65.a
    public void f() {
        m2.j("MicroMsg.EditVideoPreviewPlugin", "video on error", null);
    }

    @Override // p65.a
    public void g() {
        m2.j("MicroMsg.EditVideoPreviewPlugin", "video on completed", null);
    }

    @Override // p65.a
    public void j() {
        m2.j("MicroMsg.EditVideoPreviewPlugin", "video on stop", null);
    }

    @Override // p65.b
    public void q() {
        g gVar = this.f279166d;
        if (gVar.f279198r) {
            m2.j("MicroMsg.EditVideoPreviewPlugin", "video on First Frame", null);
            gVar.f279198r = false;
            VideoCompositionPlayView videoCompositionPlayView = gVar.f279187d;
            if (videoCompositionPlayView != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList);
                ie0.a.d(videoCompositionPlayView, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/video/EditVideoPreviewPlugin$videoCallback$1", "onFrame", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                videoCompositionPlayView.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(videoCompositionPlayView, "com/tencent/mm/plugin/vlog/ui/video/EditVideoPreviewPlugin$videoCallback$1", "onFrame", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            ui3.z.p(gVar.f279188e, ui3.y.D, null, 2, null);
        }
    }

    @Override // p65.a
    public void r() {
        m2.j("MicroMsg.EditVideoPreviewPlugin", "video on start", null);
    }

    @Override // p65.a
    public void x() {
        m2.j("MicroMsg.EditVideoPreviewPlugin", "videoView on FirstFrame", null);
    }
}
