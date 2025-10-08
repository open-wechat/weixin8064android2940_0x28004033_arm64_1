package cl2;

import android.util.Size;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.q04;
import wq4.q51;

/* loaded from: classes2.dex */
public abstract class z {

    /* renamed from: a */
    public static final rj.l f24743a = new rj.l(200);

    public static final int a(Size size, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(size, "<this>");
        if (i16 <= 0) {
            return 0;
        }
        int height = (z16 || size.getWidth() <= 0) ? (int) ((i16 * 3.5d) / 3) : (size.getHeight() * i16) / size.getWidth();
        float f16 = height;
        float f17 = i16;
        float f18 = 1.3166667f * f17;
        if (f16 > f18) {
            return (int) f18;
        }
        float f19 = f17 * 0.95f;
        if (f16 >= f19) {
            return height;
        }
        int i17 = (int) f19;
        m2.j("FinderExt", "calculateStaggeredLayoutParams: originWidth:" + i16 + " targetHeightL:" + i17, null);
        return i17;
    }

    public static final long b(FinderObject finderObject) {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null) {
            return 0L;
        }
        return finderMedia.getVideoDuration() * 1000;
    }

    public static final String c(String str) {
        Object objB;
        if (str == null) {
            return "";
        }
        rj.l lVar = f24743a;
        synchronized (lVar) {
            objB = lVar.get(str);
        }
        if (objB == null) {
            boolean z16 = x8.f182599a;
            char[] cArr = z2.f182641a;
            objB = z2.b(str.getBytes());
            synchronized (lVar) {
                lVar.j(str, objB);
            }
        }
        String str2 = (String) objB;
        return str2 == null ? "" : str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final cl2.h0 d(java.util.List r10, java.lang.String r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cl2.z.d(java.util.List, java.lang.String, boolean):cl2.h0");
    }

    public static final float e(List list, String source, boolean z16) {
        kotlin.jvm.internal.o.g(list, "<this>");
        kotlin.jvm.internal.o.g(source, "source");
        return d(list, source, z16).f24684a;
    }

    public static /* synthetic */ float f(List list, String str, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        return e(list, str, z16);
    }

    public static final Size g(q04 q04Var, boolean z16) {
        q51 q51Var;
        kotlin.jvm.internal.o.g(q04Var, "<this>");
        return (z16 || (q51Var = (q51) q04Var.getCustom(34)) == null || q51Var.getFloat(2) <= q51Var.getFloat(0) || q51Var.getFloat(3) <= q51Var.getFloat(1)) ? new Size((int) q04Var.getFloat(4), (int) q04Var.getFloat(5)) : new Size(fi5.d.b(q51Var.getFloat(2) - q51Var.getFloat(0)), fi5.d.b(q51Var.getFloat(3) - q51Var.getFloat(1)));
    }

    public static final LinkedList h(LinkedList linkedList) {
        kotlin.jvm.internal.o.g(linkedList, "<this>");
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList2.add(i((FinderMedia) it.next()));
        }
        return linkedList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x02b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final wq4.q04 i(com.tencent.mm.protocal.protobuf.FinderMedia r11) {
        /*
            Method dump skipped, instructions count: 733
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cl2.z.i(com.tencent.mm.protocal.protobuf.FinderMedia):wq4.q04");
    }
}
