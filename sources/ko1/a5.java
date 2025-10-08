package ko1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanFilterDialog;
import java.util.List;

/* loaded from: classes7.dex */
public final class a5 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f291832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanFilterDialog f291833e;

    public a5(CleanFilterDialog cleanFilterDialog, List items) {
        kotlin.jvm.internal.o.g(items, "items");
        this.f291833e = cleanFilterDialog;
        this.f291832d = items;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f291832d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((b5) this.f291832d.get(i16)).f291851b ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r8, int r9) {
        /*
            r7 = this;
            java.lang.String r9 = "holder"
            kotlin.jvm.internal.o.g(r8, r9)
            boolean r9 = r8 instanceof ko1.y4
            if (r9 == 0) goto L84
            ko1.y4 r8 = (ko1.y4) r8
            ko1.a5 r9 = r8.f292560e
            java.util.List r9 = r9.f291832d
            int r0 = r8.getAdapterPosition()
            java.lang.Object r9 = r9.get(r0)
            ko1.b5 r9 = (ko1.b5) r9
            ko1.a5 r0 = r8.f292560e
            com.tencent.mm.plugin.clean.ui.fileindexui.CleanFilterDialog r1 = r0.f291833e
            long[] r2 = r1.f90373p
            boolean r3 = r9.f291854e
            android.widget.TextView r4 = r8.f292559d
            if (r3 == 0) goto L6b
            int r3 = r1.f90374q
            int r5 = r9.f291852c
            if (r5 != r3) goto L6b
            int r1 = r1.f90375r
            int r3 = r9.f291853d
            if (r3 != r1) goto L6b
            if (r2 == 0) goto L6b
            java.text.SimpleDateFormat r9 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy.MM.dd"
            r9.<init>(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.util.Date r3 = new java.util.Date
            r5 = 0
            r5 = r2[r5]
            r3.<init>(r5)
            java.lang.String r3 = r9.format(r3)
            r1.append(r3)
            r3 = 126(0x7e, float:1.77E-43)
            r1.append(r3)
            java.util.Date r3 = new java.util.Date
            r5 = 1
            r5 = r2[r5]
            r3.<init>(r5)
            java.lang.String r9 = r9.format(r3)
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r4.setText(r9)
            goto L70
        L6b:
            java.lang.String r9 = r9.f291850a
            r4.setText(r9)
        L70:
            com.tencent.mm.plugin.clean.ui.fileindexui.CleanFilterDialog r9 = r0.f291833e
            java.util.List r0 = r0.f291832d
            int r8 = r8.getAdapterPosition()
            java.lang.Object r8 = r0.get(r8)
            ko1.b5 r8 = (ko1.b5) r8
            boolean r8 = r8.f291854e
            com.tencent.mm.plugin.clean.ui.fileindexui.CleanFilterDialog.a(r9, r4, r8)
            goto L9f
        L84:
            boolean r9 = r8 instanceof ko1.z4
            if (r9 == 0) goto L9f
            ko1.z4 r8 = (ko1.z4) r8
            ko1.a5 r9 = r8.f292578e
            java.util.List r9 = r9.f291832d
            int r0 = r8.getAdapterPosition()
            java.lang.Object r9 = r9.get(r0)
            ko1.b5 r9 = (ko1.b5) r9
            java.lang.String r9 = r9.f291850a
            android.widget.TextView r8 = r8.f292577d
            r8.setText(r9)
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ko1.a5.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i16 == 1) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.e0s, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new z4(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.e0t, parent, false);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        return new y4(this, viewInflate2);
    }

    public final void v(int i16) {
        b5 b5Var;
        int i17;
        List list = this.f291832d;
        b5 b5Var2 = (b5) list.get(i16);
        int i18 = b5Var2.f291852c;
        boolean z16 = b5Var2.f291854e;
        CleanFilterDialog cleanFilterDialog = this.f291833e;
        if (z16) {
            if (i18 == 0) {
                View view = cleanFilterDialog.f90366f;
                if (view != null) {
                    view.callOnClick();
                    return;
                } else {
                    kotlin.jvm.internal.o.o("background");
                    throw null;
                }
            }
            return;
        }
        int i19 = b5Var2.f291853d;
        int i26 = i16 - i19;
        int i27 = i26;
        while (true) {
            if (i27 >= list.size() || (i17 = (b5Var = (b5) list.get(i27)).f291852c) != i18) {
                break;
            }
            b5Var.f291854e = i27 == i16;
            if (i17 == cleanFilterDialog.f90374q) {
                if (b5Var.f291853d == cleanFilterDialog.f90375r) {
                    notifyItemChanged(i16);
                }
            }
            i27++;
        }
        notifyItemRangeChanged(i26, i27 - i26, "");
        cleanFilterDialog.f90372o[i18] = i19;
        if (i18 != 0) {
            cleanFilterDialog.d();
            cleanFilterDialog.f90371n = true;
            return;
        }
        TextView textView = cleanFilterDialog.f90367g;
        if (textView == null) {
            kotlin.jvm.internal.o.o("sortText");
            throw null;
        }
        textView.setText(cleanFilterDialog.getContext().getString(R.string.n8_, b5Var2.f291850a));
        View view2 = cleanFilterDialog.f90366f;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("background");
            throw null;
        }
        view2.callOnClick();
        e5 onFilterChangeListener = cleanFilterDialog.getOnFilterChangeListener();
        if (onFilterChangeListener != null) {
            ((k2$$q) onFilterChangeListener).a(cleanFilterDialog.f90372o, cleanFilterDialog.f90373p);
        }
        cleanFilterDialog.f90371n = false;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i16);
            return;
        }
        if (holder instanceof y4) {
            y4 y4Var = (y4) holder;
            a5 a5Var = y4Var.f292560e;
            CleanFilterDialog.a(a5Var.f291833e, y4Var.f292559d, ((b5) a5Var.f291832d.get(y4Var.getAdapterPosition())).f291854e);
        }
    }
}
