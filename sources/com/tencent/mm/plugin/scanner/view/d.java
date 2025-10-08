package com.tencent.mm.plugin.scanner.view;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes10.dex */
public class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCardRectView f150557d;

    public d(ScanCardRectView scanCardRectView) {
        this.f150557d = scanCardRectView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/view/ScanCardRectView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ScanCardRectView scanCardRectView = this.f150557d;
        e1.v(scanCardRectView.getContext(), scanCardRectView.getContext().getString(R.string.i8t), scanCardRectView.getContext().getString(R.string.i8s), View.inflate(scanCardRectView.getContext(), R.layout.cho, null), new c(this));
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/view/ScanCardRectView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
