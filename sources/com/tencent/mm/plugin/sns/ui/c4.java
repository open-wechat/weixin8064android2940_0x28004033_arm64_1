package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyDealQBarStrResultEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.plugin.sns.data.SnsCmdList;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.q84;

/* loaded from: classes4.dex */
public class c4 implements com.tencent.mm.modelbase.u0 {
    public final IListener C;
    public final IListener D;
    public final IListener E;

    /* renamed from: d */
    public final Context f158272d;

    /* renamed from: g */
    public final m4 f158275g;

    /* renamed from: i */
    public String f158277i;

    /* renamed from: m */
    public boolean f158278m;

    /* renamed from: n */
    public SnsInfo f158279n;

    /* renamed from: o */
    public String f158280o;

    /* renamed from: p */
    public q84 f158281p;

    /* renamed from: q */
    public long f158282q;

    /* renamed from: u */
    public final int f158286u;

    /* renamed from: x */
    public final w80.g2 f158289x;

    /* renamed from: y */
    public e3 f158290y;

    /* renamed from: e */
    public final SnsCmdList f158273e = new SnsCmdList();

    /* renamed from: f */
    public com.tencent.mm.ui.widget.dialog.r3 f158274f = null;

    /* renamed from: h */
    public m04.l1 f158276h = null;

    /* renamed from: r */
    public boolean f158283r = false;

    /* renamed from: s */
    public boolean f158284s = false;

    /* renamed from: t */
    public boolean f158285t = false;

    /* renamed from: v */
    public ArrayList f158287v = new ArrayList();

    /* renamed from: w */
    public ImageQBarDataBean f158288w = null;

    /* renamed from: z */
    public final ArrayList f158291z = new ArrayList();
    public final ArrayList A = new ArrayList();
    public final pq3.l3 B = new pq3.l3();

