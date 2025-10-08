package sq2;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.tencent.pigeon.finder.FlutterRect;
import di5.p;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import s65.x;

/* loaded from: classes2.dex */
public final class b extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ g f357947d;

    /* renamed from: e */
    public final /* synthetic */ FrameLayout f357948e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, FrameLayout frameLayout) {
        super(2);
        this.f357947d = gVar;
        this.f357948e = frameLayout;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean z16;
        boolean z17;
        Object next;
        bo2.q drawer = (bo2.q) obj;
        MotionEvent event = (MotionEvent) obj2;
        o.g(drawer, "drawer");
        o.g(event, "event");
        g gVar = this.f357947d;
        if (gVar.f357960g) {
            return Boolean.TRUE;
        }
        Iterator it = gVar.f357961h.iterator();
        while (true) {
            z16 = true;
            if (!it.hasNext()) {
                z17 = false;
                next = null;
                break;
            }
            next = it.next();
            FlutterRect flutterRect = (FlutterRect) next;
            int[] iArr = new int[2];
            this.f357948e.getLocationOnScreen(iArr);
            z16 = true;
            Rect rect = new Rect(x.a(drawer.getContext(), (float) flutterRect.getX()) + iArr[0], x.a(drawer.getContext(), (float) flutterRect.getX()) + iArr[1], x.a(drawer.getContext(), (float) (flutterRect.getX() + flutterRect.getWidth())) + iArr[0], x.a(drawer.getContext(), (float) (flutterRect.getY() + flutterRect.getHeight())) + iArr[1]);
            drawer.getLocationOnScreen(new int[2]);
            z17 = false;
            float x16 = event.getX() + r5[0];
            float y16 = event.getY() + r5[1];
            flutterRect.toString();
            rect.toString();
            if (rect.contains((int) x16, (int) y16)) {
                break;
            }
        }
        return Boolean.valueOf(next == null ? z16 : z17);
    }
}
