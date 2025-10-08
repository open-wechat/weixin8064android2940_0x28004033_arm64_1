package com.tencent.mm.ui.widget.dialog;

import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.AdapterView;
import com.tencent.mm.R;
import tw4.g4;
import tw4.h4;
import tw4.v5;

/* loaded from: classes6.dex */
public class h1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final boolean f198440d;

    /* renamed from: e */
    public AdapterView.OnItemClickListener f198441e;

    /* renamed from: f */
    public AdapterView.OnItemLongClickListener f198442f;

    /* renamed from: g */
    public g4 f198443g;

    /* renamed from: h */
    public final /* synthetic */ i1 f198444h;

    public h1(i1 i1Var, boolean z16) {
        this.f198444h = i1Var;
        this.f198440d = z16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        int size = this.f198443g.size();
        i1 i1Var = this.f198444h;
        boolean z16 = this.f198440d;
        if (!z16 || !i1Var.X1) {
            size += i1Var.K.size();
        }
        return i1Var.f198468p1 ? (z16 && i1Var.X1) ? size : size + 1 : size;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (i16 < 0 || i16 >= this.f198443g.size()) {
            i1 i1Var = this.f198444h;
            if (i1Var.K.size() > 0 && i16 < this.f198443g.size() + i1Var.K.size()) {
                return 2;
            }
            if (i1Var.f198468p1 && i16 == this.f198443g.size() + i1Var.K.size()) {
                return 3;
            }
        } else {
            MenuItem item = this.f198443g.getItem(i16);
            if (item instanceof v5) {
                if (((v5) item).f367834J == 1) {
                    return 4;
                }
            }
            if ((item instanceof h4) && !((h4) item).f367667w) {
                return 1;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:428:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0770  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x07c9  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r40, int r41) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.dialog.h1.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        i1 i1Var = this.f198444h;
        int i17 = i1Var.I1;
        return new g1(this, i17 == 0 ? LayoutInflater.from(i1Var.f198460h).inflate(R.layout.by0, viewGroup, false) : i17 == 2 ? LayoutInflater.from(i1Var.f198460h).inflate(R.layout.by1, viewGroup, false) : LayoutInflater.from(i1Var.f198460h).inflate(R.layout.by2, viewGroup, false));
    }
}
