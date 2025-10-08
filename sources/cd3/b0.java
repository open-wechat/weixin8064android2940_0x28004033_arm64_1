package cd3;

import android.view.View;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final View.OnClickListener f23041d;

    public b0(View.OnClickListener onClickListener) {
        this.f23041d = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Class cls;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/normsg/utils/ClickBotCheckHelper$CheckerOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Map map = d0.f23044a;
        synchronized (map) {
            if (((WeakHashMap) map).containsKey(view)) {
                Map map2 = d0.f23045b;
                synchronized (map2) {
                    try {
                        if (((WeakHashMap) map2).containsKey(view)) {
                            ((WeakHashMap) map2).remove(view);
                        } else {
                            cls = (Class) ((WeakHashMap) map).get(view);
                            if (cls != null) {
                                ((IEvent) cls.newInstance()).e();
                            }
                        }
                    } catch (Throwable th6) {
                        m2.n("MicroMsg.CBCH", th6, "failure to instantiate event class: ".concat(cls.getName()), new Object[0]);
                    } finally {
                    }
                }
            }
        }
        View.OnClickListener onClickListener = this.f23041d;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/normsg/utils/ClickBotCheckHelper$CheckerOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
