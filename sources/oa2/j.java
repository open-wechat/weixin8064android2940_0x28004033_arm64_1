package oa2;

import android.content.res.Resources;
import android.graphics.Paint;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes3.dex */
public final class j implements b75.a {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f317511a = oh5.h.a(i.f317510d);

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f317512b = new LinkedList();

    public static void b(j jVar, LinkedList linkedList, int i16, int i17, Object obj) throws Resources.NotFoundException {
        if ((i17 & 2) != 0) {
            i16 = a3.f181964e.getColor(R.color.f35908pe);
        }
        jVar.a(linkedList, i16);
    }

    public final void a(LinkedList points, int i16) {
        o.g(points, "points");
        ((Paint) ((n) this.f317511a).getValue()).setColor(i16);
        LinkedList linkedList = this.f317512b;
        linkedList.clear();
        linkedList.addAll(points);
    }
}
