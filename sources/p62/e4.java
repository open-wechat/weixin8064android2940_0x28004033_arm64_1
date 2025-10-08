package p62;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.List;
import wq4.ey1;

/* loaded from: classes2.dex */
public final class e4 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f324713d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f324714e;

    public e4(l8 l8Var, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f324714e = l8Var;
        this.f324713d = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        pb pbVar = pb.f325059a;
        return ((ArrayList) pb.f325061c).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        c4 holder = (c4) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        pb pbVar = pb.f325059a;
        List list = pb.f325061c;
        ArrayList arrayList = (ArrayList) list;
        ey1 ey1Var = arrayList.size() <= i16 ? (ey1) ph5.n0.X(list) : (ey1) arrayList.get(i16);
        if (ey1Var == null) {
            ey1Var = new ey1();
        }
        ImageView imageView = holder.f324672e;
        int integer = ey1Var.getInteger(1);
        l8 l8Var = this.f324714e;
        if (integer == 1) {
            b32.s1 s1Var = l8Var.f324934r1;
            if (s1Var != null) {
                if (!(s1Var.O0().length() > 0)) {
                    s1Var = null;
                }
                if (s1Var != null) {
                    bv4.m mVarC = bv4.n0.c(v52.d5.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    v52.d5.U7((v52.d5) mVarC, s1Var.getAvatarUrl(), imageView, null, 4, null);
                }
            }
        } else {
            ((gj0.b) new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).aa(ey1Var.getString(2), f40.f119622f))).c(imageView);
        }
        holder.f324672e.setOnClickListener(new d4(l8Var, ey1Var));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f324713d).inflate(R.layout.e57, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new c4(this, viewInflate);
    }
}
