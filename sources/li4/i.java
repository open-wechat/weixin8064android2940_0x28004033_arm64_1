package li4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ki4.b0;
import ki4.c0;
import ph5.d0;
import ph5.n0;
import ph5.p0;

/* loaded from: classes9.dex */
public final class i implements ci4.h, j {

    /* renamed from: a */
    public final WeakReference f298310a;

    /* renamed from: b */
    public b0 f298311b;

    /* renamed from: c */
    public ci4.i f298312c;

    public i(WeakReference settingDelegate, fi4.h session) {
        kotlin.jvm.internal.o.g(settingDelegate, "settingDelegate");
        kotlin.jvm.internal.o.g(session, "session");
        this.f298310a = settingDelegate;
    }

    @Override // ci4.h
    public List a() {
        b0 b0Var = this.f298311b;
        if (b0Var == null) {
            return p0.f327427d;
        }
        List list = b0Var.f290354a;
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new mi4.b(this.f298310a, this, (c0) it.next()));
        }
        return n0.r0(ph5.b0.c(new mi4.f()), arrayList);
    }

    @Override // ci4.h
    public void b(ci4.i iVar) {
        this.f298312c = iVar;
    }

    @Override // ci4.h
    public h3 c(ViewGroup parent, ci4.m type) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(type, "type");
        int iOrdinal = type.ordinal();
        if (iOrdinal == 6) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.e7u, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new l(viewInflate);
        }
        if (iOrdinal != 7) {
            return new ci4.g(new View(parent.getContext()));
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.e7v, parent, false);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        return new q(viewInflate2);
    }
}
