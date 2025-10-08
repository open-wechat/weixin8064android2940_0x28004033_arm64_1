package iy3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.LoadingMoreView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.ws;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pw3.x0;
import rg0.j1;
import wq4.q84;
import wq4.vk0;

/* loaded from: classes4.dex */
public class i extends c2 {

    /* renamed from: e, reason: collision with root package name */
    public final Context f275119e;

    /* renamed from: h, reason: collision with root package name */
    public final String f275122h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f275123i;

    /* renamed from: r, reason: collision with root package name */
    public final k f275129r;

    /* renamed from: t, reason: collision with root package name */
    public final b f275131t;

    /* renamed from: d, reason: collision with root package name */
    public final List f275118d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public String f275120f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f275121g = "";

    /* renamed from: m, reason: collision with root package name */
    public boolean f275124m = false;

    /* renamed from: n, reason: collision with root package name */
    public long f275125n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f275126o = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f275127p = false;

    /* renamed from: q, reason: collision with root package name */
    public String f275128q = "";

    /* renamed from: s, reason: collision with root package name */
    public l f275130s = null;

    public i(Context context, String str, b bVar) {
        this.f275119e = null;
        this.f275122h = "";
        this.f275123i = false;
        this.f275129r = null;
        this.f275131t = null;
        this.f275119e = context;
        this.f275131t = bVar;
        SnsMethodCalculate.markStartTimeMs("filterLan", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        String strN = k2.n(context.getSharedPreferences(a3.e(), 0), context);
        if (strN.equals("zh_CN") || strN.equals("en") || strN.equals("zh_TW")) {
            SnsMethodCalculate.markEndTimeMs("filterLan", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        } else {
            strN.equals("zh_HK");
            SnsMethodCalculate.markEndTimeMs("filterLan", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        }
        this.f275122h = str;
        j1.i();
        if (str.equals((String) j1.u().d().l(2, null))) {
            this.f275123i = true;
        }
        this.f275129r = new k(new a(this), str, this.f275123i);
        C(0L);
        m2.j("MicroMsg.SnsAlbumAdapter", "limitId=%s", this.f275121g);
        A(false);
    }

    public static /* synthetic */ List v(i iVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        List list = iVar.f275118d;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        return list;
    }

    public static /* synthetic */ Context w(i iVar) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        Context context = iVar.f275119e;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        return context;
    }

    public void A(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        m2.j("MicroMsg.SnsAlbumAdapter", "limitSeq " + this.f275121g, null);
        k kVar = this.f275129r;
        if (kVar != null) {
            String str = this.f275121g;
            boolean z17 = this.f275124m;
            kVar.getClass();
            SnsMethodCalculate.markStartTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapterHelper");
            m2.j("MicroMsg.SnsAlbumAdapterHelper", "limitSeq " + str, null);
            kVar.f275134e = str;
            kVar.f275135f = z17;
            kVar.a(z16);
            SnsMethodCalculate.markEndTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapterHelper");
        }
        SnsMethodCalculate.markEndTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
    }

    public final void C(long j16) {
        SnsMethodCalculate.markStartTimeMs("updateLimitSeq", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        d6 d6VarJc = l4.Jc();
        String str = this.f275122h;
        int iJ = d6VarJc.j(str);
        a2 a2VarIc = l4.ic();
        a2VarIc.getClass();
        SnsMethodCalculate.markStartTimeMs("getUserMinSeqByLimitForHistory", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        long jW2 = a2VarIc.W2(a2VarIc.I3(false, str, this.f275123i, false), j16, iJ, false);
        SnsMethodCalculate.markEndTimeMs("getUserMinSeqByLimitForHistory", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        String strS0 = x0.s0(jW2);
        if (this.f275120f.equals("")) {
            this.f275121g = strS0;
        } else {
            this.f275121g = strS0.compareTo(this.f275120f) < 0 ? strS0 : this.f275120f;
        }
        vk0 vk0VarY0 = l4.hc().R0(str).y0();
        long j17 = vk0VarY0.f412592e;
        if (j17 == 0) {
            m2.j("MicroMsg.SnsAlbumAdapter", "updateLimieSeq getListId=%s limit=%s minSeq=%s mRespMinSeq=%s mLimitSeq=%s faluts.Min=%s faluts.Max=%s", Long.valueOf(j16), Integer.valueOf(iJ), strS0, this.f275120f, this.f275121g, Long.valueOf(vk0VarY0.f412592e), Long.valueOf(vk0VarY0.f412591d));
            SnsMethodCalculate.markEndTimeMs("updateLimitSeq", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            return;
        }
        String strS02 = x0.s0(j17);
        if (this.f275121g.equals("")) {
            this.f275121g = strS02;
            m2.j("MicroMsg.SnsAlbumAdapter", "updateLimitSeq getListId=%s limit=%s minSeq=%s mRespMinSeq=%s mLimitSeq=%s faluts.Min=%s faluts.Max=%s", Long.valueOf(j16), Integer.valueOf(iJ), strS0, this.f275120f, this.f275121g, Long.valueOf(vk0VarY0.f412592e), Long.valueOf(vk0VarY0.f412591d));
            SnsMethodCalculate.markEndTimeMs("updateLimitSeq", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        } else {
            m2.j("MicroMsg.SnsAlbumAdapter", "updateLimieSeq getListId=%s limit=%s minSeq=%s mRespMinSeq=%s mLimitSeq=%s faluts.Min=%s faluts.Max=%s", Long.valueOf(j16), Integer.valueOf(iJ), strS0, this.f275120f, this.f275121g, Long.valueOf(vk0VarY0.f412592e), Long.valueOf(vk0VarY0.f412591d));
            if (strS02.compareTo(this.f275121g) <= 0) {
                strS02 = this.f275121g;
            }
            this.f275121g = strS02;
            SnsMethodCalculate.markEndTimeMs("updateLimitSeq", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        SnsMethodCalculate.markStartTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        int size = ((ArrayList) this.f275118d).size();
        SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        List list = this.f275118d;
        int i17 = "loading".equals(((c) ((ArrayList) list).get(i16)).f275104b) ? 1 : "my_timeline".equals(((c) ((ArrayList) list).get(i16)).f275104b) ? 2 : 0;
        SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        return i17;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        if (h3Var instanceof d) {
            d dVar = (d) h3Var;
            dVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumLoadingHolder");
            SnsMethodCalculate.markStartTimeMs("checkLoadingMoreView", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumLoadingHolder");
            SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            i iVar = dVar.f275106e;
            boolean z16 = iVar.f275127p;
            SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            LoadingMoreView loadingMoreView = dVar.f275105d;
            if (z16) {
                loadingMoreView.setVisibility(0);
                SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
                String str = iVar.f275128q;
                SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
                loadingMoreView.b(0, str);
            } else {
                loadingMoreView.setVisibility(0);
            }
            SnsMethodCalculate.markEndTimeMs("checkLoadingMoreView", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumLoadingHolder");
            SnsMethodCalculate.markEndTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumLoadingHolder");
        } else if (h3Var instanceof h) {
            h hVar = (h) h3Var;
            hVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumViewHolder");
            i iVar2 = hVar.f275117i;
            c cVar = (c) ((ArrayList) v(iVar2)).get(i16);
            c cVar2 = i16 > 1 ? (c) ((ArrayList) v(iVar2)).get(i16 - 1) : null;
            int head = ((SnsInfo) cVar.f275103a.get(0)).getHead();
            int head2 = cVar2 == null ? 0 : ((SnsInfo) cVar2.f275103a.get(0)).getHead();
            SnsMethodCalculate.markStartTimeMs("handleDateTv", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumViewHolder");
            int i17 = head / 10000;
            int i18 = head2 / 10000;
            TextView textView = hVar.f275113e;
            if ((head2 != 0 || i17 == ws.f()) && (head2 == 0 || i17 == i18)) {
                textView.setVisibility(8);
                ViewGroup.LayoutParams layoutParams = hVar.itemView.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = is4.a.f(textView.getContext(), R.dimen.f36380f);
                    hVar.itemView.setLayoutParams(marginLayoutParams);
                }
            } else {
                textView.setText(String.format(w(iVar2).getResources().getString(R.string.jh6), Integer.valueOf(i17)));
                textView.setVisibility(0);
                ViewGroup.LayoutParams layoutParams2 = hVar.itemView.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    if (head2 != 0) {
                        marginLayoutParams2.topMargin = is4.a.b(textView.getContext(), 70);
                    } else {
                        marginLayoutParams2.topMargin = is4.a.f(textView.getContext(), R.dimen.f36380f);
                    }
                    hVar.itemView.setLayoutParams(marginLayoutParams2);
                }
            }
            SnsMethodCalculate.markEndTimeMs("handleDateTv", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumViewHolder");
            String str2 = cVar.f275104b;
            SnsMethodCalculate.markStartTimeMs("handleTimeTv", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumViewHolder");
            boolean zContains = str2.contains("/");
            TextView textView2 = hVar.f275114f;
            if (zContains) {
                String[] strArrSplit = str2.split("/");
                if (strArrSplit.length > 1) {
                    textView2.setText(strArrSplit[1]);
                }
            } else {
                textView2.setText(str2);
            }
            SnsMethodCalculate.markEndTimeMs("handleTimeTv", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumViewHolder");
            SnsMethodCalculate.markStartTimeMs("handleGrid", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumViewHolder");
            GridLayoutManager gridLayoutManager = hVar.f275116h;
            RecyclerView recyclerView = hVar.f275115g;
            recyclerView.setLayoutManager(gridLayoutManager);
            p pVar = hVar.f275112d;
            recyclerView.setAdapter(pVar);
            List<SnsInfo> list = cVar.f275103a;
            pVar.getClass();
            SnsMethodCalculate.markStartTimeMs("updateItemsData", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
            ArrayList arrayList = (ArrayList) pVar.f275144d;
            arrayList.clear();
            for (SnsInfo snsInfo : list) {
                Iterator it = snsInfo.getTimeLine().ContentObj.f408750h.iterator();
                while (it.hasNext()) {
                    q84 q84Var = (q84) it.next();
                    e eVar = new e();
                    eVar.f275107a = snsInfo.localid;
                    eVar.f275108b = q84Var;
                    arrayList.add(eVar);
                }
            }
            pVar.notifyDataSetChanged();
            SnsMethodCalculate.markEndTimeMs("updateItemsData", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
            SnsMethodCalculate.markEndTimeMs("handleGrid", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumViewHolder");
            SnsMethodCalculate.markEndTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumViewHolder");
        } else if (h3Var instanceof g) {
            ((g) h3Var).getClass();
            SnsMethodCalculate.markStartTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumTimelineHolder");
            SnsMethodCalculate.markEndTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumTimelineHolder");
        }
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        h3 dVar = i16 == 1 ? new d(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cql, viewGroup, false)) : i16 == 2 ? new g(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cqn, viewGroup, false)) : new h(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cqk, viewGroup, false));
        SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void x() {
        /*
            r5 = this;
            java.lang.String r0 = "addSize"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            java.lang.String r3 = "MicroMsg.SnsAlbumAdapter"
            java.lang.String r4 = "i addSize "
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            java.util.List r2 = r5.f275118d
            r3 = r2
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r3 = r3.size()
            r4 = 1
            if (r3 <= r4) goto L42
            r3 = r2
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r3 = r3.size()
            int r3 = r3 + (-2)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.Object r2 = r2.get(r3)
            iy3.c r2 = (iy3.c) r2
            java.util.List r2 = r2.f275103a
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L42
            int r3 = r2.size()
            int r3 = r3 - r4
            java.lang.Object r2 = r2.get(r3)
            com.tencent.mm.plugin.sns.storage.SnsInfo r2 = (com.tencent.mm.plugin.sns.storage.SnsInfo) r2
            long r2 = r2.field_snsId
            goto L44
        L42:
            r2 = 0
        L44:
            r5.C(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: iy3.i.x():void");
    }

    public void y(String str) {
        SnsMethodCalculate.markStartTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        A(true);
        SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
    }
}
