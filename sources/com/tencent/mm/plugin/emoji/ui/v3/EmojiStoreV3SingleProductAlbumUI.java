package com.tencent.mm.plugin.emoji.ui.v3;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import c61.h;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import du1.n;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ku1.f;
import ku1.h0;
import ku1.i0;
import ku1.j0;
import ku1.k0;
import ku1.l0;
import ku1.m0;
import ku1.n0;
import ku1.o0;
import ku1.p0;
import mu1.a1;
import mu1.g0;
import mu1.w0;
import mu1.z0;
import ph5.d0;
import rd5.t0;
import rg0.j1;
import wq4.af0;
import wq4.b53;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3SingleProductAlbumUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "ku1/g0", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiStoreV3SingleProductAlbumUI extends MMActivity implements u0 {
    public static final /* synthetic */ int A = 0;

    /* renamed from: f */
    public EmojiStoreV3SingleProductRecyclerView f92940f;

    /* renamed from: g */
    public g0 f92941g;

    /* renamed from: h */
    public View f92942h;

    /* renamed from: s */
    public byte[] f92950s;

    /* renamed from: x */
    public boolean f92955x;

    /* renamed from: y */
    public boolean f92956y;

    /* renamed from: e */
    public final String f92939e = "MicroMsg.EmojiStoreV3SingleProductAlbumUI";

    /* renamed from: i */
    public String f92943i = "";

    /* renamed from: m */
    public String f92944m = "";

    /* renamed from: n */
    public String f92945n = "";

    /* renamed from: o */
    public String f92946o = "";

    /* renamed from: p */
    public int f92947p = 6;

    /* renamed from: q */
    public String f92948q = "";

    /* renamed from: r */
    public int f92949r = -1;

    /* renamed from: t */
    public ku1.g0 f92951t = ku1.g0.f294076d;

    /* renamed from: u */
    public boolean f92952u = true;

    /* renamed from: v */
    public int f92953v = -1;

    /* renamed from: w */
    public boolean f92954w = true;

    /* renamed from: z */
    public final int f92957z = 2002;

    public final void K6() {
        if (ku1.g0.f294076d == this.f92951t) {
            j1.n().f345592b.g(new n(5, 0, 0, null, this.f92949r, this.f92950s));
            this.f92951t = ku1.g0.f294078f;
        }
    }

    public final void L6(List list, boolean z16) {
        if (list == null || list.isEmpty()) {
            m2.j(this.f92939e, "updateAdapterData failed, data error", null);
            return;
        }
        g0 g0Var = this.f92941g;
        if (g0Var != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                af0 af0Var = (af0) it.next();
                a1 a1Var = new a1();
                a1Var.f306973a = af0Var;
                arrayList2.add(a1Var);
            }
            arrayList.addAll(arrayList2);
            List list2 = g0Var.f307008e;
            if (z16) {
                int itemCount = g0Var.getItemCount();
                list2.addAll(arrayList);
                g0Var.notifyItemRangeChanged(itemCount, arrayList.size());
            } else {
                list2.clear();
                list2.addAll(arrayList);
                g0Var.notifyDataSetChanged();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a8o;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j(this.f92939e, "handleIntent", null);
        this.f92949r = getIntent().getIntExtra("set_id", -1);
        String stringExtra = getIntent().getStringExtra("set_title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f92943i = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("set_desc");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f92944m = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("set_iconURL");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f92945n = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra("headurl");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f92946o = stringExtra4;
        String stringExtra5 = getIntent().getStringExtra("sns_object_data");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.f92948q = stringExtra5;
        if (!x8.K0(stringExtra5)) {
            this.f92949r = EmojiLogic.i(this.f92948q);
            String strJ = EmojiLogic.j(this.f92948q);
            o.f(strJ, "getEmojiPageTitle(...)");
            this.f92943i = strJ;
            String strG = EmojiLogic.g(this.f92948q);
            o.f(strG, "getEmojiPageIconUrl(...)");
            this.f92945n = strG;
            String strF = EmojiLogic.f(this.f92948q);
            o.f(strF, "getEmojiPageDesc(...)");
            this.f92944m = strF;
            this.f92946o = EmojiLogic.h(this.f92948q);
            this.f92947p = EmojiLogic.k(this.f92948q);
        }
        this.f92953v = getIntent().getIntExtra("entrance_scene", CdnLogic.kMediaTypeFavoriteBigFile);
        setMMTitle("");
        setBackBtn(new n0(this));
        setActionbarColor(a.d(getContext(), R.color.BW_100));
        if (!o.b(this.f92945n, "")) {
            addIconOptionMenu(0, R.raw.icons_outlined_share, new o0(this));
        }
        View viewFindViewById = findViewById(R.id.ilp);
        this.f92942h = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.color.BW_100);
        }
        this.f92940f = (EmojiStoreV3SingleProductRecyclerView) findViewById(R.id.mzg);
        z0 z0Var = new z0();
        int i16 = z0Var.f307097b;
        f fVar = new f((int) getResources().getDimension(R.dimen.cn), 0, !o.b(this.f92943i, "") ? 1 : 0, z0Var);
        EmojiStoreV3SingleProductRecyclerView emojiStoreV3SingleProductRecyclerView = this.f92940f;
        if (emojiStoreV3SingleProductRecyclerView != null) {
            emojiStoreV3SingleProductRecyclerView.setSizeResolver(z0Var);
        }
        EmojiStoreV3SingleProductRecyclerView emojiStoreV3SingleProductRecyclerView2 = this.f92940f;
        if (emojiStoreV3SingleProductRecyclerView2 != null) {
            emojiStoreV3SingleProductRecyclerView2.N(fVar);
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, i16);
        gridLayoutManager.B = new i0(this, gridLayoutManager);
        EmojiStoreV3SingleProductRecyclerView emojiStoreV3SingleProductRecyclerView3 = this.f92940f;
        if (emojiStoreV3SingleProductRecyclerView3 != null) {
            emojiStoreV3SingleProductRecyclerView3.setLayoutManager(gridLayoutManager);
        }
        g0 g0Var = new g0(this, new ArrayList());
        this.f92941g = g0Var;
        EmojiStoreV3SingleProductRecyclerView emojiStoreV3SingleProductRecyclerView4 = this.f92940f;
        if (emojiStoreV3SingleProductRecyclerView4 != null) {
            emojiStoreV3SingleProductRecyclerView4.setAdapter(g0Var);
        }
        g0 g0Var2 = this.f92941g;
        if (g0Var2 != null) {
            g0Var2.f307013m = i16;
        }
        if (g0Var2 != null) {
            g0Var2.f307011h = new j0(this);
        }
        if (g0Var2 != null) {
            g0Var2.f307012i = new k0(this);
        }
        if (g0Var2 != null) {
            g0Var2.f307010g = new l0(this);
        }
        if (g0Var2 != null) {
            g0Var2.f307017q = new m0(this);
        }
        View view = this.f92942h;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3SingleProductAlbumUI", "showLoadingUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3SingleProductAlbumUI", "showLoadingUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        EmojiStoreV3SingleProductRecyclerView emojiStoreV3SingleProductRecyclerView5 = this.f92940f;
        if (emojiStoreV3SingleProductRecyclerView5 != null) {
            emojiStoreV3SingleProductRecyclerView5.setVisibility(8);
        }
        K6();
        j1.n().f345592b.a(h.CTRL_INDEX, this);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12740, 4, "", "", 0, Integer.valueOf(this.f92953v), 29);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.n().f345592b.s(h.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f92955x = true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f92955x && !this.f92956y) {
            this.f92955x = false;
            g0 g0Var = this.f92941g;
            if (g0Var != null) {
                EmojiStoreV3SingleProductRecyclerView emojiStoreV3SingleProductRecyclerView = this.f92940f;
                g0Var.v(emojiStoreV3SingleProductRecyclerView != null ? emojiStoreV3SingleProductRecyclerView.getLayoutManager() : null);
            }
        }
        this.f92956y = false;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        List list;
        View view = this.f92942h;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3SingleProductAlbumUI", "showContentUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3SingleProductAlbumUI", "showContentUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        EmojiStoreV3SingleProductRecyclerView emojiStoreV3SingleProductRecyclerView = this.f92940f;
        if (emojiStoreV3SingleProductRecyclerView != null) {
            emojiStoreV3SingleProductRecyclerView.setVisibility(0);
        }
        Integer numValueOf = n1Var != null ? Integer.valueOf(n1Var.getType()) : null;
        m2.j(this.f92939e, "type:" + numValueOf + ", errType:" + i16 + ", errCode:" + i17, null);
        if (numValueOf != null && numValueOf.intValue() == 821) {
            g0 g0Var = this.f92941g;
            if ((g0Var != null && g0Var.getItemCount() == 0) && !o.b(this.f92943i, "")) {
                w0 w0Var = new w0();
                String str2 = this.f92944m;
                o.g(str2, "<set-?>");
                w0Var.f307102b = str2;
                String str3 = this.f92943i;
                o.g(str3, "<set-?>");
                w0Var.f307101a = str3;
                g0 g0Var2 = this.f92941g;
                if (g0Var2 != null && (list = g0Var2.f307008e) != null) {
                    list.add(0, w0Var);
                }
                g0 g0Var3 = this.f92941g;
                if (g0Var3 != null) {
                    g0Var3.notifyItemChanged(0);
                }
            }
            n nVar = n1Var instanceof n ? (n) n1Var : null;
            b53 b53VarK = nVar != null ? nVar.K() : null;
            LinkedList linkedList = b53VarK != null ? b53VarK.f395314d : null;
            g0 g0Var4 = this.f92941g;
            if (g0Var4 != null) {
                List list2 = g0Var4.f307008e;
                if ((!list2.isEmpty()) && ((mu1.n0) ph5.n0.g0(list2)).getType() == 8) {
                    g0Var4.notifyItemChanged(g0Var4.getItemCount() - 1, Boolean.TRUE);
                    g0Var4.notifyItemRemoved(g0Var4.getItemCount() - 1);
                    list2.remove(g0Var4.getItemCount() - 1);
                }
            }
            setBounceEnabled(true);
            if (i16 == 0 || i16 == 4) {
                if (linkedList != null) {
                    linkedList.size();
                }
                if (i17 == 0) {
                    this.f92951t = ku1.g0.f294077e;
                    L6(linkedList, true);
                } else if (i17 == 2) {
                    this.f92951t = ku1.g0.f294076d;
                    L6(linkedList, true);
                } else if (i17 != 3) {
                    co.a.makeText(getContext(), getString(R.string.c0f), 0).show();
                } else {
                    this.f92951t = ku1.g0.f294076d;
                    L6(linkedList, false);
                }
            } else {
                co.a.makeText(getContext(), getString(R.string.c0f), 0).show();
            }
            this.f92950s = nVar != null ? nVar.f216116h : null;
            if (this.f92954w) {
                this.f92954w = false;
                this.f92955x = false;
                rd5.u0 u0Var = t0.f344539d;
                h0 h0Var = new h0(this);
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                t0Var.z(h0Var, 500L, false);
            }
            if (this.f92952u) {
                if (this.f92951t != ku1.g0.f294077e) {
                    setBounceEnabled(false);
                    EmojiStoreV3SingleProductRecyclerView emojiStoreV3SingleProductRecyclerView2 = this.f92940f;
                    if (emojiStoreV3SingleProductRecyclerView2 != null) {
                        emojiStoreV3SingleProductRecyclerView2.post(new p0(this));
                    }
                    K6();
                }
                this.f92952u = false;
            }
        }
    }
}
