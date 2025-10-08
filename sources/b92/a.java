package b92;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.storage.d3;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import wq4.ly3;

/* loaded from: classes14.dex */
public abstract class a {

    /* renamed from: a */
    public final Context f13215a;

    /* renamed from: b */
    public final View f13216b;

    public a(Context context, ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f13215a = context;
        this.f13216b = LayoutInflater.from(context).inflate(a(), viewGroup, false);
    }

    public abstract int a();

    public final void b(ImageView img, FinderContact contact) {
        kotlin.jvm.internal.o.g(img, "img");
        kotlin.jvm.internal.o.g(contact, "contact");
        boolean zL3 = d3.L3(contact.getUsername());
        p1 p1Var = p1.f319052a;
        if (zL3) {
            p1Var.a().c(new z3(contact.getHeadUrl(), f40.f119622f), img, p1Var.h(o1.f319038t));
        } else {
            p1Var.l().c(new z3(contact.getHeadUrl(), f40.f119622f), img, p1Var.h(o1.f319033o));
        }
    }

    public abstract void c(ae2.a0 a0Var);

    public void d(ly3 ktvData) {
        kotlin.jvm.internal.o.g(ktvData, "ktvData");
    }

    public void e(ae2.a0 singState) {
        kotlin.jvm.internal.o.g(singState, "singState");
    }
}
