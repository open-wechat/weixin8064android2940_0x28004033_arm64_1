package com.tencent.mm.ui.chatting.presenter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.chatting.t3;
import dl.d4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CopyOnWriteArraySet;
import nt0.g9;
import nt0.n8;
import wq4.km0;

/* loaded from: classes7.dex */
public abstract class s implements ox4.e, com.tencent.mm.ui.chatting.adapter.j0 {

    /* renamed from: d */
    public final Context f189995d;

    /* renamed from: e */
    public String f189996e;

    /* renamed from: f */
    public ox4.f f189997f;

    /* renamed from: g */
    public com.tencent.mm.ui.chatting.adapter.l0 f189998g;

    /* renamed from: h */
    public LinearLayoutManager f189999h;

    /* renamed from: i */
    public ArrayList f190000i;

    /* renamed from: m */
    public ArrayList f190001m = null;

    /* renamed from: n */
    public boolean f190002n = false;

    /* renamed from: o */
    public long f190003o = 0;

    public s(Context context) {
        this.f190000i = null;
        this.f189995d = context;
        this.f190000i = new ArrayList();
    }

    public com.tencent.mm.ui.chatting.adapter.f0 i(int i16) {
        ArrayList arrayList = this.f190000i;
        if (arrayList == null || arrayList.size() <= i16) {
            return null;
        }
        return (com.tencent.mm.ui.chatting.adapter.f0) this.f190000i.get(i16);
    }

    public String j(i8 i8Var, boolean z16, boolean z17) {
        String strD0 = null;
        if (i8Var == null) {
            return null;
        }
        if (i8Var.J0() == 1) {
            return nt0.w1.s();
        }
        if (z16) {
            strD0 = g9.s(i8Var.j());
        } else if (z17) {
            strD0 = i8Var.D0();
        }
        return x8.K0(strD0) ? i8Var.V0() : strD0;
    }

    public void k(Context context, String str, long j16) {
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseHistoryListPresenter", "[gotoChattingUIWithPosition] username is null", null);
            return;
        }
        i8 i8VarCh = sn0.g0.ch(str, j16);
        if (i8VarCh == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseHistoryListPresenter", "[gotoChattingUIWithPosition] msg is null", null);
            return;
        }
        long msgId = i8VarCh == null ? -1L : i8VarCh.getMsgId();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseHistoryListPresenter", "[gotoChattingUIWithPosition] msgLocalId:%s", Long.valueOf(msgId));
        if (!com.tencent.mm.storage.d3.E4(str)) {
            com.tencent.mm.storage.d3 d3VarN = ((o3) n8.b().r()).n(str, true);
            if (d3VarN == null || !d3VarN.u2()) {
                if (d3VarN == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseHistoryListPresenter", "[gotoChattingUIWithPosition] contact is null! username:%s", str);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseHistoryListPresenter", "[gotoChattingUIWithPosition] isContact not ! username:%s", str);
                }
                tw4.e1.s(context, context.getString(R.string.hy6), context.getString(R.string.jz9), null);
                return;
            }
        } else if (((com.tencent.mm.storage.f2) n8.b().m()).G0(str) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseHistoryListPresenter", "[gotoChattingUIWithPosition] member is null! username:%s", str);
            tw4.e1.s(context, context.getString(R.string.hy6), context.getString(R.string.jz9), null);
            return;
        }
        Intent intentPutExtra = new Intent().putExtra("Chat_User", str).putExtra("finish_direct", true).putExtra("from_global_search", true).putExtra("msg_local_id", msgId);
        intentPutExtra.setClass(context, ChattingUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentPutExtra);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/chatting/presenter/BaseHistoryListPresenter", "goToChattingUI", "(Landroid/content/Context;Ljava/lang/String;J)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/chatting/presenter/BaseHistoryListPresenter", "goToChattingUI", "(Landroid/content/Context;Ljava/lang/String;J)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void l(int i16, i8 i8Var, int i17) {
        int i18;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseHistoryListPresenter", "[handleSelectedItem] index:%s", Integer.valueOf(i16));
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseHistoryListPresenter", "handleSelectedItem msgInfo is null", null);
            return;
        }
        Context context = this.f189995d;
        if (i16 == 0) {
            bz4.a.f18829a.h(15, i17);
            rn0.q qVarU = rn0.q.u(i8Var.j());
            if (qVarU == null || (!(51 == (i18 = qVarU.f347435i) || 129 == i18) || i9.SessionChannels.k(context, null))) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 19L, 1L, true);
                boolean zEndsWith = this.f189996e.toLowerCase().endsWith("@chatroom");
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(i8Var);
                t3.d(context, arrayList, zEndsWith, this.f189996e, new o(this));
                return;
            }
            return;
        }
        if (i16 != 1) {
            if (i16 == 2) {
                bz4.a.f18829a.h(17, i17);
                k(context, this.f189996e, i8Var.getMsgId());
                return;
            } else {
                if (i16 != 3) {
                    return;
                }
                bz4.a.f18829a.h(18, i17);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11627, 5);
                CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
                copyOnWriteArraySet.add(p53.k1.a(i8Var));
                tw4.e1.z(context, context.getString(R.string.bav), "", context.getString(R.string.boo), context.getString(R.string.sg), new r(this, i17, copyOnWriteArraySet, i8Var), null);
                return;
            }
        }
        bz4.a.f18829a.h(16, i17);
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(i8Var);
        if (!com.tencent.mm.pluginsdk.model.b2.h(this.f189995d, doFavoriteEvent, this.f189996e, arrayList2, false, false)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseHistoryListPresenter", "[handleFav] err!", null);
            return;
        }
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212569m = 45;
        d4Var.f212565i = (Activity) context;
        doFavoriteEvent.e();
        int i19 = doFavoriteEvent.f51438h.f212683a;
        if (i19 == -2 || i19 > 0 || i19 > 0 || 14 != d4Var.f212559c) {
            return;
        }
        km0 km0Var = d4Var.f212558b;
        if (km0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseHistoryListPresenter", "want to report record fav, but type count is null", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11142, Integer.valueOf(km0Var.f403240d), Integer.valueOf(d4Var.f212558b.f403241e), Integer.valueOf(d4Var.f212558b.f403242f), Integer.valueOf(d4Var.f212558b.f403243g), Integer.valueOf(d4Var.f212558b.f403244h), Integer.valueOf(d4Var.f212558b.f403245i), Integer.valueOf(d4Var.f212558b.f403246m), Integer.valueOf(d4Var.f212558b.f403247n), Integer.valueOf(d4Var.f212558b.f403248o), Integer.valueOf(d4Var.f212558b.f403249p), Integer.valueOf(d4Var.f212558b.f403250q), Integer.valueOf(d4Var.f212558b.f403251r), Integer.valueOf(d4Var.f212558b.f403252s), Integer.valueOf(d4Var.f212558b.f403253t), Integer.valueOf(d4Var.f212558b.f403254u));
        }
    }
}
