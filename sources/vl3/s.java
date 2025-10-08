package vl3;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import gf5.l20;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import pp2.f5;
import yq4.n0;
import yq4.o0;

/* loaded from: classes9.dex */
public final class s extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.p f384350e;

    public s(di5.p onClickRingtone) {
        kotlin.jvm.internal.o.g(onClickRingtone, "onClickRingtone");
        this.f384350e = onClickRingtone;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f45426dd5;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        yq4.f fVar;
        cm3.i iVarA;
        o0 o0Var;
        com.tencent.mm.protobuf.g gVar;
        g item = (g) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        item.getItemId();
        Objects.toString(list != null ? list.get(0) : null);
        n0 n0Var = item.f384325d;
        yq4.g gVar2 = n0Var.f438786f;
        if (gVar2 == null || (fVar = gVar2.f438729d) == null || (iVarA = xl3.d.a(fVar.f438718d)) == null || (o0Var = n0Var.f438791n) == null || (gVar = o0Var.f438794d) == null) {
            return;
        }
        l20 from = new l20().parseFrom(gVar.f181696a);
        long j16 = from.f241840i / 1000;
        String strB = from.b();
        String strB2 = strB == null || strB.length() == 0 ? iVarA.f25286k : from.b();
        ((CheckBox) holder.n(R.id.btf)).setChecked(item.f384329h);
        ((CheckBox) holder.n(R.id.btf)).setOnCheckedChangeListener(new q(item, this, holder, i16));
        boolean[] zArr = from.f241846r;
        holder.q(R.id.odf, zArr[3] ? from.f241837f : "");
        ImageView imageView = (ImageView) holder.n(R.id.cl7);
        if (imageView != null) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            b32.l lVar = b32.l.f11570a;
            kotlin.jvm.internal.o.d(strB2);
            lVar.e(strB2, imageView, iVarA.e());
        }
        holder.q(R.id.ptx, zArr[4] ? from.f241838g : "");
        long j17 = 60;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf((j16 % 3600) / j17), Long.valueOf(j16 % j17)}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        holder.q(R.id.f40744d55, str);
        holder.itemView.setOnClickListener(new r(item, holder, this, i16));
        n(holder);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final void n(s0 s0Var) {
        boolean zIsChecked = ((CheckBox) s0Var.n(R.id.btf)).isChecked();
        View view = s0Var.itemView;
        StringBuilder sb6 = new StringBuilder();
        sb6.append((Object) ((TextView) s0Var.n(R.id.odf)).getText());
        sb6.append(", ");
        sb6.append((Object) ((TextView) s0Var.n(R.id.ptx)).getText());
        sb6.append(", ");
        sb6.append((Object) ((TextView) s0Var.n(R.id.f40744d55)).getText());
        sb6.append(", ");
        sb6.append(s0Var.f20431e.getString(zIsChecked ? R.string.d_ : R.string.f45816db));
        view.setContentDescription(sb6.toString());
    }
}
