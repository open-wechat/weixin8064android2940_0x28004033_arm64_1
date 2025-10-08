package ep1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nt0.w6;
import nt0.x7;
import r53.i3;

/* loaded from: classes10.dex */
public class c0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f222718d;

    /* renamed from: e, reason: collision with root package name */
    public List f222719e;

    /* renamed from: f, reason: collision with root package name */
    public final int f222720f;

    public c0(Context context, int i16) {
        this.f222718d = context;
        this.f222720f = i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f222719e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) throws Throwable {
        a0 a0Var = (a0) h3Var;
        List list = this.f222719e;
        if (list == null || i16 < 0 || i16 >= list.size()) {
            return;
        }
        b0 b0Var = (b0) this.f222719e.get(i16);
        Context context = this.f222718d;
        int iB = is4.a.b(context, 16);
        int iB2 = is4.a.b(context, 18);
        if (i16 == this.f222719e.size() - 1) {
            a0Var.f222639d.setPadding(iB, iB2, iB, iB2);
            a0Var.f222639d.setBackgroundResource(R.drawable.f38085pd);
        } else {
            a0Var.f222639d.setPadding(iB, iB2, iB, 0);
            a0Var.f222639d.setBackgroundResource(R.color.f35393an);
        }
        View view = a0Var.f222639d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/collect/model/CollectQrcodePayerMsgAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/collect/model/CollectQrcodePayerMsgAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/collect/model/CollectQrcodePayerMsgAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/collect/model/CollectQrcodePayerMsgAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i17 = this.f222720f;
        String string = "";
        CdnImageView cdnImageView = a0Var.f222641f;
        if (i17 == 2) {
            cdnImageView.setRoundCorner(true);
            cdnImageView.setRoundCornerRate(0.1f);
            cdnImageView.b(b0Var.f222764r, 0, 0, R.drawable.bhm);
        } else if (x8.K0(b0Var.f222753d)) {
            cdnImageView.setVisibility(8);
        } else {
            cdnImageView.setVisibility(0);
            rg0.j1.i();
            d3 d3VarF0 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().f0(b0Var.f222753d);
            if (d3VarF0 == null || ((int) d3VarF0.f61774x2) <= 0) {
                ((w6) x7.a()).a(b0Var.f222753d, "", new z(this, System.currentTimeMillis(), a0Var, b0Var));
            } else {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(cdnImageView, b0Var.f222753d);
            }
        }
        String strZ = b0Var.f222760n;
        if (x8.K0(strZ) && !x8.K0(b0Var.f222753d)) {
            strZ = com.tencent.mm.wallet_core.ui.r1.z(b0Var.f222753d);
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        TextView textView = a0Var.f222640e;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strZ, textSize));
        int i18 = b0Var.f222759m;
        if (i18 == 0) {
            string = context.getString(R.string.b_i);
        } else if (i18 == 1) {
            string = b0Var.f222675s ? com.tencent.mm.wallet_core.ui.r1.n(b0Var.f222755f, b0Var.f222756g) : context.getString(R.string.b_g);
        } else if (i18 == 2) {
            string = context.getString(R.string.b_f);
        }
        a0Var.f222642g.setText(string);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new a0(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f44761zk, viewGroup, false));
    }
}
