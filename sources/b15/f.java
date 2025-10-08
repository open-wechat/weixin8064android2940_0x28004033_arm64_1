package b15;

import android.view.MotionEvent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.ArrayList;
import pp2.f5;
import v00.s;
import x52.nl;

/* loaded from: classes9.dex */
public final class f implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f11110d;

    public f(h hVar) {
        this.f11110d = hVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/findmore/entry/FinderLiveEntryPreferenceMgr$updateFinderLiveEntry$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            ((s) ((bc.n) n0.c(bc.n.class))).getClass();
            nl nlVar = nl.f420402a;
            boolean z16 = ((Number) ((o32.g) ((oh5.n) nl.L0).getValue()).p()).intValue() == 1;
            m2.j("FinderLiveSquareService", "checkTouchPreloadLiveSquare: switchOn=" + z16, null);
            if (z16) {
                fc5.e eVar = fc5.e.f227799f;
                bv4.m mVarC = n0.c(fc5.f.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                fc5.f.Be((fc5.f) mVarC, eVar, 0.0f, null, 6, null);
            }
            a[] aVarArr = a.f11105d;
            this.f11110d.g(3);
            ((w6) ((f5) n0.c(f5.class))).ke().Q("LiveMentionEntrance");
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/findmore/entry/FinderLiveEntryPreferenceMgr$updateFinderLiveEntry$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
