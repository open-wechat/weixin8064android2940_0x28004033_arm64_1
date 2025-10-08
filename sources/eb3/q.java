package eb3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class q extends c2 {

    /* renamed from: d */
    public final /* synthetic */ w f220133d;

    public q(w wVar) {
        this.f220133d = wVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f220133d.f220140o.size() + 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        o holder = (o) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        w wVar = this.f220133d;
        xa3.b bVar = i16 == 0 ? null : (xa3.b) wVar.f220140o.get(i16 - 1);
        if (kotlin.jvm.internal.o.b(bVar != null ? bVar.f421871a : null, wVar.f220143r)) {
            View view = holder.f220128e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog$EffectsAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog$EffectViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog$EffectsAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog$EffectViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = holder.f220128e;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog$EffectsAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog$EffectViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog$EffectsAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog$EffectViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = holder.f220127d;
        MMAnimateView mMAnimateView = holder.f220129f;
        if (bVar != null) {
            mMAnimateView.setImageFilePath(bVar.f421873c);
            mMAnimateView.resume();
            String strF = k2.f(a3.f181960a);
            JSONObject jSONObject = bVar.f421872b;
            String strOptString = jSONObject.optString(strF);
            textView.setText((strOptString == null && (strOptString = jSONObject.optString("en")) == null) ? "" : strOptString);
        } else {
            mMAnimateView.setImageDrawable(mMAnimateView.getContext().getDrawable(R.raw.wu));
            textView.setText("");
        }
        holder.itemView.setOnClickListener(new p(wVar, bVar, this));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.c4v, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new o(viewInflate);
    }
}
