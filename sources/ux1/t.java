package ux1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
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

/* loaded from: classes2.dex */
public final class t implements qx1.c {

    /* renamed from: b, reason: collision with root package name */
    public static Field f376785b;

    /* renamed from: c, reason: collision with root package name */
    public static Field f376786c;

    /* renamed from: d, reason: collision with root package name */
    public static Method f376787d;

    /* renamed from: e, reason: collision with root package name */
    public static Method f376788e;

    /* renamed from: f, reason: collision with root package name */
    public static Method f376789f;

    /* renamed from: g, reason: collision with root package name */
    public static Method f376790g;

    /* renamed from: h, reason: collision with root package name */
    public static Field f376791h;

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f376792a;

    public t() {
        try {
            Field declaredField = WxRecyclerAdapter.class.getDeclaredField("data");
            f376785b = declaredField;
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            Method declaredMethod = FeedData.class.getDeclaredMethod("getId", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
            }
            Method declaredMethod2 = FeedData.class.getDeclaredMethod("getUserName", new Class[0]);
            if (declaredMethod2 != null) {
                declaredMethod2.setAccessible(true);
            }
            Method declaredMethod3 = FeedData.class.getDeclaredMethod("getNickName", new Class[0]);
            if (declaredMethod3 != null) {
                declaredMethod3.setAccessible(true);
            }
            Method declaredMethod4 = FeedData.class.getDeclaredMethod("getSessionBuffer", new Class[0]);
            if (declaredMethod4 != null) {
                declaredMethod4.setAccessible(true);
            }
            Field declaredField2 = BaseFinderFeed.class.getDeclaredField("feedObject");
            f376786c = declaredField2;
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            o30 o30Var = FinderItem.Companion;
            Method declaredMethod5 = FinderItem.class.getDeclaredMethod("getId", new Class[0]);
            f376787d = declaredMethod5;
            if (declaredMethod5 != null) {
                declaredMethod5.setAccessible(true);
            }
            Method declaredMethod6 = FinderItem.class.getDeclaredMethod("getUserName", new Class[0]);
            f376788e = declaredMethod6;
            if (declaredMethod6 != null) {
                declaredMethod6.setAccessible(true);
            }
            Method declaredMethod7 = FinderItem.class.getDeclaredMethod("getNickName", new Class[0]);
            f376789f = declaredMethod7;
            if (declaredMethod7 != null) {
                declaredMethod7.setAccessible(true);
            }
            Method declaredMethod8 = FinderItem.class.getDeclaredMethod("getFinderObject", new Class[0]);
            kotlin.jvm.internal.o.f(declaredMethod8, "getDeclaredMethod(...)");
            f376790g = declaredMethod8;
            declaredMethod8.setAccessible(true);
            Field declaredField3 = FinderObject.class.getDeclaredField("sessionBuffer");
            kotlin.jvm.internal.o.f(declaredField3, "getDeclaredField(...)");
            f376791h = declaredField3;
            declaredField3.setAccessible(true);
        } catch (Throwable unused) {
            m2.e("HABBYGE-MALI.LbsParamsCatcher", "reflect crash", null);
        }
    }

