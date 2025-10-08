package mr4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes9.dex */
public abstract class b {

    /* renamed from: d */
    public final int f306407d;

    /* renamed from: e */
    public boolean f306408e;

    /* renamed from: g */
    public long f306410g;

    /* renamed from: m */
    public x0 f306413m;

    /* renamed from: f */
    public String f306409f = "";

    /* renamed from: h */
    public final Map f306411h = new LinkedHashMap();

    /* renamed from: i */
    public final Map f306412i = new LinkedHashMap();

    /* renamed from: n */
    public final View.OnLayoutChangeListener f306414n = new a(this);

    public b(int i16) {
        this.f306407d = i16;
    }

    public static void c(b bVar, String source, long j16, View view, boolean z16, int i16, Object obj) {
        f0 f0Var;
        ArrayList arrayList;
        String str;
        String str2;
        h hVar;
        Map map;
        kr4.j jVar;
        int iHashCode;
        kr4.j jVar2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onViewChange");
        }
        Object[] objArr = null;
        View view2 = (i16 & 4) != 0 ? null : view;
        h hVar2 = (h) bVar;
        hVar2.getClass();
        kotlin.jvm.internal.o.g(source, "source");
        Map map2 = hVar2.f306411h;
        Map map3 = hVar2.f306412i;
        if (view2 != null) {
            int iHashCode2 = view2.hashCode();
            String str3 = (String) ((LinkedHashMap) map2).get(Integer.valueOf(iHashCode2));
            if (str3 != null && (jVar2 = (kr4.j) ((LinkedHashMap) map3).get(str3)) != null) {
                String str4 = jVar2.f293812c;
                hVar2.d(source, j16, hVar2.f306408e && hVar2.b(view2), jVar2, view2.hashCode());
                if (!kotlin.jvm.internal.o.b(jVar2.f293812c, str4)) {
                    map2.put(Integer.valueOf(iHashCode2), jVar2.f293812c);
                    map3.put(jVar2.f293812c, jVar2);
                    map3.remove(str4);
                }
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) map3;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str5 = (String) entry.getKey();
                kr4.j viewInfo = (kr4.j) entry.getValue();
                kotlin.jvm.internal.o.g(viewInfo, "viewInfo");
                Map map4 = viewInfo.f293810a;
                Iterator it = ((LinkedHashMap) map4).entrySet().iterator();
                ArrayList arrayList4 = new ArrayList();
                String str6 = viewInfo.f293812c;
                while (true) {
                    if (!it.hasNext()) {
                        arrayList = arrayList4;
                        str = str6;
                        str2 = str5;
                        hVar = hVar2;
                        map = map4;
                        jVar = viewInfo;
                        iHashCode = 0;
                        break;
                    }
                    Map.Entry entry2 = (Map.Entry) it.next();
                    View view3 = (View) ((WeakReference) entry2.getValue()).get();
                    if (view3 == null) {
                        arrayList4.add(entry2.getKey());
                        m2.j("MicroMsg.BaseRedDotExposureMonitorLogic", ((Number) entry2.getKey()).intValue() + " is null remove", objArr);
                    } else {
                        boolean z17 = hVar2.f306408e && hVar2.b(view3);
                        h hVar3 = hVar2;
                        arrayList = arrayList4;
                        str = str6;
                        hVar = hVar2;
                        map = map4;
                        kr4.j jVar3 = viewInfo;
                        str2 = str5;
                        if (hVar3.d(source, j16, z17, viewInfo, view3.hashCode())) {
                            iHashCode = view3.hashCode();
                            jVar = jVar3;
                            break;
                        }
                        viewInfo = jVar3;
                        str6 = str;
                        map4 = map;
                        str5 = str2;
                        arrayList4 = arrayList;
                        objArr = null;
                        hVar2 = hVar;
                    }
                }
                if (!kotlin.jvm.internal.o.b(jVar.f293812c, str)) {
                    map2.put(Integer.valueOf(iHashCode), jVar.f293812c);
                }
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    int iIntValue = ((Number) it5.next()).intValue();
                    map2.remove(Integer.valueOf(iIntValue));
                    map.remove(Integer.valueOf(iIntValue));
                }
                if (!kotlin.jvm.internal.o.b(((kr4.j) entry.getValue()).f293812c, str2)) {
                    arrayList3.add(str2);
                }
                if (((kr4.j) entry.getValue()).f293810a.isEmpty()) {
                    arrayList2.add(entry.getKey());
                }
                hVar2 = hVar;
                objArr = null;
            }
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                String str7 = (String) it6.next();
                map3.remove(str7);
                m2.j("MicroMsg.FindFriendTabExposureLogic", str7 + " is clear", null);
            }
            Iterator it7 = arrayList3.iterator();
            while (it7.hasNext()) {
                String str8 = (String) it7.next();
                kr4.j jVar4 = (kr4.j) linkedHashMap.get(str8);
                if (jVar4 != null) {
                    map3.put(jVar4.f293812c, jVar4);
                    map3.remove(str8);
                }
            }
        }
    }

    public final void a(String str) {
        if (this.f306413m == null) {
            o0 o0Var = p1.f293214a;
            this.f306413m = y0.a(b0.f293133a);
            m2.j("MicroMsg.BaseRedDotExposureMonitorLogic", "mMainScope start " + str, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0071, code lost:
    
        r7 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(android.view.View r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            boolean r2 = r7.isAttachedToWindow()
            if (r2 == 0) goto L75
            boolean r2 = r7.getGlobalVisibleRect(r1)
            if (r2 == 0) goto L75
            int r2 = r7.getVisibility()
            if (r2 != 0) goto L75
            float r2 = r7.getAlpha()
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L75
            int r2 = r7.getWidth()
            if (r2 <= 0) goto L75
            int r2 = r7.getHeight()
            if (r2 <= 0) goto L75
            int r2 = r7.getHeight()
            int r3 = r7.getWidth()
            int r4 = r1.width()
            r5 = 1
            if (r4 != r3) goto L47
            int r1 = r1.height()
            if (r1 != r2) goto L47
            r1 = r5
            goto L48
        L47:
            r1 = r0
        L48:
            if (r1 == 0) goto L75
            android.view.ViewParent r7 = r7.getParent()
            r1 = r0
        L4f:
            boolean r2 = r7 instanceof android.view.View
            if (r2 == 0) goto L71
            r3 = 50
            if (r1 >= r3) goto L71
            android.view.View r7 = (android.view.View) r7
            int r3 = r7.getVisibility()
            if (r3 == 0) goto L61
            r7 = r0
            goto L72
        L61:
            int r1 = r1 + 1
            r3 = 0
            if (r2 == 0) goto L67
            goto L68
        L67:
            r7 = r3
        L68:
            if (r7 == 0) goto L6f
            android.view.ViewParent r7 = r7.getParent()
            goto L4f
        L6f:
            r7 = r3
            goto L4f
        L71:
            r7 = r5
        L72:
            if (r7 == 0) goto L75
            r0 = r5
        L75:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: mr4.b.b(android.view.View):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(java.lang.String r24, long r25, boolean r27, kr4.j r28, int r29) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mr4.b.d(java.lang.String, long, boolean, kr4.j, int):boolean");
    }
}
