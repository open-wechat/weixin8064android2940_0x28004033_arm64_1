package di4;

import android.view.View;
import androidx.recyclerview.widget.h3;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class i implements ci4.n {

    /* renamed from: a, reason: collision with root package name */
    public final fi4.a f211756a;

    /* renamed from: b, reason: collision with root package name */
    public final ci4.m f211757b;

    public i(fi4.a boxData) {
        kotlin.jvm.internal.o.g(boxData, "boxData");
        this.f211756a = boxData;
        this.f211757b = ci4.m.f23932r;
    }

    @Override // ci4.n
    public void b(h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        f fVar = holder instanceof f ? (f) holder : null;
        if (fVar == null) {
            return;
        }
        h hVar = new h(this);
        Object value = ((oh5.n) ((ji4.b) fVar).f280254d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        hVar.invoke((View) value);
    }

    @Override // ci4.n
    public ci4.m getType() {
        return this.f211757b;
    }

    @Override // gi4.g
    public String v() {
        return "ai-search-" + ((ki4.a) this.f211756a).f290346b;
    }

    @Override // gi4.g
    public void w() {
        Iterator it = ((ki4.a) this.f211756a).f290345a.iterator();
        while (it.hasNext()) {
            ((ki4.b) ((fi4.b) it.next())).w();
        }
    }
}
