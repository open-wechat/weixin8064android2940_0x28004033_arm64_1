package mj2;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.uic.bf;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import d05.u;
import d05.z;
import java.util.List;
import kotlin.jvm.internal.o;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import oh5.n;
import pp2.f5;
import s65.a1;
import y42.l0;

/* loaded from: classes2.dex */
public final class g extends r {

    /* renamed from: e, reason: collision with root package name */
    public static final b f305610e = new b(null);

    @Override // c75.r
    public int e() {
        return R.layout.b7a;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        a item = (a) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        Context context = holder.f20431e;
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        int color = ((bf) zVar.a((AppCompatActivity) context).a(bf.class)).f116641p ? context.getResources().getColor(R.color.f35955ql) : context.getResources().getColor(R.color.f35954qk);
        TextView textView = (TextView) holder.n(R.id.jge);
        l0 l0Var = item.f305602d;
        textView.setText(l0Var.f429607a.getWording());
        textView.setTextColor(color);
        StringBuilder sb6 = new StringBuilder("type:");
        FinderJumpInfo finderJumpInfo = l0Var.f429607a;
        sb6.append(finderJumpInfo.getBusiness_type());
        sb6.append(", ext_info:");
        sb6.append(finderJumpInfo.getExt_info());
        m2.j("ProfileMenuConvert", sb6.toString(), null);
        gj0.c cVarA = new m1((ij0.e) ((n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).I).getValue()).a(new z3(f305610e.b(context, finderJumpInfo), f40.f119621e));
        cVarA.f247285d = new d(color);
        View viewN = holder.n(R.id.jgr);
        o.f(viewN, "getView(...)");
        ((gj0.b) cVarA).c((ImageView) viewN);
        holder.itemView.setOnClickListener(new e(holder, item));
        View itemView = holder.itemView;
        o.f(itemView, "itemView");
        a1.h(itemView, new f(holder, item));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
        Context context = holder.f20431e;
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        int color = ((bf) zVar.a((AppCompatActivity) context).a(bf.class)).f116641p ? context.getResources().getColor(R.color.f35955ql) : context.getResources().getColor(R.color.f35954qk);
        WeImageView weImageView = (WeImageView) holder.n(R.id.jgr);
        weImageView.setLayerPaint(null);
        weImageView.setIconColor(color);
    }
}
