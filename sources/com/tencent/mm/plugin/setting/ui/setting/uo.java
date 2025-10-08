package com.tencent.mm.plugin.setting.ui.setting;

import android.database.Cursor;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.platformtools.SpellMap;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class uo implements gp {

    /* renamed from: a, reason: collision with root package name */
    public final long f152081a = System.currentTimeMillis();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnfamiliarContactDetailUI f152082b;

    public uo(UnfamiliarContactDetailUI unfamiliarContactDetailUI) {
        this.f152082b = unfamiliarContactDetailUI;
    }

    public void a(dp dpVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UnfamiliarContactUI", "[onLoading] type:%s", dpVar.name());
        UnfamiliarContactDetailUI unfamiliarContactDetailUI = this.f152082b;
        View viewFindViewById = unfamiliarContactDetailUI.findViewById(R.id.o_j);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onLoading", "(Lcom/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$LoadingType;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onLoading", "(Lcom/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$LoadingType;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = unfamiliarContactDetailUI.findViewById(R.id.lbl);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onLoading", "(Lcom/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$LoadingType;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onLoading", "(Lcom/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$LoadingType;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (dpVar == dp.NORMAL) {
            unfamiliarContactDetailUI.f151357q.setText(unfamiliarContactDetailUI.getString(R.string.ggc));
        } else if (dpVar == dp.OVER_ONE_MIN) {
            unfamiliarContactDetailUI.f151357q.setText(unfamiliarContactDetailUI.getString(R.string.k2v));
        }
    }

    public void b(HashSet hashSet) throws UnsupportedEncodingException {
        String strS0;
        String strA;
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(hashSet == null ? 0 : hashSet.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UnfamiliarContactUI", "[onResult] size:%s", objArr);
        if (hashSet != null) {
            UnfamiliarContactDetailUI unfamiliarContactDetailUI = this.f152082b;
            ArrayList arrayList = unfamiliarContactDetailUI.f151361u;
            arrayList.clear();
            LinkedList linkedList = new LinkedList();
            Iterator it = hashSet.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                linkedList.add((String) it.next());
                i16++;
                if (i16 % 200 == 0 || i16 == hashSet.size()) {
                    com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
                    o3VarFa.getClass();
                    nh5.a.g(null, linkedList.size() > 0);
                    String str = "select username ,nickname ,alias,conRemark,verifyFlag,showHead,weiboFlag,rowid ,deleteFlag,lvbuff,type from rcontact  where ";
                    for (int i17 = 0; i17 < linkedList.size(); i17++) {
                        str = i17 != linkedList.size() - 1 ? str + "username = '" + ((String) linkedList.get(i17)) + "' OR " : str + "username = '" + ((String) linkedList.get(i17)) + "'";
                    }
                    Cursor cursorA = ((xu4.a0) o3VarFa.f183662d).a(str + " order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ", null, 0);
                    if (cursorA != null) {
                        cursorA.moveToFirst();
                        while (!cursorA.isAfterLast()) {
                            com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
                            d3Var.convertFrom(cursorA);
                            if (d3Var.u2()) {
                                xo xoVar = new xo(unfamiliarContactDetailUI, d3Var);
                                com.tencent.mm.storage.d3 d3Var2 = xoVar.f152204c;
                                if (d3Var2 == null) {
                                    strS0 = null;
                                } else {
                                    strS0 = d3Var2.S0();
                                    if (!com.tencent.mm.sdk.platformtools.x8.K0(d3Var2.F0())) {
                                        strS0 = d3Var2.F0();
                                    } else if (com.tencent.mm.sdk.platformtools.x8.K0(strS0)) {
                                        strS0 = d3Var2.k2();
                                    }
                                }
                                if (TextUtils.isEmpty(strS0)) {
                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.UnfamiliarContactUI", "[%s:%s]", d3Var.h1(), d3Var.S0());
                                    strA = "";
                                } else {
                                    strA = SpellMap.a(strS0.charAt(0));
                                }
                                xoVar.f152202a = (!com.tencent.mm.sdk.platformtools.x8.K0(strA) && strA.matches("[a-zA-Z]+$")) ? strA.toLowerCase().substring(0, 1) : UnfamiliarContactDetailUI.C;
                                xoVar.f152203b = strS0;
                                arrayList.add(xoVar);
                                cursorA.moveToNext();
                            } else {
                                d3Var.S0();
                                cursorA.moveToNext();
                            }
                        }
                        cursorA.close();
                    }
                    linkedList.clear();
                }
            }
            Collections.sort(arrayList, new go(unfamiliarContactDetailUI));
            unfamiliarContactDetailUI.L6(arrayList);
        }
    }
}
