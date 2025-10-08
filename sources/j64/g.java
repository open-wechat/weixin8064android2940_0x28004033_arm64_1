package j64;

import android.content.res.Resources;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import com.tencent.mm.plugin.textstatus.ui.e3;
import com.tencent.mm.view.MMPAGView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import r54.e1;
import r54.h1;

/* loaded from: classes10.dex */
public final class g extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusCardFeedUIC f277675d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f277676e;

    public g(TextStatusCardFeedUIC textStatusCardFeedUIC, AppCompatActivity appCompatActivity) {
        this.f277675d = textStatusCardFeedUIC;
        this.f277676e = appCompatActivity;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/card/TextStatusCardFeedUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/textstatus/ui/card/TextStatusCardFeedUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) throws JSONException, Resources.NotFoundException {
        h1 h1Var;
        s0 s0Var;
        s0 s0Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/card/TextStatusCardFeedUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        o.g(e16, "e");
        TextStatusCardFeedUIC textStatusCardFeedUIC = this.f277675d;
        WeakReference weakReference = textStatusCardFeedUIC.f163840q;
        View view = (weakReference == null || (s0Var2 = (s0) weakReference.get()) == null) ? null : s0Var2.itemView;
        RelativeLayout relativeLayout = view instanceof RelativeLayout ? (RelativeLayout) view : null;
        if (relativeLayout != null) {
            AppCompatActivity appCompatActivity = this.f277676e;
            MMPAGView mMPAGView = new MMPAGView(appCompatActivity);
            int dimension = (int) appCompatActivity.getResources().getDimension(R.dimen.ci);
            relativeLayout.addView(mMPAGView);
            int i16 = dimension / 2;
            textStatusCardFeedUIC.G3(relativeLayout, ((int) e16.getX()) - i16, ((int) e16.getY()) - i16, true);
            WeakReference weakReference2 = textStatusCardFeedUIC.f163840q;
            Object obj = (weakReference2 == null || (s0Var = (s0) weakReference2.get()) == null) ? null : s0Var.f20434h;
            e3 e3Var = obj instanceof e3 ? (e3) obj : null;
            if (e3Var != null && (h1Var = e3Var.C) != null) {
                ((e1) h1Var).R(true, true);
            }
        }
        boolean zOnDoubleTap = super.onDoubleTap(e16);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/plugin/textstatus/ui/card/TextStatusCardFeedUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        s0 s0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/card/TextStatusCardFeedUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        o.g(e16, "e");
        super.onLongPress(e16);
        WeakReference weakReference = this.f277675d.f163840q;
        Object obj = (weakReference == null || (s0Var = (s0) weakReference.get()) == null) ? null : s0Var.f20434h;
        e3 e3Var = obj instanceof e3 ? (e3) obj : null;
        if (e3Var != null) {
            e3Var.z();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/card/TextStatusCardFeedUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/card/TextStatusCardFeedUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/textstatus/ui/card/TextStatusCardFeedUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}
