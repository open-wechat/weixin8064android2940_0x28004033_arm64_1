package e24;

import android.database.Cursor;
import gl.ta;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class a extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f218029e = {l0.getCreateSQLs(b.f218032z, "StoryCommentSync")};

    /* renamed from: f, reason: collision with root package name */
    public static final String f218030f = "select * from StoryCommentSync";

    /* renamed from: d, reason: collision with root package name */
    public final i0 f218031d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(i0 db6) {
        super(db6, b.f218032z, "StoryCommentSync", ta.f252694n);
        kotlin.jvm.internal.o.g(db6, "db");
        this.f218031d = db6;
        List listAsList = Arrays.asList(1);
        kotlin.jvm.internal.o.f(listAsList, "asList(...)");
        ArrayList arrayList = new ArrayList(listAsList);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = hashSet.iterator();
            while (it5.hasNext()) {
                int iIntValue = ((Integer) it5.next()).intValue();
                kotlin.jvm.internal.o.d(num);
                arrayList3.add(Integer.valueOf(iIntValue | num.intValue()));
            }
            hashSet.addAll(new HashSet(arrayList3));
            hashSet.add(num);
        }
        hashSet.add(0);
        arrayList2.addAll(hashSet);
        ArrayList arrayList4 = new ArrayList();
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            Integer num2 = (Integer) it6.next();
            if ((num2.intValue() & 1) != 0) {
                arrayList4.add(num2);
            }
        }
        l.f218051m.a(arrayList4, "commentFlag");
    }

    public final b G0(long j16) {
        b bVar = null;
        Cursor cursorJ = this.f218031d.j("select * from StoryCommentSync  where storyId = " + j16 + ' ', null);
        if (cursorJ != null) {
            if (cursorJ.moveToFirst()) {
                b bVar2 = new b();
                bVar2.convertFrom(cursorJ);
                bVar = bVar2;
            }
            cursorJ.close();
        }
        return bVar;
    }

    public final List x0() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorJ = this.f218031d.j(f218030f, null);
        if (cursorJ != null) {
            while (cursorJ.moveToNext()) {
                b bVar = new b();
                bVar.convertFrom(cursorJ);
                arrayList.add(bVar);
            }
            cursorJ.close();
        }
        return arrayList;
    }
}