    public c4(Context context, m4 m4Var, int i16) {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.C = new IListener<RecogQBarOfImageFileResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.GalleryTitleManager$10
            {
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$10");
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$10");
                c4 c4Var = this.f156588d;
                if (c4.a(c4Var) == null || c4.b(c4Var) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryTitleManager", "not in recoging", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$10");
                } else if (recogQBarOfImageFileResultEvent == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryTitleManager", "receive invalid callbak", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$10");
                } else if (recogQBarOfImageFileResultEvent.f52010g.f212846a.equals(c4.b(c4Var))) {
                    ArrayList arrayListA = com.tencent.mm.pluginsdk.ui.tools.i6.f181266a.a(recogQBarOfImageFileResultEvent);
                    SnsMethodCalculate.markStartTimeMs("access$1802", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                    c4Var.f158287v = arrayListA;
                    SnsMethodCalculate.markEndTimeMs("access$1802", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "recog result: " + c4.d(c4Var).size(), null);
                    SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                    SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                    c4Var.f158275g.s2(c4.b(c4Var), c4.d(c4Var));
                    if (!com.tencent.mm.sdk.platformtools.x8.L0(c4.d(c4Var))) {
                        ImageQBarDataBean imageQBarDataBean = (ImageQBarDataBean) c4.d(c4Var).get(0);
                        SnsMethodCalculate.markStartTimeMs("access$1202", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                        c4Var.f158288w = imageQBarDataBean;
                        SnsMethodCalculate.markEndTimeMs("access$1202", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                        if (c4.c(c4Var) != null && c4.a(c4Var) != null) {
                            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                            c4Var.f158285t = true;
                            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                            ((ScanCodeSheetItemLogic) c4.a(c4Var).e()).h(c4.c(c4Var).f149282e, c4.c(c4Var).f149281d);
                        }
                        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                        boolean z16 = c4Var.f158278m;
                        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                        SnsInfo snsInfo = c4Var.f158279n;
                        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                        q84 q84Var = c4Var.f158281p;
                        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                        c4Var.l(z16, snsInfo, q84Var, 2, null, 0);
                    }
                    SnsMethodCalculate.markStartTimeMs("access$1002", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                    c4Var.f158277i = null;
                    SnsMethodCalculate.markEndTimeMs("access$1002", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$10");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryTitleManager", "not same filepath", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$10");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$10");
                return false;
            }
        };
        this.D = new IListener<RecogQBarOfImageFileFailedEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.GalleryTitleManager$11
            {
                this.__eventId = 1700407223;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$11");
                RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent = (RecogQBarOfImageFileFailedEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$11");
                c4 c4Var = this.f156589d;
                if (c4.a(c4Var) == null || c4.b(c4Var) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryTitleManager", "not in recoging", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$11");
                } else if (recogQBarOfImageFileFailedEvent.f52009g.f212733a.equals(c4.b(c4Var))) {
                    SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                    SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                    c4Var.f158275g.s2(c4.b(c4Var), null);
                    SnsMethodCalculate.markStartTimeMs("access$1002", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                    c4Var.f158277i = null;
                    SnsMethodCalculate.markEndTimeMs("access$1002", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$11");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryTitleManager", "not same filepath", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$11");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$11");
                return false;
            }
        };
        this.E = new IListener<NotifyDealQBarStrResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.GalleryTitleManager$12
            {
                this.__eventId = 1280295539;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$12");
                NotifyDealQBarStrResultEvent notifyDealQBarStrResultEvent = (NotifyDealQBarStrResultEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$12");
                if (notifyDealQBarStrResultEvent != null) {
                    dl.kl klVar = notifyDealQBarStrResultEvent.f51885g;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "notify Event: %d", Integer.valueOf(klVar.f213423c));
                    Activity activity = klVar.f213422b;
                    SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                    c4 c4Var = this.f156590d;
                    Context context2 = c4Var.f158272d;
                    SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                    if (activity == ((Activity) context2) && c4.c(c4Var) != null && klVar.f213421a.equals(c4.c(c4Var).f149281d)) {
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$12");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryTitleManager", "not the same", null);
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$12");
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryTitleManager", "event is null or not a instant of NotifyDealQBarStrResultEvent", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$12");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$12");
                return false;
            }
        };
        this.f158272d = context;
        this.f158286u = i16;
        this.f158275g = m4Var;
        ((Activity) context).getIntent().getStringExtra("sns_gallery_pre_title");
        w80.n2 n2Var = (w80.n2) bv4.n0.c(w80.n2.class);
        d4 d4Var = new d4(this);
        ((v80.q2) n2Var).getClass();
        this.f158289x = new ScanCodeSheetItemLogic(context, d4Var);
    }

    public static /* synthetic */ m04.l1 a(c4 c4Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        m04.l1 l1Var = c4Var.f158276h;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        return l1Var;
    }

    public static /* synthetic */ String b(c4 c4Var) {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        String str = c4Var.f158277i;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        return str;
    }

    public static /* synthetic */ ImageQBarDataBean c(c4 c4Var) {
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        ImageQBarDataBean imageQBarDataBean = c4Var.f158288w;
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        return imageQBarDataBean;
    }

    public static /* synthetic */ ArrayList d(c4 c4Var) {
        SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        ArrayList arrayList = c4Var.f158287v;
        SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        return arrayList;
    }

    public static /* synthetic */ e3 e(c4 c4Var) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        e3 e3Var = c4Var.f158290y;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        return e3Var;
    }

    public void f() {
        SnsMethodCalculate.markStartTimeMs("backClick", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        Intent intent = new Intent();
        intent.putExtra("sns_cmd_list", h());
        Context context = this.f158272d;
        ((Activity) context).setResult(-1, intent);
        ((Activity) context).finish();
        SnsMethodCalculate.markEndTimeMs("backClick", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
    }

    public void g(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("dealWithDelSns", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        if (snsInfo.isWaitPost() || snsInfo.isDieItem()) {
            com.tencent.mm.plugin.sns.model.l4.ic().S0(snsInfo.localid);
            h().a(snsInfo.localid);
            SnsMethodCalculate.markEndTimeMs("dealWithDelSns", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            return;
        }
        com.tencent.mm.plugin.sns.model.l4.Hb().c(snsInfo.field_snsId);
        com.tencent.mm.plugin.sns.model.q2 q2Var = new com.tencent.mm.plugin.sns.model.q2(snsInfo.field_snsId, 1);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(q2Var);
        Context context = this.f158272d;
        this.f158274f = tw4.e1.P(context, context.getString(R.string.yv), this.f158272d.getString(R.string.j9z), true, true, new j4(this, q2Var));
        SnsMethodCalculate.markEndTimeMs("dealWithDelSns", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
    }

    public SnsCmdList h() {
        SnsMethodCalculate.markStartTimeMs("getCmdList", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        SnsMethodCalculate.markEndTimeMs("getCmdList", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        return this.f158273e;
    }

    public final String i() {
        SnsMethodCalculate.markStartTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        q84 q84Var = this.f158281p;
        if (q84Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "getMediaPath, mediaObj is null", null);
            SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            return null;
        }
        SnsInfo snsInfo = this.f158279n;
        if (snsInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "getMediaPath, snsInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            return null;
        }
        String strC = m04.x0.c(m04.x0.e(snsInfo), q84Var);
        SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        return strC;
    }

    public void j(String str) {
        SnsMethodCalculate.markStartTimeMs("gotoPhotoEditUI", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        if (com.tencent.mm.vfs.w6.k(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "gotoPhotoEditUI: ", null);
            RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(str, "");
            VideoCaptureReportInfo videoCaptureReportInfo = new VideoCaptureReportInfo();
            videoCaptureReportInfo.f146476d = -1;
            recordConfigProviderB.I = videoCaptureReportInfo;
            ri3.e.f346385a.a(recordConfigProviderB);
            gi3.i.f247264a.f(this.f158272d, 0, R.anim.e0, -1, recordConfigProviderB, 1, 2);
        }
        SnsMethodCalculate.markEndTimeMs("gotoPhotoEditUI", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
    }

    public final void k(ArrayList arrayList, SnsInfo snsInfo) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("myMenuItem", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        if (this.f158278m) {
            SnsMethodCalculate.markStartTimeMs("enableNewLabelRangeControl", "com.tencent.mm.plugin.sns.ui.config.SnsLabelRangeConfig");
            int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_GROUP_INT_SYNC, 0);
            if (iR == 0) {
                z16 = qy3.a.f340925a;
                SnsMethodCalculate.markEndTimeMs("enableNewLabelRangeControl", "com.tencent.mm.plugin.sns.ui.config.SnsLabelRangeConfig");
            } else if (iR != 2) {
                if (qy3.a.f340925a) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelRangeConfig", "enableNewLabelRangeControl false", null);
                    qy3.a.f340925a = false;
                }
                SnsMethodCalculate.markEndTimeMs("enableNewLabelRangeControl", "com.tencent.mm.plugin.sns.ui.config.SnsLabelRangeConfig");
                z16 = false;
            } else {
                if (!qy3.a.f340925a) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelRangeConfig", "enableNewLabelRangeControl true", null);
                    qy3.a.f340925a = true;
                }
                SnsMethodCalculate.markEndTimeMs("enableNewLabelRangeControl", "com.tencent.mm.plugin.sns.ui.config.SnsLabelRangeConfig");
                z16 = true;
            }
            if (z16) {
                arrayList.add(1015);
            } else if (snsInfo.getLocalPrivate() <= 0) {
                arrayList.add(1000);
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(com.tencent.mm.plugin.sns.model.l4.lb()) && com.tencent.mm.plugin.sns.model.l4.lb().equals(snsInfo.getUserName())) {
                arrayList.add(1005);
            }
            this.B.getClass();
            SnsMethodCalculate.markStartTimeMs("isStarFeed", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper");
            kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
            boolean z17 = com.tencent.mm.plugin.sns.model.s5.f(com.tencent.mm.plugin.sns.storage.g1.a(snsInfo.getSnsId())).InTopList == 1;
            SnsMethodCalculate.markEndTimeMs("isStarFeed", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper");
            qy3.b bVar = qy3.b.f340926a;
            if (z17) {
                if (bVar.a()) {
                    arrayList.add(1018);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "isStarFeed >> %s", snsInfo.getSnsId());
                }
            } else if (bVar.b()) {
                arrayList.add(1017);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "no isStarFeed >> %s", snsInfo.getSnsId());
            }
            arrayList.add(-1);
        }
        SnsMethodCalculate.markEndTimeMs("myMenuItem", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
    }

    public void l(boolean z16, SnsInfo snsInfo, q84 q84Var, int i16, View view, int i17) {
        SnsMethodCalculate.markStartTimeMs("showInGallery", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        m(z16, snsInfo, q84Var, this.f158283r, this.f158284s, i16, view, i17);
        SnsMethodCalculate.markEndTimeMs("showInGallery", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x025c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(boolean r26, com.tencent.mm.plugin.sns.storage.SnsInfo r27, wq4.q84 r28, boolean r29, boolean r30, int r31, android.view.View r32, int r33) {
        /*
            Method dump skipped, instructions count: 793
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.c4.m(boolean, com.tencent.mm.plugin.sns.storage.SnsInfo, wq4.q84, boolean, boolean, int, android.view.View, int):void");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        if (i16 != 0 || i17 != 0 || n1Var == null) {
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " type = " + n1Var.getType() + " @" + hashCode(), null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f158274f;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        com.tencent.mm.plugin.sns.model.q2 q2Var = (com.tencent.mm.plugin.sns.model.q2) n1Var;
        int iO = q2Var.O();
        m4 m4Var = this.f158275g;
        if (iO == -1) {
            m4Var.o3(true, "", q2Var.O());
        } else if (iO == 1) {
            h().a(q2Var.N());
            m4Var.o3(true, com.tencent.mm.plugin.sns.storage.r2.i("sns_table_", q2Var.N()), q2Var.O());
        } else if (iO == 2) {
            SnsCmdList snsCmdListH = h();
            int iN = q2Var.N();
            snsCmdListH.getClass();
            SnsMethodCalculate.markStartTimeMs("addChangeItem", "com.tencent.mm.plugin.sns.data.SnsCmdList");
            ((LinkedList) snsCmdListH.f154210g).add(Integer.valueOf(iN));
            SnsMethodCalculate.markEndTimeMs("addChangeItem", "com.tencent.mm.plugin.sns.data.SnsCmdList");
            m4Var.o3(true, "", q2Var.O());
        } else if (iO == 3) {
            SnsCmdList snsCmdListH2 = h();
            int iN2 = q2Var.N();
            snsCmdListH2.getClass();
            SnsMethodCalculate.markStartTimeMs("addChangeItem", "com.tencent.mm.plugin.sns.data.SnsCmdList");
            ((LinkedList) snsCmdListH2.f154210g).add(Integer.valueOf(iN2));
            SnsMethodCalculate.markEndTimeMs("addChangeItem", "com.tencent.mm.plugin.sns.data.SnsCmdList");
            m4Var.o3(true, com.tencent.mm.plugin.sns.storage.r2.i("sns_table_", q2Var.N()), q2Var.O());
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
    }
}
