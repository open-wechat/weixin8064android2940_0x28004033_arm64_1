package bf;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class v1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f14998d;

    public v1(c2 c2Var) {
        this.f14998d = c2Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        c2 c2Var = this.f14998d;
        return c2.a(c2Var) ? c2Var.f14879f.f14868d.size() + c2Var.f14879f.f14867c.size() + 2 : c2Var.f14879f.f14867c.size() + c2Var.f14879f.f14868d.size() + 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        c2 c2Var = this.f14998d;
        if (i16 == 0 && c2.a(c2Var)) {
            return 1;
        }
        return (i16 == 0 || (c2.a(c2Var) && i16 == c2Var.f14879f.f14868d.size() + 1)) ? 2 : 3;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 viewHolder, int i16) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        int itemViewType = getItemViewType(i16);
        if (itemViewType == 1) {
            s1 s1Var = (s1) viewHolder;
            s1Var.f14984e.setVisibility(8);
            boolean zA = c2.a(this.f14998d);
            TextView textView = s1Var.f14983d;
            if (zA) {
                textView.setText("\u6700\u8fd1\u8fde\u63a5");
                return;
            } else {
                textView.setVisibility(8);
                return;
            }
        }
        if (itemViewType == 2) {
            s1 s1Var2 = (s1) viewHolder;
            s1Var2.f14983d.setText(c2.a(this.f14998d) ? w(R.string.f46311s8) : w(R.string.f46309s6));
            rd5.u0 u0Var = rd5.t0.f344539d;
            u1 u1Var = new u1(s1Var2, this.f14998d, this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(u1Var, 10000L, false);
            return;
        }
        if (itemViewType != 3) {
            return;
        }
        r1 r1Var = (r1) viewHolder;
        int i17 = i16 - 1;
        FrameLayout frameLayout = r1Var.f14977e;
        c2 c2Var = this.f14998d;
        frameLayout.setOnClickListener(new t1(c2Var, i17, this, i16));
        u81.i iVarV = v(i17);
        iVarV.toString();
        t21.h hVar = iVarV.f371349a;
        t21.c cVar = hVar.f360317a;
        kotlin.jvm.internal.o.d(cVar);
        String friendlyName = cVar.f360309g;
        kotlin.jvm.internal.o.f(friendlyName, "friendlyName");
        if (x8.K0(friendlyName)) {
            kotlin.jvm.internal.o.d(hVar.f360317a);
            kotlin.jvm.internal.o.f(null, "modeName");
            throw null;
        }
        r1Var.f14976d.setText(friendlyName);
        boolean z16 = c2Var.f14878e;
        TextView textView2 = r1Var.f14980h;
        ImageView imageView = r1Var.f14979g;
        ProgressBar progressBar = r1Var.f14978f;
        if (!z16) {
            progressBar.setVisibility(8);
            imageView.setVisibility(8);
            textView2.setVisibility(8);
            return;
        }
        boolean z17 = iVarV.f371352d;
        if (z17 && iVarV.f371350b && !iVarV.f371351c) {
            progressBar.setVisibility(0);
            textView2.setVisibility(8);
            imageView.setVisibility(8);
            return;
        }
        if (!z17 && iVarV.f371351c && iVarV.f371350b) {
            progressBar.setVisibility(8);
            textView2.setVisibility(8);
            imageView.setVisibility(0);
        } else if (!iVarV.f371351c && iVarV.f371350b) {
            progressBar.setVisibility(8);
            textView2.setVisibility(8);
            imageView.setVisibility(0);
        } else {
            if (iVarV.f371350b) {
                return;
            }
            progressBar.setVisibility(8);
            textView2.setVisibility(8);
            imageView.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        c2 c2Var = this.f14998d;
        if (i16 == 3) {
            View viewInflate = LayoutInflater.from(c2Var.f14881h).inflate(R.layout.bmj, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new r1(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(c2Var.f14881h).inflate(R.layout.bpm, parent, false);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new s1(this, viewInflate2);
    }

    public final u81.i v(int i16) {
        u81.i iVar;
        c2 c2Var = this.f14998d;
        if ((!c2Var.f14879f.f14868d.isEmpty()) && i16 <= c2Var.f14879f.f14868d.size()) {
            Object obj = c2Var.f14879f.f14868d.get(i16);
            kotlin.jvm.internal.o.d(obj);
            return (u81.i) obj;
        }
        if (!c2Var.f14879f.f14868d.isEmpty()) {
            iVar = (u81.i) c2Var.f14879f.f14867c.get((i16 - r0.f14868d.size()) - 1);
        } else {
            iVar = (u81.i) c2Var.f14879f.f14867c.get(i16);
        }
        kotlin.jvm.internal.o.d(iVar);
        return iVar;
    }

    public final String w(int i16) {
        Context context = this.f14998d.f14881h;
        if (context == null) {
            return "";
        }
        String string = context.getString(i16);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
