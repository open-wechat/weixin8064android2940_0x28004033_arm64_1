package wf1;

import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;

/* loaded from: classes8.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f391566d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f391567e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f391568f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f391569g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, String str, Bitmap bitmap, String str2) {
        super(0);
        this.f391566d = pVar;
        this.f391567e = str;
        this.f391568f = bitmap;
        this.f391569g = str2;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator it = ((LinkedList) ((oh5.n) this.f391566d.f391581h).getValue()).iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            w wVar = (w) ((zs4.c) it.next()).get();
            if (wVar == null) {
                it.remove();
            } else {
                wVar.a(this.f391567e, this.f391568f, this.f391569g);
            }
        }
        return f0.f319900a;
    }
}
