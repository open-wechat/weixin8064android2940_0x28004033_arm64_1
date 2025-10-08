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
public final class l implements qx1.c {

    /* renamed from: b, reason: collision with root package name */
    public static Field f417899b;

    /* renamed from: c, reason: collision with root package name */
    public static Field f417900c;

    /* renamed from: d, reason: collision with root package name */
    public static Method f417901d;

    /* renamed from: e, reason: collision with root package name */
    public static Method f417902e;

    /* renamed from: f, reason: collision with root package name */
    public static Method f417903f;

    /* renamed from: g, reason: collision with root package name */
    public static Method f417904g;

    /* renamed from: h, reason: collision with root package name */
    public static Field f417905h;

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f417906a;

    public l() {
        m2.s("HABBYGE-MALI.TopicParamsCatcher", "TopicParamsCatcher", null);
        try {
            Field declaredField = WxRecyclerAdapter.class.getDeclaredField("data");
            f417899b = declaredField;
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            Field declaredField2 = BaseFinderFeed.class.getDeclaredField("feedObject");
            f417900c = declaredField2;
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            o30 o30Var = FinderItem.Companion;
            Method declaredMethod = FinderItem.class.getDeclaredMethod("getId", new Class[0]);
            f417901d = declaredMethod;
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
            }
            Method declaredMethod2 = FinderItem.class.getDeclaredMethod("getUserName", new Class[0]);
            f417902e = declaredMethod2;
            if (declaredMethod2 != null) {
                declaredMethod2.setAccessible(true);
            }
            Method declaredMethod3 = FinderItem.class.getDeclaredMethod("getNickName", new Class[0]);
            f417903f = declaredMethod3;
            if (declaredMethod3 != null) {
                declaredMethod3.setAccessible(true);
            }
            Method declaredMethod4 = FinderItem.class.getDeclaredMethod("getFinderObject", new Class[0]);
            o.f(declaredMethod4, "getDeclaredMethod(...)");
            f417904g = declaredMethod4;
            declaredMethod4.setAccessible(true);
            Field declaredField3 = FinderObject.class.getDeclaredField("sessionBuffer");
            o.f(declaredField3, "getDeclaredField(...)");
            f417905h = declaredField3;
            declaredField3.setAccessible(true);
        } catch (Throwable th6) {
            m2.n("HABBYGE-MALI.TopicParamsCatcher", th6, "reflect crash: %s", th6.getMessage());
        }
    }

    @Override // qx1.c
    public String a(View view, int i16) {
        c2 adapter;
        Object obj;
        WeakReference weakReference = this.f417906a;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                if (adapter instanceof WxRecyclerAdapter) {
                    try {
                        Field field = f417899b;
                        Object obj2 = field != null ? field.get(adapter) : null;
                        if (obj2 == null || !(obj2 instanceof ArrayList) || !(!((Collection) obj2).isEmpty()) || i16 < 0 || i16 >= ((ArrayList) obj2).size() || (obj = ((ArrayList) obj2).get(i16)) == null) {
                            return null;
                        }
                        Field field2 = f417900c;
                        Object obj3 = field2 != null ? field2.get(obj) : null;
                        Method method = f417902e;
                        Object objInvoke = method != null ? method.invoke(obj3, new Object[0]) : null;
                        if (objInvoke instanceof String) {
                            return (String) objInvoke;
                        }
                        return null;
                    } catch (Exception e16) {
                        m2.n("HABBYGE-MALI.TopicParamsCatcher", e16, "getFeedUserName e1: " + e16.getMessage(), new Object[0]);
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
        WeakReference weakReference = this.f417906a;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null && (adapter instanceof WxRecyclerAdapter)) {
                try {
                    Field field = f417899b;
                    Object obj2 = field != null ? field.get(adapter) : null;
                    if (obj2 == null || !(obj2 instanceof ArrayList) || !(!((Collection) obj2).isEmpty()) || i16 < 0 || i16 >= ((ArrayList) obj2).size() || (obj = ((ArrayList) obj2).get(i16)) == null) {
                        return null;
                    }
                    Field field2 = f417900c;
                    Object obj3 = field2 != null ? field2.get(obj) : null;
                    Method method = f417904g;
                    if (method == null) {
                        o.o("getFinderObject_Method");
                        throw null;
                    }
                    Object objInvoke = method.invoke(obj3, new Object[0]);
                    Field field3 = f417905h;
                    if (field3 == null) {
                        o.o("sessionBuffer_Field");
                        throw null;
                    }
                    Object obj4 = field3.get(objInvoke);
                    if (obj4 instanceof String) {
                        return (String) obj4;
                    }
                    return null;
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
        WeakReference weakReference = this.f417906a;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                if (adapter instanceof WxRecyclerAdapter) {
                    try {
                        Field field = f417899b;
                        Object obj2 = field != null ? field.get(adapter) : null;
                        if (obj2 == null) {
                            return null;
                        }
                        ArrayList arrayList = (ArrayList) obj2;
                        if (arrayList.isEmpty() || i16 <= -1 || i16 >= arrayList.size() || (obj = arrayList.get(i16)) == null) {
                            return null;
                        }
                        Field field2 = f417900c;
                        Object obj3 = field2 != null ? field2.get(obj) : null;
                        Method method = f417901d;
                        Object objInvoke = method != null ? method.invoke(obj3, new Object[0]) : null;
                        o.e(objInvoke, "null cannot be cast to non-null type kotlin.Long");
                        return fx1.b.s(((Long) objInvoke).longValue());
                    } catch (Exception e16) {
                        m2.n("HABBYGE-MALI.TopicParamsCatcher", e16, "_getFeedId, e2, crash: " + e16.getMessage(), new Object[0]);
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
        WeakReference weakReference = this.f417906a;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                if (adapter instanceof WxRecyclerAdapter) {
                    try {
                        Field field = f417899b;
                        Object obj2 = field != null ? field.get(adapter) : null;
                        if (obj2 == null || !(obj2 instanceof ArrayList) || !(!((Collection) obj2).isEmpty()) || i16 < 0 || i16 >= ((ArrayList) obj2).size() || (obj = ((ArrayList) obj2).get(i16)) == null) {
                            return null;
                        }
                        Field field2 = f417900c;
                        Object obj3 = field2 != null ? field2.get(obj) : null;
                        Method method = f417903f;
                        Object objInvoke = method != null ? method.invoke(obj3, new Object[0]) : null;
                        if (objInvoke instanceof String) {
                            return (String) objInvoke;
                        }
                        return null;
                    } catch (Exception e16) {
                        m2.n("HABBYGE-MALI.TopicParamsCatcher", e16, "getFeedNickName e1: " + e16.getMessage(), new Object[0]);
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
        WeakReference weakReference = this.f417906a;
        if (weakReference != null) {
            if ((weakReference != null ? (RecyclerView) weakReference.get() : null) != null) {
                return;
            }
        }
        this.f417906a = new WeakReference(recyclerView);
    }
}
