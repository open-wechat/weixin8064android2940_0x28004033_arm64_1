package p92;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b extends c2 {

    /* renamed from: d */
    public final /* synthetic */ e f325823d;

    public b(e eVar) {
        this.f325823d = eVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f325823d.f325832o.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        d holder = (d) h3Var;
        o.g(holder, "holder");
        e eVar = this.f325823d;
        Object obj = eVar.f325832o.get(i16);
        o.f(obj, "get(...)");
        c cVar = (c) obj;
        holder.f325826d.setText(cVar.f325824a);
        boolean z16 = cVar.f325825b;
        WeImageView weImageView = holder.f325827e;
        if (z16) {
            weImageView.setVisibility(0);
        } else {
            weImageView.setVisibility(8);
        }
        holder.itemView.setOnClickListener(new a(eVar, cVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup p06, int i16) {
        o.g(p06, "p0");
        e eVar = this.f325823d;
        View viewInflate = View.inflate(eVar.f111732d, R.layout.auh, null);
        o.f(viewInflate, "inflate(...)");
        return new d(eVar, viewInflate);
    }
}
