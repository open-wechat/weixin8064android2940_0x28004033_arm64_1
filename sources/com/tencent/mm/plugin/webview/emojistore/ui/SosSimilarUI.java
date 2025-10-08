package com.tencent.mm.plugin.webview.emojistore.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import bj4.d;
import bj4.j;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.a6;
import com.tencent.mm.feature.emoji.api.a7;
import com.tencent.mm.feature.emoji.api.y6;
import com.tencent.mm.feature.emoji.api.z6;
import com.tencent.mm.feature.emoji.sa;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pb;
import com.tencent.mm.view.TouchableLayout;
import dq.g;
import dq.z0;
import gq.l0;
import gq.m0;
import gq.y;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mh4.u1;
import nt0.kc;
import ph5.c0;
import ph5.d0;
import ql3.f;
import rg0.j1;
import ru1.m;
import sb0.a3;
import tb0.a1;
import vt4.a;
import wq4.af0;
import wq4.de5;
import wq4.ot5;
import wq4.x85;
import y80.e;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/emojistore/ui/SosSimilarUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lcom/tencent/mm/modelbase/u0;", "Lcom/tencent/mm/feature/emoji/api/y6;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SosSimilarUI extends MMSecDataActivity implements u0, y6 {

    /* renamed from: e, reason: collision with root package name */
    public final d f172014e = new d();

    /* renamed from: f, reason: collision with root package name */
    public final m0 f172015f;

    /* renamed from: g, reason: collision with root package name */
    public RecyclerView f172016g;

    /* renamed from: h, reason: collision with root package name */
    public int f172017h;

    /* renamed from: i, reason: collision with root package name */
    public long f172018i;

    public SosSimilarUI() {
        ((com.tencent.mm.feature.emoji.u0) ((a6) n0.c(a6.class))).getClass();
        this.f172015f = new a();
    }

    public final int L6() throws NoSuchFieldException, SecurityException {
        int iG = oj.g();
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        int i16 = (iG - (((int) ((108.0f * context.getResources().getDisplayMetrics().density) + 0.5f)) * 3)) / 8;
        m2.j("MicroMsg.WebSearch.SosSimilarUI", "recycler view padding :" + i16, null);
        if (i16 > 0) {
            return i16;
        }
        return 0;
    }

    public final void M6(IEmojiInfo emojiInfo, boolean z16) {
        o.g(emojiInfo, "emojiInfo");
        int i16 = z16 ? 1 : 2;
        f fVar = f.INSTANCE;
        d dVar = this.f172014e;
        Integer numValueOf = Integer.valueOf(dVar.c() ? 59 : 78);
        String str = dVar.f16535i;
        fVar.c(18742, numValueOf, str, str, str, Integer.valueOf(i16), emojiInfo.getMd5());
    }

    public final void N6() {
        String str;
        int i16 = this.f172017h;
        m0 m0Var = this.f172015f;
        if (i16 < ((a) m0Var).f386135i) {
            de5 de5Var = new de5();
            d dVar = this.f172014e;
            int i17 = 0;
            String str2 = "";
            if (dVar.c()) {
                for (Object obj : dVar.f16537n) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        c0.p();
                        throw null;
                    }
                    g gVar = (g) obj;
                    if (i17 > this.f172017h && i17 <= ((a) m0Var).f386135i - 2) {
                        str2 = str2 + gVar.f215331b.getMd5() + ';';
                    }
                    i17 = i18;
                }
                StringBuilder sb6 = new StringBuilder("logid=17368&sessionid=");
                sb6.append(dVar.f16535i);
                sb6.append("&searchid=");
                sb6.append(dVar.f16535i);
                sb6.append("&scene=59&md5=");
                SimilarEmojiQueryModel similarEmojiQueryModel = dVar.f16531e;
                sb6.append(similarEmojiQueryModel != null ? similarEmojiQueryModel.f182667e : null);
                sb6.append("&md5content=");
                sb6.append(str2);
                sb6.append("&pos=");
                sb6.append(this.f172017h + 2);
                sb6.append("&clienttimestamp=");
                sb6.append(System.currentTimeMillis());
                sb6.append("&tab=0&requestid=");
                sb6.append(dVar.f16535i);
                de5Var.f397325t = sb6.toString();
            } else {
                String str3 = "";
                for (Object obj2 : dVar.f16537n) {
                    int i19 = i17 + 1;
                    if (i17 < 0) {
                        c0.p();
                        throw null;
                    }
                    g gVar2 = (g) obj2;
                    if (i17 > this.f172017h && i17 <= ((a) m0Var).f386135i - 2) {
                        str3 = str3 + "256:" + gVar2.f215333d + ':' + kc.c() + ';';
                    }
                    i17 = i19;
                }
                StringBuilder sb7 = new StringBuilder("isexpose=1&searchid=");
                sb7.append(dVar.f16535i);
                sb7.append("&content=");
                sb7.append(str3);
                sb7.append("&query=");
                SimilarEmojiQueryModel similarEmojiQueryModel2 = dVar.f16531e;
                if (similarEmojiQueryModel2 != null && (str = similarEmojiQueryModel2.f182666d) != null) {
                    str2 = str;
                }
                sb7.append(str2);
                sb7.append("&ishomepage=0&&sessionid=");
                sb7.append(dVar.f16534h);
                sb7.append("&scene=78&logtype=1&requestid=");
                sb7.append(dVar.f16535i);
                sb7.append("&pageno=");
                sb7.append(dVar.f16533g);
                de5Var.f397325t = sb7.toString();
            }
            ((a3) ((a1) n0.c(a1.class))).getClass();
            j1.d().g(new u1(de5Var));
            this.f172017h = ((a) m0Var).f386135i;
            m2.j("MicroMsg.WebSearch.SosSimilarUI", de5Var.f397325t, null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        getWindow().getDecorView().setBackgroundColor(getResources().getColor(R.color.BW_93));
        Intent intent = getIntent();
        d dVar = this.f172014e;
        dVar.getClass();
        o.g(intent, "intent");
        j1.d().a(2999, dVar);
        j1.d().a(719, dVar);
        dVar.f16531e = (SimilarEmojiQueryModel) intent.getParcelableExtra("KEY_NET_PARAM");
        ot5 ot5Var = (ot5) ((e) ((z80.e) n0.c(z80.e.class))).sa(this, 1, 1, ot5.class);
        if (ot5Var != null) {
            String str = ot5Var.f406791d;
            if (str == null) {
                str = "";
            }
            dVar.f16534h = str;
            m2.j("MicroMsg.SimilarEmoji", "report sessionId=" + dVar.f16534h, null);
        }
        a7 a7Var = (a7) n0.c(a7.class);
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        pb pbVar = new pb(context, R.style.f49683fn);
        ((sa) a7Var).getClass();
        SosSimilarEmojiRecyclerView sosSimilarEmojiRecyclerView = new SosSimilarEmojiRecyclerView(pbVar);
        this.f172016g = sosSimilarEmojiRecyclerView;
        sosSimilarEmojiRecyclerView.setBackgroundColor(getResources().getColor(R.color.BW_93));
        ViewParent viewParent = this.f172016g;
        z6 z6Var = viewParent instanceof z6 ? (z6) viewParent : null;
        if (z6Var != null) {
            z6Var.setOnLoadingStateChangedListener(this);
        }
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        TouchableLayout touchableLayout = new TouchableLayout(this);
        RecyclerView recyclerView = this.f172016g;
        if (recyclerView != null) {
            recyclerView.setPadding(L6(), 0, L6(), 0);
        }
        touchableLayout.addView(this.f172016g, layoutParams);
        setContentView(touchableLayout, layoutParams);
        SimilarEmojiQueryModel similarEmojiQueryModel = dVar.f16531e;
        if (similarEmojiQueryModel == null || (string = similarEmojiQueryModel.f182666d) == null) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.jia);
            o.f(string, "getString(...)");
        }
        setMMTitle(string);
        setBackBtn(new bj4.e(this));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 3);
        gridLayoutManager.B = new bj4.f(this, gridLayoutManager);
        RecyclerView recyclerView2 = this.f172016g;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(gridLayoutManager);
        }
        RecyclerView recyclerView3 = this.f172016g;
        if (recyclerView3 != null) {
            recyclerView3.setItemViewCacheSize(0);
        }
        RecyclerView recyclerView4 = this.f172016g;
        m0 m0Var = this.f172015f;
        if (recyclerView4 != null) {
            o.e(m0Var, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.Adapter<*>");
            recyclerView4.setAdapter((c2) m0Var);
        }
        ((y) m0Var).f255293f = new j(this);
        a aVar = (a) m0Var;
        aVar.f386133g = false;
        IEmojiInfo iEmojiInfoA = dVar.a();
        if (iEmojiInfoA != null) {
            if (dVar.c()) {
                aVar.C(iEmojiInfoA);
            } else {
                aVar.F(iEmojiInfoA);
            }
            aVar.v(aVar.getItemCount(), new z0(105));
        }
        m0Var.notifyDataSetChanged();
        dVar.b(this);
        g0.INSTANCE.z(1257L, 3L);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        N6();
        super.onDestroy();
        d dVar = this.f172014e;
        dVar.f16530d = null;
        j1.n().f345592b.c(2999);
        j1.n().f345592b.s(2999, dVar);
        j1.n().f345592b.c(719);
        j1.d().s(719, dVar);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        ViewParent viewParent = this.f172016g;
        z6 z6Var = viewParent instanceof z6 ? (z6) viewParent : null;
        if (z6Var != null) {
            SimilarEmojiLoadMoreRecyclerView similarEmojiLoadMoreRecyclerView = (SimilarEmojiLoadMoreRecyclerView) z6Var;
            if (similarEmojiLoadMoreRecyclerView.f172013o2) {
                similarEmojiLoadMoreRecyclerView.f172013o2 = false;
            }
        }
        l0 l0Var = this.f172015f;
        d dVar = this.f172014e;
        if (i16 == 0 && i17 == 0 && dVar.f16537n.size() > 1) {
            y yVar = (y) l0Var;
            int itemCount = yVar.getItemCount();
            ((a) l0Var).f386133g = true;
            yVar.A(dVar.f16537n);
            if (itemCount - 2 <= 0) {
                l0Var.notifyDataSetChanged();
                return;
            }
            l0Var.notifyItemChanged(itemCount - 1);
        } else {
            m2.j("MicroMsg.WebSearch.SosSimilarUI", "onSceneEnd errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + ' ', null);
            ArrayList arrayList = new ArrayList();
            a aVar = (a) l0Var;
            aVar.getClass();
            ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                x85 x85Var = (x85) it.next();
                EmojiInfo emojiInfo = new EmojiInfo();
                af0 af0Var = x85Var.f414096d;
                String str2 = x85Var.f414097e;
                m.a(af0Var, emojiInfo);
                emojiInfo.f183372w2 = str2;
                int i18 = x85Var.f414098f;
                int i19 = i18 & 1;
                if (i19 == 0) {
                    emojiInfo.f183371v2 = 1;
                }
                if (i19 == 0 && (i18 & 16) == 0) {
                    emojiInfo.f183370u2 = 1;
                }
                emojiInfo.field_catalog = 65;
                emojiInfo.field_groupId = x85Var.f414096d.f394719m;
                arrayList2.add(new g(emojiInfo, 102, null, 0, 12, null));
            }
            aVar.A(arrayList2);
            IEmojiInfo iEmojiInfoA = dVar.a();
            if (iEmojiInfoA != null) {
                if (dVar.c()) {
                    aVar.C(iEmojiInfoA);
                } else {
                    aVar.F(iEmojiInfoA);
                }
            }
            aVar.v(aVar.getItemCount(), new z0(106));
            l0Var.notifyDataSetChanged();
        }
        N6();
    }
}
