package com.tencent.mm.plugin.emoji.ui.v2;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.EmotionStateChangeEvent;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.emoji.model.t0;
import com.tencent.mm.plugin.emoji.ui.v3.banner.EmojiStoreV3BannerView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.base.MMPullDownView;
import com.tencent.wxmm.v2helper;
import dl.u4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import rg0.j1;
import tw4.e1;
import tw4.j5;
import tw4.k5;
import tw4.l5;
import wq4.gg0;
import wq4.i15;
import wq4.rf0;
import wq4.v53;

/* loaded from: classes10.dex */
public abstract class EmojiStoreV2BaseFragment extends MMFragment implements ot1.q, AdapterView.OnItemClickListener, AbsListView.OnScrollListener, l5, k5, j5, u0, com.tencent.mm.plugin.emoji.model.s0, t0, s70.e, ht4.o0 {
    public du1.l A;
    public byte[] B;
    public int C;
    public boolean D;
    public long F;
    public com.tencent.mm.plugin.emoji.model.u0 L;

    /* renamed from: d */
    public com.tencent.mm.ui.j f92721d;

    /* renamed from: e */
    public androidx.appcompat.app.b f92722e;

    /* renamed from: f */
    public ProgressDialog f92723f;

    /* renamed from: g */
    public View f92724g;

    /* renamed from: h */
    public EmojiStoreV3BannerView f92725h;

    /* renamed from: i */
    public lu1.b f92726i;

    /* renamed from: m */
    public mu1.b f92727m;

    /* renamed from: o */
    public EmojiStoreV2HotBarView f92729o;

    /* renamed from: p */
    public MMPullDownView f92730p;

    /* renamed from: q */
    public ListView f92731q;

    /* renamed from: r */
    public View f92732r;

    /* renamed from: s */
    public View f92733s;

    /* renamed from: t */
    public TextView f92734t;

    /* renamed from: u */
    public pt1.b f92735u;

    /* renamed from: w */
    public com.tencent.mm.plugin.emoji.model.v f92737w;

    /* renamed from: z */
    public du1.t f92740z;

    /* renamed from: n */
    public Boolean f92728n = Boolean.TRUE;

    /* renamed from: v */
    public int f92736v = -1;

    /* renamed from: x */
    public LinkedList f92738x = new LinkedList();

    /* renamed from: y */
    public LinkedList f92739y = new LinkedList();
    public boolean E = false;
    public final EmoticonStoreActionStruct G = EmojiLogic.b();
    public String H = "";
    public boolean I = false;

