package l55;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class a implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WindowManager.LayoutParams f296066d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f296067e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f296068f;

    public a(e eVar, WindowManager.LayoutParams layoutParams, int i16) {
        this.f296068f = eVar;
        this.f296066d = layoutParams;
        this.f296067e = i16;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/happybubble/BubbleDialog$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        e eVar = this.f296068f;
        if (!eVar.f296084m) {
            ie0.a.i(false, this, "com/tencent/mm/ui/widget/happybubble/BubbleDialog$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        int i16 = this.f296066d.x;
        float width = i16 < 0 ? 0.0f : i16;
        float width2 = view.getWidth() + width;
        int i17 = this.f296067e;
        if (width2 > i17) {
            width = i17 - view.getWidth();
        }
        motionEvent.setLocation(width + motionEvent.getX(), r1.y + motionEvent.getY());
        eVar.f296087p.getWindow().getDecorView().dispatchTouchEvent(motionEvent);
        ie0.a.i(true, this, "com/tencent/mm/ui/widget/happybubble/BubbleDialog$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
