package xf4;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public final class v0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f423189d;

    /* renamed from: e, reason: collision with root package name */
    public final List f423190e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f423189d = root;
        ArrayList arrayList = new ArrayList();
        this.f423190e = arrayList;
        View viewFindViewById = this.itemView.findViewById(R.id.qbz);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        arrayList.add(new u0(viewFindViewById));
        View viewFindViewById2 = this.itemView.findViewById(R.id.f43777qc0);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        arrayList.add(new u0(viewFindViewById2));
        View viewFindViewById3 = this.itemView.findViewById(R.id.f43778qc1);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        arrayList.add(new u0(viewFindViewById3));
        View viewFindViewById4 = this.itemView.findViewById(R.id.f43779qc2);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        arrayList.add(new u0(viewFindViewById4));
        View viewFindViewById5 = this.itemView.findViewById(R.id.f43780qc3);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        arrayList.add(new u0(viewFindViewById5));
        View viewFindViewById6 = this.itemView.findViewById(R.id.f43781qc4);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        arrayList.add(new u0(viewFindViewById6));
        View viewFindViewById7 = this.itemView.findViewById(R.id.f43782qc5);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        arrayList.add(new u0(viewFindViewById7));
    }
}
