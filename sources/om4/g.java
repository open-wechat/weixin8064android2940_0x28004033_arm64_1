package om4;

import android.util.Pair;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.wxgamecard.ui.WxGamePushSettingUI;
import java.util.LinkedList;
import wq4.d56;
import wq4.i56;
import wq4.lq5;
import wq4.mq5;

/* loaded from: classes4.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i56 f321051d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f321052e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxGamePushSettingUI f321053f;

    public g(WxGamePushSettingUI wxGamePushSettingUI, i56 i56Var, i iVar) {
        this.f321053f = wxGamePushSettingUI;
        this.f321051d = i56Var;
        this.f321052e = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        WxGamePushSettingUI wxGamePushSettingUI = this.f321053f;
        i56 i56Var = this.f321051d;
        i iVar = this.f321052e;
        if (i56Var == null) {
            int i16 = WxGamePushSettingUI.f178340m;
            wxGamePushSettingUI.getClass();
            iVar.a(false);
            return;
        }
        Pair pair = (Pair) wxGamePushSettingUI.f178344h.get(i56Var);
        if (pair == null) {
            iVar.a(false);
            return;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(i56Var);
        d56 d56Var = new d56();
        d56Var.f397140f = linkedList;
        d56Var.f397138d = ((Integer) pair.first).intValue();
        d56Var.f397139e = (String) pair.second;
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(d56Var);
        lq5 lq5Var = new lq5();
        lq5Var.f404325d = linkedList2;
        l lVar = new l();
        lVar.f66574a = lq5Var;
        lVar.f66577d = 4642;
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamepluginappsvr/setuserswitch";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66575b = new mq5();
        c3.d(lVar.a(), new f(wxGamePushSettingUI, iVar), false);
    }
}
