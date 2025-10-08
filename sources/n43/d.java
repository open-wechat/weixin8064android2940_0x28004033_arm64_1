package n43;

import android.view.MotionEvent;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import l43.p;

/* loaded from: classes3.dex */
public abstract class d extends l43.e implements l43.j {

    /* renamed from: o */
    public final Map f308674o;

    /* renamed from: p */
    public final Map f308675p;

    /* renamed from: q */
    public final Map f308676q;

    /* renamed from: r */
    public MotionEvent f308677r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p apiCenter, String logLabel) {
        super(apiCenter, logLabel);
        o.g(apiCenter, "apiCenter");
        o.g(logLabel, "logLabel");
        this.f308674o = new LinkedHashMap();
        this.f308675p = new LinkedHashMap();
        this.f308676q = new LinkedHashMap();
    }

    public static /* synthetic */ View O(d dVar, View view, j jVar, View.OnClickListener onClickListener, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clickable");
        }
        if ((i16 & 1) != 0) {
            jVar = null;
        }
        if ((i16 & 2) != 0) {
            onClickListener = null;
        }
        dVar.N(view, jVar, onClickListener);
        return view;
    }

    public static View Q(d dVar, View view, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mutable");
        }
        dVar.getClass();
        o.g(view, "<this>");
        String strP = dVar.P(view);
        Map map = dVar.f308675p;
        if (!map.containsKey(strP)) {
            map.put(strP, view);
            return view;
        }
        throw new RuntimeException("register mutable view, duplicate id: " + strP);
    }

    public final void M(d dVar, a task) {
        o.g(dVar, "<this>");
        o.g(task, "task");
        dVar.I("LazyVisibilityRefreshTask apply: " + task.f308664e, new Object[0]);
        task.f308667b.clear();
        task.f308668c.clear();
        task.f308665f.invoke(task);
        task.a(dVar);
    }

    public final View N(View view, j jVar, View.OnClickListener onClickListener) {
        o.g(view, "<this>");
        String strP = P(view);
        Map map = this.f308674o;
        if (map.containsKey(strP)) {
            throw new RuntimeException("register clickable view, duplicate id: " + strP);
        }
        if (jVar == null) {
            map.put(strP, new l(view));
        } else {
            map.put(strP, new i(view, jVar));
        }
        if (onClickListener != null) {
            view.setOnClickListener(new c(this, strP, onClickListener, view));
        }
        return view;
    }

    public final String P(View view) {
        int id6 = view.getId();
        return "<" + (id6 == -1 ? "noID" : view.getContext().getResources().getResourceEntryName(id6)) + ">@" + Integer.toHexString(view.hashCode());
    }

    public final a R(d dVar, String desc, di5.l dsl) {
        o.g(dVar, "<this>");
        o.g(desc, "desc");
        o.g(dsl, "dsl");
        return new a(dVar, desc, dsl);
    }

    @Override // l43.n
    public boolean m(MotionEvent event) {
        o.g(event, "event");
        int rawX = (int) event.getRawX();
        int rawY = (int) event.getRawY();
        MotionEvent motionEvent = this.f308677r;
        if (motionEvent != null && ((int) motionEvent.getRawX()) == rawX && ((int) motionEvent.getRawY()) == rawY) {
            I("hitElements, with same event:" + j53.p.a(event) + " x-y:{" + rawX + ',' + rawY + '}', new Object[0]);
            return true;
        }
        for (Map.Entry entry : ((LinkedHashMap) this.f308674o).entrySet()) {
            String str = (String) entry.getKey();
            if (((k) entry.getValue()).a(event)) {
                I("hitElements, id: " + str + " event:" + j53.p.a(event) + " x-y:{" + rawX + ',' + rawY + '}', new Object[0]);
                this.f308677r = MotionEvent.obtain(event);
                return true;
            }
        }
        return false;
    }
}
