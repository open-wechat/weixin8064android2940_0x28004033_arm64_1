package f12;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.p6;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMFragmentActivity;
import pp2.w9;
import wq4.al2;
import wq4.er2;
import wq4.m52;
import wq4.s12;
import wq4.um2;

@cv4.b
/* loaded from: classes9.dex */
public final class m2 extends bv4.w implements w9 {
    public rn0.q aa(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        s12 finderLiveShareObject = FinderItem.Companion.a(finderObject, 1).getFinderLive();
        kotlin.jvm.internal.o.g(finderLiveShareObject, "finderLiveShareObject");
        rn0.q qVar = new rn0.q();
        pp2.c cVar = new pp2.c();
        cVar.f329411b = finderLiveShareObject;
        qVar.f(cVar);
        qVar.f347435i = 63;
        qVar.f347423f = a3.f181960a.getString(R.string.giz);
        qVar.f347439j = a3.f181960a.getString(R.string.f48243gj0);
        return qVar;
    }

    public rn0.q c(um2 finderShareObject) {
        kotlin.jvm.internal.o.g(finderShareObject, "finderShareObject");
        return r7.f97042a.i(finderShareObject);
    }

    public void da(AppCompatActivity context, er2 shareInfo, al2 al2Var, String targetUsername) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(shareInfo, "shareInfo");
        kotlin.jvm.internal.o.g(targetUsername, "targetUsername");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "shareFinderLiveThemeToConversation: theme_id=" + shareInfo.f398438g + ", main_title=" + shareInfo.f398435d, null);
        m52 m52Var = new m52();
        m52Var.set(0, shareInfo.f398435d);
        m52Var.set(1, shareInfo.f398436e);
        m52Var.set(3, shareInfo.f398438g);
        m52Var.set(2, shareInfo.f398437f);
        rn0.q qVar = new rn0.q();
        pp2.d dVar = new pp2.d();
        dVar.f329419b = m52Var;
        qVar.f(dVar);
        qVar.f347435i = 113;
        qVar.f347423f = a3.f181960a.getString(R.string.giz);
        qVar.f347439j = a3.f181960a.getString(R.string.f48243gj0);
        Intent intent = new Intent();
        intent.putExtra("Retr_Msg_Type", 38);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_Msg_content", rn0.q.t(qVar, null, null));
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        if (targetUsername.length() > 0) {
            intent.putExtra("Retr_MsgQuickShare", true);
            intent.putExtra("Select_Conv_User", targetUsername);
        }
        if (context instanceof MMFragmentActivity) {
            oq4.l.x((MMFragmentActivity) context, ".ui.transmit.MsgRetransmitUI", intent, 1015, new p6(shareInfo, al2Var));
        } else {
            oq4.l.u(context, ".ui.transmit.MsgRetransmitUI", intent, null);
        }
    }

    public void fa(AppCompatActivity context, FinderObject finderObject, Bundle bundle, int i16, int i17, di5.l lVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
        finderItemA.setShareScene(i17);
        r7.f97042a.C(context, finderItemA, bundle, i16, lVar);
    }
}
