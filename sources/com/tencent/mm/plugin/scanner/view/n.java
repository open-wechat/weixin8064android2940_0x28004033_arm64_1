package com.tencent.mm.plugin.scanner.view;

import android.os.Bundle;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n implements en3.e {

    /* renamed from: a */
    public final LinkedList f150592a = new LinkedList();

    /* renamed from: b */
    public Integer f150593b = 0;

    /* renamed from: c */
    public Integer f150594c = 0;

    /* renamed from: d */
    public Integer f150595d = 0;

    /* renamed from: e */
    public final /* synthetic */ ScanCardRectView f150596e;

    public n(ScanCardRectView scanCardRectView) {
        this.f150596e = scanCardRectView;
    }

    public void a(long j16, Bundle bundle) {
        ScanCardRectView scanCardRectView = this.f150596e;
        if (j16 == scanCardRectView.f150521p && bundle.containsKey("param_card_edge")) {
            boolean[] booleanArray = bundle.getBooleanArray("param_card_edge");
            scanCardRectView.f150523r.setHighLightEdges(booleanArray);
            int i16 = scanCardRectView.f150520o;
            if ((i16 == 9 || i16 == 11) && scanCardRectView.o()) {
                this.f150595d = Integer.valueOf(this.f150595d.intValue() + 1);
                boolean z16 = booleanArray[0];
                LinkedList linkedList = this.f150592a;
                if (z16 && booleanArray[1] && booleanArray[2] && booleanArray[3]) {
                    linkedList.add(0);
                } else {
                    this.f150593b = Integer.valueOf(this.f150593b.intValue() + 1);
                    linkedList.add(1);
                }
                if (linkedList.size() > 60 && ((Integer) linkedList.pollFirst()).intValue() == 1) {
                    this.f150593b = Integer.valueOf(this.f150593b.intValue() - 1);
                }
                if (this.f150595d.intValue() < 0) {
                    this.f150595d = 0;
                }
                if (this.f150595d.intValue() < 70) {
                    return;
                }
                if (this.f150593b.intValue() >= 53) {
                    TextView textView = (TextView) scanCardRectView.f150525t.findViewById(R.id.avx);
                    textView.post(new k(this, scanCardRectView.f150525t.findViewById(R.id.avw), textView, scanCardRectView.f150525t.findViewById(R.id.avv)));
                } else {
                    if (this.f150593b.intValue() < 40 || this.f150594c.intValue() == 2) {
                        return;
                    }
                    this.f150594c = 2;
                    TextView textView2 = (TextView) scanCardRectView.f150525t.findViewById(R.id.avx);
                    textView2.post(new m(this, scanCardRectView.f150525t.findViewById(R.id.avw), textView2, scanCardRectView.f150525t.findViewById(R.id.avv)));
                }
            }
        }
    }
}
