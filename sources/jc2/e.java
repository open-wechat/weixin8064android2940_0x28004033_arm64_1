package jc2;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import ph5.n0;
import ph5.z;

/* loaded from: classes3.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f279102d;

    public e(j jVar) {
        this.f279102d = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MultiStreamAutoPlay", "checkAutoPlay autoPlayRunnable doing", null);
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        j jVar = this.f279102d;
        jVar.f279112g.u(iArr);
        jVar.f279112g.v(iArr2);
        jVar.getClass();
        int[] iArr3 = new int[4];
        iArr3[0] = iArr[0];
        iArr3[1] = iArr[1];
        int i16 = iArr[0];
        Integer numValueOf = Integer.valueOf(iArr2[0]);
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = iArr2[1];
        if (!(iIntValue > iIntValue2)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue2 = numValueOf.intValue();
        }
        m2.s("MultiStreamAutoPlay", "findAutoPlayItem firstVisibleItemIndex: " + i16 + " lastVisibleItemIndex\uff1a " + iIntValue2, null);
        HashMap map = new HashMap();
        if (i16 <= iIntValue2) {
            while (true) {
                if (jVar.c(i16) == null) {
                    m2.s("MultiStreamAutoPlay", "findAutoPlayItem invalid data = null,  index:" + i16, null);
                } else {
                    View viewFindViewByPosition = jVar.f279112g.findViewByPosition(i16);
                    if (viewFindViewByPosition != null) {
                        Rect rect = new Rect();
                        viewFindViewByPosition.getHitRect(rect);
                        int i17 = rect.top;
                        if (i17 < 0) {
                            i17 = 0;
                        }
                        int i18 = rect.bottom;
                        int i19 = jVar.f279107b;
                        if (i18 > i19) {
                            i18 = i19;
                        }
                        map.put(Integer.valueOf(i16), Integer.valueOf(i18 - i17));
                        m2.s("MultiStreamAutoPlay", "findAutoPlayItem viewSize index: " + i16 + " viewSize[index]: " + map.get(Integer.valueOf(i16)), null);
                    }
                }
                if (i16 == iIntValue2) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        Set setEntrySet = map.entrySet();
        o.f(setEntrySet, "<get-entries>(...)");
        int i26 = 0;
        for (Map.Entry entry : n0.D0(setEntrySet, new f())) {
            if (i26 < 4) {
                Object key = entry.getKey();
                o.f(key, "<get-key>(...)");
                iArr3[i26] = ((Number) key).intValue();
                i26++;
            }
        }
        HashSet hashSet = jVar.f279111f;
        ArrayList<d> arrayList = new ArrayList();
        for (Object obj : hashSet) {
            if (!z.D(iArr3, ((d) obj).f279099a)) {
                arrayList.add(obj);
            }
        }
        for (d dVar : arrayList) {
            jVar.e(dVar);
            jVar.f279111f.remove(dVar);
        }
        for (int i27 = 0; i27 < 4; i27++) {
            jVar.a(iArr3[i27]);
        }
    }
}
