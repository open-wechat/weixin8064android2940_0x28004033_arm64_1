package p52;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.o;
import oe2.a4;
import oe2.l1;
import oe2.o1;
import oe2.p1;
import ph5.n0;
import wq4.q04;

/* loaded from: classes2.dex */
public class a extends r {
    @Override // c75.r
    public int e() {
        return R.layout.ajn;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }

    @Override // c75.r
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void h(s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) {
        q04 q04Var;
        q04 q04Var2;
        o.g(holder, "holder");
        o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.dzu);
        TextView textView = (TextView) holder.n(R.id.dzy);
        int iH = item.h();
        p1 p1Var = p1.f319052a;
        if (iH == 4) {
            textView.setVisibility(0);
            q04 q04Var3 = (q04) n0.X(item.getFeedObject().getMediaList());
            long integer = q04Var3 != null ? q04Var3.getInteger(3) : 0;
            String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(integer / 60), Long.valueOf(integer % 60)}, 2));
            o.f(str, "format(...)");
            textView.setText(str);
            if (!z16 && (q04Var2 = (q04) n0.X(item.getFeedObject().getMediaList())) != null) {
                if (x8.K0(q04Var2.getString(16))) {
                    l1 l1Var = new l1(q04Var2, f40.f119622f, null, null, 12, null);
                    fj0.d dVarE = p1Var.e();
                    o.d(imageView);
                    dVarE.c(l1Var, imageView, p1Var.h(o1.f319026e));
                } else {
                    a4 a4Var = new a4(q04Var2, f40.f119621e, null, 4, null);
                    fj0.d dVarE2 = p1Var.e();
                    o.d(imageView);
                    dVarE2.c(a4Var, imageView, p1Var.h(o1.f319026e));
                }
            }
        } else {
            textView.setVisibility(8);
            if (!z16 && (q04Var = (q04) n0.X(item.getFeedObject().getMediaList())) != null) {
                fj0.d dVarE3 = p1Var.e();
                l1 l1Var2 = new l1(q04Var, f40.f119622f, null, null, 12, null);
                o.d(imageView);
                dVarE3.c(l1Var2, imageView, p1Var.h(o1.f319026e));
            }
        }
        d dVar = d.f324422a;
        View itemView = holder.itemView;
        o.f(itemView, "itemView");
        dVar.a(itemView, item, true, false);
    }
}
