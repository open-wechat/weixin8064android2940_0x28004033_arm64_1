package ck1;

import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizEntranceListUI;
import java.util.LinkedList;
import wq4.h23;

/* loaded from: classes7.dex */
public class t1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EnterpriseBizEntranceListUI f24551d;

    /* renamed from: e */
    public final /* synthetic */ h23 f24552e;

    public t1(u1 u1Var, EnterpriseBizEntranceListUI enterpriseBizEntranceListUI, h23 h23Var) {
        this.f24551d = enterpriseBizEntranceListUI;
        this.f24552e = h23Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        EnterpriseBizEntranceListUI enterpriseBizEntranceListUI = this.f24551d;
        try {
            LinkedList linkedList = this.f24552e.f400479e.f415220u;
            int i16 = EnterpriseBizEntranceListUI.f88592n;
            enterpriseBizEntranceListUI.K6(linkedList);
            enterpriseBizEntranceListUI.f88593e.notifyDataSetChanged();
        } catch (Throwable unused) {
        }
    }
}
