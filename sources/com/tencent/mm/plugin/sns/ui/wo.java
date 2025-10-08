package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.uu5;

/* loaded from: classes4.dex */
public class wo extends com.tencent.mm.ui.r9 {

    /* renamed from: o, reason: collision with root package name */
    public final View.OnClickListener f161470o;

    /* renamed from: p, reason: collision with root package name */
    public final Activity f161471p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ SnsStrangerCommentDetailUI f161472q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo(SnsStrangerCommentDetailUI snsStrangerCommentDetailUI, Activity activity) {
        super(activity, new com.tencent.mm.plugin.sns.storage.q1());
        this.f161472q = snsStrangerCommentDetailUI;
        this.f161470o = new to(this);
        this.f161471p = activity;
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) throws Exception {
        SnsMethodCalculate.markStartTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter");
        com.tencent.mm.plugin.sns.storage.q1 q1Var = (com.tencent.mm.plugin.sns.storage.q1) obj;
        SnsMethodCalculate.markStartTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter");
        if (q1Var == null) {
            q1Var = new com.tencent.mm.plugin.sns.storage.q1();
        }
        q1Var.convertFrom(cursor);
        SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter");
        SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter");
        return q1Var;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        vo voVar;
        View viewInflate;
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter");
        Activity activity = this.f161471p;
        if (view == null) {
            voVar = new vo(this);
            viewInflate = View.inflate(activity, R.layout.ctt, null);
            voVar.f160832a = (ImageView) viewInflate.findViewById(R.id.n76);
            voVar.f160835d = (TextView) viewInflate.findViewById(R.id.n7a);
            voVar.f160833b = (TextView) viewInflate.findViewById(R.id.n7e);
            voVar.f160836e = (TextView) viewInflate.findViewById(R.id.n7f);
            voVar.f160834c = (TextView) viewInflate.findViewById(R.id.n7g);
            voVar.f160837f = (ImageView) viewInflate.findViewById(R.id.n7b);
            viewInflate.setTag(voVar);
        } else {
            voVar = (vo) view.getTag();
            viewInflate = view;
        }
        com.tencent.mm.plugin.sns.storage.q1 q1Var = (com.tencent.mm.plugin.sns.storage.q1) getItem(i16);
        try {
            uu5 uu5Var = (uu5) new uu5().parseFrom(q1Var.field_curActionBuf);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).da(voVar.f160832a, uu5Var.f411966d, fz3.d.f234378a.i());
            voVar.f160832a.setTag(uu5Var.f411966d);
            voVar.f160832a.setOnClickListener(this.f161470o);
            String str = uu5Var.f411968f;
            if (str == null) {
                str = ((com.tencent.mm.plugin.sns.storage.q1) this.f196424d).field_talker;
            }
            voVar.f160833b.setTag(uu5Var.f411966d);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = voVar.f160833b.getTextSize();
            ((w90.e) xVar).getClass();
            SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(activity, str, textSize);
            spannableStringJ.setSpan(new uo(this, activity, uu5Var.f411966d, null), 0, str.length(), 33);
            voVar.f160833b.setText(spannableStringJ, TextView.BufferType.SPANNABLE);
            voVar.f160833b.setOnTouchListener(new p5());
            if (q1Var.field_type == 3) {
                voVar.f160835d.setVisibility(0);
                voVar.f160837f.setVisibility(8);
                ws.d(activity, uu5Var.f411972m * 1000);
                voVar.f160835d.setText(uu5Var.f411973n + " ");
                ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ta(voVar.f160835d, 2);
                voVar.f160835d.setVisibility(0);
            } else {
                voVar.f160835d.setVisibility(8);
                voVar.f160837f.setVisibility(0);
            }
            if (nt0.w1.s().equals(uu5Var.f411966d)) {
                voVar.f160836e.setVisibility(8);
            } else {
                voVar.f160836e.setVisibility(0);
                t(voVar.f160836e, uu5Var.f411971i);
            }
            voVar.f160834c.setText("" + ws.d(activity, uu5Var.f411972m * 1000));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsStrangerCommentDetailUI", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter");
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        SnsMethodCalculate.markStartTimeMs("initCursor", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter");
        q();
        SnsMethodCalculate.markEndTimeMs("initCursor", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter");
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        SnsMethodCalculate.markStartTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter");
        com.tencent.mm.plugin.sns.storage.r1 r1VarQb = com.tencent.mm.plugin.sns.model.l4.Qb();
        int i16 = SnsStrangerCommentDetailUI.f157636z;
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsStrangerCommentDetailUI snsStrangerCommentDetailUI = this.f161472q;
        String str = snsStrangerCommentDetailUI.f157648s;
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        long j16 = snsStrangerCommentDetailUI.f157644o;
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        r1VarQb.getClass();
        SnsMethodCalculate.markStartTimeMs("getStrangerCursor", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        StringBuilder sb6 = new StringBuilder("select *, rowid from SnsComment where talker = ");
        r1VarQb.d1();
        sb6.append(xu4.a0.q(str));
        sb6.append(" and  snsID = ");
        sb6.append(j16);
        sb6.append(" and ( type = 3 or type = 5 )");
        Cursor cursorJ = r1VarQb.f156381d.j(sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("getStrangerCursor", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        s(cursorJ);
        SnsMethodCalculate.markEndTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter");
    }

    public final void t(TextView textView, int i16) {
        SnsMethodCalculate.markStartTimeMs("setSource", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter");
        Activity activity = this.f161471p;
        SnsStrangerCommentDetailUI snsStrangerCommentDetailUI = this.f161472q;
        if (i16 != 18) {
            switch (i16) {
                case 22:
                case 23:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                    textView.setText(snsStrangerCommentDetailUI.getString(R.string.jac));
                    textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, is4.a.i(activity, R.drawable.bld), (Drawable) null);
                    break;
                case 25:
                    textView.setText(snsStrangerCommentDetailUI.getString(R.string.ja_));
                    textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, is4.a.i(activity, R.drawable.bl_), (Drawable) null);
                    break;
                case 30:
                    textView.setText(snsStrangerCommentDetailUI.getString(R.string.jab));
                    textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, is4.a.i(activity, R.drawable.bla), (Drawable) null);
                    break;
                default:
                    textView.setText(snsStrangerCommentDetailUI.getString(R.string.jad));
                    textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, is4.a.i(activity, R.drawable.blc), (Drawable) null);
                    break;
            }
        } else {
            textView.setText(snsStrangerCommentDetailUI.getString(R.string.jaa));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, is4.a.i(activity, R.drawable.blb), (Drawable) null);
        }
        SnsMethodCalculate.markEndTimeMs("setSource", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$CommentListAdapter");
    }
}
