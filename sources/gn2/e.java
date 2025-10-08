package gn2;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.view.oq;

/* loaded from: classes2.dex */
public final class e implements oq {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f254676a;

    public e(m mVar) {
        this.f254676a = mVar;
    }

    @Override // com.tencent.mm.plugin.finder.view.oq
    public boolean a(MotionEvent event) {
        boolean z16;
        kotlin.jvm.internal.o.g(event, "event");
        m mVar = this.f254676a;
        boolean zH = mVar.f254685a.H();
        FinderFullSeekBarLayout finderFullSeekBarLayoutF = mVar.f();
        boolean z17 = finderFullSeekBarLayoutF != null && finderFullSeekBarLayoutF.E(event);
        if (!mVar.f254687c) {
            return false;
        }
        View view = (View) ((oh5.n) mVar.f254693i).getValue();
        if (view == null) {
            z16 = false;
        } else {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            int pointerCount = event.getPointerCount();
            for (int i16 = 0; i16 < pointerCount; i16++) {
                if (rect.contains((int) event.getX(i16), (int) event.getY(i16))) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        if (z16) {
            return false;
        }
        return (zH && z17) ? false : true;
    }
}
