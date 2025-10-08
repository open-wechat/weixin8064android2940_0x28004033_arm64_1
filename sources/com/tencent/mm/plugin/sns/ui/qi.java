package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import android.widget.ExpandableListView;
import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.TimelineGroupUserBehaviorStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes10.dex */
public class qi implements ExpandableListView.OnChildClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsLabelUI f160381a;

    public qi(SnsLabelUI snsLabelUI) {
        this.f160381a = snsLabelUI;
    }

    @Override // android.widget.ExpandableListView.OnChildClickListener
    public boolean onChildClick(ExpandableListView expandableListView, View view, int i16, int i17, long j16) throws ClassNotFoundException {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("onChildClick", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$3");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "ExpandableListView click groupPosition:%d ,childPosition:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        int i18 = q04.a.f332092u;
        SnsLabelUI snsLabelUI = this.f160381a;
        if (i17 == i18) {
            SnsLabelUI.Q6(snsLabelUI, i16);
            SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            SnsMethodCalculate.markStartTimeMs("gotoSelectContact", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            Intent intent = new Intent();
            intent.putExtra("titile", snsLabelUI.getString(R.string.f45901fx));
            intent.putExtra("snsPostWhoCanSee", true);
            com.tencent.mm.ui.contact.h5.e();
            intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(com.tencent.mm.ui.contact.h5.f193826b));
            int i19 = snsLabelUI.f157459t;
            if (i19 == 2) {
                if (snsLabelUI.f157453n.f332105m.size() > 0) {
                    intent.putExtra("already_select_contact", com.tencent.mm.sdk.platformtools.x8.c1(snsLabelUI.f157453n.f332105m, ","));
                }
            } else if (i19 == 3 && snsLabelUI.f157453n.f332106n.size() > 0) {
                intent.putExtra("already_select_contact", com.tencent.mm.sdk.platformtools.x8.c1(snsLabelUI.f157453n.f332106n, ","));
            }
            intent.putExtra("KBlockOpenImFav", true);
            intent.putExtra("without_openim", true);
            intent.putExtra("CONTACT_INFO_UI_SOURCE", snsLabelUI.f157464y);
            oq4.l.v(snsLabelUI, ".ui.contact.SelectContactUI", intent, WearableStatusCodes.DATA_ITEM_TOO_LARGE);
            SnsMethodCalculate.markEndTimeMs("gotoSelectContact", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        } else if (i17 == q04.a.f332091t) {
            SnsLabelUI.Q6(snsLabelUI, i16);
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            SnsMethodCalculate.markStartTimeMs("gotoSelectGroup", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelUI", "goto select group", null);
            Intent intent2 = new Intent(snsLabelUI, (Class<?>) SnsSelectChatRoomUI.class);
            intent2.putExtra("titile", snsLabelUI.getString(R.string.jbi));
            intent2.putExtra("CONTACT_INFO_UI_SOURCE", snsLabelUI.f157464y);
            int i26 = snsLabelUI.f157459t;
            if (i26 == 2) {
                if (snsLabelUI.f157453n.f332107o.size() > 0) {
                    intent2.putExtra("already_select_contact", com.tencent.mm.sdk.platformtools.x8.c1(snsLabelUI.f157453n.f332107o, ","));
                }
            } else if (i26 == 3 && snsLabelUI.f157453n.f332108p.size() > 0) {
                intent2.putExtra("already_select_contact", com.tencent.mm.sdk.platformtools.x8.c1(snsLabelUI.f157453n.f332108p, ","));
            }
            intent2.putExtra("KBlockOpenImFav", true);
            snsLabelUI.startActivityForResult(intent2, WearableStatusCodes.INVALID_TARGET_NODE);
            SnsMethodCalculate.markEndTimeMs("gotoSelectGroup", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
        } else {
            String str = (String) SnsLabelUI.K6(snsLabelUI).getChild(i16, i17 - q04.a.f332093v);
            SnsLabelUI.K6(snsLabelUI).d(str);
            if (i16 == 2) {
                SnsLabelUI.L6(snsLabelUI, 1, SnsLabelUI.K6(snsLabelUI).f332103k, str, view);
            } else if (i16 == 3) {
                SnsLabelUI.L6(snsLabelUI, 2, SnsLabelUI.K6(snsLabelUI).f332104l, str, view);
            }
        }
        if (i17 != q04.a.f332092u) {
            if (i17 == q04.a.f332091t) {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("increaseFromChatroomClick", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct = l0Var.f155135m;
                if (timelineGroupUserBehaviorStruct != null) {
                    int i27 = timelineGroupUserBehaviorStruct.f58325o;
                    if (i27 <= 0) {
                        z16 = true;
                        timelineGroupUserBehaviorStruct.f58325o = 1;
                    } else {
                        z16 = true;
                        timelineGroupUserBehaviorStruct.f58325o = i27 + 1;
                    }
                } else {
                    z16 = true;
                }
                SnsMethodCalculate.markEndTimeMs("increaseFromChatroomClick", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            }
            SnsMethodCalculate.markEndTimeMs("onChildClick", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$3");
            return z16;
        }
        com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var2.getClass();
        SnsMethodCalculate.markStartTimeMs("increaseFromContactClick", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct2 = l0Var2.f155135m;
        if (timelineGroupUserBehaviorStruct2 != null) {
            int i28 = timelineGroupUserBehaviorStruct2.f58329s;
            if (i28 <= 0) {
                timelineGroupUserBehaviorStruct2.f58329s = 1;
            } else {
                timelineGroupUserBehaviorStruct2.f58329s = i28 + 1;
            }
        }
        SnsMethodCalculate.markEndTimeMs("increaseFromContactClick", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        z16 = true;
        SnsMethodCalculate.markEndTimeMs("onChildClick", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$3");
        return z16;
    }
}
