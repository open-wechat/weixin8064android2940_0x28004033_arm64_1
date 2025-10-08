package ck1;

import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizContactListUI;
import java.util.LinkedList;
import wq4.h23;

/* loaded from: classes7.dex */
public class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EnterpriseBizContactListUI f24471d;

    /* renamed from: e */
    public final /* synthetic */ h23 f24472e;

    public g0(h0 h0Var, EnterpriseBizContactListUI enterpriseBizContactListUI, h23 h23Var) {
        this.f24471d = enterpriseBizContactListUI;
        this.f24472e = h23Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            EnterpriseBizContactListUI enterpriseBizContactListUI = this.f24471d;
            LinkedList linkedList = this.f24472e.f400479e.f415220u;
            int i16 = EnterpriseBizContactListUI.f88569p;
            enterpriseBizContactListUI.K6(linkedList);
        } catch (Throwable unused) {
        }
    }
}
