package ws1;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.search.DownloadSearchListView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class h extends c2 {

    /* renamed from: d */
    public final Context f416872d;

    /* renamed from: e */
    public final DownloadSearchListView f416873e;

    /* renamed from: f */
    public final ArrayList f416874f = new ArrayList();

    public h(Context context, DownloadSearchListView downloadSearchListView) {
        this.f416872d = context;
        this.f416873e = downloadSearchListView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f416874f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((l) this.f416874f.get(i16)).f416879a;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        g gVar = (g) h3Var;
        l lVar = (l) this.f416874f.get(i16);
        gVar.getClass();
        int i17 = lVar.f416879a;
        if (i17 == 1) {
            View view = gVar.f416855e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = gVar.f416856f;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = gVar.f416859i;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i17 == 2) {
            View view4 = gVar.f416855e;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = gVar.f416856f;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = gVar.f416859i;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            gVar.f416857g.setText(lVar.f416880b);
            gVar.f416858h.setTag(lVar);
            return;
        }
        if (i17 != 3) {
            return;
        }
        View view7 = gVar.f416855e;
        ArrayList arrayList7 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view8 = gVar.f416856f;
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(8);
        Collections.reverse(arrayList8);
        ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(view8, "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view9 = gVar.f416859i;
        ArrayList arrayList9 = new ArrayList();
        arrayList9.add(0);
        Collections.reverse(arrayList9);
        ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
        ie0.a.f(view9, "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/downloader_app/search/SearchData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        vu0.a.b().g(lVar.f416884f, gVar.f416860m);
        gVar.f416862o.setText(Html.fromHtml(lVar.f416883e));
        LinearLayout linearLayout = gVar.f416863p;
        linearLayout.removeAllViews();
        boolean zL0 = x8.L0(lVar.f416885g);
        h hVar = gVar.f416871x;
        if (!zL0) {
            for (int i18 = 0; i18 < ((LinkedList) lVar.f416885g).size() && i18 <= 2; i18++) {
                View viewInflate = LayoutInflater.from(hVar.f416872d).inflate(R.layout.cxm, (ViewGroup) null);
                ((TextView) viewInflate.findViewById(R.id.nwz)).setText((CharSequence) ((LinkedList) lVar.f416885g).get(i18));
                linearLayout.addView(viewInflate);
            }
        }
        long j16 = lVar.f416886h;
        gVar.f416864q.setText(j16 >= 1073741824 ? String.format("%.1fGB", Float.valueOf(((j16 / 1024.0f) / 1024.0f) / 1024.0f)) : j16 >= 1048576 ? String.format("%.1fMB", Float.valueOf((j16 / 1024.0f) / 1024.0f)) : String.format("%.2fMB", Float.valueOf((j16 / 1024.0f) / 1024.0f)));
        gVar.f416861n.setTag(lVar);
        int i19 = lVar.f416881c;
        if (i19 == 1) {
            gVar.h(R.string.bqh);
        } else if (i19 == 2) {
            gVar.h(R.string.gax);
        } else if (i19 == 3) {
            gVar.h(R.string.k3g);
        } else if (i19 == 4) {
            gVar.h(R.string.g1c);
        }
        gVar.f416865r.setText(hVar.f416872d.getResources().getString(R.string.t5) + lVar.f416889k);
        gVar.f416866s.setText(hVar.f416872d.getResources().getString(R.string.x3) + lVar.f416890l);
        gVar.f416867t.setText(Html.fromHtml(lVar.f416883e + " " + lVar.f416891m));
        gVar.f416868u.setOnClickListener(new d(gVar, lVar));
        gVar.f416869v.setOnClickListener(new e(gVar, lVar));
        gVar.f416870w.setOnClickListener(new f(gVar, lVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new g(this, LayoutInflater.from(this.f416872d).inflate(R.layout.ciw, viewGroup, false));
    }
}
