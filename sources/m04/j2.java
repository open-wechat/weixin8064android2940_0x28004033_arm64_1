package m04;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog;
import com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView;
import com.tencent.mm.ui.ad;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class j2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsGroupDialog f301751d;

    public j2(SnsGroupDialog snsGroupDialog) {
        this.f301751d = snsGroupDialog;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        SnsMethodCalculate.markStartTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$adapter$2$1");
        int size = SnsGroupDialog.C(this.f301751d).size();
        SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$adapter$2$1");
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$adapter$2$1");
        s0 s0Var = (s0) SnsGroupDialog.C(this.f301751d).get(i16);
        s0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
        int i17 = s0Var.f301832a;
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
        SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$adapter$2$1");
        return i17;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        String str;
        int i17;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$adapter$2$1");
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.itemView.setOnClickListener(h2.f301734d);
        boolean z16 = holder instanceof d3;
        SnsGroupDialog snsGroupDialog = this.f301751d;
        if (z16) {
            d3 d3Var = (d3) holder;
            s0 s0Var = (s0) SnsGroupDialog.C(snsGroupDialog).get(i16);
            s0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getTitle", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
            SnsMethodCalculate.markEndTimeMs("getTitle", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
            String str2 = s0Var.f301833b;
            kotlin.jvm.internal.o.d(str2);
            SnsMethodCalculate.markStartTimeMs("setTitle", "com.tencent.mm.plugin.sns.ui.sheet.TitleHolder");
            d3Var.itemView.setClickable(false);
            View view = d3Var.itemView;
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view).setText(str2);
            SnsMethodCalculate.markEndTimeMs("setTitle", "com.tencent.mm.plugin.sns.ui.sheet.TitleHolder");
        } else if (holder instanceof w0) {
            w0 w0Var = (w0) holder;
            t0 t0VarA = ((s0) SnsGroupDialog.C(snsGroupDialog).get(i16)).a();
            SnsMethodCalculate.markStartTimeMs("setLabelInfo", "com.tencent.mm.plugin.sns.ui.sheet.LabelItemHolder");
            SnsMethodCalculate.markStartTimeMs("getNameText", "com.tencent.mm.plugin.sns.ui.sheet.LabelItemHolder");
            Object value = ((oh5.n) w0Var.f301863d).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            TextView textView = (TextView) value;
            SnsMethodCalculate.markEndTimeMs("getNameText", "com.tencent.mm.plugin.sns.ui.sheet.LabelItemHolder");
            com.tencent.mm.smiley.w1 w1VarGa = com.tencent.mm.smiley.w1.ga();
            if (t0VarA != null) {
                SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
                SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
                str = t0VarA.f301840b;
            } else {
                str = null;
            }
            textView.setText(w1VarGa.sa(str, true));
            if (t0VarA != null) {
                SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
                SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.sheet.LabelInfo");
                i17 = t0VarA.f301841c;
            } else {
                i17 = 0;
            }
            SnsMethodCalculate.markStartTimeMs("getNumText", "com.tencent.mm.plugin.sns.ui.sheet.LabelItemHolder");
            Object value2 = ((oh5.n) w0Var.f301864e).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            SnsMethodCalculate.markEndTimeMs("getNumText", "com.tencent.mm.plugin.sns.ui.sheet.LabelItemHolder");
            String strR = is4.a.r(w0Var.itemView.getContext(), R.string.jb7);
            kotlin.jvm.internal.o.f(strR, "getString(...)");
            String str3 = String.format(strR, Arrays.copyOf(new Object[]{Integer.valueOf(i17)}, 1));
            kotlin.jvm.internal.o.f(str3, "format(...)");
            ((TextView) value2).setText(str3);
            SnsMethodCalculate.markEndTimeMs("setLabelInfo", "com.tencent.mm.plugin.sns.ui.sheet.LabelItemHolder");
            if (getItemViewType(i16) == 3) {
                SnsMethodCalculate.markStartTimeMs("setBackgroundResource", "com.tencent.mm.plugin.sns.ui.sheet.LabelItemHolder");
                w0Var.itemView.setBackgroundResource(R.drawable.b1y);
                SnsMethodCalculate.markEndTimeMs("setBackgroundResource", "com.tencent.mm.plugin.sns.ui.sheet.LabelItemHolder");
            } else if (getItemViewType(i16) == 2) {
                SnsMethodCalculate.markStartTimeMs("setBackgroundResource", "com.tencent.mm.plugin.sns.ui.sheet.LabelItemHolder");
                w0Var.itemView.setBackgroundResource(R.drawable.b1z);
                SnsMethodCalculate.markEndTimeMs("setBackgroundResource", "com.tencent.mm.plugin.sns.ui.sheet.LabelItemHolder");
            }
            View itemView = holder.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            itemView.setOnClickListener(new g2(itemView, 1000L, this.f301751d, i16));
        } else if (holder instanceof w) {
            w wVar = (w) holder;
            s0 s0Var2 = (s0) SnsGroupDialog.C(snsGroupDialog).get(i16);
            s0Var2.getClass();
            SnsMethodCalculate.markStartTimeMs("getContact", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
            SnsMethodCalculate.markEndTimeMs("getContact", "com.tencent.mm.plugin.sns.ui.sheet.ItemInfo");
            SnsMethodCalculate.markStartTimeMs("setContactInfo", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder");
            com.tencent.mm.storage.d3 d3Var2 = s0Var2.f301835d;
            if (d3Var2 == null) {
                SnsMethodCalculate.markEndTimeMs("setContactInfo", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder");
            } else {
                p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                String strH1 = d3Var2.h1();
                ((o53.a) u0Var).getClass();
                String strA = nt0.x1.a(d3Var2, strH1);
                SnsMethodCalculate.markStartTimeMs("getUserTextView", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder");
                Object value3 = ((oh5.n) wVar.f301862f).getValue();
                kotlin.jvm.internal.o.f(value3, "getValue(...)");
                SnsMethodCalculate.markEndTimeMs("getUserTextView", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder");
                ((TextView) value3).setText(com.tencent.mm.smiley.w1.ga().sa(strA, true));
                rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
                SnsMethodCalculate.markStartTimeMs("getAvatarImg", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder");
                Object value4 = ((oh5.n) wVar.f301861e).getValue();
                kotlin.jvm.internal.o.f(value4, "getValue(...)");
                SnsMethodCalculate.markEndTimeMs("getAvatarImg", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder");
                ((com.tencent.mm.feature.avatar.w) zVar).aa((SnsAvatarImageView) value4, d3Var2.h1());
                View itemView2 = wVar.itemView;
                kotlin.jvm.internal.o.f(itemView2, "itemView");
                itemView2.setOnClickListener(new u(itemView2, 1000L, wVar, d3Var2));
                SnsMethodCalculate.markEndTimeMs("setContactInfo", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder");
            }
            if (getItemViewType(i16) == 6) {
                SnsMethodCalculate.markStartTimeMs("access$getMHaveLabelChosen$p", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
                boolean z17 = snsGroupDialog.K;
                SnsMethodCalculate.markEndTimeMs("access$getMHaveLabelChosen$p", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
                if (z17 || i16 != 0) {
                    wVar.h(R.drawable.b1y);
                } else {
                    wVar.h(R.drawable.f38870b21);
                }
            } else if (getItemViewType(i16) == 5) {
                SnsMethodCalculate.markStartTimeMs("access$getMHaveLabelChosen$p", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
                boolean z18 = snsGroupDialog.K;
                SnsMethodCalculate.markEndTimeMs("access$getMHaveLabelChosen$p", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
                if (z18 || i16 != 0) {
                    wVar.h(R.drawable.b1z);
                } else {
                    wVar.h(R.drawable.f38869b20);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$adapter$2$1");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        h3 d3Var;
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$adapter$2$1");
        kotlin.jvm.internal.o.g(parent, "parent");
        SnsGroupDialog snsGroupDialog = this.f301751d;
        switch (i16) {
            case 1:
                View viewInflate = ad.b(snsGroupDialog.getContext()).inflate(R.layout.f45508cs0, parent, false);
                kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                d3Var = new d3(viewInflate);
                break;
            case 2:
            case 3:
                View viewInflate2 = ad.b(snsGroupDialog.getContext()).inflate(R.layout.f45509cs1, parent, false);
                kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
                d3Var = new w0(viewInflate2);
                break;
            case 4:
                d3Var = new i2(ad.b(snsGroupDialog.getContext()).inflate(R.layout.cry, parent, false));
                break;
            case 5:
            case 6:
                View viewInflate3 = ad.b(snsGroupDialog.getContext()).inflate(R.layout.crz, parent, false);
                kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
                snsGroupDialog.getClass();
                SnsMethodCalculate.markStartTimeMs("getUiContext", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
                SnsMethodCalculate.markEndTimeMs("getUiContext", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
                d3Var = new w(viewInflate3, snsGroupDialog.f160572r);
                break;
            default:
                d3Var = new w0(new TextView(snsGroupDialog.getContext()));
                break;
        }
        SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$adapter$2$1");
        return d3Var;
    }
}
