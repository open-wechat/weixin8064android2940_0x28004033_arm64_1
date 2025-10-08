package g72;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import ld2.w1;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import wq4.tt3;

/* loaded from: classes9.dex */
public final class l extends c2 {

    /* renamed from: d */
    public final /* synthetic */ Context f236560d;

    /* renamed from: e */
    public final /* synthetic */ w f236561e;

    public l(Context context, w wVar) {
        this.f236560d = context;
        this.f236561e = wVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f236561e.R().size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        tt3 tt3Var;
        c holder = (c) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        w wVar = this.f236561e;
        Object obj = wVar.R().get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        b bVar = (b) obj;
        View view = holder.f236543e;
        int i17 = bVar.f236541b ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel$mReverberationAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel$ReverberationItemViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel$mReverberationAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/ktv/LiveKtvVoiceSettingPanel$ReverberationItemViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ae2.k kVar = bVar.f236540a;
        String str = kVar.f2657e;
        TextView textView = holder.f236545g;
        textView.setText(str);
        sj.a(textView);
        holder.itemView.setOnClickListener(new i(wVar, i16, this));
        ImageView imageView = holder.f236544f;
        imageView.setImageDrawable(null);
        Context context = this.f236560d;
        textView.setTextColor(context.getResources().getColor(R.color.FG_0));
        if (kVar != ae2.k.f2652o) {
            LinkedHashMap linkedHashMap = w1.f297839c;
            ArrayList arrayList2 = ae2.l.f2659a;
            switch (kVar.ordinal()) {
                case 1:
                    tt3Var = tt3.ReverbType_Studio;
                    break;
                case 2:
                    tt3Var = tt3.ReverbType_Church;
                    break;
                case 3:
                    tt3Var = tt3.ReverbType_Hall;
                    break;
                case 4:
                    tt3Var = tt3.ReverbType_Room;
                    break;
                case 5:
                    tt3Var = tt3.ReverbType_Origin;
                    break;
                case 6:
                    tt3Var = tt3.ReverbType_Deepmusic;
                    break;
                case 7:
                    tt3Var = tt3.ReverbType_Changjiang;
                    break;
                default:
                    tt3Var = tt3.ReverbType_None;
                    break;
            }
            ae2.b bVar2 = (ae2.b) linkedHashMap.get(Integer.valueOf(tt3Var.ordinal()));
            if (bVar2 != null) {
                p1 p1Var = p1.f319052a;
                gj0.c cVarB = p1Var.e().b(new z3(bVar2.f2583c, f40.f119622f), p1Var.h(o1.f319037s));
                k kVar2 = new k(holder, context);
                cVarB.getClass();
                cVarB.f247288g = kVar2;
                cVarB.c(imageView);
            }
        }
        int i18 = kVar.f2658f;
        if (i18 > 0) {
            imageView.setImageDrawable(context.getResources().getDrawable(i18));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f236560d).inflate(R.layout.drj, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new c(viewInflate);
    }
}
