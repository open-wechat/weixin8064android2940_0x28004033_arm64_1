package com.tencent.mm.plugin.emoji.ui.v3;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.j0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.EmotionStateChangeEvent;
import com.tencent.mm.pluginsdk.model.f2;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.MMFragment;
import com.tencent.wxmm.v2helper;
import dl.u4;
import du1.v;
import ht4.i0;
import ht4.o0;
import ie0.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ku1.j;
import ku1.k;
import ku1.l;
import ku1.m;
import ku1.p;
import ku1.q;
import ku1.r;
import ku1.s;
import mu1.a0;
import mu1.b0;
import mu1.m0;
import mu1.n0;
import nt0.w1;
import oh5.g;
import oh5.h;
import oh5.n;
import pt1.i;
import rg0.j1;
import s70.e;
import s70.f;
import uu4.y;
import uu4.z;
import wq4.gg0;
import wq4.i15;
import wq4.xe3;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeBaseFragment;", "Lcom/tencent/mm/ui/MMFragment;", "Lmu1/a0;", "<init>", "()V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public abstract class EmojiStoreV3HomeBaseFragment extends MMFragment implements a0 {
    public static final /* synthetic */ int C = 0;
    public final EmojiStoreV3HomeBaseFragment$emotionStateChangeListener$1 A;
    public final q B;

    /* renamed from: n */
    public RecyclerView f92909n;

    /* renamed from: o */
    public ProgressDialog f92910o;

    /* renamed from: p */
    public b0 f92911p;

    /* renamed from: q */
    public View f92912q;

    /* renamed from: r */
    public View f92913r;

    /* renamed from: s */
    public boolean f92914s;

    /* renamed from: t */
    public boolean f92915t;

    /* renamed from: d */
    public final String f92902d = "MicroMsg.EmojiStoreV3HomeBaseFragment";

    /* renamed from: e */
    public final String f92903e = "product_id";

    /* renamed from: f */
    public final String f92904f = "progress";

    /* renamed from: g */
    public final String f92905g = "status";

    /* renamed from: h */
    public final int f92906h = 131075;

    /* renamed from: i */
    public final int f92907i = 131076;

    /* renamed from: m */
    public final int f92908m = 131077;

    /* renamed from: u */
    public String f92916u = "";

    /* renamed from: v */
    public boolean f92917v = true;

    /* renamed from: w */
    public final g f92918w = h.a(j.f294102d);

    /* renamed from: x */
    public final g f92919x = h.a(new k(this));

    /* renamed from: y */
    public final q3 f92920y = new r(this);

    /* renamed from: z */
    public final o0 f92921z = new s(this);

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeBaseFragment$emotionStateChangeListener$1] */
    public EmojiStoreV3HomeBaseFragment() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.A = new IListener<EmotionStateChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeBaseFragment$emotionStateChangeListener$1
            {
                this.__eventId = 449099204;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                EmotionStateChangeEvent event = (EmotionStateChangeEvent) iEvent;
                EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment = this.f92922d;
                o.g(event, "event");
                try {
                    u4 u4Var = event.f51454g;
                    EmojiStoreV3HomeBaseFragment.O(emojiStoreV3HomeBaseFragment, u4Var.f214206a, u4Var.f214207b, u4Var.f214208c, u4Var.f214209d);
                    return false;
                } catch (NullPointerException unused) {
                    m2.j(emojiStoreV3HomeBaseFragment.f92902d, "emotionStateChange callback failed, event null", null);
                    return false;
                }
            }
        };
        this.B = new q(this);
    }

    public static final void O(EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment, String str, int i16, int i17, String str2) {
        i iVar;
        gg0 gg0Var;
        i iVar2;
        gg0 gg0Var2;
        emojiStoreV3HomeBaseFragment.getClass();
        if (i16 == 6) {
            String str3 = str == null ? "" : str;
            Message messageObtain = Message.obtain();
            messageObtain.getData().putString(emojiStoreV3HomeBaseFragment.f92903e, str3);
            messageObtain.getData().putInt(emojiStoreV3HomeBaseFragment.f92904f, i17);
            messageObtain.what = emojiStoreV3HomeBaseFragment.f92906h;
            emojiStoreV3HomeBaseFragment.f92920y.sendMessage(messageObtain);
        } else {
            m2.j(emojiStoreV3HomeBaseFragment.f92902d, "product status:%d", Integer.valueOf(i16));
            emojiStoreV3HomeBaseFragment.Y(str == null ? "" : str, i16);
        }
        mu1.s sVarP = emojiStoreV3HomeBaseFragment.P();
        if (str == null) {
            str = "";
        }
        Integer num = (Integer) sVarP.f307060i.get(str);
        ArrayList arrayList = sVarP.f307058g;
        Object obj = null;
        if (num != null && num.intValue() < arrayList.size()) {
            Object obj2 = arrayList.get(num.intValue());
            m0 m0Var = obj2 instanceof m0 ? (m0) obj2 : null;
            if (m0Var != null && (iVar2 = m0Var.f307045a) != null && (gg0Var2 = iVar2.f330603b) != null) {
                obj = gg0Var2.f399871d;
            }
            o.b(obj, str);
            return;
        }
        m2.j(sVarP.f307057f, "updateEmotionItemCdn find pos failed by productId:" + str + ", updateEmotionItemCdn ergodic", null);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            n0 n0Var = (n0) next;
            m0 m0Var2 = n0Var instanceof m0 ? (m0) n0Var : null;
            if (o.b((m0Var2 == null || (iVar = m0Var2.f307045a) == null || (gg0Var = iVar.f330603b) == null) ? null : gg0Var.f399871d, str)) {
                obj = next;
                break;
            }
        }
        n0 n0Var2 = (n0) obj;
        if (n0Var2 == null || !(n0Var2 instanceof m0)) {
            return;
        }
    }

    public final mu1.s P() {
        return (mu1.s) ((n) this.f92918w).getValue();
    }

    public final ku1.i S() {
        return (ku1.i) ((n) this.f92919x).getValue();
    }

    public abstract int T();

    public final void U() {
        z zVar;
        xe3 xe3Var;
        i iVar;
        ku1.i iVarS = S();
        iVarS.f294087h = true;
        iVarS.f294090n = System.currentTimeMillis();
        i15 i15Var = new i15();
        long j16 = iVarS.f294090n;
        i15Var.f401252f = j16;
        iVarS.f294091o.f53304d = j16;
        m2.j("MicroMsg.EmojiStoreV3HomeBaseDataRepo", "initeData sessionid: " + i15Var.f401252f, null);
        thisActivity().getIntent().getIntExtra("preceding_scence", 5);
        String stringExtra = thisActivity().getIntent().getStringExtra("to_talker_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f92916u = stringExtra;
        S().getClass();
        ku1.i iVarS2 = S();
        iVarS2.getClass();
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4 r4VarF = r4.f();
        synchronized (r4VarF.f183736a) {
            zVar = r4VarF.f183742g;
        }
        i0 i0Var = zVar.f376160d;
        Cursor cursorK = i0Var != null ? i0Var.k("GetEmotionStoreRecListCache", null, "reqType=?", new String[]{String.valueOf(1)}, null, null, null, 2) : null;
        if (cursorK == null || !cursorK.moveToFirst()) {
            xe3Var = null;
        } else {
            y yVar = new y();
            yVar.convertFrom(cursorK);
            try {
                xe3Var = new xe3();
                xe3Var.parseFrom(yVar.field_cache);
            } catch (IOException e16) {
                boolean z16 = x8.f182599a;
                m2.e(zVar.f376161e, "exception:%s", c4.c(e16));
            }
        }
        if (cursorK != null) {
            cursorK.close();
        }
        com.tencent.mm.plugin.emoji.model.q qVar = new com.tencent.mm.plugin.emoji.model.q(xe3Var);
        boolean z17 = !ph5.n0.Q0(qVar.f92203a).isEmpty();
        j0 j0Var = iVarS2.f294092p;
        if (z17) {
            j0Var.setValue(Integer.valueOf(iVarS2.f294098v));
            iVarS2.f294089m = true;
            iVarS2.f294084e = qVar;
            iVarS2.f294092p.setValue(Integer.valueOf(iVarS2.f294093q));
            e onFinish = iVarS2.f294099w;
            o.g(onFinish, "onFinish");
            List<n0> listQ0 = ph5.n0.Q0(qVar.f92203a);
            if (w1.z() && !listQ0.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (n0 n0Var : listQ0) {
                    if (n0Var.getType() == 1) {
                        m0 m0Var = n0Var instanceof m0 ? (m0) n0Var : null;
                        if (m0Var != null && (iVar = m0Var.f307045a) != null) {
                            gg0 gg0Var = iVar.f330603b;
                            boolean zC = pt1.g.c(gg0Var);
                            boolean zA = pt1.g.a(gg0Var);
                            if (!zC && !zA) {
                                arrayList.add(gg0Var.f399871d);
                                qVar.b(gg0Var.f399871d).f183525c = 11;
                            }
                        }
                    }
                }
                Context context = a3.f181960a;
                if (arrayList.size() > 0 && !com.tencent.mm.sdk.platformtools.a0.c()) {
                    f fVar = (f) bv4.n0.c(f.class);
                    String[] strArr = (String[]) arrayList.toArray(new String[0]);
                    ((r70.e) fVar).getClass();
                    f2.a(context, strArr, onFinish);
                }
            }
        } else {
            j0Var.setValue(Integer.valueOf(iVarS2.f294097u));
        }
        ku1.i iVarS3 = S();
        iVarS3.getClass();
        m2.j("MicroMsg.EmojiStoreV3HomeBaseDataRepo", "[refreshNetSceneGetStoreRecList] request buffer is null.", null);
        iVarS3.f294085f = new v();
        iVarS3.a();
    }

    public abstract boolean V();

    public final void W() {
        View view = this.f92912q;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeBaseFragment", "showEmptyUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeBaseFragment", "showEmptyUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f92913r;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeBaseFragment", "showEmptyUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeBaseFragment", "showEmptyUIState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        RecyclerView recyclerView = this.f92909n;
        if (recyclerView == null) {
            return;
        }
        recyclerView.setVisibility(8);
    }

    public final void X(boolean z16) {
        boolean z17 = S().f294088i;
        String str = this.f92902d;
        if (z17) {
            m2.j(str, "startLoadRemoteEmoji isLoading", null);
            return;
        }
        ku1.i iVarS = S();
        iVarS.getClass();
        m2.j("MicroMsg.EmojiStoreV3HomeBaseDataRepo", "[refreshNetSceneGetStoreRecList] request buffer is null.", null);
        iVarS.f294085f = new v();
        S().a();
        m2.j(str, "[startLoadRemoteEmoji] doScene NetSceneGetEmotionStoreRecList", null);
    }

    public final void Y(String str, int i16) {
        Message messageObtain = Message.obtain();
        messageObtain.getData().putString(this.f92903e, str);
        messageObtain.getData().putInt(this.f92905g, i16);
        messageObtain.what = this.f92907i;
        this.f92920y.sendMessage(messageObtain);
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getForceOrientation() {
        return 1;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f92915t = true;
        View viewFindViewById = findViewById(R.id.dez);
        this.f92912q = viewFindViewById;
        boolean z16 = (viewFindViewById != null ? (TextView) viewFindViewById.findViewById(R.id.df9) : null) instanceof TextView;
        this.f92913r = findViewById(R.id.ilp);
        View viewFindViewById2 = findViewById(R.id.den);
        RecyclerView recyclerView = viewFindViewById2 instanceof RecyclerView ? (RecyclerView) viewFindViewById2 : null;
        this.f92909n = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        mu1.s sVarP = P();
        sVarP.getClass();
        q clickListener = this.B;
        o.g(clickListener, "clickListener");
        sVarP.f307059h = clickListener;
        P().f307063o = l.f294106d;
        P().f307065q = m.f294108d;
        P().f307064p = new ku1.n(this);
        RecyclerView recyclerView2 = this.f92909n;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(P());
        }
        S().f294092p.observe(this, new p(this));
        if (this.f92914s) {
            U();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 0) {
            if (i17 == -1) {
                com.tencent.mm.ui.widget.snackbar.j.b(is4.a.r(a3.f181960a, R.string.yc), null, thisActivity(), null, null);
                return;
            }
            return;
        }
        b0 b0Var = this.f92911p;
        if (b0Var == null) {
            m2.j(this.f92902d, "payOrDownloadComponent have no init.", null);
        } else if (b0Var != null) {
            b0Var.a(i16, i17, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        setRequestedOrientation(1);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRequestedOrientation(1);
        alive();
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().add(this.f92921z);
        p55.j bounceView = getBounceView();
        if (bounceView != null) {
            bounceView.setStart2EndBgColor(getResources().getColor(R.color.BW_93));
        }
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        setHasOptionsMenu(false);
        return viewOnCreateView;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dead();
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().remove(this.f92921z);
        ku1.i iVarS = S();
        iVarS.getClass();
        j1.n().f345592b.s(6910, iVarS);
        j1.n().f345592b.s(v2helper.EMethodSetNgStrength, iVarS);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        Map map;
        super.onResume();
        ku1.i iVarS = S();
        iVarS.getClass();
        j1.n().f345592b.a(6910, iVarS);
        ku1.i iVarS2 = S();
        iVarS2.getClass();
        j1.n().f345592b.a(v2helper.EMethodSetNgStrength, iVarS2);
        if (this.f92914s) {
            ArrayList arrayList = P().f307058g;
            if (!arrayList.isEmpty() && (map = ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).sa().f92210b) != null && !((HashMap) map).isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    n0 n0Var = (n0) it.next();
                    if (n0Var instanceof m0) {
                        m0 m0Var = (m0) n0Var;
                        i iVar = m0Var.f307045a;
                        gg0 gg0Var = iVar != null ? iVar.f330603b : null;
                        if (gg0Var != null) {
                            int iB = ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).sa().b(gg0Var.f399871d);
                            i iVar2 = m0Var.f307045a;
                            if (iVar2 != null) {
                                if (iB >= 0) {
                                    iVar2.c(6);
                                    iVar2.f330606e = iB;
                                }
                                if (iB < 0 && iVar2.f330607f == 6) {
                                    iVar2.c(3);
                                }
                            }
                        }
                    }
                }
            }
            r2 r2VarD = j1.u().d();
            Boolean bool = Boolean.FALSE;
            Object objL = r2VarD.l(208900, bool);
            o.e(objL, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) objL).booleanValue()) {
                m2.j(this.f92902d, "onResume needRefreshList", null);
                X(false);
                j1.u().d().w(208900, bool);
            }
            mu1.s sVarP = P();
            RecyclerView recyclerView = this.f92909n;
            sVarP.w(recyclerView != null ? recyclerView.getLayoutManager() : null);
        }
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // mu1.a0
    public void p() {
        X(false);
    }

    @Override // mu1.a0
    public void r(String str, String str2, String str3, String str4, String str5) {
        ku1.i iVarS = S();
        iVarS.getClass();
        iVarS.f294086g = new du1.l(str, str2, str3, null, str5);
        ku1.i iVarS2 = S();
        iVarS2.getClass();
        j1.n().f345592b.g(iVarS2.f294086g);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z16) {
        super.setUserVisibleHint(z16);
        this.f92914s = z16;
        if (!S().f294087h && this.f92915t) {
            U();
        }
        boolean z17 = this.f92914s;
        int i16 = this.f92908m;
        q3 q3Var = this.f92920y;
        if (!z17) {
            q3Var.removeMessages(i16);
            P().y(false);
        } else {
            q3Var.sendEmptyMessageDelayed(i16, 0L);
            mu1.s sVarP = P();
            RecyclerView recyclerView = this.f92909n;
            sVarP.w(recyclerView != null ? recyclerView.getLayoutManager() : null);
        }
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean supportNavigationSwipeBack() {
        return false;
    }
}
