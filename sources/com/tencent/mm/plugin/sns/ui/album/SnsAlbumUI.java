package com.tencent.mm.plugin.sns.ui.album;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.sns.data.SnsCmdList;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.oj;
import cw3.i0;
import cw3.z;
import iy3.b;
import iy3.c;
import iy3.e;
import iy3.h;
import iy3.i;
import iy3.p;
import iy3.r;
import iy3.s;
import iy3.t;
import iy3.u;
import iy3.v;
import iy3.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.w1;
import rg0.j1;

/* loaded from: classes4.dex */
public class SnsAlbumUI extends MMFragment implements i0, b {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f158017r = 0;

    /* renamed from: d, reason: collision with root package name */
    public RecyclerView f158018d = null;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f158019e = null;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f158020f = null;

    /* renamed from: g, reason: collision with root package name */
    public i f158021g = null;

    /* renamed from: h, reason: collision with root package name */
    public String f158022h = null;

    /* renamed from: i, reason: collision with root package name */
    public String f158023i = null;

    /* renamed from: m, reason: collision with root package name */
    public int f158024m = 0;

    /* renamed from: n, reason: collision with root package name */
    public boolean f158025n = false;

    /* renamed from: o, reason: collision with root package name */
    public d6 f158026o = null;

    /* renamed from: p, reason: collision with root package name */
    public int f158027p = 0;

    /* renamed from: q, reason: collision with root package name */
    public final Runnable f158028q = new r(this);