    @Override // qx1.c
    public String a(View view, int i16) {
        c2 adapter;
        Object obj;
        WeakReference weakReference = this.f376792a;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                if (adapter instanceof WxRecyclerAdapter) {
                    try {
                        Field field = f376785b;
                        Object obj2 = field != null ? field.get(adapter) : null;
                        if (obj2 == null || !(obj2 instanceof ArrayList) || !(!((Collection) obj2).isEmpty()) || i16 < 0 || i16 >= ((ArrayList) obj2).size() || (obj = ((ArrayList) obj2).get(i16)) == null) {
                            return null;
                        }
                        Field field2 = f376786c;
                        Object obj3 = field2 != null ? field2.get(obj) : null;
                        Method method = f376788e;
                        Object objInvoke = method != null ? method.invoke(obj3, new Object[0]) : null;
                        kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type kotlin.String");
                        return (String) objInvoke;
                    } catch (Exception unused) {
                        m2.e("HABBYGE-MALI.LbsParamsCatcher", "getFeedUserName, e1, crash", null);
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
        WeakReference weakReference = this.f376792a;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                if (adapter instanceof WxRecyclerAdapter) {
                    try {
                        Field field = f376785b;
                        Object obj2 = field != null ? field.get(adapter) : null;
                        if (obj2 == null || !(obj2 instanceof ArrayList) || !(!((Collection) obj2).isEmpty()) || i16 < 0 || i16 >= ((ArrayList) obj2).size() || (obj = ((ArrayList) obj2).get(i16)) == null) {
                            return null;
                        }
                        Field field2 = f376786c;
                        Object obj3 = field2 != null ? field2.get(obj) : null;
                        Method method = f376790g;
                        if (method == null) {
                            kotlin.jvm.internal.o.o("getFinderObject_Method");
                            throw null;
                        }
                        Object objInvoke = method.invoke(obj3, new Object[0]);
                        Field field3 = f376791h;
                        if (field3 == null) {
                            kotlin.jvm.internal.o.o("sessionBuffer_Field");
                            throw null;
                        }
                        Object obj4 = field3.get(objInvoke);
                        kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.String");
                        return (String) obj4;
                    } catch (Exception unused) {
                        m2.e("HABBYGE-MALI.LbsParamsCatcher", "getFinderObject_Method, e1, crash", null);
                        return null;
                    }
                }
                boolean z16 = adapter instanceof uw4.d;
            }
        }
        return null;
    }

    @Override // qx1.c
    public String e(View view, int i16) {
        c2 adapter;
        Object obj;
        WeakReference weakReference = this.f376792a;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                if (adapter instanceof WxRecyclerAdapter) {
                    try {
                        Field field = f376785b;
                        Object obj2 = field != null ? field.get(adapter) : null;
                        if (obj2 == null) {
                            return null;
                        }
                        ArrayList arrayList = (ArrayList) obj2;
                        if (arrayList.isEmpty() || i16 <= -1 || i16 >= arrayList.size() || (obj = arrayList.get(i16)) == null) {
                            return null;
                        }
                        Field field2 = f376786c;
                        Object obj3 = field2 != null ? field2.get(obj) : null;
                        Method method = f376787d;
                        Object objInvoke = method != null ? method.invoke(obj3, new Object[0]) : null;
                        kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type kotlin.Long");
                        return fx1.b.s(((Long) objInvoke).longValue());
                    } catch (Exception unused) {
                        m2.e("HABBYGE-MALI.LbsParamsCatcher", "_getFeedId, e2, crash", null);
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
        WeakReference weakReference = this.f376792a;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                if (adapter instanceof WxRecyclerAdapter) {
                    try {
                        Field field = f376785b;
                        Object obj2 = field != null ? field.get(adapter) : null;
                        if (obj2 == null || !(obj2 instanceof ArrayList) || !(!((Collection) obj2).isEmpty()) || i16 < 0 || i16 >= ((ArrayList) obj2).size() || (obj = ((ArrayList) obj2).get(i16)) == null) {
                            return null;
                        }
                        Field field2 = f376786c;
                        Object obj3 = field2 != null ? field2.get(obj) : null;
                        Method method = f376789f;
                        Object objInvoke = method != null ? method.invoke(obj3, new Object[0]) : null;
                        kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type kotlin.String");
                        return (String) objInvoke;
                    } catch (Exception unused) {
                        m2.e("HABBYGE-MALI.LbsParamsCatcher", "getFeedNickName, e1, crash", null);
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
        WeakReference weakReference = this.f376792a;
        if (weakReference != null) {
            if ((weakReference != null ? (RecyclerView) weakReference.get() : null) != null) {
                return;
            }
        }
        this.f376792a = new WeakReference(recyclerView);
    }
}
