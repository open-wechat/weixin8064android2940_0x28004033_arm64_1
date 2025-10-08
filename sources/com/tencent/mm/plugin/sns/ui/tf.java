package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class tf implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsCommentFooter f160650d;

    public tf(SnsCommentFooter snsCommentFooter) {
        this.f160650d = snsCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$6");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentFooter$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("SnsAdAtFriendRedDot", 0) == 1) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.NEW_BANDAGE_SNS_AD_COMMENT_AT_RED_DOT_BOOLEAN_SYNC, Boolean.FALSE);
        }
        String str = SnsCommentFooter.A1;
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        SnsCommentFooter snsCommentFooter = this.f160650d;
        ImageView imageView = snsCommentFooter.f157345n;
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        imageView.setVisibility(8);
        Intent intent = new Intent();
        intent.putExtra("list_attr", 16391);
        intent.putExtra("block_contact", nt0.w1.s());
        intent.putExtra("max_limit_num", 1);
        intent.putExtra("titile", SnsCommentFooter.e(snsCommentFooter).getString(R.string.j6l));
        oq4.l.v(SnsCommentFooter.e(snsCommentFooter), ".ui.contact.SelectContactUI", intent, 2333);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$6");
    }
}
