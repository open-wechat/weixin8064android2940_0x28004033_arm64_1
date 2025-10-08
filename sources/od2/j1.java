package od2;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import qb2.ee;

/* loaded from: classes3.dex */
public final class j1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final tb2.e f318282d;

    /* renamed from: e, reason: collision with root package name */
    public final String f318283e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f318284f;

    /* renamed from: g, reason: collision with root package name */
    public ee f318285g;

    /* renamed from: h, reason: collision with root package name */
    public di5.q f318286h;

    public j1(tb2.e liveData) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f318282d = liveData;
        this.f318283e = "FinderLiveAnchorMusicEditAdapter";
        this.f318284f = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        int size = this.f318284f.size();
        md2.k4.f304092a.M2(this.f318283e, "getItemCount " + size);
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        h1 holder = (h1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f318284f.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        ee eeVar = (ee) obj;
        holder.f318213d.setChecked(eeVar.f334314d);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String str = eeVar.f334311a;
        TextView textView = holder.f318214e;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String strValueOf = String.valueOf(eeVar.f334312b);
        float textSize2 = textView.getTextSize();
        ((w90.e) xVar2).getClass();
        SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context2, strValueOf, textSize2);
        TextView textView2 = holder.f318216g;
        textView2.setText(spannableStringJ);
        x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
        Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String str2 = eeVar.f334318h;
        float textSize3 = textView.getTextSize();
        ((w90.e) xVar3).getClass();
        SpannableString spannableStringJ2 = com.tencent.mm.pluginsdk.ui.span.a0.j(context3, str2, textSize3);
        TextView textView3 = holder.f318217h;
        textView3.setText(spannableStringJ2);
        TextView textView4 = holder.f318218i;
        kotlin.jvm.internal.o.f(textView4, "<get-auditStatus>(...)");
        p1.a(textView4, eeVar);
        boolean zW4 = ((zd2.v0) this.f318282d.a(zd2.v0.class)).W4();
        WeImageView weImageView = holder.f318215f;
        if (zW4) {
            weImageView.setVisibility(8);
            if (eeVar.f334312b <= 0) {
                textView2.setText("-");
            }
            int i17 = eeVar.a() ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(textView2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongEditAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongEditAdapter$MusicEditViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(textView2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongEditAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongEditAdapter$MusicEditViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            CharSequence text = textView3.getText();
            if (text == null || text.length() == 0) {
                textView3.setVisibility(8);
            } else {
                textView3.setVisibility(0);
            }
        } else {
            textView2.setVisibility(8);
            kotlin.jvm.internal.o.f(weImageView, "<get-moveBtn>(...)");
            int i18 = eeVar.a() ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i18));
            Collections.reverse(arrayList2);
            ie0.a.d(weImageView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongEditAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongEditAdapter$MusicEditViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(weImageView, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongEditAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongEditAdapter$MusicEditViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView3.setVisibility(8);
        }
        textView.setAlpha(eeVar.a() ? 1.0f : 0.3f);
        holder.itemView.setOnClickListener(new i1(this, holder, i16, eeVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.an7, null);
        kotlin.jvm.internal.o.d(viewInflate);
        return new h1(this, viewInflate);
    }

    public final void v(ArrayList arrayList, String str) {
        if (md2.j4.f304079a.E()) {
            StringBuilder sb6 = new StringBuilder(str + "(MusicList):");
            if (arrayList != null) {
                int i16 = 0;
                for (Object obj : arrayList) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    sb6.append("[" + i16 + ',' + ((ee) obj) + ']');
                    i16 = i17;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f318283e, sb6.toString(), null);
        }
    }
}
