package wx1;

import android.app.Activity;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.search.FinderMixSearchPresenter;
import com.tencent.mm.plugin.finder.search.FinderMixSearchUI;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class h implements qx1.c {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f417880a;

    /* renamed from: b, reason: collision with root package name */
    public final Field f417881b;

    /* renamed from: c, reason: collision with root package name */
    public final Field f417882c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f417883d;

    /* renamed from: e, reason: collision with root package name */
    public final Field f417884e;

    /* renamed from: f, reason: collision with root package name */
    public final Field f417885f;

    /* renamed from: g, reason: collision with root package name */
    public final Field f417886g;

    /* renamed from: h, reason: collision with root package name */
    public final Field f417887h;

    /* renamed from: i, reason: collision with root package name */
    public WeakReference f417888i;

    public h(Activity activity) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        o.g(activity, "activity");
        try {
            int i16 = FinderMixSearchUI.f118144x;
            Field declaredField = FinderMixSearchUI.class.getDeclaredField("presenter");
            declaredField.setAccessible(true);
            this.f417880a = new WeakReference(declaredField.get(activity));
            Field declaredField2 = FinderMixSearchPresenter.class.getDeclaredField("feedList");
            o.f(declaredField2, "getDeclaredField(...)");
            this.f417881b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = BaseFinderFeed.class.getDeclaredField("feedObject");
            o.f(declaredField3, "getDeclaredField(...)");
            this.f417882c = declaredField3;
            declaredField3.setAccessible(true);
            o30 o30Var = FinderItem.Companion;
            Method declaredMethod = FinderItem.class.getDeclaredMethod("getFinderObject", new Class[0]);
            o.f(declaredMethod, "getDeclaredMethod(...)");
            this.f417883d = declaredMethod;
            declaredMethod.setAccessible(true);
            Field declaredField4 = FinderObject.class.getDeclaredField(d4.COL_ID);
            o.f(declaredField4, "getDeclaredField(...)");
            this.f417884e = declaredField4;
            declaredField4.setAccessible(true);
            Field declaredField5 = FinderObject.class.getDeclaredField("nickname");
            o.f(declaredField5, "getDeclaredField(...)");
            this.f417885f = declaredField5;
            declaredField5.setAccessible(true);
            Field declaredField6 = FinderObject.class.getDeclaredField(d4.COL_USERNAME);
            o.f(declaredField6, "getDeclaredField(...)");
            this.f417886g = declaredField6;
            declaredField6.setAccessible(true);
            Field declaredField7 = FinderObject.class.getDeclaredField("sessionBuffer");
            o.f(declaredField7, "getDeclaredField(...)");
            this.f417887h = declaredField7;
            declaredField7.setAccessible(true);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.MixSearchParamsCatcher", e16, "init, reflect exception: " + e16.getMessage(), new Object[0]);
        }
    }

    @Override // qx1.c
    public String a(View view, int i16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objH = h(i16);
        if (objH != null) {
            try {
                Field field = this.f417882c;
                if (field == null) {
                    o.o("feedObject_Field");
                    throw null;
                }
                Object obj = field.get(objH);
                Method method = this.f417883d;
                if (method == null) {
                    o.o("getFinderObject_Method");
                    throw null;
                }
                Object objInvoke = method.invoke(obj, new Object[0]);
                Field field2 = this.f417886g;
                if (field2 == null) {
                    o.o("username_Field");
                    throw null;
                }
                Object obj2 = field2.get(objInvoke);
                if (obj2 instanceof String) {
                    return (String) obj2;
                }
                return null;
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.MixSearchParamsCatcher", e16, "MixSearchParamsCatcher, getFeedUserName crash: " + e16.getMessage(), new Object[0]);
            }
        }
        return null;
    }

    @Override // qx1.c
    public int b(View view, PInt pInt) {
        return 0;
    }

    @Override // qx1.c
    public boolean c(View view, int i16) {
        return false;
    }

    @Override // qx1.c
    public String d(int i16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objH = h(i16);
        if (objH != null) {
            try {
                Field field = this.f417882c;
                if (field == null) {
                    o.o("feedObject_Field");
                    throw null;
                }
                Object obj = field.get(objH);
                Method method = this.f417883d;
                if (method == null) {
                    o.o("getFinderObject_Method");
                    throw null;
                }
                Object objInvoke = method.invoke(obj, new Object[0]);
                Field field2 = this.f417887h;
                if (field2 == null) {
                    o.o("sessionBuffer_Field");
                    throw null;
                }
                Object obj2 = field2.get(objInvoke);
                if (obj2 instanceof String) {
                    return (String) obj2;
                }
                return null;
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.MixSearchParamsCatcher", e16, "MixSearchParamsCatcher, getSessionBuffer crash: " + e16.getMessage(), new Object[0]);
            }
        }
        return null;
    }

    @Override // qx1.c
    public String e(View view, int i16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objH = h(i16);
        if (objH != null) {
            try {
                Field field = this.f417882c;
                if (field == null) {
                    o.o("feedObject_Field");
                    throw null;
                }
                Object obj = field.get(objH);
                Method method = this.f417883d;
                if (method == null) {
                    o.o("getFinderObject_Method");
                    throw null;
                }
                Object objInvoke = method.invoke(obj, new Object[0]);
                Field field2 = this.f417884e;
                if (field2 == null) {
                    o.o("id_Field");
                    throw null;
                }
                Object obj2 = field2.get(objInvoke);
                o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                return fx1.b.s(((Long) obj2).longValue());
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.MixSearchParamsCatcher", e16, "MixSearchParamsCatcher, getFeedId crash: " + e16.getMessage(), new Object[0]);
            }
        }
        return null;
    }

    @Override // qx1.c
    public String f(View view, int i16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objH = h(i16);
        if (objH != null) {
            try {
                Field field = this.f417882c;
                if (field == null) {
                    o.o("feedObject_Field");
                    throw null;
                }
                Object obj = field.get(objH);
                Method method = this.f417883d;
                if (method == null) {
                    o.o("getFinderObject_Method");
                    throw null;
                }
                Object objInvoke = method.invoke(obj, new Object[0]);
                Field field2 = this.f417885f;
                if (field2 == null) {
                    o.o("nickname_Field");
                    throw null;
                }
                Object obj2 = field2.get(objInvoke);
                if (obj2 instanceof String) {
                    return (String) obj2;
                }
                return null;
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.MixSearchParamsCatcher", e16, "MixSearchParamsCatcher, getFeedNickName crash: " + e16.getMessage(), new Object[0]);
            }
        }
        return null;
    }

    @Override // qx1.c
    public void g(View view, PInt pInt, PInt pInt2, int i16) {
        if (pInt != null) {
            pInt.value = 0;
        }
        if (pInt2 == null) {
            return;
        }
        pInt2.value = 0;
    }

    public final Object h(int i16) throws IllegalAccessException, IllegalArgumentException {
        Field field;
        try {
            field = this.f417881b;
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.MixSearchParamsCatcher", e16, "getfeedItem, reflect exception: " + e16.getMessage(), new Object[0]);
        }
        if (field == null) {
            o.o("feedList_Field");
            throw null;
        }
        WeakReference weakReference = this.f417880a;
        if (weakReference == null) {
            o.o("presenterRef");
            throw null;
        }
        Object obj = field.get(weakReference.get());
        if ((obj instanceof ArrayList) && (!((Collection) obj).isEmpty()) && i16 >= 0 && i16 < ((ArrayList) obj).size()) {
            return ((ArrayList) obj).get(i16);
        }
        return null;
    }

    @Override // qx1.c
    public void setRecyclerView(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return;
        }
        WeakReference weakReference = this.f417888i;
        if (weakReference != null) {
            if ((weakReference != null ? (RecyclerView) weakReference.get() : null) != null) {
                return;
            }
        }
        this.f417888i = new WeakReference(recyclerView);
    }
}
