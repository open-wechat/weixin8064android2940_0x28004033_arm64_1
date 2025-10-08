package uc4;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s2;
import com.tencent.mm.plugin.vlog.ui.widget.VLogThumbView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tb4.c0;

/* loaded from: classes10.dex */
public final class p implements s2 {

    /* renamed from: d */
    public final /* synthetic */ VLogThumbView f372139d;

    public p(VLogThumbView vLogThumbView) {
        this.f372139d = vLogThumbView;
    }

    @Override // androidx.recyclerview.widget.s2
    public void a(RecyclerView recyclerView, MotionEvent event) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView$3", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(event, "event");
        m2.j("MicroMsg.VLogThumbView", "onTouchEvent: " + event.getX(), null);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView$3", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V");
    }

    @Override // androidx.recyclerview.widget.s2
    public boolean b(RecyclerView recyclerView, MotionEvent event) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(event, "event");
        m2.j("MicroMsg.VLogThumbView", "onInterceptTouchEvent: " + event.getX() + ", " + event.getAction(), null);
        float x16 = event.getX();
        VLogThumbView vLogThumbView = this.f372139d;
        vLogThumbView.f166089u = x16;
        vLogThumbView.f166090v = event.getY();
        int action = event.getAction();
        if (action == 0) {
            vLogThumbView.A = false;
            recyclerView.e1();
            vLogThumbView.f166082n = false;
            c0 c0Var = vLogThumbView.f166093y;
            if (c0Var != null) {
                c0Var.pause();
            }
            c0 audioSeekable = vLogThumbView.getAudioSeekable();
            if (audioSeekable != null) {
                audioSeekable.pause();
            }
            System.currentTimeMillis();
            vLogThumbView.getClass();
            float f16 = vLogThumbView.f166089u;
            vLogThumbView.getClass();
            float f17 = vLogThumbView.f166090v;
            vLogThumbView.getClass();
        } else if (action == 1 || action == 3) {
            vLogThumbView.getClass();
            if (recyclerView.getScrollState() == 0) {
                vLogThumbView.f166082n = true;
                c0 c0Var2 = vLogThumbView.f166093y;
                if (c0Var2 != null) {
                    c0Var2.resume();
                }
                vLogThumbView.A = false;
            } else {
                vLogThumbView.A = true;
            }
            System.currentTimeMillis();
            vLogThumbView.getClass();
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.s2
    public void c(boolean z16) {
    }
}
