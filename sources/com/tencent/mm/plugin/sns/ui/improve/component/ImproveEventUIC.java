package com.tencent.mm.plugin.sns.ui.improve.component;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.autogen.events.ActiveStatusChangedForDataReportEvent;
import com.tencent.mm.autogen.events.NewNotificationEvent;
import com.tencent.mm.autogen.events.SnsAdLongVideoBrowseStatusChangedForDataReportEvent;
import com.tencent.mm.autogen.events.SnsExposeItemNotifyEvent;
import com.tencent.mm.autogen.events.SnsFavFeedForDataReportEvent;
import com.tencent.mm.autogen.events.SnsFinderPostEvent;
import com.tencent.mm.autogen.events.SnsForwardFeedToChatRoomForDataReportEvent;
import com.tencent.mm.autogen.events.SnsForwardFeedToSingleChatForDataReportEvent;
import com.tencent.mm.autogen.events.SnsForwardFeedToSnsForDataReportEvent;
import com.tencent.mm.autogen.events.SnsJumpPermissionSettingEvent;
import com.tencent.mm.autogen.events.SnsJumpProfileEvent;
import com.tencent.mm.autogen.events.SnsJumpReportEvent;
import com.tencent.mm.autogen.events.SnsOtherFeedClickEvent;
import com.tencent.mm.autogen.events.SnsPermissionNotifyEvent;
import com.tencent.mm.autogen.events.SnsRepostEvent;
import com.tencent.mm.autogen.events.SnsUploadPostDoneEvent;
import com.tencent.mm.mj_template.api.MaasAlbumMultiTemplateRequestParams;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.p2;
import dl.bw;
import dl.hw;
import dl.ov;
import dl.zv;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import pq3.g3;
import pq3.w3;

