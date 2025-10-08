package rw4;

import android.os.Looper;
import android.os.MessageQueue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f350371a;

    /* renamed from: b, reason: collision with root package name */
    public final f f350372b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f350373c;

    /* renamed from: d, reason: collision with root package name */
    public final MessageQueue.IdleHandler f350374d;

    /* renamed from: e, reason: collision with root package name */
    public final d f350375e;

    /* renamed from: f, reason: collision with root package name */
    public int f350376f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final GestureDetector f350377g = new GestureDetector(new c(this));

    public g(int i16, d dVar) {
        i16 = i16 > 30 ? 30 : i16;
        this.f350375e = dVar;
        this.f350371a = i16;
        this.f350372b = new f(this, (i16 * 2) + 10);
        this.f350373c = new LinkedList();
        b bVar = new b(this);
        this.f350374d = bVar;
        Looper.myQueue().addIdleHandler(bVar);
    }

    public void a() {
        MessageQueue.IdleHandler idleHandler = this.f350374d;
        if (idleHandler != null) {
            Looper.myQueue().removeIdleHandler(idleHandler);
        }
    }

    public void b(int i16, e eVar) {
        if (eVar == null) {
            m2.e("MicroMsg.EarlyGetHeadImg", "earlyGet, getter is null, no early get headimg will be performed", null);
            return;
        }
        int i17 = this.f350371a;
        if (i17 <= 0) {
            m2.e("MicroMsg.EarlyGetHeadImg", "earlyGet fail, threshold is invalid", null);
            return;
        }
        int iA = eVar.a();
        for (int i18 = 1; i18 <= i17; i18++) {
            int i19 = this.f350376f;
            LinkedList linkedList = this.f350373c;
            f fVar = this.f350372b;
            if (i19 == 1) {
                int i26 = i16 - i18;
                if (i26 < 0) {
                    return;
                }
                String strB = eVar.b(i26);
                if (strB != null && strB.length() != 0 && !fVar.f350370b.contains(strB)) {
                    LinkedList linkedList2 = fVar.f350370b;
                    if (!linkedList2.contains(strB)) {
                        linkedList2.add(strB);
                        if (linkedList2.size() >= fVar.f350369a) {
                            linkedList2.removeFirst();
                        }
                    }
                    linkedList.add(strB);
                }
            } else {
                int i27 = i16 + i18;
                if (i27 >= iA) {
                    return;
                }
                String strB2 = eVar.b(i27);
                if (strB2 != null && strB2.length() != 0 && !fVar.f350370b.contains(strB2)) {
                    LinkedList linkedList3 = fVar.f350370b;
                    if (!linkedList3.contains(strB2)) {
                        linkedList3.add(strB2);
                        if (linkedList3.size() >= fVar.f350369a) {
                            linkedList3.removeFirst();
                        }
                    }
                    linkedList.add(strB2);
                }
            }
        }
    }

    public void c(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.f350377g;
        if (gestureDetector != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEvent);
            Collections.reverse(arrayList);
            ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/ui/applet/EarlyGetHeadImg", "onTouchEvent", "(Landroid/view/MotionEvent;)V", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/ui/applet/EarlyGetHeadImg", "onTouchEvent", "(Landroid/view/MotionEvent;)V", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        }
    }
}
