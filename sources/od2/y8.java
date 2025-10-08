package od2;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import java.util.LinkedList;
import qb2.ee;
import qb2.nc;

/* loaded from: classes3.dex */
public final class y8 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final tb2.e f318737d;

    /* renamed from: e, reason: collision with root package name */
    public final String f318738e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f318739f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f318740g;

    /* renamed from: h, reason: collision with root package name */
    public final int f318741h;

    /* renamed from: i, reason: collision with root package name */
    public di5.l f318742i;

    /* renamed from: m, reason: collision with root package name */
    public di5.l f318743m;

    /* renamed from: n, reason: collision with root package name */
    public int f318744n;

    public y8(tb2.e liveData) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f318737d = liveData;
        this.f318738e = "finder_live_sing_song_play.pag";
        LinkedList linkedList = new LinkedList();
        this.f318739f = linkedList;
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ze();
        this.f318740g = true;
        this.f318741h = 8;
        md2.j4.f304079a.P("FinderLiveAnchorSingSongListAdapter");
        linkedList.addAll(((zd2.e6) liveData.a(zd2.e6.class)).f443751f.b());
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318739f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((ee) this.f318739f.get(i16)).f334313c;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        w8 holder = (w8) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        LinkedList linkedList = this.f318739f;
        Object obj = linkedList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        ee eeVar = (ee) obj;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String str = eeVar.f334311a;
        TextView textView = holder.f318666f;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        long j16 = eeVar.f334312b;
        TextView textView2 = holder.f318668h;
        if (j16 > 0) {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            String strValueOf = String.valueOf(eeVar.f334312b);
            float textSize2 = textView2.getTextSize();
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, strValueOf, textSize2));
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        Bitmap bitmap = (Bitmap) nc.f334710v.get("15_white");
        if (bitmap != null) {
            holder.f318669i.setImageBitmap(bitmap);
        }
        x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
        Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String str2 = eeVar.f334318h;
        TextView textView3 = holder.f318667g;
        float textSize3 = textView3.getTextSize();
        ((w90.e) xVar3).getClass();
        textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context3, str2, textSize3));
        MMPAGView mMPAGView = holder.f318664d;
        kotlin.jvm.internal.o.f(mMPAGView, "<get-singSongIcon>(...)");
        int i17 = eeVar.f334313c;
        boolean z16 = this.f318740g;
        if (i17 != 4) {
            if (z16) {
                mMPAGView.n();
            }
            mMPAGView.setVisibility(8);
        } else if (z16) {
            mMPAGView.setVisibility(0);
            if (!mMPAGView.f()) {
                mMPAGView.g();
            }
        } else {
            mMPAGView.setVisibility(8);
        }
        int i18 = eeVar.f334313c;
        TextView textView4 = holder.f318665e;
        if (i18 != 2) {
            textView4.setText(String.valueOf((i16 + 1) - this.f318744n));
        }
        if (eeVar.f334313c == 4) {
            mMPAGView.setVisibility(0);
            textView4.setVisibility(8);
            textView.setTextColor(holder.itemView.getResources().getColor(R.color.f35342m));
            textView3.setTextColor(holder.itemView.getResources().getColor(R.color.Brand_Alpha_0_5));
        } else {
            mMPAGView.setVisibility(8);
            textView4.setVisibility(0);
            textView.setTextColor(holder.itemView.getResources().getColor(R.color.BW_100_Alpha_0_8));
            textView3.setTextColor(holder.itemView.getResources().getColor(R.color.f36052ta));
        }
        CharSequence text = textView3.getText();
        if (text == null || text.length() == 0) {
            textView3.setVisibility(8);
        } else {
            textView3.setVisibility(0);
        }
        holder.itemView.setOnClickListener(new x8(this, eeVar));
        int i19 = this.f318741h;
        ConstraintLayout constraintLayout = holder.f318670m;
        if (i16 < i19 || i16 != linkedList.size() - 1) {
            constraintLayout.setVisibility(8);
        } else {
            constraintLayout.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.b1h, null);
        kotlin.jvm.internal.o.d(viewInflate);
        return new w8(this, viewInflate);
    }
}