    public static /* synthetic */ String O(SnsAlbumUI snsAlbumUI) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        String str = snsAlbumUI.f158023i;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        return str;
    }

    @Override // cw3.i0
    public void Q2(String str, boolean z16, int i16, z zVar) {
        SnsMethodCalculate.markStartTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        l4.sd().removeCallbacks(this.f158028q);
        if (this.f158022h.equals(this.f158023i) && zVar.g() != 0) {
            j1.i();
            j1.u().d().x(y2.USERINFO_SNS_RECENT_LIMITED_ID_LONG_SYNC, Long.valueOf(zVar.g()));
            i iVar = this.f158021g;
            long jG = zVar.g();
            iVar.getClass();
            SnsMethodCalculate.markStartTimeMs("setRecentLimitedID", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            if (0 != iVar.f275125n) {
                SnsMethodCalculate.markEndTimeMs("setRecentLimitedID", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            } else {
                iVar.f275125n = jG;
                SnsMethodCalculate.markEndTimeMs("setRecentLimitedID", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            }
        }
        if (zVar.i()) {
            i iVar2 = this.f158021g;
            String strO = zVar.o();
            iVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("onIsAll", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            iVar2.f275127p = true;
            iVar2.f275128q = strO;
            SnsMethodCalculate.markEndTimeMs("onIsAll", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            if (this.f158021g.getItemCount() > 0) {
                this.f158021g.notifyItemChanged(r10.getItemCount() - 1);
            }
        } else {
            i iVar3 = this.f158021g;
            if (iVar3 != null) {
                boolean zS = zVar.s();
                SnsMethodCalculate.markStartTimeMs("setPrivacy", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
                iVar3.f275124m = zS;
                SnsMethodCalculate.markEndTimeMs("setPrivacy", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
                i iVar4 = this.f158021g;
                iVar4.getClass();
                SnsMethodCalculate.markStartTimeMs("setRespMinSeq", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
                iVar4.f275120f = str;
                SnsMethodCalculate.markEndTimeMs("setRespMinSeq", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
                this.f158021g.x();
                this.f158021g.y("");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
    }

    @Override // cw3.i0
    public void W5(int i16, int i17, String str, n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
    }

    @Override // cw3.i0
    public void X3(String str, String str2, boolean z16, int i16, z zVar, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onOtherAddSize", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        SnsMethodCalculate.markEndTimeMs("onOtherAddSize", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void dealContentView(View view) {
        SnsMethodCalculate.markStartTimeMs("dealContentView", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        super.dealContentView(view);
        SnsMethodCalculate.markStartTimeMs("initViews", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        this.f158026o = l4.Jc();
        this.f158024m = getActivity().getIntent().getIntExtra("sns_source", 0);
        this.f158023i = getActivity().getIntent().getStringExtra("sns_userName");
        this.f158022h = w1.s();
        i iVar = new i(getContext(), this.f158023i, this);
        this.f158021g = iVar;
        t tVar = new t(this);
        SnsMethodCalculate.markStartTimeMs("setOnGridItemClickListener", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        iVar.f275130s = tVar;
        SnsMethodCalculate.markEndTimeMs("setOnGridItemClickListener", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
        this.f158019e = (LinearLayout) view.findViewById(R.id.f39639r7);
        this.f158020f = (LinearLayout) view.findViewById(R.id.f39638r6);
        this.f158018d = (RecyclerView) view.findViewById(R.id.f39641r9);
        this.f158020f.setOnClickListener(new u(this));
        this.f158018d.setAdapter(this.f158021g);
        this.f158018d.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f158018d.f(new v(this));
        this.f158018d.postDelayed(new w(this), 500L);
        SnsMethodCalculate.markEndTimeMs("initViews", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        SnsMethodCalculate.markEndTimeMs("dealContentView", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        return R.layout.cqo;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i16, int i17, Intent intent) {
        List list;
        ArrayList arrayList;
        int i18;
        SnsAlbumUI snsAlbumUI = this;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        super.onActivityResult(i16, i17, intent);
        if (i16 == 8 && intent != null && intent.getParcelableExtra("sns_cmd_list") != null && (intent.getParcelableExtra("sns_cmd_list") instanceof SnsCmdList)) {
            Iterator it = ((SnsCmdList) intent.getParcelableExtra("sns_cmd_list")).c().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                i iVar = snsAlbumUI.f158021g;
                RecyclerView recyclerView = snsAlbumUI.f158018d;
                iVar.getClass();
                SnsMethodCalculate.markStartTimeMs("notifyDeleteByLocalId", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
                SnsMethodCalculate.markStartTimeMs("findAdapterPositionByLocalId", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
                int i19 = 0;
                while (true) {
                    list = iVar.f275118d;
                    if (i19 >= list.size()) {
                        SnsMethodCalculate.markEndTimeMs("findAdapterPositionByLocalId", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
                        i19 = -1;
                        break;
                    }
                    Iterator it5 = ((c) list.get(i19)).f275103a.iterator();
                    while (it5.hasNext()) {
                        if (iIntValue == ((SnsInfo) it5.next()).localid) {
                            SnsMethodCalculate.markEndTimeMs("findAdapterPositionByLocalId", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
                            break;
                        }
                    }
                    i19++;
                }
                if (i19 != -1) {
                    h3 h3VarO0 = recyclerView.o0(i19);
                    if (h3VarO0 instanceof h) {
                        int i26 = h.f275111m;
                        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumViewHolder");
                        p pVar = ((h) h3VarO0).f275112d;
                        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$SnsAlbumViewHolder");
                        pVar.getClass();
                        SnsMethodCalculate.markStartTimeMs("notifyDeleteByLocalId", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
                        int i27 = 1;
                        int i28 = -1;
                        int i29 = 0;
                        while (true) {
                            arrayList = (ArrayList) pVar.f275144d;
                            if (i29 >= arrayList.size()) {
                                break;
                            }
                            if (((e) arrayList.get(i29)).f275107a == iIntValue) {
                                if (i28 == -1) {
                                    i28 = i29;
                                } else {
                                    i27++;
                                }
                            }
                            i29++;
                        }
                        if (i28 != -1) {
                            for (int i36 = 0; i36 < i27; i36++) {
                                arrayList.remove(i28);
                            }
                            int size = arrayList.size();
                            pVar.notifyItemRangeRemoved(i28, i27);
                            i18 = size;
                        } else {
                            i18 = 0;
                        }
                        SnsMethodCalculate.markEndTimeMs("notifyDeleteByLocalId", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumItemAdapter");
                        if (i18 <= 0) {
                            list.remove(i19);
                            iVar.notifyItemRemoved(i19);
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("notifyDeleteByLocalId", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
                snsAlbumUI = this;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        oj.r0(getActivity());
        super.onCreate(bundle);
        SnsMethodCalculate.markStartTimeMs("initActionBar", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        setMMTitle(R.string.f45956hg);
        setBackBtn(new s(this));
        SnsMethodCalculate.markEndTimeMs("initActionBar", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        d6 d6Var;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        super.onDestroy();
        this.f158025n = true;
        l4.Jc().b(this.f158023i);
        l4.sd().removeCallbacks(this.f158028q);
        j1.i();
        if (j1.b().m() && (d6Var = this.f158026o) != null) {
            d6Var.c(this, 10);
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onViewCreated", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        super.onViewCreated(view, bundle);
        SnsMethodCalculate.markEndTimeMs("onViewCreated", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean supportNavigationSwipeBack() {
        SnsMethodCalculate.markStartTimeMs("supportNavigationSwipeBack", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        SnsMethodCalculate.markEndTimeMs("supportNavigationSwipeBack", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00cc  */
    @Override // cw3.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void w2(java.lang.String r24, boolean r25, int r26, cw3.z r27) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI.w2(java.lang.String, boolean, int, cw3.z):void");
    }
}
