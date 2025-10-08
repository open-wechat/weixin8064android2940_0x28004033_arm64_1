package ou2;

import android.database.DataSetObservable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import org.chromium.net.NetError;
import yt2.i0;

/* loaded from: classes11.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final DataSetObservable f322508a = new DataSetObservable();

    public View a(int i16, View view, ViewGroup viewGroup) throws NoSuchMethodException, SecurityException {
        View view2;
        b bVar;
        b bVar2;
        Class cls;
        if (view == null) {
            h hVar = (h) this;
            if (hVar.f322514b == null) {
                hVar.f322514b = LayoutInflater.from(viewGroup.getContext());
            }
            int i17 = hVar.f322515c.get(0, NetError.ERR_CACHE_OPEN_FAILURE);
            b bVar3 = null;
            View viewInflate = i17 != -404 ? hVar.f322514b.inflate(i17, viewGroup, false) : null;
            Class cls2 = null;
            for (Class<?> superclass = hVar.getClass(); cls2 == null && superclass != null; superclass = superclass.getSuperclass()) {
                Type genericSuperclass = superclass.getGenericSuperclass();
                if (genericSuperclass instanceof ParameterizedType) {
                    for (Type type : ((ParameterizedType) genericSuperclass).getActualTypeArguments()) {
                        if (type instanceof Class) {
                            cls = (Class) type;
                            if (b.class.isAssignableFrom(cls)) {
                                cls2 = cls;
                                break;
                            }
                        } else {
                            if (type instanceof ParameterizedType) {
                                Type rawType = ((ParameterizedType) type).getRawType();
                                if (rawType instanceof Class) {
                                    cls = (Class) rawType;
                                    if (b.class.isAssignableFrom(cls)) {
                                        cls2 = cls;
                                        break;
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    cls2 = null;
                } else {
                    cls2 = null;
                }
            }
            if (cls2 == null) {
                bVar = new b(viewInflate);
            } else {
                try {
                    if (!cls2.isMemberClass() || Modifier.isStatic(cls2.getModifiers())) {
                        Constructor declaredConstructor = cls2.getDeclaredConstructor(View.class);
                        declaredConstructor.setAccessible(true);
                        bVar2 = (b) declaredConstructor.newInstance(viewInflate);
                    } else {
                        Constructor declaredConstructor2 = cls2.getDeclaredConstructor(hVar.getClass(), View.class);
                        declaredConstructor2.setAccessible(true);
                        bVar2 = (b) declaredConstructor2.newInstance(hVar, viewInflate);
                    }
                    bVar3 = bVar2;
                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                }
                bVar = bVar3;
            }
            if (bVar == null) {
                bVar = new b(viewInflate);
            }
            view2 = bVar.f322509a;
            view2.setTag(bVar);
        } else {
            view2 = view;
            bVar = (b) view.getTag();
        }
        bVar.f322510b = 0;
        i0 i0Var = (i0) ((h) this).f322516d.get(i16);
        if (i0Var != null) {
            ((TextView) bVar.f322509a.findViewById(R.id.oqu)).setText(i0Var.f439431e);
        }
        return view2;
    }
}
