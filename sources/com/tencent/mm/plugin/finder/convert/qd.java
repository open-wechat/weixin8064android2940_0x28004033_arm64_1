package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class qd implements com.tencent.mm.plugin.finder.view.m9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ td f98638a;

    public qd(td tdVar) {
        this.f98638a = tdVar;
    }

    @Override // com.tencent.mm.plugin.finder.view.m9
    public int a() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.view.m9
    public ConstraintLayout.LayoutParams b() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.view.m9
    public boolean c() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.view.m9
    public void d(c75.s0 holder) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        Object tag = holder.l().getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type java.util.ArrayList<com.tencent.mm.plugin.finder.model.BaseFinderFeed>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tencent.mm.plugin.finder.model.BaseFinderFeed> }");
        ArrayList arrayList = (ArrayList) tag;
        td tdVar = this.f98638a;
        WeakReference weakReference = ((yx) tdVar.f98903e).C.f101783m;
        RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) holder.f20435i;
        ((yx) tdVar.f98903e).C.insertAll(arrayList, 1);
        Iterator it = ((yx) tdVar.f98903e).C.getDataListJustForAdapter().iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (baseFinderFeed.getItemId() == ((sf2.j5) it.next()).getItemId()) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        if (recyclerView != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullFoldedConvert$foldedController$1", "onItemClick", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/convert/FinderFeedFullFoldedConvert$foldedController$1", "onItemClick", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
        if (recyclerView != null) {
            recyclerView.postDelayed(new pd(tdVar), 1000L);
        }
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedid", ah0.v.t(baseFinderFeed.getItemId()));
        jSONObject.put(oa.b.INDEX, holder.getAdapterPosition() + 1);
        fk2.p5.e(fk2.p5.f230556a, al2VarJ3, "video_card_rec", 1, jSONObject, false, 16, null);
    }
}
