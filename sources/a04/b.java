package a04;

import a04.a;
import a04.b;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SnsFinderPostEvent;
import com.tencent.mm.autogen.events.SnsJumpPermissionSettingEvent;
import com.tencent.mm.autogen.events.SnsJumpProfileEvent;
import com.tencent.mm.autogen.events.SnsJumpReportEvent;
import com.tencent.mm.autogen.events.SnsOtherFeedClickEvent;
import com.tencent.mm.autogen.events.SnsRepostEvent;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.mj_template.api.MaasAlbumMultiTemplateRequestParams;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.p2;
import dl.bw;
import dl.ov;
import dl.zv;
import fs0.g;
import i40.g0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import oq4.l;
import oy1.e;
import pq3.g3;
import pq3.w3;
import rj2.p;
import ur.d;
import vr.v1;

/* loaded from: classes4.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f98a;

    /* renamed from: b, reason: collision with root package name */
    public static Context f99b;

    static {
        ArrayList arrayList = new ArrayList();
        f98a = arrayList;
        final b0 b0Var = b0.f50648d;
        IListener<SnsJumpProfileEvent> iListener = new IListener<SnsJumpProfileEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$profileJumperListener$1
            {
                this.__eventId = -545742041;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$profileJumperListener$1");
                SnsJumpProfileEvent event = (SnsJumpProfileEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$profileJumperListener$1");
                o.g(event, "event");
                String str = event.f52160g.f212342a;
                m2.j("MicroMsg.TimelineItemClickEventCenter", "jump to profile page username:" + str, null);
                Intent intent = new Intent();
                intent.putExtra("CONTACT_INFO_UI_SOURCE", 6);
                intent.putExtra("Contact_User", str);
                oz3.b0.f323496a.e(intent, event);
                ((d) ((v1) n0.c(v1.class))).f375172d.i(intent, b.a());
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$profileJumperListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$profileJumperListener$1");
                return true;
            }
        };
        IListener<SnsJumpPermissionSettingEvent> iListener2 = new IListener<SnsJumpPermissionSettingEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$permissionSettingJumperListener$1
            {
                this.__eventId = -1390092593;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$permissionSettingJumperListener$1");
                SnsJumpPermissionSettingEvent event = (SnsJumpPermissionSettingEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$permissionSettingJumperListener$1");
                o.g(event, "event");
                zv zvVar = event.f52159g;
                long j16 = zvVar.f214784b;
                String str = zvVar.f214783a;
                Intent intent = new Intent();
                intent.putExtra("sns_permission_snsinfo_svr_id", j16);
                intent.putExtra("sns_permission_userName", str);
                intent.putExtra("sns_permission_anim", true);
                intent.putExtra("sns_permission_block_scene", 5);
                l.n(b.a(), Scopes.PROFILE, ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_set_default_chatonly, 0) == 0 ? ".ui.PermissionSettingUI" : ".ui.PermissionSettingUI2", intent, 11);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$permissionSettingJumperListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$permissionSettingJumperListener$1");
                return true;
            }
        };
        IListener<SnsJumpReportEvent> iListener3 = new IListener<SnsJumpReportEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$reportJumperListener$1
            {
                this.__eventId = -1850845616;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$reportJumperListener$1");
                SnsJumpReportEvent event = (SnsJumpReportEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$reportJumperListener$1");
                o.g(event, "event");
                bw bwVar = event.f52161g;
                long j16 = bwVar.f212448b;
                String str = bwVar.f212447a;
                m2.j("MicroMsg.TimelineItemClickEventCenter", "expose id " + j16 + ' ' + str, null);
                if (qy1.d.g().l("clicfg_sns_expose_config_switch_android", false, false, true)) {
                    i40.d0 d0Var = new i40.d0();
                    Bundle bundle = new Bundle();
                    d0Var.f266620a = "wxalited4df4810a40b1d9ddc0cbea44d263fd9";
                    d0Var.f266622c = "{\"scene\":33}";
                    bundle.putString("k_username", str);
                    bundle.putLong("k_expose_msg_id", j16);
                    d0Var.f266626g = bundle;
                    m2.j("MicroMsg.TimelineItemClickEventCenter", "open liteapp:wxalited4df4810a40b1d9ddc0cbea44d263fd9,page:", null);
                    ((i) ((g0) n0.c(g0.class))).de(b.a(), d0Var, new a(event));
                } else {
                    Intent intent = new Intent();
                    long j17 = bwVar.f212448b;
                    String str2 = bwVar.f212447a;
                    m2.j("MicroMsg.TimelineItemClickEventCenter", "expose id " + j17 + ' ' + str2, null);
                    intent.putExtra("k_expose_msg_id", j17);
                    intent.putExtra("k_username", str2);
                    intent.putExtra("showShare", false);
                    String KExposeH5Url = p2.f196340a;
                    o.f(KExposeH5Url, "KExposeH5Url");
                    String str3 = String.format(KExposeH5Url, Arrays.copyOf(new Object[]{33}, 1));
                    o.f(str3, "format(...)");
                    intent.putExtra("rawUrl", str3);
                    l.j(b.a(), "webview", ".ui.tools.WebViewUI", intent, null);
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$reportJumperListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$reportJumperListener$1");
                return true;
            }
        };
        IListener<SnsOtherFeedClickEvent> iListener4 = new IListener<SnsOtherFeedClickEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$otherFeedClickIListener$1
            {
                this.__eventId = 323618552;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Removed duplicated region for block: B:56:0x00c6  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x00da  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x00e6  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r10) {
                /*
                    Method dump skipped, instructions count: 320
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$otherFeedClickIListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        IListener<SnsFinderPostEvent> iListener5 = new IListener<SnsFinderPostEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$finderPostListener$1
            {
                this.__eventId = 1192680940;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$finderPostListener$1");
                SnsFinderPostEvent event = (SnsFinderPostEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$finderPostListener$1");
                o.g(event, "event");
                m2.j("MicroMsg.TimelineItemClickEventCenter", "PhotoTimeLineItem click to post finder", null);
                ov ovVar = event.f52148g;
                SnsInfo snsInfo = ovVar.f213792c;
                int i16 = ovVar.f213790a;
                Context context = ovVar.f213791b;
                w3 w3Var = w3.f330104d;
                boolean zK = true;
                if (i16 == 2) {
                    TimeLineObject timeLine = snsInfo.getTimeLine();
                    o.f(timeLine, "getTimeLine(...)");
                    String strJ = r2.j("sns_table_", snsInfo.localid);
                    g3 g3Var = g3.f329942a;
                    ArrayList arrayListH = g3Var.h(strJ);
                    if (arrayListH == null || !((p) ((w00.e) n0.c(w00.e.class))).ob()) {
                        o.d(context);
                        String ContentDesc = timeLine.ContentDesc;
                        o.f(ContentDesc, "ContentDesc");
                        zK = g3Var.k(context, ContentDesc, snsInfo.field_snsId, snsInfo.localid, strJ, true, false);
                    } else {
                        g gVar = (g) n0.c(g.class);
                        o.d(context);
                        Intent intent = new Intent();
                        intent.putExtra("key_maas_entrance", 9);
                        String ContentDesc2 = timeLine.ContentDesc;
                        o.f(ContentDesc2, "ContentDesc");
                        ((ps0.i) gVar).aa(context, intent, new MaasAlbumMultiTemplateRequestParams(arrayListH, true, true, true, g3Var.g(ContentDesc2, snsInfo.field_snsId, snsInfo.localid, strJ)));
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$finderPostListener$1");
                } else {
                    if (i16 != 1 && i16 != 0) {
                        zK = false;
                    }
                    if (zK) {
                        TimeLineObject timeLine2 = snsInfo.getTimeLine();
                        o.f(timeLine2, "getTimeLine(...)");
                        String str = timeLine2.ContentDesc;
                        String strJ2 = r2.j("sns_table_", snsInfo.localid);
                        g3 g3Var2 = g3.f329942a;
                        o.d(context);
                        o.d(str);
                        g3Var2.j(context, strJ2, str, snsInfo.field_snsId, snsInfo.localid, timeLine2.videoTemplate, false, false);
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$finderPostListener$1");
                    zK = false;
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$finderPostListener$1");
                return zK;
            }
        };
        IListener<SnsRepostEvent> iListener6 = new IListener<SnsRepostEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$snsRepostListener$1
            {
                this.__eventId = -15715681;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$snsRepostListener$1");
                SnsRepostEvent event = (SnsRepostEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$snsRepostListener$1");
                o.g(event, "event");
                String str = event.f52176g.f213957a;
                m2.j("MicroMsg.TimelineItemClickEventCenter", "localId " + str, null);
                s5.r(r2.m(str));
                s5.q(r2.m(str));
                l4.Vc().d();
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$snsRepostListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter$snsRepostListener$1");
                return true;
            }
        };
        arrayList.add(iListener);
        arrayList.add(iListener2);
        arrayList.add(iListener3);
        arrayList.add(iListener4);
        arrayList.add(iListener5);
        arrayList.add(iListener6);
    }

    public static final /* synthetic */ Context a() {
        SnsMethodCalculate.markStartTimeMs("access$getContext$p", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter");
        Context context = f99b;
        SnsMethodCalculate.markEndTimeMs("access$getContext$p", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter");
        return context;
    }
}
