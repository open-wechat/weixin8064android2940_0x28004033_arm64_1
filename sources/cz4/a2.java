package cz4;

import android.content.Intent;
import android.text.SpannableString;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.chatting.t3;
import com.tencent.mm.ui.component.UIComponent;
import dl.d4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeSet;
import nt0.n8;
import wq4.km0;

/* loaded from: classes7.dex */
public abstract class a2 extends UIComponent {

    /* renamed from: d */
    public final String f207058d;

    /* renamed from: e */
    public final int f207059e;

    /* renamed from: f */
    public final int f207060f;

    /* renamed from: g */
    public final int f207061g;

    /* renamed from: h */
    public final androidx.lifecycle.j0 f207062h;

    /* renamed from: i */
    public final androidx.lifecycle.g0 f207063i;

    /* renamed from: m */
    public ArrayList f207064m;

    /* renamed from: n */
    public kotlinx.coroutines.q2 f207065n;

    /* renamed from: o */
    public String f207066o;

    /* renamed from: p */
    public boolean f207067p;

    /* renamed from: q */
    public long f207068q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207058d = "MiscroMsg.FTSMultiNormalBasicUIC";
        this.f207059e = 1;
        this.f207060f = 2;
        this.f207061g = 3;
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0(yy4.k.f440619d);
        this.f207062h = j0Var;
        this.f207063i = j0Var;
        this.f207064m = new ArrayList();
        this.f207066o = "";
    }

    public abstract SpannableString B3();

    public abstract xy4.n C3();

    public boolean D3() {
        long j16 = this.f207068q + 30000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f207068q = jCurrentTimeMillis;
        if (j16 < jCurrentTimeMillis) {
            this.f207067p = n8.b().F();
        }
        return this.f207067p;
    }

    public final void E3(String str, long j16) {
        String str2 = this.f207058d;
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, "[gotoChattingUIWithPosition] username is null", null);
            return;
        }
        i8 i8VarN = sn0.g0.U0.n(str, j16);
        if (i8VarN == null) {
            com.tencent.mm.sdk.platformtools.m2.s(str2, "[gotoChattingUIWithPosition] msg is null", null);
            return;
        }
        long msgId = i8VarN.getMsgId();
        com.tencent.mm.sdk.platformtools.m2.j(str2, "[gotoChattingUIWithPosition] msgLocalId:%s", Long.valueOf(msgId));
        if (!d3.E4(str)) {
            d3 d3VarN = ((o3) n8.b().r()).n(str, true);
            if (d3VarN == null || !d3VarN.u2()) {
                if (d3VarN == null) {
                    com.tencent.mm.sdk.platformtools.m2.s(str2, "[gotoChattingUIWithPosition] contact is null! username:%s", str);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s(str2, "[gotoChattingUIWithPosition] isContact not ! username:%s", str);
                }
                tw4.e1.s(getActivity(), getActivity().getString(R.string.hy6), getActivity().getString(R.string.jz9), null);
                return;
            }
        } else if (((com.tencent.mm.storage.f2) n8.b().m()).G0(str) == null) {
            com.tencent.mm.sdk.platformtools.m2.s(str2, "[gotoChattingUIWithPosition] member is null! username:%s", str);
            tw4.e1.s(getActivity(), getActivity().getString(R.string.hy6), getActivity().getString(R.string.jz9), null);
            return;
        }
        Intent intentPutExtra = new Intent().putExtra("Chat_User", str).putExtra("finish_direct", true).putExtra("from_global_search", true).putExtra("msg_local_id", msgId);
        kotlin.jvm.internal.o.f(intentPutExtra, "putExtra(...)");
        intentPutExtra.setClass(getActivity(), ChattingUI.class);
        AppCompatActivity activity = getActivity();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentPutExtra);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiNormalBasicUIC", "goToChattingUI", "(Ljava/lang/String;J)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiNormalBasicUIC", "goToChattingUI", "(Ljava/lang/String;J)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void F3(int i16, i8 msgInfo, String str) {
        int i17;
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        Object[] objArr = {Integer.valueOf(i16)};
        String str2 = this.f207058d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "[handleSelectedItem] index:%s", objArr);
        if (i16 == this.f207059e) {
            bz4.a.f18829a.b(16);
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(msgInfo);
            if (!com.tencent.mm.pluginsdk.model.b2.h(getActivity(), doFavoriteEvent, this.f207066o, arrayList, false, false)) {
                com.tencent.mm.sdk.platformtools.m2.e(str2, "[handleFav] err!", null);
                return;
            }
            d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212569m = 45;
            d4Var.f212565i = getActivity();
            doFavoriteEvent.e();
            int i18 = doFavoriteEvent.f51438h.f212683a;
            if (i18 == -2 || i18 > 0 || i18 > 0 || 14 != d4Var.f212559c) {
                return;
            }
            km0 km0Var = d4Var.f212558b;
            if (km0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e(str2, "want to report record fav, but type count is null", null);
                return;
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11142, Integer.valueOf(km0Var.f403240d), Integer.valueOf(d4Var.f212558b.f403241e), Integer.valueOf(d4Var.f212558b.f403242f), Integer.valueOf(d4Var.f212558b.f403244h), Integer.valueOf(d4Var.f212558b.f403245i), Integer.valueOf(d4Var.f212558b.f403246m), Integer.valueOf(d4Var.f212558b.f403247n), Integer.valueOf(d4Var.f212558b.f403248o), Integer.valueOf(d4Var.f212558b.f403249p), Integer.valueOf(d4Var.f212558b.f403250q), Integer.valueOf(d4Var.f212558b.f403251r), Integer.valueOf(d4Var.f212558b.f403252s), Integer.valueOf(d4Var.f212558b.f403253t), Integer.valueOf(d4Var.f212558b.f403254u));
                return;
            }
        }
        if (i16 != 0) {
            if (i16 == this.f207060f) {
                bz4.a.f18829a.b(17);
                E3(str, msgInfo.getMsgId());
                return;
            } else {
                if (i16 == this.f207061g) {
                    bz4.a.f18829a.b(18);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11627, 5);
                    TreeSet treeSet = new TreeSet();
                    treeSet.add(p53.k1.a(msgInfo));
                    tw4.e1.z(getActivity(), getActivity().getString(R.string.bav), "", getActivity().getString(R.string.boo), getActivity().getString(R.string.sg), new y1(this, treeSet, msgInfo), null);
                    return;
                }
                return;
            }
        }
        bz4.a.f18829a.b(15);
        rn0.q qVarU = rn0.q.u(msgInfo.j());
        if (qVarU == null || (!(51 == (i17 = qVarU.f347435i) || 129 == i17) || i9.SessionChannels.k(getActivity(), null))) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 19L, 1L, true);
            String lowerCase = this.f207066o.toLowerCase();
            kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
            boolean zL = wk5.i0.l(lowerCase, "@chatroom", false);
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(msgInfo);
            t3.d(getActivity(), arrayList2, zL, this.f207066o, new z1());
        }
    }

    public final void G3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((k2) d05.z.f207384a.a(activity).a(k2.class)).B3();
    }

    public final void I3(ArrayList arrayList) {
        kotlin.jvm.internal.o.g(arrayList, "<set-?>");
        this.f207064m = arrayList;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        kotlinx.coroutines.q2 q2Var = this.f207065n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        String stringExtra = getIntent().getStringExtra("detail_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f207066o = stringExtra;
    }
}
