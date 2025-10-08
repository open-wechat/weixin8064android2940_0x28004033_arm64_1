package com.tencent.mm.plugin.scanner;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class g1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f149397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f149398e;

    public g1(ScanCodeSheetItemLogic scanCodeSheetItemLogic, int i16, View.OnClickListener onClickListener) {
        this.f149397d = i16;
        this.f149398e = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ScanCodeSheetItemLogic$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String strZ1 = x8.z1("%d,%d", Integer.valueOf(this.f149397d), Long.valueOf(System.currentTimeMillis()));
        m2.j("MicroMsg.ScanCodeSheetItemLogic", "18684 report:" + strZ1, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(18684, strZ1);
        this.f149398e.onClick(view);
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ScanCodeSheetItemLogic$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