    /* renamed from: J */
    public boolean f92720J = false;
    public boolean K = false;
    public final q3 M = new b(this);
    public final IListener N = new IListener<EmotionStateChangeEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment.2
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 449099204;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            pt1.f fVar;
            EmotionStateChangeEvent emotionStateChangeEvent = (EmotionStateChangeEvent) iEvent;
            if (emotionStateChangeEvent == null) {
                return false;
            }
            u4 u4Var = emotionStateChangeEvent.f51454g;
            String str = u4Var.f214206a;
            int i16 = u4Var.f214207b;
            int i17 = u4Var.f214208c;
            EmojiStoreV2BaseFragment emojiStoreV2BaseFragment = EmojiStoreV2BaseFragment.this;
            pt1.b bVar = emojiStoreV2BaseFragment.f92735u;
            if (bVar == null || (fVar = bVar.f330588e) == null) {
                return false;
            }
            q3 q3Var = emojiStoreV2BaseFragment.M;
            if (i16 == 6) {
                Message messageObtain = Message.obtain();
                messageObtain.getData().putString("product_id", str);
                messageObtain.getData().putInt("progress", i17);
                messageObtain.what = 131075;
                if (q3Var != null) {
                    q3Var.sendMessage(messageObtain);
                }
            } else {
                m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "product status:%d", Integer.valueOf(i16));
                Message messageObtain2 = Message.obtain();
                messageObtain2.getData().putString("product_id", str);
                messageObtain2.getData().putInt("status", i16);
                messageObtain2.what = 131076;
                if (q3Var != null) {
                    q3Var.sendMessage(messageObtain2);
                }
            }
            fVar.g(str);
            return false;
        }
    };
    public final MenuItem.OnMenuItemClickListener P = new c(this);

    /* renamed from: com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment$2 */
    public class AnonymousClass2 extends IListener<EmotionStateChangeEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 449099204;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            pt1.f fVar;
            EmotionStateChangeEvent emotionStateChangeEvent = (EmotionStateChangeEvent) iEvent;
            if (emotionStateChangeEvent == null) {
                return false;
            }
            u4 u4Var = emotionStateChangeEvent.f51454g;
            String str = u4Var.f214206a;
            int i16 = u4Var.f214207b;
            int i17 = u4Var.f214208c;
            EmojiStoreV2BaseFragment emojiStoreV2BaseFragment = EmojiStoreV2BaseFragment.this;
            pt1.b bVar = emojiStoreV2BaseFragment.f92735u;
            if (bVar == null || (fVar = bVar.f330588e) == null) {
                return false;
            }
            q3 q3Var = emojiStoreV2BaseFragment.M;
            if (i16 == 6) {
                Message messageObtain = Message.obtain();
                messageObtain.getData().putString("product_id", str);
                messageObtain.getData().putInt("progress", i17);
                messageObtain.what = 131075;
                if (q3Var != null) {
                    q3Var.sendMessage(messageObtain);
                }
            } else {
                m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "product status:%d", Integer.valueOf(i16));
                Message messageObtain2 = Message.obtain();
                messageObtain2.getData().putString("product_id", str);
                messageObtain2.getData().putInt("status", i16);
                messageObtain2.what = 131076;
                if (q3Var != null) {
                    q3Var.sendMessage(messageObtain2);
                }
            }
            fVar.g(str);
            return false;
        }
    }

    @Override // tw4.l5
    public boolean A6() {
        m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "[onBottomLoadData] startLoadRemoteEmoji.", null);
        b0(true, false);
        return true;
    }

    @Override // tw4.k5
    public boolean E0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.emoji.model.t0
    public void J0(boolean z16) {
        this.B = null;
        this.f92736v = -1;
        b0(z16, false);
    }

    public void O(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    public void P(int i16, int i17, n1 n1Var) {
        this.D = false;
        View view = this.f92732r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "dealNetGetEmotionList", "(IILcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "dealNetGetEmotionList", "(IILcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!(i16 == 0 || i16 == 4)) {
            if (this.E) {
                return;
            }
            View view2 = this.f92733s;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "dealNetGetEmotionListErr", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "dealNetGetEmotionListErr", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f92730p.setVisibility(8);
            this.f92734t.setText(R.string.wu);
            return;
        }
        View view3 = this.f92733s;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "dealNetGetEmotionList", "(IILcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "dealNetGetEmotionList", "(IILcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f92730p.setVisibility(0);
        du1.t tVar = (du1.t) n1Var;
        com.tencent.mm.plugin.emoji.model.v vVarL = du1.t.L(tVar.M());
        this.B = tVar.f216148p;
        if (i17 == 0) {
            v53 v53VarM = tVar.M();
            c0(this.f92736v, vVarL, false);
            if (v53VarM != null) {
                v53VarM.f412268y = 0L;
            }
            if (this.f92736v == -1) {
                j1.e().j(new h(this, v53VarM));
            }
            this.f92736v = 0;
            return;
        }
        if (i17 == 2) {
            v53 v53VarM2 = tVar.M();
            c0(this.f92736v, vVarL, false);
            pt1.c.b(this.f92735u.f330588e, this);
            if (v53VarM2 != null) {
                v53VarM2.f412268y = 0L;
            }
            if (this.f92736v == -1) {
                j1.e().j(new h(this, v53VarM2));
            }
            this.f92736v = 2;
            return;
        }
        if (i17 == 3) {
            c0(this.f92736v, vVarL, false);
            this.f92736v = 1;
            return;
        }
        View view4 = this.f92733s;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "dealNetGetEmotionListUnKnow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "dealNetGetEmotionListUnKnow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f92730p.setVisibility(8);
        this.f92734t.setText(R.string.byu);
    }

    public abstract int S();

    public final void T(pt1.i iVar, int i16) {
        int i17;
        int i18;
        if (iVar == null) {
            m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "item is null.", null);
            return;
        }
        boolean zG = this.f92735u.g(i16);
        boolean z16 = false;
        if (iVar.f330602a == pt1.h.cellset) {
            rf0 rf0Var = iVar.f330605d;
            if (rf0Var == null) {
                m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "banner set is null. do nothing", null);
                return;
            } else {
                cu1.m.a(getContext(), rf0Var, false);
                return;
            }
        }
        gg0 gg0Var = iVar.f330603b;
        if (gg0Var == null) {
            m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "summary is null. do nothing", null);
            return;
        }
        if (V() && com.tencent.mm.plugin.emoji.model.o.a().f92196d) {
            z16 = true;
        }
        String strValueOf = String.valueOf(i16 + 1);
        EmoticonStoreActionStruct emoticonStoreActionStruct = this.G;
        emoticonStoreActionStruct.p(strValueOf);
        emoticonStoreActionStruct.u(gg0Var.f399871d);
        emoticonStoreActionStruct.q(z16 ? gg0Var.f399890z : gg0Var.f399888x);
        emoticonStoreActionStruct.f53306f = 3;
        emoticonStoreActionStruct.r(String.valueOf(EmojiLogic.l(gg0Var.D)));
        emoticonStoreActionStruct.t(String.valueOf(EmojiLogic.n(gg0Var.D)));
        emoticonStoreActionStruct.s(EmojiLogic.m(gg0Var.D));
        emoticonStoreActionStruct.v(iVar.f330612k);
        emoticonStoreActionStruct.k();
        if (V()) {
            if (i16 >= 0 && i16 < this.f92735u.f()) {
                i18 = 3;
            } else if (i16 < this.f92735u.f() || i16 >= this.f92735u.k() + this.f92735u.f()) {
                i18 = 1;
            } else {
                i17 = 19;
            }
            cu1.m.d(getContext(), gg0Var, false, i18, iVar.f330607f, iVar.f330606e, thisActivity().getIntent().getStringExtra("to_talker_name"), 5, this.G, zG, this.H);
        }
        i17 = 2;
        i18 = i17;
        cu1.m.d(getContext(), gg0Var, false, i18, iVar.f330607f, iVar.f330606e, thisActivity().getIntent().getStringExtra("to_talker_name"), 5, this.G, zG, this.H);
    }

    public void U() {
        v53 v53Var;
        int i16;
        int i17;
        this.f92720J = true;
        this.F = System.currentTimeMillis();
        i15 i15Var = new i15();
        long j16 = this.F;
        i15Var.f401252f = j16;
        this.G.f53304d = j16;
        m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "initeData: %s", Long.valueOf(j16));
        try {
            this.B = i15Var.toByteArray();
        } catch (IOException e16) {
            m2.n("MicroMsg.emoji.EmojiStoreV2BaseFragment", e16, "", new Object[0]);
        }
        com.tencent.mm.plugin.emoji.model.u0 u0Var = new com.tencent.mm.plugin.emoji.model.u0();
        this.L = u0Var;
        u0Var.f92214d = thisActivity();
        com.tencent.mm.plugin.emoji.model.u0 u0Var2 = this.L;
        u0Var2.f92215e = this;
        u0Var2.f92211a = this.f92735u;
        if (V()) {
            this.L.f92216f = 1;
        } else {
            this.L.f92216f = 2;
        }
        this.L.f92217g = this;
        this.C = thisActivity().getIntent().getIntExtra("preceding_scence", 5);
        S();
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        Cursor cursorK = r4.f().e().f376157d.k("GetEmotionListCache", null, "reqType=?", new String[]{String.valueOf(S())}, null, null, null, 2);
        if (cursorK == null || !cursorK.moveToFirst()) {
            v53Var = null;
        } else {
            uu4.w wVar = new uu4.w(cursorK);
            try {
                v53Var = new v53();
                v53Var.parseFrom(wVar.field_cache);
            } catch (IOException e17) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.emoji.Storage", "exception:%s", c4.c(e17));
            }
        }
        if (cursorK != null) {
            cursorK.close();
        }
        if (v53Var != null) {
            v53Var.f412268y = 0L;
        }
        com.tencent.mm.plugin.emoji.model.v vVarL = du1.t.L(v53Var);
        S();
        if (vVarL != null && vVarL.f92224b.size() > 0) {
            this.E = true;
            View view = this.f92733s;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "loadCache", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "loadCache", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f92730p.setVisibility(0);
            c0(this.f92736v, vVarL, true);
            if (v53Var != null) {
                LinkedList linkedList = v53Var.f412263t;
                size = linkedList != null ? linkedList.size() : 0;
                int i18 = v53Var.f412260q;
                i17 = v53Var.f412261r;
                int i19 = size;
                size = i18;
                i16 = i19;
            } else {
                i16 = 0;
                i17 = 0;
            }
            m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "load cache hotcount:%d type:%d", Integer.valueOf(size), Integer.valueOf(S()));
            if (this.f92735u != null && V()) {
                this.f92735u.p(size + i16);
                this.f92735u.q(i17);
            }
            pt1.c.b(this.f92735u.f330588e, this);
        }
        X(this.B);
        j1.n().f345592b.g(this.f92740z);
    }

    public abstract boolean V();

    public abstract pt1.b W();

    public void X(byte[] bArr) {
        int iS = S();
        int i16 = this.C;
        if (bArr != null) {
            m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "[refreshNetSceneGetEmotionList] request buffer %s", bArr.toString());
            this.f92740z = new du1.t(iS, bArr, i16, false);
        } else {
            m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "[refreshNetSceneGetEmotionList] request buffer is null.", null);
            this.f92740z = new du1.t(iS, i16);
        }
    }

    public void Y() {
    }

    public void Z(String str) {
        if (isFinishing()) {
            m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "[showLoadingDialog] acitivity is finished.", null);
        } else {
            this.f92723f = e1.P(thisActivity(), getString(R.string.yv), str, true, true, new i(this));
        }
    }

    public void b0(boolean z16, boolean z17) {
        if (this.D) {
            m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "isLoading", null);
            return;
        }
        this.D = true;
        if (z16) {
            View view = this.f92732r;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "startLoadRemoteEmoji", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "startLoadRemoteEmoji", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        X(this.B);
        j1.n().f345592b.g(this.f92740z);
        m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "[startLoadRemoteEmoji] doScene GetEmotionListNetScene", null);
        if (z16 || z17) {
            return;
        }
        Z(getString(R.string.zq));
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c0(int r6, com.tencent.mm.plugin.emoji.model.v r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment.c0(int, com.tencent.mm.plugin.emoji.model.v, boolean):void");
    }

    @Override // s70.e
    public void e3(ArrayList arrayList) {
        if (this.f92735u == null) {
            return;
        }
        q3 q3Var = this.M;
        if (q3Var != null) {
            q3Var.sendEmptyMessageDelayed(131074, 50L);
        }
        pt1.c.a(arrayList, this.f92735u.f330588e);
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.emoji.model.s0
    public void m0(ot1.c cVar) {
        if (cVar.f() == 9) {
            Z(getString(R.string.z4));
        }
        com.tencent.mm.plugin.emoji.model.u0 u0Var = this.L;
        u0Var.f92221k = this.G;
        u0Var.f92222l = V() && com.tencent.mm.plugin.emoji.model.o.a().f92196d;
        if (V()) {
            int i16 = cVar.f322228d;
            if (i16 >= 0 && i16 < this.f92735u.f()) {
                this.L.f92216f = 3;
            } else if (cVar.f322228d < this.f92735u.f() || cVar.f322228d >= this.f92735u.k() + this.f92735u.f()) {
                this.L.f92216f = 1;
            } else {
                this.L.f92216f = 19;
            }
        } else {
            this.L.f92216f = 2;
        }
        this.L.c(cVar);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.K = true;
        pt1.b bVarW = W();
        this.f92735u = bVarW;
        bVarW.f330589f = this;
        View viewFindViewById = findViewById(R.id.dez);
        this.f92733s = viewFindViewById;
        this.f92734t = (TextView) viewFindViewById.findViewById(R.id.df9);
        View viewInflate = getActivityLayoutInflater().inflate(R.layout.a7p, (ViewGroup) null);
        this.f92732r = viewInflate;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "initMoreBottom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "initMoreBottom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iA = s65.x.a(getContext(), 12.0f);
        lu1.e eVar = new lu1.e(false, false, false, 0L, 0, 0, 0, 127, null);
        eVar.f300594c = true;
        eVar.f300597f = iA;
        eVar.f300592a = true;
        eVar.f300598g = iA;
        eVar.f300595d = 5000L;
        int iA2 = s65.x.a(getContext(), 19.04f);
        int iA3 = s65.x.a(getContext(), 24.0f);
        int iA4 = s65.x.a(getContext(), 176.0f);
        View viewInflate2 = ad.b(getContext()).inflate(R.layout.a8a, (ViewGroup) null, false);
        this.f92724g = viewInflate2;
        viewInflate2.setBackgroundResource(R.color.BW_93);
        this.f92725h = (EmojiStoreV3BannerView) this.f92724g.findViewById(R.id.de9);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, iA4);
        layoutParams.setMargins(0, iA2, 0, iA3);
        this.f92725h.setLayoutParams(layoutParams);
        Context context = this.f92725h.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        lu1.b bVar = new lu1.b(context, new LinkedList());
        this.f92726i = bVar;
        this.f92725h.b(eVar, bVar);
        this.f92727m = new mu1.b();
        ListView listView = (ListView) findViewById(android.R.id.list);
        this.f92731q = listView;
        listView.addHeaderView(this.f92724g);
        if (!V()) {
            EmojiStoreV2HotBarView emojiStoreV2HotBarView = new EmojiStoreV2HotBarView(getContext());
            this.f92729o = emojiStoreV2HotBarView;
            emojiStoreV2HotBarView.setDesignerEmojiViewVisibility(8);
            this.f92729o.setDesignerCatalogViewPadding(false);
            this.f92731q.addHeaderView(this.f92729o);
        }
        this.f92731q.addFooterView(this.f92732r);
        this.f92731q.setAdapter((ListAdapter) this.f92735u);
        if (V()) {
            this.f92731q.setOnItemClickListener(this);
        } else {
            ((ot1.s) this.f92735u).f322298r = this;
        }
        this.f92731q.setOnScrollListener(this);
        this.f92731q.setLongClickable(false);
        this.f92731q.setOnTouchListener(new f(this));
        this.f92735u.getClass();
        MMPullDownView mMPullDownView = (MMPullDownView) findViewById(R.id.ill);
        this.f92730p = mMPullDownView;
        if (mMPullDownView != null) {
            mMPullDownView.setTopViewVisible(false);
            this.f92730p.setAtTopCallBack(this);
            this.f92730p.setOnBottomLoadDataListener(this);
            this.f92730p.setAtBottomCallBack(this);
            this.f92730p.setBottomViewVisible(false);
            this.f92730p.setIsBottomShowAll(false);
            this.f92730p.setIsReturnSuperDispatchWhenCancel(true);
        }
        if (this.I) {
            U();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.plugin.emoji.model.u0 u0Var = this.L;
        if (u0Var != null) {
            u0Var.b(i16, i17, intent);
        } else {
            m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "mPayOrDownloadComponent have no init.", null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        EmojiStoreV3BannerView emojiStoreV3BannerView = this.f92725h;
        if (emojiStoreV3BannerView != null) {
            emojiStoreV3BannerView.requestLayout();
        }
        setRequestedOrientation(1);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRequestedOrientation(1);
        if (!EmojiLogic.a()) {
            this.f92722e = y45.g0.N(((AppCompatActivity) thisActivity()).getSupportActionBar());
            View viewInflate = ad.b(getContext()).inflate(R.layout.ba, (ViewGroup) null);
            this.f92721d = new com.tencent.mm.ui.j(viewInflate);
            viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f92722e.I(new ColorDrawable(getResources().getColor(android.R.color.transparent)));
            this.f92722e.F(false);
            this.f92722e.B(false);
            this.f92722e.E(false);
            this.f92722e.D(true);
            this.f92722e.y(viewInflate);
            this.f92722e.L();
            if (EmojiLogic.u().booleanValue()) {
                this.f92721d.f(R.string.byw);
            } else {
                this.f92721d.f(R.string.byb);
            }
            this.f92721d.c(new d(this));
            showOptionMenu(true);
            addIconOptionMenu(0, R.raw.actionbar_setting_icon, new e(this));
        }
        this.N.alive();
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().add(this);
        if (getBounceView() != null) {
            getBounceView().setStart2EndBgColor(getResources().getColor(R.color.BW_93));
        }
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        setHasOptionsMenu(false);
        return viewOnCreateView;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        pt1.b bVar = this.f92735u;
        if (bVar != null) {
            bVar.a();
            this.f92735u = null;
        }
        this.N.dead();
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().remove(this);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        int headerViewsCount = i16 - this.f92731q.getHeaderViewsCount();
        if (headerViewsCount < 0 || headerViewsCount >= this.f92735u.getCount()) {
            ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        pt1.i item = this.f92735u.getItem(headerViewsCount);
        T(item, headerViewsCount);
        if (V() && this.f92735u.k() > 0 && headerViewsCount >= this.f92735u.f() && headerViewsCount < this.f92735u.f() + this.f92735u.k() && item.f330603b != null) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            gg0 gg0Var = item.f330603b;
            g0Var.c(13223, 1, gg0Var.f399871d, gg0Var.f399873f, 1, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        q3 q3Var;
        if (TextUtils.isEmpty(str) || !str.equals("delete_group") || (q3Var = this.M) == null) {
            return;
        }
        q3Var.sendEmptyMessageDelayed(131074, 50L);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        j1.n().f345592b.s(411, this);
        j1.n().f345592b.s(v2helper.EMethodSetNgStrength, this);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        pt1.f fVar;
        super.onResume();
        j1.n().f345592b.a(411, this);
        j1.n().f345592b.a(v2helper.EMethodSetNgStrength, this);
        if (this.I) {
            pt1.b bVar = this.f92735u;
            if (bVar != null && (fVar = bVar.f330588e) != null) {
                fVar.d();
                this.f92735u.m();
            }
            r2 r2VarD = j1.u().d();
            Boolean bool = Boolean.FALSE;
            if (((Boolean) r2VarD.l(208900, bool)).booleanValue()) {
                J0(false);
                j1.u().d().w(208900, bool);
            }
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        int size;
        int i18;
        int i19;
        m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "onSceneEnd errType:%d,errCode:%d,errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        ProgressDialog progressDialog = this.f92723f;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f92723f.dismiss();
        }
        int type = n1Var.getType();
        if (type != 411) {
            m2.s("MicroMsg.emoji.EmojiStoreV2BaseFragment", "unknow scene type.", null);
            return;
        }
        if (n1Var instanceof du1.t) {
            du1.t tVar = (du1.t) n1Var;
            int iS = S();
            int i26 = tVar.f216141f;
            if (i26 == iS) {
                if (tVar.M() != null) {
                    if (this.f92735u.c() > 0 || !V()) {
                        size = 0;
                    } else {
                        size = tVar.M().f412263t == null ? 0 : tVar.M().f412263t.size();
                        this.f92735u.o(size);
                    }
                    i18 = tVar.M().f412260q;
                    i19 = tVar.M().f412261r;
                } else {
                    size = 0;
                    i18 = 0;
                    i19 = 0;
                }
                m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "onSceneEnd setSize:%d hotcount:%d recentHotCount:%d type:%d getSceneType:%d", Integer.valueOf(size), Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(type), Integer.valueOf(i26));
                pt1.b bVar = this.f92735u;
                if (bVar != null && bVar.k() <= 0 && V()) {
                    pt1.b bVar2 = this.f92735u;
                    bVar2.p(i18 + bVar2.c());
                    this.f92735u.q(i19);
                }
                P(i16, i17, n1Var);
                if (V()) {
                    if (tVar.M() != null && tVar.M().f412263t != null && tVar.M().f412263t.size() > 0) {
                        for (int i27 = 0; i27 < tVar.M().f412263t.size(); i27++) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13223, 0, Integer.valueOf(((rf0) tVar.M().f412263t.get(i27)).f409006g), ((rf0) tVar.M().f412263t.get(i27)).f409004e, 0);
                        }
                    }
                    if (tVar.M().f412261r <= 0 || tVar.M().f412252f == null || tVar.M().f412252f.size() <= tVar.M().f412260q + tVar.M().f412261r) {
                        return;
                    }
                    for (int i28 = 0; i28 < tVar.M().f412261r; i28++) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13223, 0, ((gg0) tVar.M().f412252f.get(tVar.M().f412260q + i28)).f399871d, ((gg0) tVar.M().f412252f.get(tVar.M().f412260q + i28)).f399873f, 1);
                    }
                }
            }
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0 && absListView.getLastVisiblePosition() == absListView.getCount() - 1) {
            if (this.f92736v == 0 || this.D) {
                ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
                return;
            } else {
                b0(true, false);
                m2.j("MicroMsg.emoji.EmojiStoreV2BaseFragment", "[onScrollStateChanged] startLoadRemoteEmoji.", null);
            }
        }
        if (i16 == 0) {
            Y();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.tencent.mm.plugin.emoji.model.t0
    public void r(String str, String str2, String str3, String str4, String str5) {
        this.A = new du1.l(str, str2, str3, null, str5);
        j1.n().f345592b.g(this.A);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z16) {
        lu1.f fVar;
        super.setUserVisibleHint(z16);
        this.I = z16;
        if (!this.f92720J && this.K) {
            U();
        } else if (z16) {
            Y();
        }
        boolean z17 = this.I;
        q3 q3Var = this.M;
        if (z17) {
            if (q3Var != null) {
                q3Var.sendEmptyMessageDelayed(131077, 0L);
                return;
            }
            return;
        }
        if (q3Var != null) {
            q3Var.removeMessages(131077);
        }
        EmojiStoreV3BannerView emojiStoreV3BannerView = this.f92725h;
        if (emojiStoreV3BannerView == null || (fVar = emojiStoreV3BannerView.f92977h) == null) {
            return;
        }
        fVar.removeCallbacksAndMessages(null);
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean supportNavigationSwipeBack() {
        return false;
    }

    @Override // tw4.j5
    public boolean x5() {
        return false;
    }
}
