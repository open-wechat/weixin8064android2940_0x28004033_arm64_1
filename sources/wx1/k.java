package wx1;

import android.app.Activity;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class k implements qx1.c {

    /* renamed from: a, reason: collision with root package name */
    public Field f417890a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f417891b;

    /* renamed from: c, reason: collision with root package name */
    public Field f417892c;

    /* renamed from: d, reason: collision with root package name */
    public Field f417893d;

    /* renamed from: e, reason: collision with root package name */
    public Field f417894e;

    /* renamed from: f, reason: collision with root package name */
    public Field f417895f;

    /* renamed from: g, reason: collision with root package name */
    public Field f417896g;

    /* renamed from: h, reason: collision with root package name */
    public Field f417897h;

    /* renamed from: i, reason: collision with root package name */
    public final WeakReference f417898i;

    public k(Activity activity) {
        o.g(activity, "activity");
        this.f417898i = new WeakReference(activity);
    }

    @Override // qx1.c
    public String a(View view, int i16) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Object objH = h(i16);
        if (objH != null) {
            try {
                Field field = this.f417892c;
                if (field == null) {
                    o.o("feedObject_field");
                    throw null;
                }
                Object obj = field.get(objH);
                Field field2 = this.f417893d;
                if (field2 == null) {
                    o.o("feedObject_item_field");
                    throw null;
                }
                Object obj2 = field2.get(obj);
                Field field3 = this.f417896g;
                if (field3 == null) {
                    o.o("username_field");
                    throw null;
                }
                Object obj3 = field3.get(obj2);
                if (obj3 instanceof String) {
                    return (String) obj3;
                }
                return null;
            } catch (Exception e16) {
                m2.e("HABBYGE-MALI.ProfileParamsCatcher", "ProfileParamsCatcher, getFeedUserName crash: " + e16.getMessage(), null);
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
    public String d(int i16) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Object objH = h(i16);
        if (objH != null) {
            try {
                Field field = this.f417892c;
                if (field == null) {
                    o.o("feedObject_field");
                    throw null;
                }
                Object obj = field.get(objH);
                Field field2 = this.f417893d;
                if (field2 == null) {
                    o.o("feedObject_item_field");
                    throw null;
                }
                Object obj2 = field2.get(obj);
                Field field3 = this.f417897h;
                if (field3 == null) {
                    o.o("sessionBuffer_field");
                    throw null;
                }
                Object obj3 = field3.get(obj2);
                if (obj3 instanceof String) {
                    return (String) obj3;
                }
                return null;
            } catch (Exception e16) {
                m2.e("HABBYGE-MALI.ProfileParamsCatcher", "ProfileParamsCatcher, getSessionBuffer crash: " + e16.getMessage(), null);
            }
        }
        return null;
    }

    @Override // qx1.c
    public String e(View view, int i16) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Object objH = h(i16);
        if (objH != null) {
            try {
                Field field = this.f417892c;
                if (field == null) {
                    o.o("feedObject_field");
                    throw null;
                }
                Object obj = field.get(objH);
                Field field2 = this.f417893d;
                if (field2 == null) {
                    o.o("feedObject_item_field");
                    throw null;
                }
                Object obj2 = field2.get(obj);
                Field field3 = this.f417894e;
                if (field3 == null) {
                    o.o("id_field");
                    throw null;
                }
                Object obj3 = field3.get(obj2);
                o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                return fx1.b.s(((Long) obj3).longValue());
            } catch (Exception e16) {
                m2.e("HABBYGE-MALI.ProfileParamsCatcher", "ProfileParamsCatcher, getFeedItem crash: " + e16.getMessage(), null);
            }
        }
        return null;
    }

    @Override // qx1.c
    public String f(View view, int i16) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Object objH = h(i16);
        if (objH != null) {
            try {
                Field field = this.f417892c;
                if (field == null) {
                    o.o("feedObject_field");
                    throw null;
                }
                Object obj = field.get(objH);
                Field field2 = this.f417893d;
                if (field2 == null) {
                    o.o("feedObject_item_field");
                    throw null;
                }
                Object obj2 = field2.get(obj);
                Field field3 = this.f417895f;
                if (field3 == null) {
                    o.o("nickname_field");
                    throw null;
                }
                Object obj3 = field3.get(obj2);
                if (obj3 instanceof String) {
                    return (String) obj3;
                }
                return null;
            } catch (Exception e16) {
                m2.e("HABBYGE-MALI.ProfileParamsCatcher", "ProfileParamsCatcher, getFeedNickName crash: " + e16.getMessage(), null);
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

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0079, code lost:
    
        r8 = com.tencent.mm.ui.component.UIComponentFragment.f193366m;
        r1 = com.tencent.mm.ui.component.UIComponentFragment.class.getDeclaredField("mainUIC");
        r1.setAccessible(true);
        r1 = r1.get(r9);
        r3 = com.tencent.mm.plugin.finder.profile.uic.FinderProfileFeedUIC.class.getDeclaredMethod("getFeedLoader", new java.lang.Class[0]);
        r3.setAccessible(true);
        r11.f417891b = new java.lang.ref.WeakReference(r3.invoke(r1, new java.lang.Object[0]));
        r1 = com.tencent.mm.plugin.finder.feed.model.internal.DataStore.class.getDeclaredField("dataList");
        kotlin.jvm.internal.o.f(r1, "getDeclaredField(...)");
        r11.f417890a = r1;
        r1.setAccessible(true);
        r1 = com.tencent.mm.plugin.finder.model.BaseFinderFeed.class.getDeclaredField("feedObject");
        kotlin.jvm.internal.o.f(r1, "getDeclaredField(...)");
        r11.f417892c = r1;
        r1.setAccessible(true);
        r3 = com.tencent.mm.plugin.finder.storage.FinderItem.Companion;
        r0 = com.tencent.mm.plugin.finder.storage.FinderItem.class.getDeclaredField("feedObject");
        kotlin.jvm.internal.o.f(r0, "getDeclaredField(...)");
        r11.f417893d = r0;
        r0.setAccessible(true);
        r1 = com.tencent.mm.protocal.protobuf.FinderObject.class.getDeclaredField(gl.d4.COL_ID);
        kotlin.jvm.internal.o.f(r1, "getDeclaredField(...)");
        r11.f417894e = r1;
        r1.setAccessible(true);
        r1 = com.tencent.mm.protocal.protobuf.FinderObject.class.getDeclaredField(gl.d4.COL_USERNAME);
        kotlin.jvm.internal.o.f(r1, "getDeclaredField(...)");
        r11.f417896g = r1;
        r1.setAccessible(true);
        r1 = com.tencent.mm.protocal.protobuf.FinderObject.class.getDeclaredField("nickname");
        kotlin.jvm.internal.o.f(r1, "getDeclaredField(...)");
        r11.f417895f = r1;
        r1.setAccessible(true);
        r0 = com.tencent.mm.protocal.protobuf.FinderObject.class.getDeclaredField("sessionBuffer");
        kotlin.jvm.internal.o.f(r0, "getDeclaredField(...)");
        r11.f417897h = r0;
        r0.setAccessible(true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(int r12) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wx1.k.h(int):java.lang.Object");
    }

    @Override // qx1.c
    public void setRecyclerView(RecyclerView recyclerView) {
    }
}
