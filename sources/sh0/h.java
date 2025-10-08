package sh0;

import android.graphics.Bitmap;
import com.tencent.mm.live.core.view.LivePreviewView;
import ei0.v0;

/* loaded from: classes3.dex */
public interface h {
    static /* synthetic */ void b(h hVar, Bitmap bitmap, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateMuteVideoImage");
        }
        if ((i17 & 2) != 0) {
            i16 = 5;
        }
        ((v0) hVar).I0(bitmap, i16);
    }

    static /* synthetic */ int d(h hVar, LivePreviewView livePreviewView, ri0.b bVar, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPreview");
        }
        if ((i17 & 2) != 0) {
            bVar = null;
        }
        if ((i17 & 4) != 0) {
            i16 = -1;
        }
        return ((v0) hVar).y0(livePreviewView, bVar, i16);
    }

    static /* synthetic */ void i(h hVar, int i16, di5.a aVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switchCamera");
        }
        if ((i17 & 1) != 0) {
            i16 = -1;
        }
        if ((i17 & 2) != 0) {
            aVar = null;
        }
        ((v0) hVar).E0(i16, aVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:510:0x07b3, code lost:
    
        if (r4 == 0) goto L517;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x07c1, code lost:
    
        if (r4 == 0) goto L517;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x07c3, code lost:
    
        r8 = 0;
        r13 = 1;
        r14 = 1;
        r72 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:367:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0851  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x092d  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x093c  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x022b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static int j(sh0.h r120, vh0.i r121, boolean r122, boolean r123, int r124, java.lang.Object r125) {
        /*
            Method dump skipped, instructions count: 2720
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sh0.h.j(sh0.h, vh0.i, boolean, boolean, int, java.lang.Object):int");
    }

    int l();
}
