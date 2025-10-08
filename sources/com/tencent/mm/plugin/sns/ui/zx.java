package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class zx implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f161841d;

    /* renamed from: e */
    public final /* synthetic */ View f161842e;

    /* renamed from: f */
    public final /* synthetic */ dy f161843f;

    public zx(dy dyVar, View view, View view2) {
        this.f161843f = dyVar;
        this.f161841d = view;
        this.f161842e = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineCommentHelper", "snsCommentFix initCommentView.", null);
        View view = this.f161842e;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
        dy dyVar = this.f161843f;
        dyVar.getClass();
        SnsMethodCalculate.markStartTimeMs("initCommentView", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
        View view2 = this.f161841d;
        BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) view2.getTag();
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(baseViewHolder.f159366g);
        if (snsInfoJ1 != null) {
            tv0.w.d(740);
            com.tencent.mm.plugin.sns.model.s5.e(snsInfoJ1);
            pw3.x0.V(snsInfoJ1);
            snsInfoJ1.isAd();
            snsInfoJ1.getUxinfo();
            snsInfoJ1.getUserName();
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/TimeLineCommentHelper", "initCommentView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/TimeLineCommentHelper", "initCommentView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineCommentHelper", "snsCommentFix cacheCommentContainer visible.", null);
        pp ppVar = dyVar.f158439b;
        view.startAnimation(ppVar.f160257o);
        view.sendAccessibilityEvent(8);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pe);
        dyVar.f158443f = linearLayout;
        com.tencent.mm.plugin.sns.ui.listener.i iVar = ppVar.f160248f;
        linearLayout.setOnClickListener(iVar.f159810r);
        LinearLayout linearLayout2 = dyVar.f158443f;
        View.OnTouchListener onTouchListener = ppVar.L;
        linearLayout2.setOnTouchListener(onTouchListener);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.qd);
        dyVar.f158444g = linearLayout3;
        linearLayout3.setOnClickListener(iVar.f159811s);
        dyVar.f158444g.setOnTouchListener(onTouchListener);
        dyVar.f158444g.setTag(baseViewHolder);
        dyVar.f158443f.setTag(baseViewHolder);
        WeImageView weImageView = (WeImageView) dyVar.f158444g.findViewById(R.id.qc);
        WeImageView weImageView2 = (WeImageView) dyVar.f158443f.findViewById(R.id.p5);
        weImageView2.setIconColor(view2.getResources().getColor(R.color.an));
        TextView textView = (TextView) dyVar.f158444g.findViewById(R.id.qe);
        TextView textView2 = (TextView) dyVar.f158443f.findViewById(R.id.pf);
        boolean zF = com.tencent.mm.plugin.sns.storage.r2.f(baseViewHolder.f159360d);
        Context context = dyVar.f158438a;
        if (zF) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineCommentHelper", "snsCommentFix isInValid.", null);
            dyVar.f158443f.setEnabled(false);
            dyVar.f158444g.setEnabled(false);
            textView2.setTextColor(context.getResources().getColor(R.color.a5z));
            if (baseViewHolder.f159356b == 10) {
                weImageView.setImageResource(R.raw.friendactivity_comment_likeicon_golden_normal);
                weImageView2.setImageResource(R.raw.friendactivity_comment_writeicon_golden_normal);
            } else {
                weImageView.setImageResource(R.raw.icons_outlined_like);
                weImageView.setIconColor(view2.getResources().getColor(R.color.an));
                weImageView2.setImageResource(R.raw.friendactivity_comment_writeicon_normal);
            }
            textView.setText(context.getString(R.string.jc8));
            textView.setTextColor(context.getResources().getColor(R.color.a5z));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineCommentHelper", "snsCommentFix Valid.", null);
            dyVar.f158443f.setEnabled(true);
            if (baseViewHolder.f159356b == 10) {
                weImageView.setImageResource(R.drawable.alk);
                weImageView2.setImageResource(R.drawable.all);
                textView.setTextColor(context.getResources().getColor(R.color.a67));
                textView2.setTextColor(context.getResources().getColor(R.color.a67));
            } else {
                textView.setTextColor(context.getResources().getColor(R.color.ab0));
                textView2.setTextColor(context.getResources().getColor(R.color.ab0));
            }
            dyVar.f158444g.setEnabled(true);
            if (baseViewHolder.f159368h == 0) {
                weImageView.setImageResource(R.raw.icons_outlined_like);
                weImageView.setIconColor(view2.getResources().getColor(R.color.an));
                textView.setText(context.getString(R.string.jc8));
                textView.setContentDescription(context.getString(R.string.jc8));
            } else {
                if (dyVar.f158441d) {
                    weImageView.setImageResource(R.raw.icons_filled_like);
                    weImageView.setIconColor(view2.getResources().getColor(R.color.ac));
                } else {
                    weImageView.setImageResource(R.raw.icons_outlined_like);
                    weImageView.setIconColor(view2.getResources().getColor(R.color.an));
                }
                textView.setText(context.getString(R.string.jam));
                textView.setContentDescription(context.getString(R.string.j5o));
            }
        }
        if (baseViewHolder.f159356b == 10) {
            dyVar.f158444g.setBackgroundResource(R.drawable.an5);
            dyVar.f158443f.setBackgroundResource(R.drawable.an6);
        }
        SnsMethodCalculate.markEndTimeMs("initCommentView", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.TimeLineCommentHelper$1");
    }
}
