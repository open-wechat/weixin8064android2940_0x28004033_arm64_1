package o35;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public final class q extends ConcurrentHashMap {

    /* renamed from: d */
    public final /* synthetic */ r f316417d;

    public q(r rVar) {
        this.f316417d = rVar;
    }

    public final void a(h3 h3Var, String source) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(source, "source");
        if (h3Var != null && h3Var.itemView.getParent() == null) {
            View view = h3Var.itemView;
            r rVar = this.f316417d;
            rVar.getClass();
            if ((view != null ? kotlin.jvm.internal.o.b(view.getTag(R.id.c6), 1) : false) || (h3Var instanceof p)) {
                return;
            }
            oh5.g gVar = x.f316447a;
            Field declaredField = h3.class.getDeclaredField("mFlags");
            declaredField.setAccessible(true);
            declaredField.set(h3Var, 6);
            View itemView = h3Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            rVar.d(itemView, true);
            rVar.f316424f.d(h3Var);
        }
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof Integer) {
            return super.containsKey((Integer) obj);
        }
        return false;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof h3) {
            return super.containsValue((h3) obj);
        }
        return false;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof Integer) {
            return (h3) super.get((Integer) obj);
        }
        return null;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof Integer) ? obj2 : (h3) super.getOrDefault((Integer) obj, (h3) obj2);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof Integer) {
            return (h3) super.remove((Integer) obj);
        }
        return null;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof Integer) && (obj2 instanceof h3)) {
            return super.remove((Integer) obj, (h3) obj2);
        }
        return false;
    }
}
