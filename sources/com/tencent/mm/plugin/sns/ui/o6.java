package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.SnsVideoPublishLogStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.vlog.ui.fake.VLogFakePlayActivity;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class o6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i6 f160084d;

    public o6(i6 i6Var) {
        this.f160084d = i6Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        int width;
        int height;
        String str;
        String str2;
        boolean z16;
        o6 o6Var;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        MMActivity mMActivity;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.NewSightWidget$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/NewSightWidget$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        i6 i6Var = this.f160084d;
        boolean z17 = i6Var.A;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        MMActivity mMActivity2 = i6Var.f159994d;
        if (z17) {
            rg0.j1.i();
            if (!rg0.j1.u().l()) {
                tw4.u7.k(mMActivity2, null);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/NewSightWidget$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.NewSightWidget$4");
                return;
            }
            if (SnsTimeLineUI.x7()) {
                SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                i6Var.u();
                SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            } else {
                SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                i6Var.z();
                SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            }
            o6Var = this;
            str6 = "onClick";
            str7 = "com.tencent.mm.plugin.sns.ui.NewSightWidget$4";
            str4 = "android/view/View$OnClickListener";
            str5 = "com/tencent/mm/plugin/sns/ui/NewSightWidget$4";
            str3 = "(Landroid/view/View;)V";
        } else {
            com.tencent.mm.plugin.sns.statistics.p0 p0Var = com.tencent.mm.plugin.sns.statistics.p0.f155223a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("updateEditPagePlayStartTime", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoPublishReporter", "sessionId: " + com.tencent.mm.plugin.sns.statistics.p0.f155224b + ", lastTimeStamp: " + com.tencent.mm.plugin.sns.statistics.p0.f155229g + ", currentTimeStamp: " + jCurrentTimeMillis, null);
            com.tencent.mm.plugin.sns.statistics.p0.f155229g = jCurrentTimeMillis;
            SnsMethodCalculate.markStartTimeMs("updateEditPagePlayCnt", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
            SnsVideoPublishLogStruct snsVideoPublishLogStruct = com.tencent.mm.plugin.sns.statistics.p0.f155225c;
            long j16 = snsVideoPublishLogStruct.f57878i;
            snsVideoPublishLogStruct.f57878i = j16 + 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoPublishReporter", "updateEditPagePlayCnt >> sessionId: " + com.tencent.mm.plugin.sns.statistics.p0.f155225c.f57873d + ", lastCnt: " + j16 + ", currentCnt: " + com.tencent.mm.plugin.sns.statistics.p0.f155225c.f57878i, null);
            SnsMethodCalculate.markEndTimeMs("updateEditPagePlayCnt", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
            SnsMethodCalculate.markEndTimeMs("updateEditPagePlayStartTime", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
            int[] iArr = new int[2];
            if (view != null) {
                view.getLocationInWindow(iArr);
                width = view.getWidth();
                height = view.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            int i16 = iArr[0];
            int i17 = iArr[1];
            r04.b bVar = i6Var.I;
            MMActivity mMActivity3 = bVar.f341321a;
            SnsMethodCalculate.markStartTimeMs("doClick", "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper");
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(bVar.f341322b == null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFakeVLogHelper", "doClick %b", objArr);
            if (bVar.f341322b == null) {
                SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper");
                str2 = "onClick";
                z16 = false;
            } else {
                try {
                    str2 = "onClick";
                    try {
                        int i18 = VLogFakePlayActivity.f165851h;
                        Intent intent = new Intent(mMActivity3, (Class<?>) VLogFakePlayActivity.class);
                        str = "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper";
                        try {
                            intent.putExtra("intent_taskid", bVar.f341324d);
                            intent.putExtra("intent_thumbpath", bVar.f341322b.f410703i);
                            intent.putExtra("sns_video_scene", 6);
                            intent.putExtra("img_gallery_left", i16);
                            intent.putExtra("img_gallery_top", i17);
                            intent.putExtra("img_gallery_width", width);
                            intent.putExtra("img_gallery_height", height);
                            mMActivity3.startActivityForResult(intent, 12);
                            mMActivity3.overridePendingTransition(0, 0);
                        } catch (ClassNotFoundException unused) {
                        }
                    } catch (ClassNotFoundException unused2) {
                        str = "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper";
                    }
                } catch (ClassNotFoundException unused3) {
                    str = "com.tencent.mm.plugin.sns.ui.vlog.SnsFakeVLogHelper";
                    str2 = "onClick";
                }
                SnsMethodCalculate.markEndTimeMs("doClick", str);
                z16 = true;
            }
            if (z16) {
                String str8 = str2;
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/NewSightWidget$4", "android/view/View$OnClickListener", str8, "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs(str8, "com.tencent.mm.plugin.sns.ui.NewSightWidget$4");
                return;
            }
            o6Var = this;
            str3 = "(Landroid/view/View;)V";
            str4 = "android/view/View$OnClickListener";
            str5 = "com/tencent/mm/plugin/sns/ui/NewSightWidget$4";
            str6 = str2;
            SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            boolean z18 = i6Var.O;
            SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            if (z18 && !i6.o(i6Var).isEmpty()) {
                Intent intent2 = new Intent();
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                boolean z19 = i6Var.P;
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                if (z19) {
                    mMActivity = mMActivity2;
                    intent2.setClassName(mMActivity, "com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoActivity");
                } else {
                    mMActivity = mMActivity2;
                    intent2.setClassName(mMActivity, "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoActivity");
                }
                intent2.putExtra("intent_video_background_word_id", i6.o(i6Var));
                intent2.putExtra("intent_video_is_preview", true);
                intent2.putExtra("intent_left", iArr[0]);
                intent2.putExtra("intent_top", iArr[1]);
                intent2.putExtra("intent_width", width);
                intent2.putExtra("intent_height", height);
                SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                String str9 = i6Var.f158763j;
                SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                intent2.putExtra("intent_video_thumb_path", str9);
                mMActivity.startActivityForResult(intent2, 12);
                mMActivity.overridePendingTransition(0, 0);
                ie0.a.h(o6Var, str5, str4, str6, str3);
                SnsMethodCalculate.markEndTimeMs(str6, "com.tencent.mm.plugin.sns.ui.NewSightWidget$4");
                return;
            }
            int i19 = height;
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            int i26 = width;
            String str10 = i6Var.f158765k;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            if (!com.tencent.mm.vfs.w6.k(str10)) {
                StringBuilder sb6 = new StringBuilder("click videopath is not exist ");
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                String str11 = i6Var.f158765k;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                sb6.append(str11);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", sb6.toString(), null);
                ie0.a.h(o6Var, str5, str4, str6, str3);
                SnsMethodCalculate.markEndTimeMs(str6, "com.tencent.mm.plugin.sns.ui.NewSightWidget$4");
                return;
            }
            str7 = "com.tencent.mm.plugin.sns.ui.NewSightWidget$4";
            Intent intent3 = new Intent(mMActivity2, (Class<?>) SnsOnlineVideoActivity.class);
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            String str12 = i6Var.f158765k;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            intent3.putExtra("intent_videopath", str12);
            SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            String str13 = i6Var.f158763j;
            SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            intent3.putExtra("intent_thumbpath", str13);
            intent3.putExtra("intent_isad", false);
            intent3.putExtra("intent_ispreview", true);
            SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            boolean z26 = i6Var.G;
            SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            intent3.putExtra("KBlockAdd", z26);
            intent3.putExtra("sns_video_scene", 6);
            intent3.putExtra("img_gallery_left", iArr[0]);
            intent3.putExtra("img_gallery_top", iArr[1]);
            intent3.putExtra("img_gallery_width", i26);
            intent3.putExtra("img_gallery_height", i19);
            mMActivity2.startActivityForResult(intent3, 12);
            mMActivity2.overridePendingTransition(0, 0);
        }
        ie0.a.h(o6Var, str5, str4, str6, str3);
        SnsMethodCalculate.markEndTimeMs(str6, str7);
    }
}
