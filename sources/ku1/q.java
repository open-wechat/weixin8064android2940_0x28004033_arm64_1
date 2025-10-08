package ku1;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeBaseFragment;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3TopicUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import mu1.a1;
import mu1.y0;
import tw4.e1;
import wq4.af0;
import wq4.rf0;

/* loaded from: classes10.dex */
public final class q implements mu1.p0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3HomeBaseFragment f294116a;

    public q(EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment) {
        this.f294116a = emojiStoreV3HomeBaseFragment;
    }

    @Override // mu1.p0
    public void a(mu1.m holder, int i16, mu1.n0 n0Var) {
        pt1.i iVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (n0Var != null && n0Var.getType() == 1) {
            mu1.v vVar = (mu1.v) holder;
            mu1.m0 m0Var = n0Var instanceof mu1.m0 ? (mu1.m0) n0Var : null;
            if (m0Var == null || (iVar = m0Var.f307045a) == null) {
                return;
            }
            int i17 = iVar.f330607f;
            int i18 = EmojiStoreV3HomeBaseFragment.C;
            EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment = this.f294116a;
            mu1.q qVarV = emojiStoreV3HomeBaseFragment.P().v(i16);
            if (i17 == 9) {
                String string = emojiStoreV3HomeBaseFragment.getString(R.string.f46555z4);
                if (emojiStoreV3HomeBaseFragment.isFinishing()) {
                    m2.j(emojiStoreV3HomeBaseFragment.f92902d, "[showLoadingDialog] activity is finished.", null);
                } else {
                    emojiStoreV3HomeBaseFragment.f92910o = e1.P(emojiStoreV3HomeBaseFragment.thisActivity(), emojiStoreV3HomeBaseFragment.getString(R.string.f46545yv), string, true, true, t.f294128d);
                }
            }
            if (vVar.K == null) {
                vVar.K = emojiStoreV3HomeBaseFragment.S().f294084e;
            }
            if (vVar.f307076J == null) {
                mu1.b0 b0Var = new mu1.b0();
                b0Var.f306980c = emojiStoreV3HomeBaseFragment.thisActivity();
                b0Var.f306981d = vVar;
                b0Var.f306982e = emojiStoreV3HomeBaseFragment.S().f294084e;
                b0Var.f306983f = qVarV != null ? qVarV.f307053c : 0;
                EmoticonStoreActionStruct emoticonStoreActionStructB = EmojiLogic.b();
                emoticonStoreActionStructB.f53305e = 1;
                emoticonStoreActionStructB.f53304d = nu1.a.f314726a;
                if (qVarV != null) {
                    emoticonStoreActionStructB.p(String.valueOf(i16 - qVarV.f307051a));
                    emoticonStoreActionStructB.f53310j = qVarV.f307053c;
                }
                b0Var.f306990m = emoticonStoreActionStructB;
                b0Var.f306986i = emojiStoreV3HomeBaseFragment;
                if (emojiStoreV3HomeBaseFragment.V()) {
                    boolean z16 = com.tencent.mm.plugin.emoji.model.o.a().f92196d;
                }
                vVar.f307076J = b0Var;
            }
            mu1.b0 b0Var2 = vVar.f307076J;
            emojiStoreV3HomeBaseFragment.f92911p = b0Var2;
            if (b0Var2 != null) {
                b0Var2.b();
            }
        }
    }

    @Override // mu1.o0
    public void b(mu1.m holder, int i16, mu1.n0 n0Var) {
        byte[] bArr;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (n0Var == null) {
            return;
        }
        int i17 = EmojiStoreV3HomeBaseFragment.C;
        EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment = this.f294116a;
        emojiStoreV3HomeBaseFragment.P().getClass();
        int type = n0Var.getType();
        if (type == 1) {
            mu1.m0 m0Var = n0Var instanceof mu1.m0 ? (mu1.m0) n0Var : null;
            pt1.i iVar = m0Var != null ? m0Var.f307045a : null;
            if (iVar == null) {
                m2.j(emojiStoreV3HomeBaseFragment.f92902d, "click Failed, type:1", null);
                return;
            }
            EmoticonStoreActionStruct emoticonStoreActionStructB = EmojiLogic.b();
            mu1.q qVarV = emojiStoreV3HomeBaseFragment.P().v(i16);
            if (qVarV != null) {
                emoticonStoreActionStructB.p(String.valueOf(i16 - qVarV.f307051a));
                emoticonStoreActionStructB.f53310j = qVarV.f307053c;
            }
            emoticonStoreActionStructB.f53304d = nu1.a.f314726a;
            emoticonStoreActionStructB.f53305e = 1;
            emoticonStoreActionStructB.f53306f = 3;
            emoticonStoreActionStructB.u(iVar.f330603b.f399871d);
            emoticonStoreActionStructB.q(iVar.f330603b.f399873f);
            emoticonStoreActionStructB.r(String.valueOf(EmojiLogic.l(iVar.f330603b.D)));
            emoticonStoreActionStructB.t(String.valueOf(EmojiLogic.n(iVar.f330603b.D)));
            emoticonStoreActionStructB.s(EmojiLogic.m(iVar.f330603b.D));
            emoticonStoreActionStructB.v(iVar.f330612k);
            emoticonStoreActionStructB.k();
            cu1.m.c(emojiStoreV3HomeBaseFragment.getContext(), iVar.f330603b, false, 1, iVar.f330607f, iVar.f330606e, emojiStoreV3HomeBaseFragment.f92916u, 5, emoticonStoreActionStructB, false);
            return;
        }
        if (type != 6) {
            if (type == 3) {
                y0 y0Var = n0Var instanceof y0 ? (y0) n0Var : null;
                rf0 rf0Var = y0Var != null ? y0Var.f307111b : null;
                if (rf0Var != null) {
                    cu1.m.f(emojiStoreV3HomeBaseFragment.getContext(), rf0Var.f409006g, rf0Var.f409004e, rf0Var.f409010n, rf0Var.f409009m, rf0Var.f409007h, y0Var.f307113d + 10000);
                    return;
                }
                return;
            }
            if (type != 4) {
                return;
            }
            a1 a1Var = n0Var instanceof a1 ? (a1) n0Var : null;
            af0 af0Var = a1Var != null ? a1Var.f306973a : null;
            if (af0Var != null) {
                Activity context = emojiStoreV3HomeBaseFragment.getContext();
                if (context != null) {
                    ou1.g gVarD = ru1.e.d(ru1.e.f349658a, context, ru1.m.i(af0Var), true, null, null, null, 0, 0L, a1Var.f306974b + 10000, 0, 0L, null, null, null, 16120, null);
                    if (!x8.K0(af0Var.f394728v)) {
                        String StoreMeaning = af0Var.f394728v;
                        kotlin.jvm.internal.o.f(StoreMeaning, "StoreMeaning");
                        gVarD.c(StoreMeaning);
                    }
                }
                nu1.a.c(af0Var, 0, 3, 0L, a1Var.f306974b + 10000);
                return;
            }
            return;
        }
        mu1.k0 k0Var = n0Var instanceof mu1.k0 ? (mu1.k0) n0Var : null;
        if (k0Var == null || (bArr = k0Var.f307037b) == null) {
            return;
        }
        Activity context2 = emojiStoreV3HomeBaseFragment.getContext();
        String str = k0Var.f307038c;
        int i18 = k0Var.f307039d + 10000;
        if (!EmojiLogic.t().booleanValue()) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context2);
            return;
        }
        Intent intent = new Intent();
        intent.setClass(context2, EmojiStoreV3TopicUI.class);
        intent.putExtra("topic_name", str);
        intent.putExtra("emotion_list_buf", bArr);
        intent.putExtra("entrance_scene", i18);
        intent.putExtra("extra_ip_set_key", (String) null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/emoji/mgr/EmojiUINavigatorMgr", "startV3TopicEmotionList", "(Landroid/content/Context;Ljava/lang/String;[BILjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/emoji/mgr/EmojiUINavigatorMgr", "startV3TopicEmotionList", "(Landroid/content/Context;Ljava/lang/String;[BILjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
