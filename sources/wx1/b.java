package wx1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class b implements qx1.c {

    /* renamed from: b, reason: collision with root package name */
    public static Field f417856b;

    /* renamed from: c, reason: collision with root package name */
    public static Field f417857c;

    /* renamed from: d, reason: collision with root package name */
    public static Method f417858d;

    /* renamed from: e, reason: collision with root package name */
    public static Method f417859e;

    /* renamed from: f, reason: collision with root package name */
    public static Method f417860f;

    /* renamed from: g, reason: collision with root package name */
    public static Method f417861g;

    /* renamed from: h, reason: collision with root package name */
    public static Field f417862h;

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f417863a;

    public b() {
        m2.s("HABBYGE-MALI.FavParamsCatcher", "FavParamsCatcher", null);
        try {
            Field declaredField = WxRecyclerAdapter.class.getDeclaredField("data");
            f417856b = declaredField;
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            Field declaredField2 = BaseFinderFeed.class.getDeclaredField("feedObject");
            f417857c = declaredField2;
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            o30 o30Var = FinderItem.Companion;
            Method declaredMethod = FinderItem.class.getDeclaredMethod("getId", new Class[0]);
            f417858d = declaredMethod;
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
            }
            Method declaredMethod2 = FinderItem.class.getDeclaredMethod("getUserName", new Class[0]);
            f417859e = declaredMethod2;
            if (declaredMethod2 != null) {
                declaredMethod2.setAccessible(true);
            }
            Method declaredMethod3 = FinderItem.class.getDeclaredMethod("getNickName", new Class[0]);
            f417860f = declaredMethod3;
            if (declaredMethod3 != null) {
                declaredMethod3.setAccessible(true);
            }
            Method declaredMethod4 = FinderItem.class.getDeclaredMethod("getFinderObject", new Class[0]);
            o.f(declaredMethod4, "getDeclaredMethod(...)");
            f417861g = declaredMethod4;
            declaredMethod4.setAccessible(true);
            Field declaredField3 = FinderObject.class.getDeclaredField("sessionBuffer");
            o.f(declaredField3, "getDeclaredField(...)");
            f417862h = declaredField3;
            declaredField3.setAccessible(true);
        } catch (Throwable th6) {
            m2.n("HABBYGE-MALI.FavParamsCatcher", th6, "reflect crash: %s", th6.getMessage());
        }
    }

    @Override // qx1.c
    public String a(View view, int i16) {
        c2 adapter;
        Object obj;
        WeakReference weakReference = this.f417863a;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                if (adapter instanceof WxRecyclerAdapter) {
                    try {
                        Field field = f417856b;
                        Object obj2 = field != null ? field.get(adapter) : null;
                        if (obj2 == null || !(obj2 instanceof ArrayList) || !(!((Collection) obj2).isEmpty()) || i16 < 0 || i16 >= ((ArrayList) obj2).size() || (obj = ((ArrayList) obj2).get(i16)) == null) {
                            return null;
                        }
                        Field field2 = f417857c;
                        Object obj3 = field2 != null ? field2.get(obj) : null;
                        Method method = f417859e;
                        Object objInvoke = method != null ? method.invoke(obj3, new Object[0]) : null;
                        o.e(objInvoke, "null cannot be cast to non-null type kotlin.String");
                        return (String) objInvoke;
                    } catch (Exception e16) {
                        m2.n("HABBYGE-MALI.FavParamsCatcher", e16, "getFeedUserName e1: " + e16.getMessage(), new Object[0]);
                        return null;
                    }
                }
                boolean z16 = adapter instanceof uw4.d;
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
        c2 adapter;
        Object obj;
        WeakReference weakReference = this.f417863a;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null && (adapter instanceof WxRecyclerAdapter)) {
                try {
                    Field field = f417856b;
                    Object obj2 = field != null ? field.get(adapter) : null;
                    if (obj2 == null || !(obj2 instanceof ArrayList) || !(!((Collection) obj2).isEmpty()) || i16 < 0 || i16 >= ((ArrayList) obj2).size() || (obj = ((ArrayList) obj2).get(i16)) == null) {
                        return null;
                    }
                    Field field2 = f417857c;
                    Object obj3 = field2 != null ? field2.get(obj) : null;
                    Method method = f417861g;
                    if (method == null) {
                        o.o("getFinderObject_Method");
                        throw null;
                    }
                    Object objInvoke = method.invoke(obj3, new Object[0]);
                    Field field3 = f417862h;
                    if (field3 == null) {
                        o.o("sessionBuffer_Field");
                        throw null;
                    }
                    Object obj4 = field3.get(objInvoke);
                    o.e(obj4, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj4;
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    @Override // qx1.c
    public String e(View view, int i16) {
        c2 adapter;
        Object obj;
        WeakReference weakReference = this.f417863a;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                if (adapter instanceof WxRecyclerAdapter) {
                    try {
                        Field field = f417856b;
                        Object obj2 = field != null ? field.get(adapter) : null;
                        if (obj2 == null) {
                            return null;
                        }
                        ArrayList arrayList = (ArrayList) obj2;
                        if (arrayList.isEmpty() || i16 <= -1 || i16 >= arrayList.size() || (obj = arrayList.get(i16)) == null) {
                            return null;
                        }
                        Field field2 = f417857c;
                        Object obj3 = field2 != null ? field2.get(obj) : null;
                        Method method = f417858d;
                        Object objInvoke = method != null ? method.invoke(obj3, new Object[0]) : null;
                        o.e(objInvoke, "null cannot be cast to non-null type kotlin.Long");
                        return fx1.b.s(((Long) objInvoke).longValue());
                    } catch (Exception e16) {
                        m2.n("HABBYGE-MALI.FavParamsCatcher", e16, "_getFeedId, e2, crash: " + e16.getMessage(), new Object[0]);
                        return null;
                    }
                }
                boolean z16 = adapter instanceof uw4.d;
            }
        }
        return null;
    }

    @Override // qx1.c
    public String f(View view, int i16) {
        c2 adapter;
        Object obj;
        WeakReference weakReference = this.f417863a;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                if (adapter instanceof WxRecyclerAdapter) {
                    try {
                        Field field = f417856b;
                        Object obj2 = field != null ? field.get(adapter) : null;
                        if (obj2 == null || !(obj2 instanceof ArrayList) || !(!((Collection) obj2).isEmpty()) || i16 < 0 || i16 >= ((ArrayList) obj2).size() || (obj = ((ArrayList) obj2).get(i16)) == null) {
                            return null;
                        }
                        Field field2 = f417857c;
                        Object obj3 = field2 != null ? field2.get(obj) : null;
                        Method method = f417860f;
                        Object objInvoke = method != null ? method.invoke(obj3, new Object[0]) : null;
                        o.e(objInvoke, "null cannot be cast to non-null type kotlin.String");
                        return (String) objInvoke;
                    } catch (Exception e16) {
                        m2.n("HABBYGE-MALI.FavParamsCatcher", e16, "getFeedNickName e1: " + e16.getMessage(), new Object[0]);
                        return null;
                    }
                }
                boolean z16 = adapter instanceof uw4.d;
            }
        }
        return null;
    }

    @Override // qx1.c
    public void g(View view, PInt pInt, PInt pInt2, int i16) {
    }

    @Override // qx1.c
    public void setRecyclerView(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return;
        }
        WeakReference weakReference = this.f417863a;
        if (weakReference != null) {
            if ((weakReference != null ? (RecyclerView) weakReference.get() : null) != null) {
                return;
            }
        }
        this.f417863a = new WeakReference(recyclerView);
    }
}
