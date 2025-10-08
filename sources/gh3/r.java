package gh3;

import android.content.Intent;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.plugin.readerapp.ui.ReaderAppUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.d4;
import java.util.ArrayList;
import nt0.ba;
import nt0.da;
import nt0.i2;
import nt0.k2;
import tw4.t4;
import vr.v1;

/* loaded from: classes7.dex */
public class r implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReaderAppUI f247195d;

    public r(ReaderAppUI readerAppUI) {
        this.f247195d = readerAppUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int groupId = menuItem.getGroupId();
        int itemId = menuItem.getItemId();
        ReaderAppUI readerAppUI = this.f247195d;
        if (itemId == 0) {
            if (readerAppUI.f145844i == 20) {
                ArrayList arrayList = (ArrayList) fh3.d0.ga().t0(((d0) readerAppUI.f145843h).getItem(groupId), readerAppUI.f145844i);
                if (arrayList.size() > 0) {
                    ba baVar = (ba) arrayList.get(0);
                    rn0.q qVar = new rn0.q();
                    qVar.f347423f = baVar.f();
                    qVar.f347427g = baVar.d();
                    qVar.f347431h = "view";
                    qVar.f347435i = 5;
                    qVar.f347439j = baVar.h();
                    String strT = rn0.q.t(qVar, null, null);
                    Intent intent = new Intent();
                    intent.putExtra("Retr_Msg_content", strT);
                    intent.putExtra("Retr_Msg_Type", 2);
                    intent.putExtra("Retr_Msg_thumb_path", au.a.b(baVar.c()));
                    intent.putExtra("Retr_Msg_Id", 7377812);
                    String strA = k2.a("" + baVar.f314137p);
                    intent.putExtra("reportSessionId", strA);
                    i2 i2VarC = k2.d().c(strA, true);
                    i2VarC.i("prePublishId", "msg_" + baVar.f314137p);
                    i2VarC.i("preUsername", "newsapp");
                    i2VarC.i("preChatName", "newsapp");
                    i2VarC.i("preMsgIndex", 0);
                    i2VarC.i("sendAppMsgScene", 1);
                    ((ur.d) ((v1) n0.c(v1.class))).f375172d.s(intent, readerAppUI);
                    return;
                }
                return;
            }
            return;
        }
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            String item = ((d0) readerAppUI.f145843h).getItem(groupId);
            if (!x8.K0(item)) {
                int i17 = readerAppUI.f145844i;
                fh3.d0.fa(fh3.d0.ga().t0(item, i17), i17);
                da daVarGa = fh3.d0.ga();
                int i18 = readerAppUI.f145844i;
                if (daVarGa.f314178d.i(daVarGa.O0(i18), "delete from " + daVarGa.O0(i18) + " where reserved3 = " + xu4.a0.q(item))) {
                    daVarGa.R0(i18);
                    daVarGa.doNotify();
                }
            }
            readerAppUI.L6();
            return;
        }
        if (readerAppUI.f145844i == 20) {
            String item2 = ((d0) readerAppUI.f145843h).getItem(groupId);
            ArrayList arrayList2 = (ArrayList) fh3.d0.ga().t0(item2, readerAppUI.f145844i);
            if (arrayList2.isEmpty()) {
                return;
            }
            m2.j("MicroMsg.ReaderAppUI", "fav functionId %s, index %d, size %d", item2, Integer.valueOf(readerAppUI.f145849q), Integer.valueOf(arrayList2.size()));
            if (readerAppUI.f145849q >= arrayList2.size()) {
                readerAppUI.f145849q = 0;
            }
            ba baVar2 = (ba) arrayList2.get(readerAppUI.f145849q);
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            String strA2 = k2.a("" + baVar2.f314137p);
            i2 i2VarC2 = k2.d().c(strA2, true);
            i2VarC2.i("prePublishId", "msg_" + baVar2.f314137p);
            i2VarC2.i("preUsername", "newsapp");
            i2VarC2.i("preChatName", "newsapp");
            i2VarC2.i("preMsgIndex", 0);
            i2VarC2.i("sendAppMsgScene", 1);
            d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212564h = strA2;
            fh3.q.a(doFavoriteEvent, baVar2, readerAppUI.f145849q);
            d4Var.f212569m = 7;
            d4Var.f212565i = readerAppUI;
            doFavoriteEvent.e();
        }
    }
}