/* loaded from: classes4.dex */
public final class ImproveEventUIC extends j {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f158870d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f158871e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveEventUIC(final AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        ArrayList arrayList = new ArrayList();
        this.f158870d = arrayList;
        final androidx.lifecycle.y lifecycleOwner = getLifecycleOwner();
        IListener<SnsJumpProfileEvent> iListener = new IListener<SnsJumpProfileEvent>(lifecycleOwner) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$profileJumperListener$1
            {
                this.__eventId = -545742041;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$profileJumperListener$1");
                SnsJumpProfileEvent event = (SnsJumpProfileEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$profileJumperListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                ImproveEventUIC improveEventUIC = this.f158877d;
                if (improveEventUIC.isActive()) {
                    SnsMethodCalculate.markStartTimeMs("access$profileJumpImpl", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
                    SnsMethodCalculate.markStartTimeMs("profileJumpImpl", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
                    String str = event.f52160g.f212342a;
                    m2.j("MicroMsg.Improve.EventUIC", "jump to profile page username:" + str, null);
                    Intent intent = new Intent();
                    oz3.b0.f323496a.e(intent, event);
                    intent.putExtra("CONTACT_INFO_UI_SOURCE", 6);
                    intent.putExtra("Contact_User", str);
                    ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent, improveEventUIC.getContext());
                    ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).ma(12076, kotlin.jvm.internal.o.b(str, nt0.w1.s()) ? "BrowseMyAlbumTime" : "BrowseOtherAlbumTime");
                    SnsMethodCalculate.markEndTimeMs("profileJumpImpl", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
                    SnsMethodCalculate.markEndTimeMs("access$profileJumpImpl", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$profileJumperListener$1");
                    z16 = true;
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$profileJumperListener$1");
                    z16 = false;
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$profileJumperListener$1");
                return z16;
            }
        };
        final androidx.lifecycle.y lifecycleOwner2 = getLifecycleOwner();
        IListener<SnsJumpPermissionSettingEvent> iListener2 = new IListener<SnsJumpPermissionSettingEvent>(lifecycleOwner2) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$permissionSettingJumperListener$1
            {
                this.__eventId = -1390092593;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$permissionSettingJumperListener$1");
                SnsJumpPermissionSettingEvent event = (SnsJumpPermissionSettingEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$permissionSettingJumperListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                ImproveEventUIC improveEventUIC = this.f158876d;
                boolean z16 = false;
                if (improveEventUIC.isActive()) {
                    zv zvVar = event.f52159g;
                    long j16 = zvVar.f214784b;
                    String str = zvVar.f214783a;
                    Intent intent = new Intent();
                    intent.putExtra("sns_permission_snsinfo_svr_id", j16);
                    intent.putExtra("sns_permission_userName", str);
                    intent.putExtra("sns_permission_anim", true);
                    intent.putExtra("sns_permission_block_scene", 5);
                    oq4.l.n(improveEventUIC.getContext(), Scopes.PROFILE, ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_set_default_chatonly, 0) == 0 ? ".ui.PermissionSettingUI" : ".ui.PermissionSettingUI2", intent, 11);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$permissionSettingJumperListener$1");
                    z16 = true;
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$permissionSettingJumperListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$permissionSettingJumperListener$1");
                return z16;
            }
        };
        final androidx.lifecycle.y lifecycleOwner3 = getLifecycleOwner();
        IListener<SnsJumpReportEvent> iListener3 = new IListener<SnsJumpReportEvent>(lifecycleOwner3) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$reportJumperListener$1
            {
                this.__eventId = -1850845616;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$reportJumperListener$1");
                SnsJumpReportEvent event = (SnsJumpReportEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$reportJumperListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                ImproveEventUIC improveEventUIC = this.f158878d;
                boolean z17 = false;
                if (improveEventUIC.isActive()) {
                    SnsMethodCalculate.markStartTimeMs("access$handleFeedReport", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
                    SnsMethodCalculate.markStartTimeMs("handleFeedReport", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
                    bw bwVar = event.f52161g;
                    long j16 = bwVar.f212448b;
                    String str = bwVar.f212447a;
                    lq1.x xVar = (lq1.x) bv4.n0.c(lq1.x.class);
                    String strT0 = pw3.x0.t0(j16);
                    kotlin.jvm.internal.o.f(strT0, "longToString(...)");
                    ((gr1.f) xVar).ga(12076, "ExposeFeedCount", strT0);
                    m2.j("MicroMsg.Improve.EventUIC", "expose id " + j16 + ' ' + str, null);
                    if (qy1.d.g().l("clicfg_sns_expose_config_switch_android", false, false, true)) {
                        Bundle bundle = new Bundle();
                        Bundle bundle2 = new Bundle();
                        bundle.putString("appId", "wxalited4df4810a40b1d9ddc0cbea44d263fd9");
                        bundle.putString("query", "{\"scene\":33}");
                        bundle2.putString("k_username", str);
                        bundle2.putLong("k_expose_msg_id", j16);
                        bundle.putBundle(WxaLiteAppInfo.KEY_EXTRA_DATA, bundle2);
                        m2.j("MicroMsg.Improve.EventUIC", "open liteapp:wxalited4df4810a40b1d9ddc0cbea44d263fd9,page:", null);
                        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(improveEventUIC.getActivity(), bundle, true, false, new o(j16, str, improveEventUIC));
                        z16 = true;
                    } else {
                        Intent intent = new Intent();
                        intent.putExtra("k_expose_msg_id", j16);
                        intent.putExtra("k_username", str);
                        intent.putExtra("showShare", false);
                        String KExposeH5Url = p2.f196340a;
                        kotlin.jvm.internal.o.f(KExposeH5Url, "KExposeH5Url");
                        z16 = true;
                        String str2 = String.format(KExposeH5Url, Arrays.copyOf(new Object[]{33}, 1));
                        kotlin.jvm.internal.o.f(str2, "format(...)");
                        intent.putExtra("rawUrl", str2);
                        oq4.l.j(improveEventUIC.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
                    }
                    SnsMethodCalculate.markEndTimeMs("handleFeedReport", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
                    SnsMethodCalculate.markEndTimeMs("access$handleFeedReport", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$reportJumperListener$1");
                    z17 = z16;
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$reportJumperListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$reportJumperListener$1");
                return z17;
            }
        };
        final androidx.lifecycle.y lifecycleOwner4 = getLifecycleOwner();
        IListener<SnsOtherFeedClickEvent> iListener4 = new IListener<SnsOtherFeedClickEvent>(lifecycleOwner4) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$otherFeedClickIListener$1
            {
                this.__eventId = 323618552;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Removed duplicated region for block: B:59:0x00e0  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x00f4  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x0100  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r13) {
                /*
                    Method dump skipped, instructions count: 352
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$otherFeedClickIListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        final androidx.lifecycle.y lifecycleOwner5 = getLifecycleOwner();
        IListener<SnsFinderPostEvent> iListener5 = new IListener<SnsFinderPostEvent>(lifecycleOwner5) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$finderPostListener$1
            {
                this.__eventId = 1192680940;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$finderPostListener$1");
                SnsFinderPostEvent event = (SnsFinderPostEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$finderPostListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                boolean z16 = false;
                if (this.f158873d.isActive()) {
                    m2.j("MicroMsg.Improve.EventUIC", "PhotoTimeLineItem click to post finder", null);
                    ov ovVar = event.f52148g;
                    SnsInfo snsInfo = ovVar.f213792c;
                    int i16 = ovVar.f213790a;
                    Context context = ovVar.f213791b;
                    w3 w3Var = w3.f330104d;
                    boolean zK = true;
                    if (i16 == 2) {
                        TimeLineObject timeLine = snsInfo.getTimeLine();
                        kotlin.jvm.internal.o.f(timeLine, "getTimeLine(...)");
                        String strJ = r2.j("sns_table_", snsInfo.localid);
                        g3 g3Var = g3.f329942a;
                        ArrayList arrayListH = g3Var.h(strJ);
                        if (arrayListH == null || !((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).ob()) {
                            kotlin.jvm.internal.o.d(context);
                            String ContentDesc = timeLine.ContentDesc;
                            kotlin.jvm.internal.o.f(ContentDesc, "ContentDesc");
                            zK = g3Var.k(context, ContentDesc, snsInfo.field_snsId, snsInfo.localid, strJ, true, false);
                        } else {
                            fs0.g gVar = (fs0.g) bv4.n0.c(fs0.g.class);
                            kotlin.jvm.internal.o.d(context);
                            Intent intent = new Intent();
                            intent.putExtra("key_maas_entrance", 9);
                            String ContentDesc2 = timeLine.ContentDesc;
                            kotlin.jvm.internal.o.f(ContentDesc2, "ContentDesc");
                            ((ps0.i) gVar).aa(context, intent, new MaasAlbumMultiTemplateRequestParams(arrayListH, true, true, true, g3Var.g(ContentDesc2, snsInfo.field_snsId, snsInfo.localid, strJ)));
                        }
                        z16 = zK;
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$finderPostListener$1");
                    } else {
                        if (i16 != 1 && i16 != 0) {
                            zK = false;
                        }
                        if (zK) {
                            TimeLineObject timeLine2 = snsInfo.getTimeLine();
                            kotlin.jvm.internal.o.f(timeLine2, "getTimeLine(...)");
                            String str = timeLine2.ContentDesc;
                            String strJ2 = r2.j("sns_table_", snsInfo.localid);
                            g3 g3Var2 = g3.f329942a;
                            kotlin.jvm.internal.o.d(context);
                            kotlin.jvm.internal.o.d(str);
                            g3Var2.j(context, strJ2, str, snsInfo.field_snsId, snsInfo.localid, timeLine2.videoTemplate, false, false);
                        }
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$finderPostListener$1");
                    }
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$finderPostListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$finderPostListener$1");
                return z16;
            }
        };
        final androidx.lifecycle.y lifecycleOwner6 = getLifecycleOwner();
        IListener<SnsRepostEvent> iListener6 = new IListener<SnsRepostEvent>(lifecycleOwner6) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsRepostListener$1
            {
                this.__eventId = -15715681;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsRepostListener$1");
                SnsRepostEvent event = (SnsRepostEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsRepostListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                if (this.f158885d.isActive()) {
                    String str = event.f52176g.f213957a;
                    m2.j("MicroMsg.Improve.EventUIC", "localId " + str, null);
                    s5.r(r2.m(str));
                    s5.q(r2.m(str));
                    l4.Vc().d();
                    AppCompatActivity activity2 = activity;
                    kotlin.jvm.internal.o.g(activity2, "activity");
                    ((ImproveHeaderUIC) d05.z.f207384a.a(activity2).a(ImproveHeaderUIC.class)).refreshError();
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsRepostListener$1");
                    z16 = true;
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsRepostListener$1");
                    z16 = false;
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsRepostListener$1");
                return z16;
            }
        };
        final androidx.lifecycle.y lifecycleOwner7 = getLifecycleOwner();
        IListener<SnsUploadPostDoneEvent> iListener7 = new IListener<SnsUploadPostDoneEvent>(lifecycleOwner7) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsUploadPostDoneListener$1
            {
                this.__eventId = 497662095;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsUploadPostDoneListener$1");
                SnsUploadPostDoneEvent event = (SnsUploadPostDoneEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsUploadPostDoneListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                if (this.f158887d.isActive()) {
                    ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).fa(12076, "PostFeedCount", 1);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsUploadPostDoneListener$1");
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsUploadPostDoneListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsUploadPostDoneListener$1");
                return false;
            }
        };
        final androidx.lifecycle.y lifecycleOwner8 = getLifecycleOwner();
        IListener<SnsExposeItemNotifyEvent> iListener8 = new IListener<SnsExposeItemNotifyEvent>(lifecycleOwner8) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsExposeItemNotifyListener$1
            {
                this.__eventId = 70537970;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsExposeItemNotifyListener$1");
                SnsExposeItemNotifyEvent event = (SnsExposeItemNotifyEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsExposeItemNotifyListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsExposeItemNotifyListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsExposeItemNotifyListener$1");
                return false;
            }
        };
        final androidx.lifecycle.y lifecycleOwner9 = getLifecycleOwner();
        IListener<SnsFavFeedForDataReportEvent> iListener9 = new IListener<SnsFavFeedForDataReportEvent>(lifecycleOwner9) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsFavFeedForDataReportListener$1
            {
                this.__eventId = -1614598524;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsFavFeedForDataReportListener$1");
                SnsFavFeedForDataReportEvent event = (SnsFavFeedForDataReportEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsFavFeedForDataReportListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                if (this.f158880d.isActive()) {
                    lq1.x xVar = (lq1.x) bv4.n0.c(lq1.x.class);
                    String snsId = event.f52146g.f213616a;
                    kotlin.jvm.internal.o.f(snsId, "snsId");
                    ((gr1.f) xVar).ga(12076, "FavFeedCount", snsId);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsFavFeedForDataReportListener$1");
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsFavFeedForDataReportListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsFavFeedForDataReportListener$1");
                return false;
            }
        };
        final androidx.lifecycle.y lifecycleOwner10 = getLifecycleOwner();
        IListener<SnsPermissionNotifyEvent> iListener10 = new IListener<SnsPermissionNotifyEvent>(lifecycleOwner10) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsPermissionNotifyListener$1
            {
                this.__eventId = 26482458;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsPermissionNotifyListener$1");
                SnsPermissionNotifyEvent event = (SnsPermissionNotifyEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsPermissionNotifyListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                if (this.f158884d.isActive()) {
                    hw hwVar = event.f52167g;
                    String str = hwVar.f213092b;
                    if (hwVar.f213091a) {
                        lq1.x xVar = (lq1.x) bv4.n0.c(lq1.x.class);
                        kotlin.jvm.internal.o.d(str);
                        ((gr1.f) xVar).ga(12076, "BlackListFriendCount", str);
                    } else {
                        lq1.x xVar2 = (lq1.x) bv4.n0.c(lq1.x.class);
                        kotlin.jvm.internal.o.d(str);
                        ((gr1.f) xVar2).ga(12076, "OutsiderFriendCount", str);
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsPermissionNotifyListener$1");
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsPermissionNotifyListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsPermissionNotifyListener$1");
                return false;
            }
        };
        final androidx.lifecycle.y lifecycleOwner11 = getLifecycleOwner();
        IListener<NewNotificationEvent> iListener11 = new IListener<NewNotificationEvent>(lifecycleOwner11) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$newNotificationListener$1
            {
                this.__eventId = -1755589409;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$newNotificationListener$1");
                NewNotificationEvent event = (NewNotificationEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$newNotificationListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                if (this.f158874d.isActive()) {
                    ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).sa(12076, "HasNewChatMsgWhenExit", Boolean.TRUE);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$newNotificationListener$1");
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$newNotificationListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$newNotificationListener$1");
                return false;
            }
        };
        final androidx.lifecycle.y lifecycleOwner12 = getLifecycleOwner();
        IListener<SnsForwardFeedToSnsForDataReportEvent> iListener12 = new IListener<SnsForwardFeedToSnsForDataReportEvent>(lifecycleOwner12) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToSnsForDataReportListener$1
            {
                this.__eventId = -374645387;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToSnsForDataReportListener$1");
                SnsForwardFeedToSnsForDataReportEvent event = (SnsForwardFeedToSnsForDataReportEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToSnsForDataReportListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                if (this.f158883d.isActive()) {
                    lq1.x xVar = (lq1.x) bv4.n0.c(lq1.x.class);
                    String snsId = event.f52153g.f214186a;
                    kotlin.jvm.internal.o.f(snsId, "snsId");
                    ((gr1.f) xVar).ga(12076, "ForwardFeedIdCount", snsId);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToSnsForDataReportListener$1");
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToSnsForDataReportListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToSnsForDataReportListener$1");
                return false;
            }
        };
        final androidx.lifecycle.y lifecycleOwner13 = getLifecycleOwner();
        IListener<SnsForwardFeedToSingleChatForDataReportEvent> iListener13 = new IListener<SnsForwardFeedToSingleChatForDataReportEvent>(lifecycleOwner13) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToSingleChatForDataReportListener$1
            {
                this.__eventId = 1100082729;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToSingleChatForDataReportListener$1");
                SnsForwardFeedToSingleChatForDataReportEvent event = (SnsForwardFeedToSingleChatForDataReportEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToSingleChatForDataReportListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                if (this.f158882d.isActive()) {
                    lq1.x xVar = (lq1.x) bv4.n0.c(lq1.x.class);
                    String snsId = event.f52152g.f214127a;
                    kotlin.jvm.internal.o.f(snsId, "snsId");
                    ((gr1.f) xVar).ga(12076, "ForwardToSingleChatFeedIdCount", snsId);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToSingleChatForDataReportListener$1");
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToSingleChatForDataReportListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToSingleChatForDataReportListener$1");
                return false;
            }
        };
        final androidx.lifecycle.y lifecycleOwner14 = getLifecycleOwner();
        IListener<SnsForwardFeedToChatRoomForDataReportEvent> iListener14 = new IListener<SnsForwardFeedToChatRoomForDataReportEvent>(lifecycleOwner14) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToChatRoomForDataReportListener$1
            {
                this.__eventId = 1078309244;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToChatRoomForDataReportListener$1");
                SnsForwardFeedToChatRoomForDataReportEvent event = (SnsForwardFeedToChatRoomForDataReportEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToChatRoomForDataReportListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                if (this.f158881d.isActive()) {
                    lq1.x xVar = (lq1.x) bv4.n0.c(lq1.x.class);
                    String snsId = event.f52151g.f214022a;
                    kotlin.jvm.internal.o.f(snsId, "snsId");
                    ((gr1.f) xVar).ga(12076, "ForwardToChatRoomFeedIdCount", snsId);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToChatRoomForDataReportListener$1");
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToChatRoomForDataReportListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsForwardFeedToChatRoomForDataReportListener$1");
                return false;
            }
        };
        final androidx.lifecycle.y lifecycleOwner15 = getLifecycleOwner();
        IListener<SnsAdLongVideoBrowseStatusChangedForDataReportEvent> iListener15 = new IListener<SnsAdLongVideoBrowseStatusChangedForDataReportEvent>(lifecycleOwner15) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsAdLongVideoBrowseStatusChangedForDataReportListener$1
            {
                this.__eventId = -1833188841;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsAdLongVideoBrowseStatusChangedForDataReportListener$1");
                SnsAdLongVideoBrowseStatusChangedForDataReportEvent event = (SnsAdLongVideoBrowseStatusChangedForDataReportEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsAdLongVideoBrowseStatusChangedForDataReportListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                if (this.f158879d.isActive()) {
                    ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).ma(12076, "BrowseAdLongVideoTime");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsAdLongVideoBrowseStatusChangedForDataReportListener$1");
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsAdLongVideoBrowseStatusChangedForDataReportListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$snsAdLongVideoBrowseStatusChangedForDataReportListener$1");
                return false;
            }
        };
        final androidx.lifecycle.y lifecycleOwner16 = getLifecycleOwner();
        IListener<ActiveStatusChangedForDataReportEvent> iListener16 = new IListener<ActiveStatusChangedForDataReportEvent>(lifecycleOwner16) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$activeStatusChangedForDataReportListener$1
            {
                this.__eventId = 1179123103;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$activeStatusChangedForDataReportListener$1");
                ActiveStatusChangedForDataReportEvent activeStatusEvent = (ActiveStatusChangedForDataReportEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$activeStatusChangedForDataReportListener$1");
                kotlin.jvm.internal.o.g(activeStatusEvent, "activeStatusEvent");
                if (this.f158872d.isActive()) {
                    dl.e eVar = activeStatusEvent.f51311g;
                    boolean z16 = eVar.f212665a;
                    String str = eVar.f212666b;
                    kotlin.jvm.internal.o.d(str);
                    Locale locale = Locale.getDefault();
                    kotlin.jvm.internal.o.f(locale, "getDefault(...)");
                    String lowerCase = str.toLowerCase(locale);
                    kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                    if (wk5.n0.I(lowerCase, "sns", 0, false, 6, null) >= 0) {
                        if (z16) {
                            ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).da(12076, "BackGroundTime");
                        } else {
                            ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).ma(12076, "BackGroundTime");
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$activeStatusChangedForDataReportListener$1");
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$activeStatusChangedForDataReportListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$activeStatusChangedForDataReportListener$1");
                return false;
            }
        };
        arrayList.add(iListener);
        arrayList.add(iListener2);
        arrayList.add(iListener3);
        arrayList.add(iListener4);
        arrayList.add(iListener5);
        arrayList.add(iListener6);
        arrayList.add(iListener7);
        arrayList.add(iListener8);
        arrayList.add(iListener9);
        arrayList.add(iListener10);
        arrayList.add(iListener11);
        arrayList.add(iListener12);
        arrayList.add(iListener13);
        arrayList.add(iListener14);
        arrayList.add(iListener15);
        arrayList.add(iListener16);
        this.f158871e = oh5.h.a(new p(this));
    }

    public final com.tencent.mm.plugin.sns.ui.listener.c B3() {
        SnsMethodCalculate.markStartTimeMs("getOnMenuItemSelectedListener", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
        com.tencent.mm.plugin.sns.ui.listener.c cVar = (com.tencent.mm.plugin.sns.ui.listener.c) ((oh5.n) this.f158871e).getValue();
        SnsMethodCalculate.markEndTimeMs("getOnMenuItemSelectedListener", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
        return cVar;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
        Iterator it = this.f158870d.iterator();
        while (it.hasNext()) {
            ((IListener) it.next()).alive();
        }
        B3().b();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
        Iterator it = this.f158870d.iterator();
        while (it.hasNext()) {
            ((IListener) it.next()).dead();
        }
        B3().r();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
    }
}
