package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;
import wq4.fx4;
import wq4.kr0;
import wq4.yw4;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class eq extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b57;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        int integer;
        fx4 fx4Var;
        yw4 yw4Var;
        String str;
        sf2.h4 item = (sf2.h4) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.oov);
        TextView textView2 = (TextView) holder.n(R.id.oou);
        LinearLayout linearLayout = (LinearLayout) holder.n(R.id.iif);
        WeImageView weImageView = (WeImageView) holder.n(R.id.pmn);
        WeImageView weImageView2 = (WeImageView) holder.n(R.id.pmm);
        WeImageView weImageView3 = (WeImageView) holder.n(R.id.pml);
        TextView textView3 = (TextView) holder.n(R.id.oor);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = "";
        kr0 kr0Var = item.f355385d;
        wq4.xa xaVar = (wq4.xa) kr0Var.getCustom(2);
        if (xaVar != null) {
            integer = xaVar.getInteger(0);
            h0Var.f292782d = xaVar.getString(1);
        } else {
            integer = 0;
        }
        zw5 zw5Var = (zw5) kr0Var.getCustom(0);
        if (zw5Var != null && (fx4Var = zw5Var.f416444d) != null && (yw4Var = fx4Var.f399475d) != null) {
            if (textView != null) {
                textView.setText(yw4Var.f415576e);
            }
            String str2 = yw4Var.f415590v;
            if (str2 == null || str2.length() == 0) {
                str = yw4Var.f415579h;
            } else {
                str = yw4Var.f415590v + APLogFileUtil.SEPARATOR_LOG + yw4Var.f415579h;
            }
            if (textView2 != null) {
                textView2.setText(str);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderPoiManageItemConvert", "auditResult\uff1a " + integer, null);
        Context context = holder.f20431e;
        if (integer == 1) {
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setText(context.getText(R.string.f47852eu0));
            }
            if (weImageView != null) {
                weImageView.setVisibility(0);
            }
            if (weImageView2 == null) {
                return;
            }
            weImageView2.setVisibility(8);
            return;
        }
        if (integer == 2) {
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        if (integer != 3) {
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        if (weImageView3 != null) {
            weImageView3.setVisibility(0);
        }
        if (textView3 != null) {
            textView3.setText(context.getText(R.string.ety));
        }
        if (weImageView2 != null) {
            weImageView2.setVisibility(0);
        }
        if (weImageView != null) {
            weImageView.setVisibility(8);
        }
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            linearLayout.setOnClickListener(new dq(this, h0Var));
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
