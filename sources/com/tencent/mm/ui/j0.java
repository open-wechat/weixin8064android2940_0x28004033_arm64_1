package com.tencent.mm.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class j0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ AllRemindMsgUI f195804d;

    public j0(AllRemindMsgUI allRemindMsgUI) {
        this.f195804d = allRemindMsgUI;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        LinkedList linkedList = this.f195804d.f184981i;
        if (linkedList == null) {
            return 0;
        }
        return linkedList.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        AllRemindMsgUI allRemindMsgUI = this.f195804d;
        q0 q0Var = (q0) allRemindMsgUI.f184981i.get(i16);
        p0 p0Var = (p0) h3Var;
        p0Var.f196332d.setTag(q0Var);
        TextView textView = p0Var.f196335g;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context = allRemindMsgUI.getContext();
        String str = q0Var.f196362b;
        float textSize = p0Var.f196335g.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        TextView textView2 = p0Var.f196333e;
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context2 = allRemindMsgUI.getContext();
        String str2 = q0Var.f196363c;
        float textSize2 = p0Var.f196333e.getTextSize();
        ((w90.e) xVar2).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str2, textSize2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = q0Var.f196364d;
        if (j16 - jCurrentTimeMillis < 60000) {
            p0Var.f196334f.setText(allRemindMsgUI.getContext().getString(R.string.fci, 1));
        } else if (j16 - jCurrentTimeMillis < 3600000) {
            p0Var.f196334f.setText(allRemindMsgUI.getContext().getString(R.string.fci, Long.valueOf((q0Var.f196364d - jCurrentTimeMillis) / 60000)));
        } else if (j16 - jCurrentTimeMillis < 10800000) {
            TextView textView3 = p0Var.f196334f;
            AppCompatActivity context3 = allRemindMsgUI.getContext();
            Long lValueOf = Long.valueOf((q0Var.f196364d - jCurrentTimeMillis) / 3600000);
            long j17 = q0Var.f196364d;
            textView3.setText(context3.getString(R.string.fch, lValueOf, Long.valueOf(((j17 - jCurrentTimeMillis) - (((j17 - jCurrentTimeMillis) / 3600000) * 3600000)) / 60000)));
        } else {
            p0Var.f196334f.setText(qp4.m1.f(allRemindMsgUI.getContext(), q0Var.f196364d, true));
        }
        if (q0Var.f196365e == 2) {
            p0Var.f196336h.setImageDrawable(allRemindMsgUI.getContext().getResources().getDrawable(R.drawable.bv3));
            return;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(p0Var.f196336h, q0Var.f196361a);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new p0(this.f195804d, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cdx, viewGroup, false));
    }
}
