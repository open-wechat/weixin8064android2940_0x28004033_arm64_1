package se2;

import android.view.View;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f354989a;

    /* renamed from: b, reason: collision with root package name */
    public final List f354990b;

    public a0(View root) {
        kotlin.jvm.internal.o.g(root, "root");
        this.f354989a = root;
        View viewFindViewById = root.findViewById(R.id.f41641q63);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = root.findViewById(R.id.f41642q64);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = root.findViewById(R.id.f41643q65);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = root.findViewById(R.id.q66);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = root.findViewById(R.id.q67);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f354990b = ph5.c0.i(viewFindViewById, viewFindViewById2, viewFindViewById3, viewFindViewById4, viewFindViewById5);
    }
}
