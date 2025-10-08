package ea1;

import android.view.View;
import as2.l1;
import bv4.n0;
import e10.s;
import java.util.ArrayList;
import java.util.Iterator;
import oh5.f0;
import xr2.c0;

/* loaded from: classes7.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f219963d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f219964e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f219965f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, String str2, int i16) {
        super(1);
        this.f219963d = str;
        this.f219964e = str2;
        this.f219965f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ArrayList arrayList = ((l1) ((d10.k) ((s) n0.c(s.class))).aa()).f8960q;
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            if (next instanceof e10.m) {
                arrayList2.add(next);
            }
        }
        int size = arrayList2.size();
        ((c0) ((e10.q) n0.c(e10.q.class))).ma(1, 3, this.f219963d, size, this.f219964e);
        c.f219970d.aa(this.f219965f);
        return f0.f319900a;
    }
}
