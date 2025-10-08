package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.storage.k30;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import x52.nl;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/SettingFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public abstract class SettingFragment extends FinderHomeTabFragment {

    /* renamed from: u */
    public static final Method f121165u;

    /* renamed from: t */
    public final ArrayList f121166t;

    static {
        Method declaredMethod = oh5.g.class.getDeclaredMethod("getValue", new Class[0]);
        kotlin.jvm.internal.o.f(declaredMethod, "getDeclaredMethod(...)");
        f121165u = declaredMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingFragment(String name, int i16) {
        super(i16);
        kotlin.jvm.internal.o.g(name, "name");
        this.f121579o = name;
        this.f121166t = new ArrayList();
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return ph5.o1.a(ViewBindUIC.class);
    }

    public final List d0() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean zIsEmpty;
        Field[] fieldArr;
        oc0 oc0Var = oc0.f120146a;
        if (oc0Var.D()) {
            Method[] declaredMethods = oc0.class.getDeclaredMethods();
            kotlin.jvm.internal.o.f(declaredMethods, "getDeclaredMethods(...)");
            ArrayList arrayList = new ArrayList();
            for (Method method : declaredMethods) {
                if (!kotlin.jvm.internal.o.b(method.getName(), "getClass")) {
                    arrayList.add(method);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Method method2 = (Method) next;
                String name = method2.getName();
                kotlin.jvm.internal.o.f(name, "getName(...)");
                if (wk5.i0.w(name, "get", false) && method2.getParameterTypes().length == 0) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                if (Modifier.isPublic(((Method) next2).getModifiers())) {
                    arrayList3.add(next2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                Object next3 = it6.next();
                Method method3 = (Method) next3;
                if (method3.getReturnType().isPrimitive() || kotlin.jvm.internal.o.b(method3.getReturnType(), String.class) || kotlin.jvm.internal.o.b(method3.getReturnType(), oh5.f0.class)) {
                    arrayList4.add(next3);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it7 = arrayList3.iterator();
            while (it7.hasNext()) {
                Object next4 = it7.next();
                if (!arrayList4.contains((Method) next4)) {
                    arrayList5.add(next4);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIComponentFragment", "before triggerNewConfigInvoke getAllNewConfigList config size=" + k30.f119902a.b().size() + "\uff0cdeclareMethods size=" + arrayList.size() + ",getMethods size=" + arrayList2.size() + ",publicGetMethods=" + arrayList3.size() + ",primitiveMethods=" + arrayList4.size() + ",filterOutMethods=" + arrayList5.size(), null);
            Iterator it8 = arrayList4.iterator();
            while (it8.hasNext()) {
                Method method4 = (Method) it8.next();
                Object objInvoke = method4.invoke(oc0Var, new Object[0]);
                method4.toString();
                Objects.toString(objInvoke);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIComponentFragment", "after triggerNewConfigInvoke getAllNewConfigList config size=" + k30.f119902a.b().size(), null);
            zIsEmpty = (arrayList4.isEmpty() ^ true) ^ true;
        } else {
            zIsEmpty = true;
        }
        if (!oc0.f120146a.D() || zIsEmpty) {
            a20 a20Var = a20.f118939a;
            Field[] declaredFields = a20.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields, "getDeclaredFields(...)");
            Field[] declaredFields2 = oc0.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields2, "getDeclaredFields(...)");
            Object[] objArrY = ph5.v.y(declaredFields, declaredFields2);
            nl nlVar = nl.f420402a;
            Field[] declaredFields3 = nl.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields3, "getDeclaredFields(...)");
            Object[] objArrY2 = ph5.v.y(objArrY, declaredFields3);
            xf2.e eVar = xf2.e.f422991a;
            Field[] declaredFields4 = xf2.e.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields4, "getDeclaredFields(...)");
            Object[] objArrY3 = ph5.v.y(objArrY2, declaredFields4);
            o32.g gVar = n32.b.f308596a;
            Field[] declaredFields5 = n32.b.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields5, "getDeclaredFields(...)");
            Object[] objArrY4 = ph5.v.y(objArrY3, declaredFields5);
            int i16 = n32.a.f308595a;
            Field[] declaredFields6 = n32.a.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields6, "getDeclaredFields(...)");
            Object[] objArrY5 = ph5.v.y(objArrY4, declaredFields6);
            oh5.g gVar2 = c70.f119444a;
            Field[] declaredFields7 = c70.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields7, "getDeclaredFields(...)");
            Object[] objArrY6 = ph5.v.y(objArrY5, declaredFields7);
            x52.c2 c2Var = x52.c2.f420104a;
            Field[] declaredFields8 = x52.c2.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields8, "getDeclaredFields(...)");
            fieldArr = (Field[]) ph5.v.y(objArrY6, declaredFields8);
        } else {
            a20 a20Var2 = a20.f118939a;
            Field[] declaredFields9 = a20.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields9, "getDeclaredFields(...)");
            nl nlVar2 = nl.f420402a;
            Field[] declaredFields10 = nl.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields10, "getDeclaredFields(...)");
            Object[] objArrY7 = ph5.v.y(declaredFields9, declaredFields10);
            xf2.e eVar2 = xf2.e.f422991a;
            Field[] declaredFields11 = xf2.e.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields11, "getDeclaredFields(...)");
            Object[] objArrY8 = ph5.v.y(objArrY7, declaredFields11);
            o32.g gVar3 = n32.b.f308596a;
            Field[] declaredFields12 = n32.b.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields12, "getDeclaredFields(...)");
            Object[] objArrY9 = ph5.v.y(objArrY8, declaredFields12);
            int i17 = n32.a.f308595a;
            Field[] declaredFields13 = n32.a.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields13, "getDeclaredFields(...)");
            Object[] objArrY10 = ph5.v.y(objArrY9, declaredFields13);
            oh5.g gVar4 = c70.f119444a;
            Field[] declaredFields14 = c70.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields14, "getDeclaredFields(...)");
            Object[] objArrY11 = ph5.v.y(objArrY10, declaredFields14);
            x52.c2 c2Var2 = x52.c2.f420104a;
            Field[] declaredFields15 = x52.c2.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields15, "getDeclaredFields(...)");
            fieldArr = (Field[]) ph5.v.y(objArrY11, declaredFields15);
        }
        ArrayList arrayList6 = new ArrayList();
        for (Field field : fieldArr) {
            if (oh5.g.class.isAssignableFrom(field.getType()) || o32.g.class.isAssignableFrom(field.getType())) {
                arrayList6.add(field);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator it9 = arrayList6.iterator();
        while (it9.hasNext()) {
            Field field2 = (Field) it9.next();
            field2.setAccessible(true);
            Object objInvoke2 = field2.get(null);
            if (objInvoke2 instanceof oh5.g) {
                objInvoke2 = f121165u.invoke(objInvoke2, new Object[0]);
            }
            o32.g gVar5 = objInvoke2 instanceof o32.g ? (o32.g) objInvoke2 : null;
            if (gVar5 != null) {
                arrayList7.add(gVar5);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        Iterator it10 = arrayList7.iterator();
        while (it10.hasNext()) {
            Object next5 = it10.next();
            if (!((o32.g) next5).f316322q) {
                arrayList8.add(next5);
            }
        }
        ArrayList arrayList9 = new ArrayList(arrayList8);
        a20 a20Var3 = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.Zc).getValue()).p()).booleanValue()) {
            arrayList9.addAll(k30.f119902a.b());
        }
        return arrayList9;
    }

    public abstract ArrayList e0();

    public final void f0() {
        ViewBindUIC viewBindUIC = (ViewBindUIC) d05.z.f207384a.b(this).a(ViewBindUIC.class);
        kotlin.jvm.internal.o.d(viewBindUIC);
        d05.e.launch$default(viewBindUIC, null, null, new fk(this, viewBindUIC, null), 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        f0();
    }
}
