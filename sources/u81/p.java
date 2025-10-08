package u81;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import java.util.Timer;

/* loaded from: classes8.dex */
public final class p extends c2 {

    /* renamed from: d */
    public final /* synthetic */ w f371397d;

    public p(w wVar) {
        this.f371397d = wVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        w wVar = this.f371397d;
        return w.a(wVar) ? wVar.f371416e.f371373e.size() + wVar.f371416e.f371372d.size() + 2 : wVar.f371416e.f371372d.size() + wVar.f371416e.f371373e.size() + 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        w wVar = this.f371397d;
        if (i16 == 0 && w.a(wVar)) {
            return 1;
        }
        return (i16 == 0 || (w.a(wVar) && i16 == wVar.f371416e.f371373e.size() + 1)) ? 2 : 3;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 viewHolder, int i16) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        int itemViewType = getItemViewType(i16);
        w wVar = this.f371397d;
        if (itemViewType == 1) {
            l lVar = (l) viewHolder;
            lVar.f371380e.setVisibility(8);
            boolean zA = w.a(wVar);
            TextView textView = lVar.f371379d;
            if (zA) {
                textView.setText("\u6700\u8fd1\u8fde\u63a5");
                return;
            } else {
                textView.setVisibility(8);
                return;
            }
        }
        if (itemViewType == 2) {
            l lVar2 = (l) viewHolder;
            lVar2.f371379d.setText(w.a(wVar) ? w(R.string.s8) : w(R.string.s6));
            new Timer("progressBarHolder", false).schedule(new n(lVar2, wVar, this), 10000L, Database.DictDefaultMatchValue);
            return;
        }
        if (itemViewType != 3) {
            return;
        }
        k kVar = (k) viewHolder;
        int i17 = i16 - 1;
        kVar.f371362e.setOnClickListener(new m(wVar, i17, this, i16));
        i iVarV = v(i17);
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
        kVar.f371361d.setText(friendlyName);
        boolean z16 = wVar.f371417f;
        TextView textView2 = kVar.f371365h;
        ImageView imageView = kVar.f371364g;
        ProgressBar progressBar = kVar.f371363f;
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
        } else if (!iVarV.f371351c && iVarV.f371350b && !z17) {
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
        w wVar = this.f371397d;
        if (i16 == 3) {
            View viewInflate = LayoutInflater.from(wVar.f371419h).inflate(R.layout.bmj, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new k(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(wVar.f371419h).inflate(R.layout.bpm, parent, false);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new l(this, viewInflate2);
    }

    public final i v(int i16) {
        i iVar;
        w wVar = this.f371397d;
        if ((!wVar.f371416e.f371373e.isEmpty()) && i16 <= wVar.f371416e.f371373e.size()) {
            Object obj = wVar.f371416e.f371373e.get(i16);
            kotlin.jvm.internal.o.d(obj);
            return (i) obj;
        }
        if (!wVar.f371416e.f371373e.isEmpty()) {
            iVar = (i) wVar.f371416e.f371372d.get((i16 - r0.f371373e.size()) - 1);
        } else {
            iVar = (i) wVar.f371416e.f371372d.get(i16);
        }
        kotlin.jvm.internal.o.d(iVar);
        return iVar;
    }

    public final String w(int i16) {
        Context context = this.f371397d.f371419h;
        if (context == null) {
            return "";
        }
        String string = context.getString(i16);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
