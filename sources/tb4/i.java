package tb4;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class i implements cc4.c0 {

    /* renamed from: a */
    public final /* synthetic */ n f363129a;

    /* renamed from: b */
    public final /* synthetic */ ui3.z f363130b;

    public i(n nVar, ui3.z zVar) {
        this.f363129a = nVar;
        this.f363130b = zVar;
    }

    @Override // cc4.c0
    public void a(int i16, boolean z16, long j16, long j17) {
        n nVar = this.f363129a;
        View view = (View) ((oh5.n) nVar.f363206p).getValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/CompositionEditPlugin$onCropCallback$1", "onTapUp", "(IZJJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/plugin/CompositionEditPlugin$onCropCallback$1", "onTapUp", "(IZJJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ui3.y yVar = ui3.y.Y1;
        Bundle bundle = new Bundle();
        bundle.putInt("EDIT_COMPOSITION_TRACK_INDEX", i16);
        bundle.putBoolean("EDIT_COMPOSITION_LEFT", z16);
        bundle.putLong("EDIT_VLOG_TRACK_CROP_START", j16);
        bundle.putLong("EDIT_VLOG_TRAKC_CROP_END", j17);
        this.f363130b.l(yVar, bundle);
        nVar.E();
    }

    @Override // cc4.c0
    public void b(int i16, boolean z16, long j16, long j17) {
        n nVar = this.f363129a;
        View view = (View) ((oh5.n) nVar.f363206p).getValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/CompositionEditPlugin$onCropCallback$1", "onTapDown", "(IZJJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/plugin/CompositionEditPlugin$onCropCallback$1", "onTapDown", "(IZJJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c0 c0Var = nVar.f363212v;
        if (c0Var != null) {
            c0Var.pause();
        }
        ui3.y yVar = ui3.y.X1;
        Bundle bundle = new Bundle();
        bundle.putInt("EDIT_COMPOSITION_TRACK_INDEX", i16);
        bundle.putBoolean("EDIT_COMPOSITION_LEFT", z16);
        bundle.putLong("EDIT_VLOG_TRACK_CROP_START", j16);
        bundle.putLong("EDIT_VLOG_TRAKC_CROP_END", j17);
        this.f363130b.l(yVar, bundle);
    }

    @Override // cc4.c0
    public void c(int i16, boolean z16, long j16, long j17) {
        this.f363129a.E();
    }

    @Override // cc4.c0
    public void pause() {
        c0 c0Var = this.f363129a.f363212v;
        if (c0Var != null) {
            c0Var.pause();
        }
    }

    @Override // cc4.c0
    public void seekTo(long j16) {
        c0 c0Var = this.f363129a.f363212v;
        if (c0Var != null) {
            c0.b(c0Var, j16, null, 2, null);
        }
    }
}
