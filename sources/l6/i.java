package l6;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.internal.o;
import ph5.c1;
import ph5.h0;

/* loaded from: classes12.dex */
public final class i implements b {

    /* renamed from: b, reason: collision with root package name */
    public final m6.b f296122b = new m6.b();

    /* renamed from: c, reason: collision with root package name */
    public final TreeMap f296123c = new TreeMap();

    public final void a(int i16) {
        TreeMap treeMap = this.f296123c;
        int iIntValue = ((Number) c1.g(treeMap, Integer.valueOf(i16))).intValue();
        if (iIntValue == 1) {
            treeMap.remove(Integer.valueOf(i16));
        } else {
            treeMap.put(Integer.valueOf(i16), Integer.valueOf(iIntValue - 1));
        }
    }

    public Bitmap b(int i16, int i17, Bitmap.Config config) {
        o.g(config, "config");
        int iIntValue = i16 * i17 * (config == Bitmap.Config.ALPHA_8 ? 1 : (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) ? 2 : (Build.VERSION.SDK_INT < 26 || config != Bitmap.Config.RGBA_F16) ? 4 : 8);
        Integer num = (Integer) this.f296123c.ceilingKey(Integer.valueOf(iIntValue));
        if (num != null) {
            if (!(num.intValue() <= iIntValue * 4)) {
                num = null;
            }
            if (num != null) {
                iIntValue = num.intValue();
            }
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        m6.b bVar = this.f296122b;
        HashMap map = bVar.f302748b;
        Object aVar = map.get(numValueOf);
        if (aVar == null) {
            aVar = new m6.a(numValueOf);
            map.put(numValueOf, aVar);
        }
        m6.a aVar2 = (m6.a) aVar;
        m6.a aVar3 = aVar2.f302745c;
        m6.a aVar4 = aVar2.f302746d;
        aVar3.getClass();
        o.g(aVar4, "<set-?>");
        aVar3.f302746d = aVar4;
        m6.a aVar5 = aVar2.f302746d;
        m6.a aVar6 = aVar2.f302745c;
        aVar5.getClass();
        o.g(aVar6, "<set-?>");
        aVar5.f302745c = aVar6;
        m6.a aVar7 = bVar.f302747a;
        o.g(aVar7, "<set-?>");
        aVar2.f302745c = aVar7;
        m6.a aVar8 = aVar7.f302746d;
        o.g(aVar8, "<set-?>");
        aVar2.f302746d = aVar8;
        aVar8.f302745c = aVar2;
        m6.a aVar9 = aVar2.f302745c;
        aVar9.getClass();
        aVar9.f302746d = aVar2;
        List list = aVar2.f302744b;
        Bitmap bitmap = (Bitmap) (list != null ? h0.D(list) : null);
        if (bitmap != null) {
            a(iIntValue);
            bitmap.reconfigure(i16, i17, config);
        }
        return bitmap;
    }

    public void c(Bitmap bitmap) {
        o.g(bitmap, "bitmap");
        int iA = z6.a.a(bitmap);
        Integer numValueOf = Integer.valueOf(iA);
        m6.b bVar = this.f296122b;
        HashMap map = bVar.f302748b;
        Object obj = map.get(numValueOf);
        Object obj2 = obj;
        if (obj == null) {
            m6.a aVar = new m6.a(numValueOf);
            m6.a aVar2 = aVar.f302745c;
            m6.a aVar3 = aVar.f302746d;
            aVar2.getClass();
            o.g(aVar3, "<set-?>");
            aVar2.f302746d = aVar3;
            m6.a aVar4 = aVar.f302746d;
            m6.a aVar5 = aVar.f302745c;
            aVar4.getClass();
            o.g(aVar5, "<set-?>");
            aVar4.f302745c = aVar5;
            m6.a aVar6 = bVar.f302747a;
            m6.a aVar7 = aVar6.f302745c;
            o.g(aVar7, "<set-?>");
            aVar.f302745c = aVar7;
            aVar.f302746d = aVar6;
            aVar6.f302745c = aVar;
            m6.a aVar8 = aVar.f302745c;
            aVar8.getClass();
            aVar8.f302746d = aVar;
            map.put(numValueOf, aVar);
            obj2 = aVar;
        }
        m6.a aVar9 = (m6.a) obj2;
        List arrayList = aVar9.f302744b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            aVar9.f302744b = arrayList;
        }
        arrayList.add(bitmap);
        TreeMap treeMap = this.f296123c;
        Integer num = (Integer) treeMap.get(Integer.valueOf(iA));
        treeMap.put(Integer.valueOf(iA), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public String toString() {
        return "SizeStrategy: entries=" + this.f296122b + ", sizes=" + this.f296123c;
    }
}
