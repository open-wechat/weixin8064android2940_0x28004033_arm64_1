package wk0;

import android.view.MotionEvent;
import android.view.View;
import bv4.n0;
import java.util.ArrayList;
import java.util.List;
import nk0.x;
import pk0.f0;
import tk0.d0;

/* loaded from: classes8.dex */
public final class s implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ u f392738d;

    public s(u uVar) {
        this.f392738d = uVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        f0 f0Var;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/magicbrush/plugin/scl/startup/cover/MagicSclViewCoverLogic$setStartupCoverVisible$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        u uVar = this.f392738d;
        if (!uVar.f392749j) {
            uVar.f392749j = true;
            tk0.s sVar = (tk0.s) n0.c(tk0.s.class);
            x frameSet = uVar.f392741b.getFrameSet();
            String str3 = (frameSet == null || (str2 = frameSet.f312495b) == null) ? "" : str2;
            String str4 = uVar.f392740a;
            x frameSet2 = uVar.f392741b.getFrameSet();
            ((d0) sVar).aa("clickCover", "", str3, str4, (frameSet2 == null || (f0Var = frameSet2.f312496c) == null || (str = f0Var.f327874c) == null) ? "" : str, uVar.f392742c, new String[0]);
        }
        List list = uVar.f392752m;
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        kotlin.jvm.internal.o.f(motionEventObtain, "obtain(...)");
        boolean zAdd = ((ArrayList) list).add(motionEventObtain);
        ie0.a.i(zAdd, this, "com/tencent/mm/magicbrush/plugin/scl/startup/cover/MagicSclViewCoverLogic$setStartupCoverVisible$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zAdd;
    }
}
