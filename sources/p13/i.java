package p13;

import android.content.Intent;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.detail.WxaLuckyMoneyDetailUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import tw4.e1;

/* loaded from: classes10.dex */
public class i implements a {

    /* renamed from: a */
    public b f323688a;

    /* renamed from: b */
    public String f323689b;

    /* renamed from: c */
    public String f323690c;

    /* renamed from: d */
    public int f323691d = 0;

    /* renamed from: e */
    public boolean f323692e = false;

    /* renamed from: f */
    public final List f323693f = new LinkedList();

    public static void a(i iVar, String str, Intent intent) {
        b bVar = iVar.f323688a;
        if (bVar == null) {
            m2.e("MicroMsg.WxaLuckyMoneyLogicDetail", "fail ui == null", null);
            return;
        }
        ((WxaLuckyMoneyDetailUI) bVar).M6();
        WxaLuckyMoneyDetailUI wxaLuckyMoneyDetailUI = (WxaLuckyMoneyDetailUI) iVar.f323688a;
        wxaLuckyMoneyDetailUI.getClass();
        e1.S(wxaLuckyMoneyDetailUI, str);
        ((WxaLuckyMoneyDetailUI) iVar.f323688a).f136350n = intent;
    }

    public final void b(int i16) {
        new n13.d(this.f323690c, this.f323689b, i16).a(new h(this, i16));
    }
}
