package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ActiveStatusChangedForDataReportEvent;
import com.tencent.mm.autogen.events.CheckSnsAutoPlayEvent;
import com.tencent.mm.autogen.events.ConfigurationChangedEvent;
import com.tencent.mm.autogen.events.GalleryPhotoInfoEvent;
import com.tencent.mm.autogen.events.NewNotificationEvent;
import com.tencent.mm.autogen.events.NotifyExposeAdEvent;
import com.tencent.mm.autogen.events.NotifyTimelineFpEvent;
import com.tencent.mm.autogen.events.NotifyTimelineListEvent;
import com.tencent.mm.autogen.events.SnsAdLongVideoBrowseStatusChangedForDataReportEvent;
import com.tencent.mm.autogen.events.SnsExposeItemNotifyEvent;
import com.tencent.mm.autogen.events.SnsFavFeedForDataReportEvent;
import com.tencent.mm.autogen.events.SnsForwardFeedToChatRoomForDataReportEvent;
import com.tencent.mm.autogen.events.SnsForwardFeedToSingleChatForDataReportEvent;
import com.tencent.mm.autogen.events.SnsForwardFeedToSnsForDataReportEvent;
import com.tencent.mm.autogen.events.SnsLuckyPayNotifyEvent;
import com.tencent.mm.autogen.events.SnsPermissionNotifyEvent;
import com.tencent.mm.autogen.events.SnsRetryEditTipExpiredEvent;
import com.tencent.mm.autogen.events.SnsShowStoryHeadViewEvent;
import com.tencent.mm.autogen.events.SnsTimelineUIStatusEvent;
import com.tencent.mm.autogen.events.SnsUploadPostDoneEvent;
import com.tencent.mm.autogen.events.UpdateSnsHeaderNotiftyListEvent;
import com.tencent.mm.autogen.mmdata.rpt.MomentsTogetherTailActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.SecondCutShareSnsStruct;
import com.tencent.mm.autogen.mmdata.rpt.TimelineTrashReEditStruct;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMOverScrollView;
import com.tencent.mm.ui.widget.QFadeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
import wq4.e74;
import wq4.mv5;
import wq4.uu5;

@rg0.a2
@p55.d(0)
/* loaded from: classes4.dex */
public class SnsTimeLineUI extends SnsJankActivity implements nt0.h8, com.tencent.mm.modelbase.u0, q4, cw3.i0 {

    /* renamed from: r2 */
    public static Boolean f157678r2 = null;

    /* renamed from: s2 */
    public static int f157679s2 = 0;

    /* renamed from: t2 */
    public static int f157680t2 = 2;

    /* renamed from: u2 */
    public static int f157681u2 = 2;

    /* renamed from: v2 */
    public static final Boolean f157682v2 = Boolean.FALSE;
    public LinearLayout A;
    public final Runnable A1;
    public LinearLayout B;
    public final IListener B1;
    public QFadeImageView C;
    public com.tencent.mm.vending.base.p C1;
    public boolean D;
    public boolean D1;
    public boolean E;
    public final IListener E1;
    public boolean F;
    public final IListener F1;
    public l1 G;
    public final IListener G1;
    public int H;
    public final IListener H1;
    public ss I;
    public final IListener I1;

    /* renamed from: J */
    public TestTimeForSns f157683J;
    public final IListener J1;
    public int K;
    public final IListener K1;
    public boolean L;
    public final IListener L1;
    public final com.tencent.mm.plugin.sns.statistics.c M;
    public final IListener M1;
    public final mt3.a1 N;
    public final IListener N1;
    public final IListener O1;
    public final com.tencent.mm.plugin.sns.model.w7 P;
    public final IListener P1;
    public final com.tencent.mm.plugin.sns.model.r7 Q;
    public final IListener Q1;
    public int R;
    public final IListener R1;
    public String S;
    public final IListener S1;
    public String T;
    public final IListener T1;
    public boolean U;
    public final IListener U1;
    public boolean V;
    public final di5.a V1;
    public int W;
    public View W1;
    public String X;
    public long X1;
    public String Y;
    public boolean Y1;
    public boolean Z;
    public int Z1;

    /* renamed from: a2 */
    public final Runnable f157684a2;

    /* renamed from: b2 */
    public final Runnable f157685b2;

    /* renamed from: c2 */
    public final Handler f157686c2;

    /* renamed from: d2 */
    public final Runnable f157687d2;

    /* renamed from: e2 */
    public int f157688e2;

    /* renamed from: f2 */
    public int f157689f2;

    /* renamed from: g2 */
    public final xt f157690g2;

    /* renamed from: h2 */
    public final y55.e f157691h2;

    /* renamed from: i2 */
    public int f157692i2;

    /* renamed from: j2 */
    public boolean f157693j2;

    /* renamed from: k2 */
    public long f157694k2;

    /* renamed from: l1 */
    public long f157695l1;

    /* renamed from: l2 */
    public long f157696l2;

    /* renamed from: m2 */
    public int f157697m2;
    private androidx.appcompat.app.b mActionBar;
    private s35.k mStatusBarHeightCallback;
    private SnsUIAction mUIAction;

    /* renamed from: n2 */
    public final MenuItem.OnMenuItemClickListener f157698n2;

    /* renamed from: o2 */
    public long f157699o2;

    /* renamed from: p0 */
    public final us f157700p0;

    /* renamed from: p1 */
    public int f157701p1;

    /* renamed from: p2 */
    public long f157702p2;

    /* renamed from: q1 */
    public int f157703q1;

    /* renamed from: q2 */
    public boolean f157704q2;

    /* renamed from: r1 */
    public int f157705r1;

    /* renamed from: s1 */
    public int f157706s1;

    /* renamed from: t1 */
    public com.tencent.mm.ui.widget.dialog.i1 f157707t1;

    /* renamed from: u1 */
    public boolean f157708u1;

    /* renamed from: v1 */
    public volatile int f157709v1;

    /* renamed from: w */
    public final c14.g f157710w;

    /* renamed from: w1 */
    public uy3.b f157711w1;

    /* renamed from: x */
    public final c14.c f157712x;

    /* renamed from: x0 */
    public final yk f157713x0;

    /* renamed from: x1 */
    public final int f157714x1;

    /* renamed from: y */
    public final gy3.f f157715y;

    /* renamed from: y0 */
    public ViewGroup f157716y0;

    /* renamed from: y1 */
    public final long f157717y1;

    /* renamed from: z */
    public fy3.z f157718z;

    /* renamed from: z1 */
    public final long f157719z1;

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$10 */
    public class AnonymousClass10 extends IListener<SnsExposeItemNotifyEvent> {
        public AnonymousClass10(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 70537970;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$10");
            SnsExposeItemNotifyEvent snsExposeItemNotifyEvent = (SnsExposeItemNotifyEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$10");
            SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
            if (SnsTimeLineUI.O6(snsTimeLineUI) != null) {
                com.tencent.mm.plugin.sns.statistics.o oVarA = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                snsExposeItemNotifyEvent.f52145g.getClass();
                snsExposeItemNotifyEvent.f52145g.getClass();
                oVarA.getClass();
                SnsMethodCalculate.markStartTimeMs("onExposeFeed", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                oVarA.H0.add(null);
                HashSet hashSet = oVarA.P0;
                hashSet.add(null);
                hashSet.size();
                SnsMethodCalculate.markEndTimeMs("onExposeFeed", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$10");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$10");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$11 */
    public class AnonymousClass11 extends IListener<SnsPermissionNotifyEvent> {
        public AnonymousClass11(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 26482458;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$11");
            SnsPermissionNotifyEvent snsPermissionNotifyEvent = (SnsPermissionNotifyEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$11");
            SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
            if (SnsTimeLineUI.O6(snsTimeLineUI) != null) {
                dl.hw hwVar = snsPermissionNotifyEvent.f52167g;
                if (hwVar.f213091a) {
                    com.tencent.mm.plugin.sns.statistics.o oVarA = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                    String str = hwVar.f213092b;
                    oVarA.getClass();
                    SnsMethodCalculate.markStartTimeMs("onBlackListFriend", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                    HashSet hashSet = oVarA.R0;
                    hashSet.add(str);
                    oVarA.f155180h = hashSet.size();
                    SnsMethodCalculate.markEndTimeMs("onBlackListFriend", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                } else {
                    com.tencent.mm.plugin.sns.statistics.o oVarA2 = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                    String str2 = hwVar.f213092b;
                    oVarA2.getClass();
                    SnsMethodCalculate.markStartTimeMs("onOutsiderFriend", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                    HashSet hashSet2 = oVarA2.S0;
                    hashSet2.add(str2);
                    oVarA2.f155183i = hashSet2.size();
                    SnsMethodCalculate.markEndTimeMs("onOutsiderFriend", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$11");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$11");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$12 */
    public class AnonymousClass12 extends IListener<SnsLuckyPayNotifyEvent> {
        public AnonymousClass12(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -702066263;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$12");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$12");
            SnsTimeLineUI.M6(SnsTimeLineUI.this).a2("");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$12");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$12");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$13 */
    public class AnonymousClass13 extends IListener<GalleryPhotoInfoEvent> {
        public AnonymousClass13(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1036677180;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$13");
            GalleryPhotoInfoEvent galleryPhotoInfoEvent = (GalleryPhotoInfoEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$13");
            dl.he heVar = galleryPhotoInfoEvent.f51700g;
            int i16 = heVar.f213027b;
            int i17 = heVar.f213026a;
            Boolean bool = SnsTimeLineUI.f157678r2;
            SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
            snsTimeLineUI.getClass();
            SnsMethodCalculate.markStartTimeMs("getPhotoInfo", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            int firstVisiblePosition = snsTimeLineUI.G.f159687b.getFirstVisiblePosition();
            int headerViewsCount = snsTimeLineUI.G.f159687b.getHeaderViewsCount();
            SnsInfo snsInfoI = snsTimeLineUI.G.f159696k.i(i17);
            View childAt = snsTimeLineUI.G.f159687b.getChildAt((i17 - firstVisiblePosition) + headerViewsCount);
            if (childAt != null && childAt.getTag() != null && (childAt.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
                View viewF = null;
                if (snsInfoI != null) {
                    TimeLineObject timeLine = snsInfoI.getTimeLine();
                    if (snsInfoI.isPhoto() && timeLine.ContentObj.f408750h.size() == 4 && i16 > 1) {
                        i16++;
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTimeLineUI", "snsInfo is null", null);
                }
                BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) childAt.getTag();
                PhotosContent photosContent = baseViewHolder.T;
                if (photosContent != null) {
                    viewF = photosContent.f(i16);
                } else if (baseViewHolder.f159361d0 != null) {
                    viewF = baseViewHolder.f159396v;
                }
                if (viewF != null) {
                    int[] iArr = new int[2];
                    viewF.getLocationOnScreen(iArr);
                    int i18 = iArr[0];
                    dl.ie ieVar = galleryPhotoInfoEvent.f51701h;
                    ieVar.f213147a = i18;
                    ieVar.f213148b = iArr[1];
                    ieVar.f213149c = viewF.getWidth();
                    ieVar.f213150d = viewF.getHeight();
                }
            }
            SnsMethodCalculate.markEndTimeMs("getPhotoInfo", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$13");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$13");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$14 */
    public class AnonymousClass14 extends IListener<ActiveStatusChangedForDataReportEvent> {
        public AnonymousClass14(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1179123103;
        }

        /* JADX WARN: Removed duplicated region for block: B:46:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0078  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r16) {
            /*
                r15 = this;
                java.lang.String r0 = "callback"
                java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$14"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                r2 = r16
                com.tencent.mm.autogen.events.ActiveStatusChangedForDataReportEvent r2 = (com.tencent.mm.autogen.events.ActiveStatusChangedForDataReportEvent) r2
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                r3 = r15
                com.tencent.mm.plugin.sns.ui.SnsTimeLineUI r4 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.this
                com.tencent.mm.plugin.sns.ui.l1 r5 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.O6(r4)
                if (r5 == 0) goto L9e
                com.tencent.mm.plugin.sns.ui.l1 r5 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.O6(r4)
                com.tencent.mm.plugin.sns.model.s7 r5 = r5.f159689d
                if (r5 == 0) goto L9e
                com.tencent.mm.plugin.sns.ui.l1 r4 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.O6(r4)
                com.tencent.mm.plugin.sns.model.s7 r4 = r4.f159689d
                com.tencent.mm.plugin.sns.statistics.o r4 = r4.a()
                dl.e r2 = r2.f51311g
                boolean r5 = r2.f212665a
                java.lang.String r2 = r2.f212666b
                r4.getClass()
                java.lang.String r7 = "handleActivityStatusChanged"
                java.lang.String r8 = "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r8)
                java.lang.String r9 = "isSnsSceneUI"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r8)
                java.lang.String r10 = r2.toLowerCase()
                java.lang.String r11 = "sns"
                int r10 = r10.indexOf(r11)
                if (r10 < 0) goto L50
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r8)
                goto L6c
            L50:
                java.lang.String r10 = r2.toLowerCase()
                java.lang.String r11 = "sightuploadui"
                int r10 = r10.indexOf(r11)
                if (r10 < 0) goto L61
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r8)
                goto L6c
            L61:
                java.lang.String r10 = "WebViewUI"
                boolean r2 = r2.contains(r10)
                if (r2 == 0) goto L6e
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r8)
            L6c:
                r2 = 1
                goto L72
            L6e:
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r8)
                r2 = 0
            L72:
                if (r2 != 0) goto L78
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
                goto L9e
            L78:
                if (r5 == 0) goto L94
                long r9 = r4.N
                r11 = 0
                int r2 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                if (r2 <= 0) goto L92
                long r9 = r4.M
                long r13 = java.lang.System.currentTimeMillis()
                r2 = r7
                long r6 = r4.N
                long r13 = r13 - r6
                long r9 = r9 + r13
                r4.M = r9
                r4.N = r11
                goto L9b
            L92:
                r2 = r7
                goto L9b
            L94:
                r2 = r7
                long r5 = java.lang.System.currentTimeMillis()
                r4.N = r5
            L9b:
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r8)
            L9e:
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.AnonymousClass14.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$15 */
    public class AnonymousClass15 extends IListener<SnsAdLongVideoBrowseStatusChangedForDataReportEvent> {
        public AnonymousClass15(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1833188841;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$15");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$15");
            SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
            if (SnsTimeLineUI.O6(snsTimeLineUI) != null && SnsTimeLineUI.O6(snsTimeLineUI).f159689d != null) {
                SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a().h(true);
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$15");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$15");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$16 */
    public class AnonymousClass16 extends IListener<SnsFavFeedForDataReportEvent> {
        public AnonymousClass16(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1614598524;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$16");
            SnsFavFeedForDataReportEvent snsFavFeedForDataReportEvent = (SnsFavFeedForDataReportEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$16");
            SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
            if (SnsTimeLineUI.O6(snsTimeLineUI) != null && SnsTimeLineUI.O6(snsTimeLineUI).f159689d != null) {
                com.tencent.mm.plugin.sns.statistics.o oVarA = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                dl.mv mvVar = snsFavFeedForDataReportEvent.f52146g;
                oVarA.x(mvVar.f213617b, mvVar.f213616a);
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$16");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$16");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$17 */
    public class AnonymousClass17 extends IListener<SnsForwardFeedToChatRoomForDataReportEvent> {
        public AnonymousClass17(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1078309244;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$17");
            SnsForwardFeedToChatRoomForDataReportEvent snsForwardFeedToChatRoomForDataReportEvent = (SnsForwardFeedToChatRoomForDataReportEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$17");
            SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
            if (SnsTimeLineUI.O6(snsTimeLineUI) != null && SnsTimeLineUI.O6(snsTimeLineUI).f159689d != null) {
                com.tencent.mm.plugin.sns.statistics.o oVarA = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                String str = snsForwardFeedToChatRoomForDataReportEvent.f52151g.f214022a;
                oVarA.getClass();
                SnsMethodCalculate.markStartTimeMs("onForwardToChatRoomContact", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                oVarA.N0.add(str);
                SnsMethodCalculate.markEndTimeMs("onForwardToChatRoomContact", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$17");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$17");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$18 */
    public class AnonymousClass18 extends IListener<SnsForwardFeedToSingleChatForDataReportEvent> {
        public AnonymousClass18(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1100082729;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$18");
            SnsForwardFeedToSingleChatForDataReportEvent snsForwardFeedToSingleChatForDataReportEvent = (SnsForwardFeedToSingleChatForDataReportEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$18");
            SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
            if (SnsTimeLineUI.O6(snsTimeLineUI) != null && SnsTimeLineUI.O6(snsTimeLineUI).f159689d != null) {
                com.tencent.mm.plugin.sns.statistics.o oVarA = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                String str = snsForwardFeedToSingleChatForDataReportEvent.f52152g.f214127a;
                oVarA.getClass();
                SnsMethodCalculate.markStartTimeMs("onForwardToSingleContact", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                oVarA.M0.add(str);
                SnsMethodCalculate.markEndTimeMs("onForwardToSingleContact", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$18");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$18");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$19 */
    public class AnonymousClass19 extends IListener<SnsForwardFeedToSnsForDataReportEvent> {
        public AnonymousClass19(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -374645387;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$19");
            SnsForwardFeedToSnsForDataReportEvent snsForwardFeedToSnsForDataReportEvent = (SnsForwardFeedToSnsForDataReportEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$19");
            SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
            if (SnsTimeLineUI.O6(snsTimeLineUI) != null && SnsTimeLineUI.O6(snsTimeLineUI).f159689d != null) {
                com.tencent.mm.plugin.sns.statistics.o oVarA = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                String str = snsForwardFeedToSnsForDataReportEvent.f52153g.f214186a;
                oVarA.getClass();
                SnsMethodCalculate.markStartTimeMs("onForwardToSns", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                oVarA.J0.add(str);
                SnsMethodCalculate.markEndTimeMs("onForwardToSns", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$19");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$19");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$2 */
    public class AnonymousClass2 extends IListener<UpdateSnsHeaderNotiftyListEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1783950925;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$2");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$2");
            SnsTimeLineUI.this.K6().f(c14.i.class);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$2");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$2");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$20 */
    public class AnonymousClass20 extends IListener<CheckSnsAutoPlayEvent> {
        public AnonymousClass20(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1893593801;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$20");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$20");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "checkSnsAutoPlay event", null);
            Boolean bool = SnsTimeLineUI.f157678r2;
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsTimeLineUI.this.z7(true);
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$20");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$20");
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$21 */
    public class AnonymousClass21 extends IListener<SnsRetryEditTipExpiredEvent> {
        public AnonymousClass21(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1335526630;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$21");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$21");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "SnsRetryEditTipExpired event", null);
            SnsTimeLineUI.this.runOnUiThread(new dq(this));
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$21");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$21");
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$3 */
    public class AnonymousClass3 extends IListener<SnsShowStoryHeadViewEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1693113157;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$3");
            SnsShowStoryHeadViewEvent snsShowStoryHeadViewEvent = (SnsShowStoryHeadViewEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$3");
            SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
            if (snsTimeLineUI.getContext() == null || snsTimeLineUI.getContext().isFinishing()) {
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$3");
            } else {
                snsShowStoryHeadViewEvent.f52179g.getClass();
                ((e65.q) e65.u.d()).i(new nq(this));
                Boolean bool = SnsTimeLineUI.f157678r2;
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                snsTimeLineUI.z7(true);
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$3");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$3");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$5 */
    public class AnonymousClass5 extends IListener<NotifyTimelineFpEvent> {
        public AnonymousClass5(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 347136438;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$5");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$5");
            if (((NotifyTimelineFpEvent) iEvent) instanceof NotifyTimelineFpEvent) {
                Boolean bool = SnsTimeLineUI.f157678r2;
                SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
                snsTimeLineUI.getClass();
                SnsMethodCalculate.markStartTimeMs("checkPermission", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                snsTimeLineUI.f157702p2 = System.currentTimeMillis();
                snsTimeLineUI.f157715y.a(((uq) snsTimeLineUI.f157690g2).getType(), snsTimeLineUI.S, snsTimeLineUI.U, snsTimeLineUI.V, snsTimeLineUI.W);
                SnsMethodCalculate.markEndTimeMs("checkPermission", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsTimeLineUI.M6(snsTimeLineUI).k().notifyVendingDataChange();
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$5");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$5");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$6 */
    public class AnonymousClass6 extends IListener<NotifyTimelineListEvent> {
        public AnonymousClass6(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -895014686;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$6");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$6");
            SnsTimeLineUI.M6(SnsTimeLineUI.this).k().notifyVendingDataChange();
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$6");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$6");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$7 */
    public class AnonymousClass7 extends IListener<NewNotificationEvent> {
        public AnonymousClass7(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1755589409;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$7");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$7");
            Boolean bool = SnsTimeLineUI.f157678r2;
            SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsTimeLineUI.this.D1 = true;
            SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$7");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$7");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$8 */
    public class AnonymousClass8 extends IListener<NotifyExposeAdEvent> {
        public AnonymousClass8(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1860235558;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$8");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$8");
            Boolean bool = SnsTimeLineUI.f157678r2;
            SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
            snsTimeLineUI.getClass();
            SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            snsTimeLineUI.M.getClass();
            SnsMethodCalculate.markStartTimeMs("setHasAdShow", "com.tencent.mm.plugin.sns.statistics.CaptureSnsHelper");
            SnsMethodCalculate.markEndTimeMs("setHasAdShow", "com.tencent.mm.plugin.sns.statistics.CaptureSnsHelper");
            SnsTimeLineUI.N6(snsTimeLineUI, ((NotifyExposeAdEvent) iEvent).f51887g.f213594a);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$8");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$8");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$9 */
    public class AnonymousClass9 extends IListener<SnsUploadPostDoneEvent> {
        public AnonymousClass9(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 497662095;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$9");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$9");
            SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
            if (SnsTimeLineUI.O6(snsTimeLineUI) != null) {
                com.tencent.mm.plugin.sns.statistics.o oVarA = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                oVarA.getClass();
                SnsMethodCalculate.markStartTimeMs("onPostFeed", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                oVarA.f155177g++;
                SnsMethodCalculate.markEndTimeMs("onPostFeed", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a().r(false);
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$9");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$9");
            return false;
        }
    }

    public SnsTimeLineUI() {
        c14.c cVar;
        c14.g gVar = (c14.g) this.f64480e.a(this, c14.g.class);
        this.f157710w = gVar;
        if (gVar != null) {
            SnsMethodCalculate.markStartTimeMs("originalApi", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi");
            SnsMethodCalculate.markEndTimeMs("originalApi", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi");
            cVar = gVar.f19051a;
        } else {
            cVar = null;
        }
        this.f157712x = cVar;
        this.f157715y = new gy3.f();
        this.D = false;
        this.E = false;
        this.F = false;
        this.H = 800;
        this.K = 0;
        this.L = false;
        this.M = new com.tencent.mm.plugin.sns.statistics.c();
        this.N = new mt3.a1(this, 0);
        this.P = new com.tencent.mm.plugin.sns.model.w7();
        this.Q = new com.tencent.mm.plugin.sns.model.r7();
        this.Z = false;
        this.f157700p0 = new us(this, null);
        this.f157713x0 = new yk();
        this.f157716y0 = null;
        this.f157695l1 = 0L;
        this.f157701p1 = 0;
        this.f157703q1 = 0;
        this.f157705r1 = 0;
        this.f157706s1 = 2;
        this.f157708u1 = false;
        this.f157714x1 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_ws_un_fold_click_max_count, 2);
        this.f157717y1 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.c0.clicfg_sns_ws_un_fold_click_feed_time_interval, 604800000L);
        this.f157719z1 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.c0.clicfg_sns_ws_un_fold_time_out, 259200000L);
        this.A1 = new cq(this);
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.B1 = new IListener<UpdateSnsHeaderNotiftyListEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.2
            public AnonymousClass2(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1783950925;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$2");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$2");
                SnsTimeLineUI.this.K6().f(c14.i.class);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$2");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$2");
                return false;
            }
        };
        new AnonymousClass3(b0Var2);
        this.C1 = new mr(this);
        this.D1 = false;
        this.E1 = new IListener<NotifyTimelineFpEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.5
            public AnonymousClass5(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 347136438;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$5");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$5");
                if (((NotifyTimelineFpEvent) iEvent) instanceof NotifyTimelineFpEvent) {
                    Boolean bool = SnsTimeLineUI.f157678r2;
                    SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                    SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
                    snsTimeLineUI.getClass();
                    SnsMethodCalculate.markStartTimeMs("checkPermission", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                    snsTimeLineUI.f157702p2 = System.currentTimeMillis();
                    snsTimeLineUI.f157715y.a(((uq) snsTimeLineUI.f157690g2).getType(), snsTimeLineUI.S, snsTimeLineUI.U, snsTimeLineUI.V, snsTimeLineUI.W);
                    SnsMethodCalculate.markEndTimeMs("checkPermission", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                    SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                    SnsTimeLineUI.M6(snsTimeLineUI).k().notifyVendingDataChange();
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$5");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$5");
                return false;
            }
        };
        this.F1 = new IListener<NotifyTimelineListEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.6
            public AnonymousClass6(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -895014686;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$6");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$6");
                SnsTimeLineUI.M6(SnsTimeLineUI.this).k().notifyVendingDataChange();
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$6");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$6");
                return false;
            }
        };
        this.G1 = new IListener<NewNotificationEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.7
            public AnonymousClass7(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1755589409;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$7");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$7");
                Boolean bool = SnsTimeLineUI.f157678r2;
                SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsTimeLineUI.this.D1 = true;
                SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$7");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$7");
                return false;
            }
        };
        this.H1 = new IListener<NotifyExposeAdEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.8
            public AnonymousClass8(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1860235558;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$8");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$8");
                Boolean bool = SnsTimeLineUI.f157678r2;
                SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
                snsTimeLineUI.getClass();
                SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                snsTimeLineUI.M.getClass();
                SnsMethodCalculate.markStartTimeMs("setHasAdShow", "com.tencent.mm.plugin.sns.statistics.CaptureSnsHelper");
                SnsMethodCalculate.markEndTimeMs("setHasAdShow", "com.tencent.mm.plugin.sns.statistics.CaptureSnsHelper");
                SnsTimeLineUI.N6(snsTimeLineUI, ((NotifyExposeAdEvent) iEvent).f51887g.f213594a);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$8");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$8");
                return false;
            }
        };
        this.I1 = new IListener<SnsUploadPostDoneEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.9
            public AnonymousClass9(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 497662095;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$9");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$9");
                SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
                if (SnsTimeLineUI.O6(snsTimeLineUI) != null) {
                    com.tencent.mm.plugin.sns.statistics.o oVarA = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                    oVarA.getClass();
                    SnsMethodCalculate.markStartTimeMs("onPostFeed", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                    oVarA.f155177g++;
                    SnsMethodCalculate.markEndTimeMs("onPostFeed", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                    SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a().r(false);
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$9");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$9");
                return false;
            }
        };
        this.J1 = new IListener<SnsExposeItemNotifyEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.10
            public AnonymousClass10(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 70537970;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$10");
                SnsExposeItemNotifyEvent snsExposeItemNotifyEvent = (SnsExposeItemNotifyEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$10");
                SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
                if (SnsTimeLineUI.O6(snsTimeLineUI) != null) {
                    com.tencent.mm.plugin.sns.statistics.o oVarA = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                    snsExposeItemNotifyEvent.f52145g.getClass();
                    snsExposeItemNotifyEvent.f52145g.getClass();
                    oVarA.getClass();
                    SnsMethodCalculate.markStartTimeMs("onExposeFeed", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                    oVarA.H0.add(null);
                    HashSet hashSet = oVarA.P0;
                    hashSet.add(null);
                    hashSet.size();
                    SnsMethodCalculate.markEndTimeMs("onExposeFeed", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$10");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$10");
                return false;
            }
        };
        this.K1 = new IListener<SnsPermissionNotifyEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.11
            public AnonymousClass11(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 26482458;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$11");
                SnsPermissionNotifyEvent snsPermissionNotifyEvent = (SnsPermissionNotifyEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$11");
                SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
                if (SnsTimeLineUI.O6(snsTimeLineUI) != null) {
                    dl.hw hwVar = snsPermissionNotifyEvent.f52167g;
                    if (hwVar.f213091a) {
                        com.tencent.mm.plugin.sns.statistics.o oVarA = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                        String str = hwVar.f213092b;
                        oVarA.getClass();
                        SnsMethodCalculate.markStartTimeMs("onBlackListFriend", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                        HashSet hashSet = oVarA.R0;
                        hashSet.add(str);
                        oVarA.f155180h = hashSet.size();
                        SnsMethodCalculate.markEndTimeMs("onBlackListFriend", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                    } else {
                        com.tencent.mm.plugin.sns.statistics.o oVarA2 = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                        String str2 = hwVar.f213092b;
                        oVarA2.getClass();
                        SnsMethodCalculate.markStartTimeMs("onOutsiderFriend", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                        HashSet hashSet2 = oVarA2.S0;
                        hashSet2.add(str2);
                        oVarA2.f155183i = hashSet2.size();
                        SnsMethodCalculate.markEndTimeMs("onOutsiderFriend", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$11");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$11");
                return false;
            }
        };
        this.L1 = new IListener<SnsLuckyPayNotifyEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.12
            public AnonymousClass12(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -702066263;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$12");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$12");
                SnsTimeLineUI.M6(SnsTimeLineUI.this).a2("");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$12");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$12");
                return false;
            }
        };
        this.M1 = new IListener<GalleryPhotoInfoEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.13
            public AnonymousClass13(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1036677180;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$13");
                GalleryPhotoInfoEvent galleryPhotoInfoEvent = (GalleryPhotoInfoEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$13");
                dl.he heVar = galleryPhotoInfoEvent.f51700g;
                int i16 = heVar.f213027b;
                int i17 = heVar.f213026a;
                Boolean bool = SnsTimeLineUI.f157678r2;
                SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
                snsTimeLineUI.getClass();
                SnsMethodCalculate.markStartTimeMs("getPhotoInfo", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                int firstVisiblePosition = snsTimeLineUI.G.f159687b.getFirstVisiblePosition();
                int headerViewsCount = snsTimeLineUI.G.f159687b.getHeaderViewsCount();
                SnsInfo snsInfoI = snsTimeLineUI.G.f159696k.i(i17);
                View childAt = snsTimeLineUI.G.f159687b.getChildAt((i17 - firstVisiblePosition) + headerViewsCount);
                if (childAt != null && childAt.getTag() != null && (childAt.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
                    View viewF = null;
                    if (snsInfoI != null) {
                        TimeLineObject timeLine = snsInfoI.getTimeLine();
                        if (snsInfoI.isPhoto() && timeLine.ContentObj.f408750h.size() == 4 && i16 > 1) {
                            i16++;
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTimeLineUI", "snsInfo is null", null);
                    }
                    BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) childAt.getTag();
                    PhotosContent photosContent = baseViewHolder.T;
                    if (photosContent != null) {
                        viewF = photosContent.f(i16);
                    } else if (baseViewHolder.f159361d0 != null) {
                        viewF = baseViewHolder.f159396v;
                    }
                    if (viewF != null) {
                        int[] iArr = new int[2];
                        viewF.getLocationOnScreen(iArr);
                        int i18 = iArr[0];
                        dl.ie ieVar = galleryPhotoInfoEvent.f51701h;
                        ieVar.f213147a = i18;
                        ieVar.f213148b = iArr[1];
                        ieVar.f213149c = viewF.getWidth();
                        ieVar.f213150d = viewF.getHeight();
                    }
                }
                SnsMethodCalculate.markEndTimeMs("getPhotoInfo", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$13");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$13");
                return false;
            }
        };
        this.N1 = new IListener<ActiveStatusChangedForDataReportEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.14
            public AnonymousClass14(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1179123103;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent v16) {
                /*
                    this = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$14"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    r2 = r16
                    com.tencent.mm.autogen.events.ActiveStatusChangedForDataReportEvent r2 = (com.tencent.mm.autogen.events.ActiveStatusChangedForDataReportEvent) r2
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    r3 = r15
                    com.tencent.mm.plugin.sns.ui.SnsTimeLineUI r4 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.this
                    com.tencent.mm.plugin.sns.ui.l1 r5 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.O6(r4)
                    if (r5 == 0) goto L9e
                    com.tencent.mm.plugin.sns.ui.l1 r5 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.O6(r4)
                    com.tencent.mm.plugin.sns.model.s7 r5 = r5.f159689d
                    if (r5 == 0) goto L9e
                    com.tencent.mm.plugin.sns.ui.l1 r4 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.O6(r4)
                    com.tencent.mm.plugin.sns.model.s7 r4 = r4.f159689d
                    com.tencent.mm.plugin.sns.statistics.o r4 = r4.a()
                    dl.e r2 = r2.f51311g
                    boolean r5 = r2.f212665a
                    java.lang.String r2 = r2.f212666b
                    r4.getClass()
                    java.lang.String r7 = "handleActivityStatusChanged"
                    java.lang.String r8 = "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r8)
                    java.lang.String r9 = "isSnsSceneUI"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r8)
                    java.lang.String r10 = r2.toLowerCase()
                    java.lang.String r11 = "sns"
                    int r10 = r10.indexOf(r11)
                    if (r10 < 0) goto L50
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r8)
                    goto L6c
                L50:
                    java.lang.String r10 = r2.toLowerCase()
                    java.lang.String r11 = "sightuploadui"
                    int r10 = r10.indexOf(r11)
                    if (r10 < 0) goto L61
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r8)
                    goto L6c
                L61:
                    java.lang.String r10 = "WebViewUI"
                    boolean r2 = r2.contains(r10)
                    if (r2 == 0) goto L6e
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r8)
                L6c:
                    r2 = 1
                    goto L72
                L6e:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r8)
                    r2 = 0
                L72:
                    if (r2 != 0) goto L78
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
                    goto L9e
                L78:
                    if (r5 == 0) goto L94
                    long r9 = r4.N
                    r11 = 0
                    int r2 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                    if (r2 <= 0) goto L92
                    long r9 = r4.M
                    long r13 = java.lang.System.currentTimeMillis()
                    r2 = r7
                    long r6 = r4.N
                    long r13 = r13 - r6
                    long r9 = r9 + r13
                    r4.M = r9
                    r4.N = r11
                    goto L9b
                L92:
                    r2 = r7
                    goto L9b
                L94:
                    r2 = r7
                    long r5 = java.lang.System.currentTimeMillis()
                    r4.N = r5
                L9b:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r8)
                L9e:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.AnonymousClass14.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.O1 = new IListener<SnsAdLongVideoBrowseStatusChangedForDataReportEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.15
            public AnonymousClass15(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1833188841;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$15");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$15");
                SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
                if (SnsTimeLineUI.O6(snsTimeLineUI) != null && SnsTimeLineUI.O6(snsTimeLineUI).f159689d != null) {
                    SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a().h(true);
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$15");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$15");
                return false;
            }
        };
        this.P1 = new IListener<SnsFavFeedForDataReportEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.16
            public AnonymousClass16(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1614598524;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$16");
                SnsFavFeedForDataReportEvent snsFavFeedForDataReportEvent = (SnsFavFeedForDataReportEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$16");
                SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
                if (SnsTimeLineUI.O6(snsTimeLineUI) != null && SnsTimeLineUI.O6(snsTimeLineUI).f159689d != null) {
                    com.tencent.mm.plugin.sns.statistics.o oVarA = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                    dl.mv mvVar = snsFavFeedForDataReportEvent.f52146g;
                    oVarA.x(mvVar.f213617b, mvVar.f213616a);
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$16");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$16");
                return false;
            }
        };
        this.Q1 = new IListener<SnsForwardFeedToChatRoomForDataReportEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.17
            public AnonymousClass17(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1078309244;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$17");
                SnsForwardFeedToChatRoomForDataReportEvent snsForwardFeedToChatRoomForDataReportEvent = (SnsForwardFeedToChatRoomForDataReportEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$17");
                SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
                if (SnsTimeLineUI.O6(snsTimeLineUI) != null && SnsTimeLineUI.O6(snsTimeLineUI).f159689d != null) {
                    com.tencent.mm.plugin.sns.statistics.o oVarA = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                    String str = snsForwardFeedToChatRoomForDataReportEvent.f52151g.f214022a;
                    oVarA.getClass();
                    SnsMethodCalculate.markStartTimeMs("onForwardToChatRoomContact", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                    oVarA.N0.add(str);
                    SnsMethodCalculate.markEndTimeMs("onForwardToChatRoomContact", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$17");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$17");
                return false;
            }
        };
        this.R1 = new IListener<SnsForwardFeedToSingleChatForDataReportEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.18
            public AnonymousClass18(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1100082729;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$18");
                SnsForwardFeedToSingleChatForDataReportEvent snsForwardFeedToSingleChatForDataReportEvent = (SnsForwardFeedToSingleChatForDataReportEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$18");
                SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
                if (SnsTimeLineUI.O6(snsTimeLineUI) != null && SnsTimeLineUI.O6(snsTimeLineUI).f159689d != null) {
                    com.tencent.mm.plugin.sns.statistics.o oVarA = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                    String str = snsForwardFeedToSingleChatForDataReportEvent.f52152g.f214127a;
                    oVarA.getClass();
                    SnsMethodCalculate.markStartTimeMs("onForwardToSingleContact", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                    oVarA.M0.add(str);
                    SnsMethodCalculate.markEndTimeMs("onForwardToSingleContact", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$18");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$18");
                return false;
            }
        };
        this.S1 = new IListener<SnsForwardFeedToSnsForDataReportEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.19
            public AnonymousClass19(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -374645387;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$19");
                SnsForwardFeedToSnsForDataReportEvent snsForwardFeedToSnsForDataReportEvent = (SnsForwardFeedToSnsForDataReportEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$19");
                SnsTimeLineUI snsTimeLineUI = SnsTimeLineUI.this;
                if (SnsTimeLineUI.O6(snsTimeLineUI) != null && SnsTimeLineUI.O6(snsTimeLineUI).f159689d != null) {
                    com.tencent.mm.plugin.sns.statistics.o oVarA = SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a();
                    String str = snsForwardFeedToSnsForDataReportEvent.f52153g.f214186a;
                    oVarA.getClass();
                    SnsMethodCalculate.markStartTimeMs("onForwardToSns", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                    oVarA.J0.add(str);
                    SnsMethodCalculate.markEndTimeMs("onForwardToSns", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$19");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$19");
                return false;
            }
        };
        this.T1 = new IListener<CheckSnsAutoPlayEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.20
            public AnonymousClass20(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1893593801;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$20");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$20");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "checkSnsAutoPlay event", null);
                Boolean bool = SnsTimeLineUI.f157678r2;
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsTimeLineUI.this.z7(true);
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$20");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$20");
                return true;
            }
        };
        this.U1 = new AnonymousClass21(b0Var2);
        this.V1 = new fq(this);
        this.X1 = 0L;
        this.Y1 = false;
        this.Z1 = 0;
        this.f157684a2 = new oq(this);
        this.f157685b2 = new pq(this);
        this.f157686c2 = ((f65.b) f65.d.f226143b.f226159d).f226141a;
        this.f157687d2 = new qq(this);
        this.f157688e2 = 0;
        this.f157689f2 = 0;
        this.f157690g2 = new uq(this);
        this.f157691h2 = new vq(this);
        this.f157692i2 = 0;
        this.f157693j2 = true;
        this.f157694k2 = 0L;
        this.f157696l2 = 0L;
        this.f157697m2 = 0;
        this.f157698n2 = new zr(this);
        this.f157699o2 = 0L;
        this.f157702p2 = 0L;
        this.f157704q2 = false;
    }

    public static void B7(boolean z16, int i16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("report20838", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20838, Long.valueOf(nt0.kc.c()), Integer.valueOf(f157680t2), Integer.valueOf(f157679s2), pw3.x0.l(), Integer.valueOf(f157681u2), Integer.valueOf(i16), Integer.valueOf(z16 ? 1 : 2), Integer.valueOf(z17 ? 1 : 2));
        SnsMethodCalculate.markEndTimeMs("report20838", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public static void C7(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var, Context context) {
        SnsMethodCalculate.markStartTimeMs("reportTagSearchOnCommentSend", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (n1Var == null) {
            SnsMethodCalculate.markEndTimeMs("reportTagSearchOnCommentSend", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        if (n1Var.getType() != 213 && n1Var.getType() != 682) {
            SnsMethodCalculate.markEndTimeMs("reportTagSearchOnCommentSend", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
        if (i16 != 0 || i17 != 0) {
            SnsMethodCalculate.markEndTimeMs("reportTagSearchOnCommentSend", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        boolean z16 = n1Var instanceof com.tencent.mm.plugin.sns.model.n2;
        if (!z16 && !(n1Var instanceof com.tencent.mm.plugin.sns.model.i2)) {
            SnsMethodCalculate.markEndTimeMs("reportTagSearchOnCommentSend", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        if (z16) {
            if (context instanceof SnsTimeLineUI) {
                SnsMethodCalculate.markStartTimeMs("getSendSource", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
                SnsMethodCalculate.markEndTimeMs("getSendSource", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
                if (((com.tencent.mm.plugin.sns.model.n2) n1Var).f154732n != 0) {
                    SnsMethodCalculate.markEndTimeMs("reportTagSearchOnCommentSend", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                    return;
                }
            }
        } else if ((n1Var instanceof com.tencent.mm.plugin.sns.model.i2) && (context instanceof SnsTimeLineUI)) {
            SnsMethodCalculate.markStartTimeMs("getScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
            SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdComment");
            if (((com.tencent.mm.plugin.sns.model.i2) n1Var).f154526n != 0) {
                SnsMethodCalculate.markEndTimeMs("reportTagSearchOnCommentSend", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                return;
            }
        }
        ((rd5.t0) rd5.t0.f344539d).h(new os(n1Var, context, nt0.kc.e()), "WebSearchReportLogic.TagSearchReport");
        SnsMethodCalculate.markEndTimeMs("reportTagSearchOnCommentSend", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public static /* synthetic */ fy3.z M6(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        fy3.z zVar = snsTimeLineUI.f157718z;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return zVar;
    }

    public static void N6(SnsTimeLineUI snsTimeLineUI, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.getClass();
        SnsMethodCalculate.markStartTimeMs("onExposeAd", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        tv0.w.d(507);
        int lastVisiblePosition = snsTimeLineUI.mUIAction.f157757d.getLastVisiblePosition() - 1;
        int count = snsTimeLineUI.f157718z.getCount();
        for (int firstVisiblePosition = snsTimeLineUI.mUIAction.f157757d.getFirstVisiblePosition() - 1; firstVisiblePosition <= lastVisiblePosition; firstVisiblePosition++) {
            if (firstVisiblePosition < count && firstVisiblePosition >= 0 && firstVisiblePosition != i16) {
                if (i16 > firstVisiblePosition) {
                    pw3.x0.V(snsTimeLineUI.G.f159696k.i(firstVisiblePosition));
                } else {
                    pw3.x0.V(snsTimeLineUI.G.f159696k.i(firstVisiblePosition));
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onExposeAd", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public static /* synthetic */ l1 O6(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        l1 l1Var = snsTimeLineUI.G;
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return l1Var;
    }

    public static /* synthetic */ ss P6(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        ss ssVar = snsTimeLineUI.I;
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return ssVar;
    }

    public static /* synthetic */ xt Q6(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        xt xtVar = snsTimeLineUI.f157690g2;
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return xtVar;
    }

    public static /* synthetic */ String R6(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        String str = snsTimeLineUI.S;
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return str;
    }

    public static /* synthetic */ boolean S6(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        boolean z16 = snsTimeLineUI.U;
        SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return z16;
    }

    public static /* synthetic */ boolean T6(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        boolean z16 = snsTimeLineUI.V;
        SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return z16;
    }

    public static /* synthetic */ gy3.f U6(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        gy3.f fVar = snsTimeLineUI.f157715y;
        SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return fVar;
    }

    public static /* synthetic */ QFadeImageView V6(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        QFadeImageView qFadeImageView = snsTimeLineUI.C;
        SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return qFadeImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void W6(SnsTimeLineUI snsTimeLineUI, int i16, int i17) {
        String str;
        String str2;
        int iAbs;
        int i18;
        int i19;
        Object obj;
        String str3 = "access$2900";
        SnsMethodCalculate.markStartTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.getClass();
        SnsMethodCalculate.markStartTimeMs("handleCurRange", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (!snsTimeLineUI.Z) {
            n04.e0 e0VarD = n04.e0.d();
            e0VarD.getClass();
            SnsMethodCalculate.markStartTimeMs("clearCurVideoView", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
            if (e0VarD.f308001e != null) {
                e0VarD.k();
                e0VarD.f308001e = null;
                e0VarD.f308000d = "";
            }
            SnsMethodCalculate.markEndTimeMs("clearCurVideoView", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr");
        }
        int headerViewsCount = i16 - snsTimeLineUI.mUIAction.f157757d.getHeaderViewsCount();
        int i26 = i17 - (-snsTimeLineUI.mUIAction.f157757d.getHeaderViewsCount());
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("selectAutoPlayItem", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i27 = headerViewsCount;
        while (i27 <= i26 && (i18 = i27 - headerViewsCount) < snsTimeLineUI.mUIAction.f157757d.getChildCount()) {
            View childAt = snsTimeLineUI.mUIAction.f157757d.getChildAt(i18);
            if (childAt == 0 || childAt.getTag() == null || !(childAt.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
                i19 = headerViewsCount;
                obj = null;
                if ((childAt instanceof com.tencent.mm.plugin.sns.ad.improve.base.item.a) && (childAt instanceof n04.d)) {
                    n04.d dVar = (n04.d) childAt;
                    if (snsTimeLineUI.q7(dVar)) {
                        arrayList2.add(new com.tencent.mm.plugin.sns.ui.item.n0());
                        arrayList.add(dVar);
                        arrayList3.add(Integer.valueOf(i27));
                    }
                }
            } else {
                BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) childAt.getTag();
                if (!(baseViewHolder.f159379m0 instanceof n04.d)) {
                    i19 = headerViewsCount;
                    obj = null;
                } else if (baseViewHolder.isAd || snsTimeLineUI.Z) {
                    obj = null;
                    i19 = headerViewsCount;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onListViewScoll hasPlayItem", null);
                    n04.d dVar2 = (n04.d) baseViewHolder.f159379m0;
                    if (snsTimeLineUI.q7(dVar2)) {
                        arrayList2.add(baseViewHolder);
                        arrayList.add(dVar2);
                        arrayList3.add(Integer.valueOf(i27));
                    }
                } else {
                    obj = null;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onListViewScoll, not ad , not autoPlay", null);
                    i19 = headerViewsCount;
                }
            }
            i27++;
            headerViewsCount = i19;
        }
        if (arrayList.isEmpty()) {
            n04.e0.d().k();
            n04.g.a().d();
            str = "access$2900";
        } else {
            int i28 = 0;
            int i29 = 0;
            int i36 = Integer.MAX_VALUE;
            while (i28 < arrayList.size()) {
                n04.d dVar3 = (n04.d) arrayList.get(i28);
                SnsMethodCalculate.markStartTimeMs("disToPlayLine", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                Rect displayRect = dVar3.getDisplayRect();
                if (displayRect == null) {
                    SnsMethodCalculate.markEndTimeMs("disToPlayLine", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                    str2 = str3;
                    iAbs = Integer.MAX_VALUE;
                } else {
                    str2 = str3;
                    iAbs = Math.abs(displayRect.top - snsTimeLineUI.H);
                    SnsMethodCalculate.markEndTimeMs("disToPlayLine", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                }
                if (iAbs < i36) {
                    i36 = iAbs;
                    i29 = i28;
                }
                i28++;
                str3 = str2;
            }
            str = str3;
            ((n04.d) arrayList.get(i29)).d((BaseTimeLineItem.BaseViewHolder) arrayList2.get(i29), ((Integer) arrayList3.get(i29)).intValue());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onListViewScoll play %s, minDis:%s", arrayList3.get(i29), Integer.valueOf(i36));
            if (snsTimeLineUI.isPaused()) {
                n04.e0.d().k();
            }
        }
        SnsMethodCalculate.markEndTimeMs("selectAutoPlayItem", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "lxl select play item cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        SnsMethodCalculate.markEndTimeMs("handleCurRange", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void X6(SnsTimeLineUI snsTimeLineUI, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.getClass();
        SnsMethodCalculate.markStartTimeMs("notifyItemScrollStateEvent", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        int headerViewsCount = i16 - snsTimeLineUI.mUIAction.f157757d.getHeaderViewsCount();
        int i18 = i17 - (-snsTimeLineUI.mUIAction.f157757d.getHeaderViewsCount());
        for (int i19 = headerViewsCount; i19 <= i18; i19++) {
            int i26 = i19 - headerViewsCount;
            if (i26 >= snsTimeLineUI.mUIAction.f157757d.getChildCount()) {
                break;
            }
            View childAt = snsTimeLineUI.mUIAction.f157757d.getChildAt(i26);
            if (childAt instanceof x4) {
                ((x4) childAt).d2();
            } else if (childAt != 0 && (childAt.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
                Object obj = ((BaseTimeLineItem.BaseViewHolder) childAt.getTag()).f159379m0;
                if (obj instanceof x4) {
                    ((x4) obj).d2();
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("notifyItemScrollStateEvent", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public static /* synthetic */ int Y6(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$3200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        int i16 = snsTimeLineUI.W;
        SnsMethodCalculate.markEndTimeMs("access$3200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return i16;
    }

    public static /* synthetic */ Handler Z6(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        Handler handler = snsTimeLineUI.f157686c2;
        SnsMethodCalculate.markEndTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return handler;
    }

    public static /* synthetic */ Runnable a7(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        Runnable runnable = snsTimeLineUI.A1;
        SnsMethodCalculate.markEndTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return runnable;
    }

    public static /* synthetic */ LinearLayout b7(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$4200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        LinearLayout linearLayout = snsTimeLineUI.A;
        SnsMethodCalculate.markEndTimeMs("access$4200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return linearLayout;
    }

    public static /* synthetic */ LinearLayout c7(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$4400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        LinearLayout linearLayout = snsTimeLineUI.B;
        SnsMethodCalculate.markEndTimeMs("access$4400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return linearLayout;
    }

    public static /* synthetic */ TestTimeForSns d7(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$4600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        TestTimeForSns testTimeForSns = snsTimeLineUI.f157683J;
        SnsMethodCalculate.markEndTimeMs("access$4600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return testTimeForSns;
    }

    public static /* synthetic */ SnsUIAction e7(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsUIAction snsUIAction = snsTimeLineUI.mUIAction;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return snsUIAction;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f7(com.tencent.mm.plugin.sns.ui.SnsTimeLineUI r22) {
        /*
            Method dump skipped, instructions count: 543
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.f7(com.tencent.mm.plugin.sns.ui.SnsTimeLineUI):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean g7(com.tencent.mm.plugin.sns.ui.SnsTimeLineUI r16) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.g7(com.tencent.mm.plugin.sns.ui.SnsTimeLineUI):boolean");
    }

    public static void h7(SnsTimeLineUI snsTimeLineUI) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("access$5400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.getClass();
        SnsMethodCalculate.markStartTimeMs("checkTip", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (snsTimeLineUI.K > 3) {
            SnsMethodCalculate.markEndTimeMs("checkTip", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        } else {
            int firstVisiblePosition = snsTimeLineUI.mUIAction.f157757d.getFirstVisiblePosition();
            if (System.currentTimeMillis() - snsTimeLineUI.X1 > 1000 || firstVisiblePosition > snsTimeLineUI.Z1) {
                snsTimeLineUI.X1 = 0L;
                snsTimeLineUI.Z1 = snsTimeLineUI.mUIAction.f157757d.getFirstVisiblePosition();
            }
            snsTimeLineUI.X1 = System.currentTimeMillis();
            if (snsTimeLineUI.Z1 - firstVisiblePosition >= 10 && firstVisiblePosition > 10) {
                SnsMethodCalculate.markStartTimeMs("showTopTip", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "showTopTip %d", Integer.valueOf(snsTimeLineUI.K));
                if (snsTimeLineUI.K <= 3 && !snsTimeLineUI.isSingleTitleView()) {
                    snsTimeLineUI.setMMSingleTitle(snsTimeLineUI.getString(R.string.j9k), AnimationUtils.loadAnimation(snsTimeLineUI.getContext(), R.anim.dc));
                    snsTimeLineUI.removeAllOptionMenu();
                    snsTimeLineUI.removeOptionMenu(android.R.id.home);
                    SnsMethodCalculate.markStartTimeMs("setTitleBarDoubleClickAction", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                    snsTimeLineUI.setTitleBarDoubleClickListener(new yr(snsTimeLineUI));
                    SnsMethodCalculate.markEndTimeMs("setTitleBarDoubleClickAction", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                    snsTimeLineUI.K++;
                    com.tencent.mm.sdk.platformtools.q3 q3VarSd = com.tencent.mm.plugin.sns.model.l4.sd();
                    Runnable runnable = snsTimeLineUI.f157687d2;
                    q3VarSd.removeCallbacks(runnable);
                    com.tencent.mm.plugin.sns.model.l4.sd().postDelayed(runnable, 4000L);
                    SnsMethodCalculate.markEndTimeMs("showTopTip", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                } else {
                    SnsMethodCalculate.markEndTimeMs("showTopTip", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                }
            }
            SnsMethodCalculate.markEndTimeMs("checkTip", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        }
        SnsMethodCalculate.markEndTimeMs("access$5400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public static boolean i7(SnsTimeLineUI snsTimeLineUI) {
        MMOverScrollView mMOverScrollView;
        SnsMethodCalculate.markStartTimeMs("access$5500", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.getClass();
        SnsMethodCalculate.markStartTimeMs("isPullDownFp", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsUIAction snsUIAction = snsTimeLineUI.mUIAction;
        boolean z16 = (snsUIAction == null || (mMOverScrollView = snsUIAction.f157758e) == null || mMOverScrollView.getScrollY() >= 0) ? false : true;
        SnsMethodCalculate.markEndTimeMs("isPullDownFp", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("access$5500", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return z16;
    }

    public static void j7(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$5600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.getClass();
        SnsMethodCalculate.markStartTimeMs("doubleClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "double click, first visible:%s", Integer.valueOf(snsTimeLineUI.mUIAction.f157757d.getFirstVisiblePosition()));
        mt3.u1.a(300, 1);
        if (snsTimeLineUI.mUIAction.p()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "double click, in pullDownMode", null);
            com.tencent.mm.plugin.sns.model.l4.hc().r1("@__weixintimtline", "");
            snsTimeLineUI.mUIAction.E(false);
            if (snsTimeLineUI.G != null) {
                Runnable runnable = snsTimeLineUI.A1;
                Handler handler = snsTimeLineUI.f157686c2;
                handler.removeCallbacks(runnable);
                handler.postDelayed(runnable, 3000L);
            }
        }
        ListView listView = snsTimeLineUI.mUIAction.f157757d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(listView);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsTimeLineUI", "doubleClick", "()V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
        com.tencent.mm.sdk.platformtools.m.a((ListView) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/mm/plugin/sns/ui/SnsTimeLineUI", "doubleClick", "()V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
        snsTimeLineUI.F7(0);
        if (snsTimeLineUI.mUIAction.f157757d.getFirstVisiblePosition() != 0) {
            ((qq) snsTimeLineUI.f157687d2).run();
        }
        snsTimeLineUI.G.g();
        snsTimeLineUI.d1();
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new ks(snsTimeLineUI), 300L);
        SnsMethodCalculate.markEndTimeMs("doubleClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("access$5600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public static /* synthetic */ us k7(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$5900", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        us usVar = snsTimeLineUI.f157700p0;
        SnsMethodCalculate.markEndTimeMs("access$5900", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return usVar;
    }

    public static /* synthetic */ void l7(SnsTimeLineUI snsTimeLineUI, us usVar) {
        SnsMethodCalculate.markStartTimeMs("access$6000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.D7(usVar);
        SnsMethodCalculate.markEndTimeMs("access$6000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public static /* synthetic */ long m7(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$6100", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        long j16 = snsTimeLineUI.f157699o2;
        SnsMethodCalculate.markEndTimeMs("access$6100", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return j16;
    }

    public static /* synthetic */ int n7(SnsTimeLineUI snsTimeLineUI) {
        SnsMethodCalculate.markStartTimeMs("access$6200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        int iS7 = snsTimeLineUI.s7();
        SnsMethodCalculate.markEndTimeMs("access$6200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return iS7;
    }

    public static /* synthetic */ int o7() {
        SnsMethodCalculate.markStartTimeMs("access$6300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        int i16 = f157679s2;
        SnsMethodCalculate.markEndTimeMs("access$6300", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return i16;
    }

    public static void r7(MMActivity mMActivity, Boolean bool) {
        SnsMethodCalculate.markStartTimeMs("doCpatureMMSight", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (gp.b.v(mMActivity)) {
            SnsMethodCalculate.markEndTimeMs("doCpatureMMSight", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        if (gp.b.e(mMActivity)) {
            SnsMethodCalculate.markEndTimeMs("doCpatureMMSight", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(mMActivity, "android.permission.CAMERA", 18, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), mMActivity);
        if (!zA) {
            SnsMethodCalculate.markEndTimeMs("doCpatureMMSight", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        long jC = nt0.kc.c();
        String strL = pw3.x0.l();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "doCpatureMMSight sessionID:%s", strL);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 1, 2, strL, Long.valueOf(jC));
        e80.w0 w0Var = (e80.w0) bv4.n0.c(e80.w0.class);
        boolean zBooleanValue = bool.booleanValue();
        SnsMethodCalculate.markStartTimeMs("getProvider", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SightParams sightParams = new SightParams(2, 0);
        oh5.l lVarB = z04.c.f440988a.b();
        Object obj = lVarB.f319907d;
        Object obj2 = lVarB.f319908e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "record video path:%s thumb path:%s", obj, obj2);
        VideoTransPara videoTransPara = sightParams.f140016f;
        RecordConfigProvider recordConfigProviderB = com.tencent.mm.plugin.sns.statistics.k.f155107a.b((String) obj, (String) obj2, videoTransPara, videoTransPara.f66757h * 1000, 49);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_ignore_remux_without_edit, false)) {
            recordConfigProviderB.f146455d = 2;
        }
        VideoCaptureReportInfo videoCaptureReportInfo = new VideoCaptureReportInfo();
        videoCaptureReportInfo.f146476d = 1;
        recordConfigProviderB.I = videoCaptureReportInfo;
        UICustomParam uICustomParam = new UICustomParam((go.a) null);
        Map map = uICustomParam.f61692h;
        Boolean bool2 = Boolean.TRUE;
        HashMap map2 = (HashMap) map;
        map2.put("plugin_filter", bool2);
        map2.put("plugin_tip", bool2);
        map2.put("plugin_poi", bool2);
        map2.put("plugin_menu", bool2);
        recordConfigProviderB.f146463o = uICustomParam;
        recordConfigProviderB.f146468t = Boolean.valueOf(zBooleanValue);
        SnsMethodCalculate.markEndTimeMs("getProvider", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        ((d80.d2) w0Var).aa(mMActivity, recordConfigProviderB, new js(mMActivity));
        SnsMethodCalculate.markEndTimeMs("doCpatureMMSight", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public static void u7(MMActivity mMActivity, Object obj) {
        SnsMethodCalculate.markStartTimeMs("handleMediaOptResult", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (obj instanceof e80.g1) {
            e80.g1 g1Var = (e80.g1) obj;
            if (g1Var.f219659b == -1 && g1Var.f219660c == 0) {
                e80.f1 f1VarA = g1Var.a();
                Intent intent = new Intent();
                intent.putExtra("key_extra_data", g1Var.f219662e);
                if (f1VarA.a()) {
                    intent.putExtra("key_req_result", new SightCaptureResult(true, f1VarA.f219648b));
                } else {
                    e74 e74Var = new e74();
                    e74Var.f397992e = true;
                    e74Var.f397991d = false;
                    String str = f1VarA.f219648b;
                    intent.putExtra("key_req_result", new SightCaptureResult(true, str, f1VarA.f219649c, com.tencent.mm.vfs.w6.r(str), gg5.y.c(str), (int) (f1VarA.f219650d / 1000), e74Var));
                }
                mMActivity.triggerActivityResult(17, g1Var.f219659b, intent);
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleMediaOptResult", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public static boolean x7() {
        SnsMethodCalculate.markStartTimeMs("isHitFirstCancelCameraSheet", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        boolean z16 = pg.a.a(iw1.d0.clicfg_sns_cancel_camera_sheet, 0) == 1;
        SnsMethodCalculate.markEndTimeMs("isHitFirstCancelCameraSheet", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return z16;
    }

    public final void A7(int i16) {
        SnsMethodCalculate.markStartTimeMs("report20838", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20838, Long.valueOf(nt0.kc.c()), Integer.valueOf(f157680t2), Integer.valueOf(f157679s2), pw3.x0.l(), Integer.valueOf(f157681u2), Integer.valueOf(i16), Integer.valueOf(kk3.c.f290903a.b(this, "com.tencent.phoenix", "A24DC0755072F64C480DC06DCD3412BF") ? 1 : 2));
        SnsMethodCalculate.markEndTimeMs("report20838", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public final void D7(us usVar) {
        SnsMethodCalculate.markStartTimeMs("reportWeishi", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (usVar.f160712a) {
            usVar.toString();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(15827, usVar.toString());
        }
        SnsMethodCalculate.markEndTimeMs("reportWeishi", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public void E7(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setPlayAnimation", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (this.f157718z != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "set play animation %s", Boolean.valueOf(z16));
            fy3.z zVar = this.f157718z;
            zVar.getClass();
            SnsMethodCalculate.markStartTimeMs("setPlayAnimation", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
            zVar.f234244g = z16;
            if (!z16) {
                zVar.notifyDataSetChanged();
            }
            SnsMethodCalculate.markEndTimeMs("setPlayAnimation", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("setPlayAnimation", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.q4
    public boolean F5(View view) {
        SnsMethodCalculate.markStartTimeMs("addCommentView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        this.G.f159705t.e();
        this.G.f159707v.c();
        boolean zA = this.G.f159704s.a(view);
        SnsMethodCalculate.markEndTimeMs("addCommentView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return zA;
    }

    public final void F7(int i16) {
        SnsMethodCalculate.markStartTimeMs("setRefreshAnimVisible", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (f157682v2.booleanValue()) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(i16 == 0);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            objArr[1] = com.tencent.mm.sdk.platformtools.c4.b(true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "setRefreshAnimVisible %s %s", objArr);
        }
        this.C.setVisibility(i16);
        SnsMethodCalculate.markEndTimeMs("setRefreshAnimVisible", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // nt0.h8
    public void P1(SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("notifyObject", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("notifyObject", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // cw3.i0
    public void Q2(String str, boolean z16, int i16, cw3.z zVar) {
        SnsMethodCalculate.markStartTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onNpAddSize: ", null);
        this.f157686c2.removeCallbacks(this.A1);
        this.mUIAction.y();
        l1 l1Var = this.G;
        if (l1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTimeLineUI", "baseTimeLine is null,onNpAddSize respMinSeq:%s isOnRecentErr:%b recentErrType:%d", str, Boolean.valueOf(z16), Integer.valueOf(i16));
            SnsMethodCalculate.markEndTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        com.tencent.mm.plugin.sns.statistics.o oVarA = l1Var.f159689d.a();
        oVarA.getClass();
        SnsMethodCalculate.markStartTimeMs("statNextPageCount", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        oVarA.C0++;
        SnsMethodCalculate.markEndTimeMs("statNextPageCount", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        ((e65.q) e65.u.d()).i(new jq(this, str)).s(new iq(this, zVar, z16, i16));
        SnsMethodCalculate.markEndTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // nt0.h8
    public void T5(uu5 uu5Var) {
        SnsMethodCalculate.markStartTimeMs("notifyComment", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (uu5Var != null) {
            com.tencent.mm.plugin.sns.ui.widget.q2.g(uu5Var.f411980u, 8);
        }
        K6().f(c14.i.class);
        SnsMethodCalculate.markEndTimeMs("notifyComment", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // cw3.i0
    public void W5(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // cw3.i0
    public void X3(String str, String str2, boolean z16, int i16, cw3.z zVar, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onOtherAddSize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onOtherAddSize respMaxSeq:%s, respMinSeq:%s", str, str2);
        this.f157686c2.removeCallbacks(this.A1);
        this.mUIAction.y();
        ((e65.q) e65.u.d()).i(new lq(this)).s(new kq(this, zVar));
        SnsMethodCalculate.markEndTimeMs("onOtherAddSize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.q4
    public boolean d1() {
        iy iyVar;
        m7 m7Var;
        j jVar;
        SnsMethodCalculate.markStartTimeMs("removeCommentView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        l1 l1Var = this.G;
        if (l1Var == null || l1Var.f159704s == null) {
            SnsMethodCalculate.markEndTimeMs("removeCommentView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "removeCommentView: ", null);
        SnsMethodCalculate.markStartTimeMs("removeAdUnLikeView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        l1 l1Var2 = this.G;
        if (l1Var2 == null || (jVar = l1Var2.f159705t) == null) {
            SnsMethodCalculate.markEndTimeMs("removeAdUnLikeView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        } else {
            jVar.e();
            SnsMethodCalculate.markEndTimeMs("removeAdUnLikeView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        }
        SnsMethodCalculate.markStartTimeMs("removeOpenIMUnLikeView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        l1 l1Var3 = this.G;
        if (l1Var3 == null || (m7Var = l1Var3.f159707v) == null) {
            SnsMethodCalculate.markEndTimeMs("removeOpenIMUnLikeView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        } else {
            m7Var.c();
            SnsMethodCalculate.markEndTimeMs("removeOpenIMUnLikeView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        }
        SnsMethodCalculate.markStartTimeMs("removeCommentEmojiView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        l1 l1Var4 = this.G;
        if (l1Var4 == null || (iyVar = l1Var4.f159708w) == null) {
            SnsMethodCalculate.markEndTimeMs("removeCommentEmojiView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        } else {
            iyVar.a();
            SnsMethodCalculate.markEndTimeMs("removeCommentEmojiView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        }
        IListener iListener = com.tencent.mm.plugin.sns.abtest.a.f152811b;
        SnsMethodCalculate.markStartTimeMs("clearNotInterestMenu", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
        SnsMethodCalculate.markEndTimeMs("clearNotInterestMenu", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
        boolean zD = this.G.f159704s.d();
        SnsMethodCalculate.markEndTimeMs("removeCommentView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return zD;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "dispatchKeyEvent %s", keyEvent.toString());
        int iKeyboardState = keyboardState();
        l1 l1Var = this.G;
        l1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        if (keyEvent.getKeyCode() == 4 && l1Var.f159697l.getVisibility() == 0) {
            l1Var.f159697l.setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            z16 = true;
        } else {
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            z16 = false;
        }
        if (z16 && iKeyboardState == 2) {
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return true;
        }
        boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return zDispatchKeyEvent;
    }

    public void finalize() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("finalize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        super.finalize();
        SnsMethodCalculate.markEndTimeMs("finalize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // nt0.h8
    public void g0(long j16) {
        SnsMethodCalculate.markStartTimeMs("notifyHbReward", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (this.f157704q2) {
            SnsMethodCalculate.markEndTimeMs("notifyHbReward", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        this.f157704q2 = true;
        com.tencent.mm.plugin.sns.model.l4.sd().postDelayed(new ls(this), 1000L);
        SnsMethodCalculate.markEndTimeMs("notifyHbReward", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return R.layout.cuj;
    }

    @Override // nt0.h8
    public void i0() {
        SnsMethodCalculate.markStartTimeMs("notifyCommentChnage", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        K6().f(c14.i.class);
        SnsMethodCalculate.markEndTimeMs("notifyCommentChnage", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        hy3.d dVar;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        bindJankView(findViewById(R.id.m7g));
        this.mUIAction.f157766p.setDrawingCacheEnabled(false);
        this.G.f159698m = (FrameLayout) findViewById(R.id.o8a);
        e8 e8VarCb = com.tencent.mm.plugin.sns.model.l4.cb();
        e8VarCb.getClass();
        SnsMethodCalculate.markStartTimeMs("getPosition", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        int i16 = e8VarCb.f158462g;
        SnsMethodCalculate.markEndTimeMs("getPosition", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        AdListView adListView = (AdListView) this.mUIAction.getSnsListView();
        SnsUIAction snsUIAction = this.mUIAction;
        snsUIAction.getClass();
        SnsMethodCalculate.markStartTimeMs("setExtScrollListener", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        snsUIAction.L = this;
        SnsMethodCalculate.markEndTimeMs("setExtScrollListener", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        adListView.getClass();
        SnsMethodCalculate.markStartTimeMs("addStatistic", "com.tencent.mm.plugin.sns.ui.AdListView");
        adListView.f156459d = this.N;
        SnsMethodCalculate.markEndTimeMs("addStatistic", "com.tencent.mm.plugin.sns.ui.AdListView");
        adListView.setTimelineStat(this.P);
        com.tencent.mm.plugin.sns.model.r7 r7Var = this.Q;
        adListView.setTimelineEvent(r7Var);
        r7Var.c(com.tencent.mm.plugin.sns.model.l4.sb());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "oncreate firstPosition %d isToResume: " + this.F, Integer.valueOf(i16));
        QFadeImageView qFadeImageView = (QFadeImageView) findViewById(R.id.nak);
        this.C = qFadeImageView;
        qFadeImageView.setImageResource(R.raw.friendactivity_refresh);
        ss ssVar = new ss(this, this.mUIAction.getSnsListView());
        this.I = ssVar;
        ssVar.setInterpolator(new LinearInterpolator());
        this.I.setAnimationListener(new kr(this));
        if (this.f157697m2 == 1) {
            this.E = true;
            dVar = new hy3.d(this.S, this.V);
        } else {
            dVar = null;
        }
        com.tencent.mm.plugin.sns.model.l4.Ad(this);
        ListView snsListView = this.mUIAction.getSnsListView();
        l1 l1Var = this.G;
        this.f157718z = new fy3.z(this, snsListView, l1Var.f159709x, l1Var, 10, this.T, dVar, this.C1);
        com.tencent.mm.plugin.sns.ui.listener.i iVar = this.G.f159709x;
        lr lrVar = new lr(this);
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setOnPostErrorCallback", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.T = lrVar;
        SnsMethodCalculate.markEndTimeMs("setOnPostErrorCallback", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        this.G.f159696k = this.f157718z.g();
        this.f157718z.k().f420906g = new nr(this);
        TestTimeForSns testTimeForSns = (TestTimeForSns) this.G.f159698m;
        this.f157683J = testTimeForSns;
        testTimeForSns.setListener(new pr(this));
        ListView listView = this.mUIAction.f157757d;
        float[] fArr = {0.0f};
        float[] fArr2 = {0.0f};
        if ((listView instanceof AdListView) && this.f157718z.g().f160244b.n()) {
            ((AdListView) listView).setOnDispatchTouchListener(new qr(this, fArr, fArr2));
        }
        this.mUIAction.f157757d.setOnTouchListener(new rr(this));
        this.mUIAction.f157757d.post(new sr(this));
        this.mUIAction.f157760g.f(new tr(this));
        this.G.f159697l = (SnsCommentFooter) findViewById(R.id.c76);
        this.f157711w1 = new uy3.b(this, this.G.f159697l);
        this.G.f159697l.post(new ur(this));
        l1 l1Var2 = this.G;
        l1Var2.f159699n = new hy(this.mUIAction.f157757d, l1Var2.f159697l);
        LinearLayout linearLayout = (LinearLayout) this.mUIAction.f157766p.findViewById(R.id.n_q);
        this.A = linearLayout;
        linearLayout.findViewById(R.id.n_m).setOnClickListener(new vr(this));
        this.B = (LinearLayout) this.mUIAction.f157766p.findViewById(R.id.n_r);
        this.G.f159700o = new mh(this);
        p7();
        w7();
        SnsMethodCalculate.markStartTimeMs("initNormalOperate", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (this.f157697m2 == 0) {
            setMMTitle(R.string.jg9);
            SnsMethodCalculate.markEndTimeMs("initNormalOperate", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        } else {
            SnsMethodCalculate.markStartTimeMs("initUserPageMMTitle", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            if (this.V) {
                setMMTitle(R.string.jdk);
            } else {
                String str = this.mUIAction.f157761h;
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) com.tencent.mm.plugin.sns.model.l4.Ta()).n(this.S, true);
                setMMTitle(pw3.x0.v0(d3VarN != null ? d3VarN.l2() : this.mUIAction.f157761h));
            }
            SnsMethodCalculate.markEndTimeMs("initUserPageMMTitle", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            F7(8);
            SnsMethodCalculate.markEndTimeMs("initNormalOperate", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        }
        SnsMethodCalculate.markStartTimeMs("getGpuMaxTextureSize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "getGpuMaxTextureSize %s", Boolean.FALSE);
        SnsMethodCalculate.markEndTimeMs("getGpuMaxTextureSize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        com.tencent.mm.sdk.platformtools.l1.a(true);
        int i17 = com.tencent.mm.sdk.platformtools.u1.f182526a.f182551a;
        if (i17 <= 2048) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1198, 7);
        } else if (i17 <= 4096) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1198, 8);
        } else if (i17 <= 6144) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1198, 9);
        } else if (i17 <= 8192) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1198, 10);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1198, 11);
        }
        SnsMethodCalculate.markStartTimeMs("setupSnsUnreadFloatBtn", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.ncf);
        this.f157716y0 = viewGroup;
        viewGroup.setOnClickListener(new wr(this));
        this.f157716y0.setVisibility(4);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = com.tencent.mm.ui.lk.a(getContext(), 24) + com.tencent.mm.ui.nk.a(getContext()) + com.tencent.mm.ui.nk.h(getContext());
        layoutParams.addRule(14);
        this.f157716y0.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("setupSnsUnreadFloatBtn", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isCallSuperOnSaveInstanceState() {
        SnsMethodCalculate.markStartTimeMs("isCallSuperOnSaveInstanceState", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_media_opt_saveinstance, true) && (com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A());
        SnsMethodCalculate.markEndTimeMs("isCallSuperOnSaveInstanceState", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return z16;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int keyboardState() {
        SnsMethodCalculate.markStartTimeMs("keyboardState", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        uy3.b bVar = this.f157711w1;
        if (bVar == null || !bVar.b()) {
            int iKeyboardState = super.keyboardState();
            SnsMethodCalculate.markEndTimeMs("keyboardState", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return iKeyboardState;
        }
        uy3.b bVar2 = this.f157711w1;
        bVar2.getClass();
        SnsMethodCalculate.markStartTimeMs("getDelegateKeyBoardState", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
        int i16 = bVar2.f376911g;
        SnsMethodCalculate.markEndTimeMs("getDelegateKeyBoardState", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
        SnsMethodCalculate.markEndTimeMs("keyboardState", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return i16;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        com.tencent.mm.plugin.sns.ui.listener.i iVar;
        com.tencent.mm.plugin.sns.ui.listener.c cVar;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "on ActivityResult, requestCode %d, resultCode %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 15) {
            l1 l1Var = this.G;
            if (l1Var != null && (iVar = l1Var.f159709x) != null && (cVar = iVar.f159803k) != null) {
                cVar.q(i16, i17, intent);
                com.tencent.mm.sdk.platformtools.x3.i(new ps(this), 300L);
            }
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        if (i16 == 16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "REQUEST_CODE_FOR_FULLSCREEN", null);
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        if (i16 == 2333) {
            if (intent != null) {
                String stringExtra = intent.getStringExtra("Select_Contact");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                    String[] strArrSplit = stringExtra.split(",");
                    if (strArrSplit.length > 0) {
                        this.G.f159697l.L();
                        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                        String str = strArrSplit[0];
                        ((o53.a) u0Var).getClass();
                        String strC = nt0.x1.c(str);
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
                            this.G.f159697l.o();
                            this.G.f159697l.setText("@" + strC + " ");
                            this.G.f159697l.setCommentAtPrefix("@" + strC + " ");
                            this.G.f159697l.setCommentInfo(new mv5());
                            this.G.f159697l.getCommentInfo().f405204d = strArrSplit[0];
                            this.G.f159697l.setCommentFlag(8);
                        }
                    }
                }
            }
        } else if (i16 == 26) {
            this.G.f159697l.G(i17, intent);
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        super.onActivityResult(i16, i17, intent);
        this.mUIAction.s(i16, i17, intent);
        if (i16 != 11) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        this.f157702p2 = System.currentTimeMillis();
        this.f157715y.a(((uq) this.f157690g2).getType(), this.S, this.U, this.V, this.W);
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (!this.mUIAction.t()) {
            finish();
        }
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        super.onConfigurationChanged(configuration);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onConfigurationChanged", null);
        new ConfigurationChangedEvent().e();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        Point point = new Point();
        point.x = displayMetrics.widthPixels;
        point.y = displayMetrics.heightPixels;
        com.tencent.mm.plugin.sns.model.l4.Md(point);
        com.tencent.mm.plugin.sns.ui.widget.c3.a();
        com.tencent.mm.plugin.sns.ui.widget.c3.f161246e.f();
        com.tencent.mm.plugin.sns.ui.widget.p2.a();
        com.tencent.mm.plugin.sns.ui.widget.p2.f161374d.d();
        xg0.c.f423322b.a();
        pp ppVarG = this.f157718z.g();
        ppVarG.getClass();
        SnsMethodCalculate.markStartTimeMs("cleanAboutConfig", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        ppVarG.f160260r.clear();
        ppVarG.f160261s.clear();
        SnsMethodCalculate.markEndTimeMs("cleanAboutConfig", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        this.f157718z.k().resolvedClear();
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:248:0x0281 A[Catch: Exception -> 0x029e, TryCatch #0 {Exception -> 0x029e, blocks: (B:237:0x0238, B:239:0x023e, B:241:0x0241, B:243:0x0270, B:245:0x0278, B:249:0x0283, B:248:0x0281), top: B:426:0x0238 }] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0ae0  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0b8f  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0b98  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0be9  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0c0a  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0c87  */
    @Override // com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity, com.tencent.mm.kiss.WxPresenterActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity, com.tencent.mm.kiss.WxPresenterActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws IllegalAccessException, Resources.NotFoundException, InstantiationException {
        com.tencent.mm.plugin.sns.model.s7 s7Var;
        com.tencent.mm.plugin.sns.model.s7 s7Var2;
        SnsInfo item;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        this.f157718z.getCount();
        for (int i16 = 0; i16 < this.f157718z.getCount(); i16++) {
            SnsInfo item2 = this.f157718z.getItem(i16);
            if (item2 != null && item2.isAd()) {
                mt3.u1.a(30, i16);
            }
        }
        mt3.u1.a(99, this.f157688e2);
        mt3.u1.a(202, this.f157689f2);
        mt3.u1.a(207, this.f157718z.getCount());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "maxItemIndex:%d count:%d", Integer.valueOf(this.f157689f2), Integer.valueOf(this.f157718z.getCount()));
        com.tencent.mm.sdk.platformtools.r4.H("SnsMMKV").C("SnsMMKVSnsUI", false);
        ArrayList arrayList = a04.b.f98a;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter");
        a04.b.f99b = null;
        Iterator it = a04.b.f98a.iterator();
        while (it.hasNext()) {
            ((IListener) it.next()).dead();
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.item.improve.click.TimelineItemClickEventCenter");
        d04.g gVar = d04.g.f207349a;
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineItemViewPool");
        d04.g.f207350b.clear();
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineItemViewPool");
        hz3.e eVar = hz3.e.f265863a;
        eVar.f(-1L);
        fy3.z zVar = this.f157718z;
        if (zVar != null && (item = zVar.getItem(0)) != null) {
            eVar.f(item.field_snsId);
        }
        this.L = true;
        this.f157713x0.c();
        n04.e0.d().i(this);
        n04.g.a().b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "timeline on destroy", null);
        this.G1.dead();
        this.H1.dead();
        this.I1.dead();
        this.J1.dead();
        this.K1.dead();
        this.M1.dead();
        this.L1.dead();
        this.N1.dead();
        this.O1.dead();
        this.P1.dead();
        this.Q1.dead();
        this.R1.dead();
        this.S1.dead();
        this.U1.dead();
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.model.AdModelManager$Companion");
        mt3.i.f306687d.b();
        mt3.t.f306821d.b();
        mt3.x.f306855d.b();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.model.AdModelManager$Companion");
        cr3.k.f205599h.d();
        l1 l1Var = this.G;
        if (l1Var != null && (s7Var2 = l1Var.f159689d) != null) {
            com.tencent.mm.plugin.sns.statistics.o oVarA = s7Var2.a();
            boolean z16 = this.D1;
            oVarA.getClass();
            SnsMethodCalculate.markStartTimeMs("setHasNewChatMsgWhenExit", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
            oVarA.f155192l = z16 ? 1 : 0;
            SnsMethodCalculate.markEndTimeMs("setHasNewChatMsgWhenExit", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        }
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var.m();
        rg0.j1.i();
        l1 l1Var2 = this.G;
        if (l1Var2 != null && (s7Var = l1Var2.f159689d) != null) {
            com.tencent.mm.plugin.sns.statistics.o oVarA2 = s7Var.a();
            int i17 = l0Var.f155127h;
            oVarA2.getClass();
            SnsMethodCalculate.markStartTimeMs("onTimelineDestroy", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsBrowseInfoHelper", "onTimelineDestroy", null);
            long jCurrentTimeMillis = System.currentTimeMillis() - oVarA2.f155191k1;
            oVarA2.f155162b += jCurrentTimeMillis;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsBrowseInfoHelper", "onTimelineEns passedtime: " + jCurrentTimeMillis + " BrowseTime: " + oVarA2.f155162b + "BackgroundTime: " + oVarA2.M, null);
            SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
            ExecutorService executorServiceRd = com.tencent.mm.plugin.sns.model.l4.rd();
            if (executorServiceRd != null) {
                executorServiceRd.execute(new com.tencent.mm.plugin.sns.statistics.n(oVarA2, i17));
            }
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
            SnsMethodCalculate.markEndTimeMs("onTimelineDestroy", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        }
        tv0.w.d(704);
        l0Var.f155127h = -1;
        AdListView adListView = (AdListView) this.mUIAction.getSnsListView();
        com.tencent.mm.plugin.sns.model.r7 r7Var = this.Q;
        r7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("clean", "com.tencent.mm.plugin.sns.model.TimelineAREvent");
        ((LinkedList) r7Var.f154895d).clear();
        SnsMethodCalculate.markEndTimeMs("clean", "com.tencent.mm.plugin.sns.model.TimelineAREvent");
        ex3.d dVarSb = com.tencent.mm.plugin.sns.model.l4.sb();
        dVarSb.getClass();
        SnsMethodCalculate.markStartTimeMs("clean", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
        dVarSb.getClass();
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
        HashSet hashSet = dVarSb.f224491e;
        if (hashSet != null) {
            Iterator it5 = hashSet.iterator();
            while (it5.hasNext()) {
                Long l16 = (Long) it5.next();
                com.tencent.mm.plugin.sns.model.q2 q2Var = new com.tencent.mm.plugin.sns.model.q2(l16.longValue(), 0, 0, (String) null);
                rg0.j1.i();
                rg0.j1.n().f345592b.g(q2Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnSABTestMgr", "report id " + l16, null);
            }
        }
        HashMap map = dVarSb.f224492f;
        if (map != null) {
            Iterator it6 = map.values().iterator();
            if (it6.hasNext()) {
                s.e.a(it6.next());
                SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
                throw null;
            }
            map.clear();
        }
        SnsMethodCalculate.markStartTimeMs("listToFile", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
        SnsMethodCalculate.markEndTimeMs("listToFile", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
        SnsMethodCalculate.markEndTimeMs("clean", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
        mt3.i1 i1VarLc = com.tencent.mm.plugin.sns.model.l4.lc();
        i1VarLc.getClass();
        SnsMethodCalculate.markStartTimeMs("trigerSave", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        com.tencent.mm.plugin.sns.model.l4.rd().execute(new mt3.h1(i1VarLc));
        SnsMethodCalculate.markEndTimeMs("trigerSave", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        adListView.getClass();
        SnsMethodCalculate.markStartTimeMs("removeStatistic", "com.tencent.mm.plugin.sns.ui.AdListView");
        ((mt3.a1) adListView.f156459d).g();
        adListView.f156459d = null;
        SnsMethodCalculate.markEndTimeMs("removeStatistic", "com.tencent.mm.plugin.sns.ui.AdListView");
        SnsMethodCalculate.markStartTimeMs("removeTimelineStat", "com.tencent.mm.plugin.sns.ui.AdListView");
        com.tencent.mm.plugin.sns.model.w7 w7Var = (com.tencent.mm.plugin.sns.model.w7) adListView.f156460e;
        w7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("reportAll", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
        ((rd5.t0) rd5.t0.f344539d).p(new com.tencent.mm.plugin.sns.model.t7(w7Var));
        SnsMethodCalculate.markEndTimeMs("reportAll", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
        adListView.f156460e = null;
        SnsMethodCalculate.markEndTimeMs("removeTimelineStat", "com.tencent.mm.plugin.sns.ui.AdListView");
        List list = com.tencent.mm.plugin.sns.model.c3.f154326h;
        SnsMethodCalculate.markStartTimeMs("listToFile", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        if (com.tencent.mm.plugin.sns.model.c3.f154327i == null) {
            SnsMethodCalculate.markEndTimeMs("listToFile", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        } else {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.i();
            sb6.append(rg0.j1.u().h());
            sb6.append("ad_1100007");
            String string = sb6.toString();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "listToFile to list  " + string, null);
            try {
                byte[] byteArray = com.tencent.mm.plugin.sns.model.c3.f154327i.toByteArray();
                com.tencent.mm.vfs.w6.T(string, byteArray, 0, byteArray.length);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "listTofile " + (System.currentTimeMillis() - jCurrentTimeMillis2) + " igNoreAbTestId " + com.tencent.mm.plugin.sns.model.c3.f154327i.f284524d.size(), null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneNewSyncAlbum", e16, "listToFile failed: " + string, new Object[0]);
            }
            SnsMethodCalculate.markEndTimeMs("listToFile", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        }
        if (!com.tencent.mm.plugin.sns.model.l4.Fd()) {
            this.f157686c2.removeCallbacks(this.A1);
        }
        rg0.j1.i();
        if (rg0.j1.b().m()) {
            rg0.j1.i();
            rg0.j1.n().f345592b.s(213, this);
            rg0.j1.i();
            rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.pay.i1.CTRL_INDEX, this);
            rg0.j1.i();
            rg0.j1.n().f345592b.s(218, this);
            rg0.j1.i();
            rg0.j1.n().f345592b.s(211, this);
            rg0.j1.i();
            rg0.j1.n().f345592b.s(683, this);
            rg0.j1.i();
            rg0.j1.u().d().w(327776, Integer.valueOf(this.K));
            rg0.j1.i();
            rg0.j1.u().d().w(589825, Boolean.FALSE);
        }
        yt3.p pVar = yt3.p.f439563a;
        di5.a aVar = this.V1;
        SnsMethodCalculate.markStartTimeMs("unRegisterOnAdPullListener", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        List list2 = yt3.p.f439567e;
        synchronized (list2) {
            try {
                kotlin.jvm.internal.m0.a(list2).remove(aVar);
                com.tencent.mm.sdk.platformtools.m2.j("AdPullRequestHelper", "unRegisterOnAdPullListener called adPullFunctions.size = " + ((ArrayList) list2).size() + ' ', null);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("unRegisterOnAdPullListener", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("unRegisterOnAdPullListener", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        l1 l1Var3 = this.G;
        if (l1Var3 != null) {
            l1Var3.c();
        }
        com.tencent.mm.plugin.sns.model.l4.sd().removeCallbacks(this.f157687d2);
        com.tencent.mm.plugin.sns.model.b7 b7VarNc = com.tencent.mm.plugin.sns.model.l4.Nc();
        b7VarNc.getClass();
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        if (b7VarNc.C != null) {
            b7VarNc.e();
        }
        SnsMethodCalculate.markStartTimeMs("flushUnreadTipFaultWriteCache", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        if (b7VarNc.f154294b) {
            try {
                jx3.t tVar = b7VarNc.f154313u;
                tVar.f284562f = b7VarNc.f154318z;
                com.tencent.mm.vfs.w6.S(b7VarNc.f154293a, tVar.toByteArray());
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsUnreadTipManager", "flushUnreadTipFaultWriteCache error:%s", e17.getMessage());
            }
        }
        SnsMethodCalculate.markEndTimeMs("flushUnreadTipFaultWriteCache", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        b7VarNc.f154313u.f284560d.clear();
        b7VarNc.f154314v = null;
        b7VarNc.f154315w = null;
        b7VarNc.f154316x = 0L;
        b7VarNc.f154308p = 0L;
        ((HashMap) b7VarNc.f154304l).clear();
        com.tencent.mm.plugin.sns.model.b7.f154292J = null;
        b7VarNc.f154305m = 0L;
        b7VarNc.f154310r = false;
        b7VarNc.C = null;
        b7VarNc.D = null;
        b7VarNc.f154309q = 2;
        b7VarNc.E = 0;
        b7VarNc.B = 0L;
        b7VarNc.f154318z = 0L;
        b7VarNc.F = 0L;
        synchronized (b7VarNc.f154306n) {
            try {
                ((ArrayList) b7VarNc.f154306n).clear();
            } catch (Throwable th7) {
                SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                throw th7;
            }
        }
        com.tencent.mm.plugin.sns.model.t6 t6Var = b7VarNc.G;
        t6Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.model.SnsUnreadPreloader");
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.model.SnsUnreadPreloader");
        ((ArrayList) t6Var.f154931d).clear();
        t6Var.f154932e = null;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.model.SnsUnreadPreloader");
        rg0.j1.n().f345592b.s(211, t6Var);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.model.SnsUnreadPreloader");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        com.tencent.mm.plugin.sns.model.k6 k6VarYc = com.tencent.mm.plugin.sns.model.l4.yc();
        k6VarYc.getClass();
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsRetryEditTipManager", "destroy", null);
        com.tencent.mm.sdk.platformtools.x3.l(k6VarYc.f154604e);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        if (this.f157718z != null) {
            int firstVisiblePosition = this.mUIAction.f157757d.getFirstVisiblePosition();
            int i18 = 0;
            for (int i19 = 0; i19 < this.mUIAction.f157757d.getCount(); i19++) {
                View childAt = this.mUIAction.f157757d.getChildAt(i19);
                if (childAt != null && this.mUIAction.f157757d.getPositionForView(childAt) == firstVisiblePosition) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    i18 = iArr[1];
                }
            }
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.aax);
            if (!com.tencent.mm.plugin.sns.model.l4.Fd()) {
                c14.c cVar = this.f157712x;
                cVar.getClass();
                SnsMethodCalculate.markStartTimeMs("getSnsServer", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
                com.tencent.mm.plugin.sns.model.d6 d6Var = cVar.f19045v;
                SnsMethodCalculate.markEndTimeMs("getSnsServer", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
                if (d6Var != null && this.f157697m2 == 0) {
                    e8 e8VarCb = com.tencent.mm.plugin.sns.model.l4.cb();
                    e8VarCb.getClass();
                    SnsMethodCalculate.markStartTimeMs("containsUnfold", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
                    boolean z17 = e8VarCb.f158468m.size() > 0;
                    SnsMethodCalculate.markEndTimeMs("containsUnfold", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
                    if (!z17) {
                        e8 e8VarCb2 = com.tencent.mm.plugin.sns.model.l4.cb();
                        String strQ = this.f157718z.k().q();
                        hy3.a aVar2 = (hy3.a) this.f157718z.k();
                        aVar2.getClass();
                        SnsMethodCalculate.markStartTimeMs("getRespMinSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
                        String str = aVar2.f265699t;
                        SnsMethodCalculate.markEndTimeMs("getRespMinSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
                        c14.c cVar2 = this.f157712x;
                        cVar2.getClass();
                        SnsMethodCalculate.markStartTimeMs("getSnsServer", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
                        com.tencent.mm.plugin.sns.model.d6 d6Var2 = cVar2.f19045v;
                        SnsMethodCalculate.markEndTimeMs("getSnsServer", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
                        d6Var2.getClass();
                        SnsMethodCalculate.markStartTimeMs("getTimeLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                        long j16 = d6Var2.f154369i;
                        SnsMethodCalculate.markEndTimeMs("getTimeLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                        int i26 = i18 - dimensionPixelSize;
                        hy3.a aVar3 = (hy3.a) this.f157718z.k();
                        aVar3.getClass();
                        SnsMethodCalculate.markStartTimeMs("getUnreadBottomSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
                        String str2 = aVar3.f265700u;
                        SnsMethodCalculate.markEndTimeMs("getUnreadBottomSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
                        hy3.a aVar4 = (hy3.a) this.f157718z.k();
                        aVar4.getClass();
                        SnsMethodCalculate.markStartTimeMs("getUnreadTopSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
                        String str3 = aVar4.f265701v;
                        SnsMethodCalculate.markEndTimeMs("getUnreadTopSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
                        c14.c cVar3 = this.f157712x;
                        cVar3.getClass();
                        SnsMethodCalculate.markStartTimeMs("getSnsServer", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
                        com.tencent.mm.plugin.sns.model.d6 d6Var3 = cVar3.f19045v;
                        SnsMethodCalculate.markEndTimeMs("getSnsServer", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
                        d6Var3.getClass();
                        SnsMethodCalculate.markStartTimeMs("getTimeFirstId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                        long j17 = d6Var3.f154370m;
                        SnsMethodCalculate.markEndTimeMs("getTimeFirstId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                        String strR = this.f157718z.k().r();
                        boolean zP = this.mUIAction.p();
                        e8VarCb2.getClass();
                        SnsMethodCalculate.markStartTimeMs("pauseEvent", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
                        boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        e8VarCb2.f158456a = jElapsedRealtime;
                        e8VarCb2.f158457b = strQ;
                        e8VarCb2.f158458c = str;
                        e8VarCb2.f158464i = j16;
                        e8VarCb2.f158462g = firstVisiblePosition;
                        e8VarCb2.f158463h = i26;
                        e8VarCb2.f158461f = strR;
                        e8VarCb2.f158459d = str2;
                        e8VarCb2.f158460e = str3;
                        e8VarCb2.f158465j = j17;
                        e8VarCb2.f158466k = zP;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResumeSnsControl", "lastSnsTime %s limitSeq %s respMinSeq %s timeLastId %s position %s topy %s, unreadBottomSeq:%s, unreadTopSeq:%s, timeFirstId:%s, upLimitSeq:%s, isPullDownMode:%s", Long.valueOf(jElapsedRealtime), strQ, str, Long.valueOf(j16), Integer.valueOf(firstVisiblePosition), Integer.valueOf(e8VarCb2.f158463h), str2, str3, Long.valueOf(j17), strR, Boolean.valueOf(zP));
                        SnsMethodCalculate.markEndTimeMs("pauseEvent", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
                    }
                }
            }
            this.f157718z.g().b();
            pp ppVarG = this.f157718z.g();
            ppVarG.getClass();
            SnsMethodCalculate.markStartTimeMs("releaseClickable", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            q1 q1Var = ppVarG.f160264v;
            if (q1Var != null) {
                SnsMethodCalculate.markStartTimeMs("releaseCallBack", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
                q1Var.f160310a = null;
                SnsMethodCalculate.markEndTimeMs("releaseCallBack", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
            }
            SnsMethodCalculate.markEndTimeMs("releaseClickable", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            this.f157718z.g().getClass();
            SnsMethodCalculate.markStartTimeMs("clearDownloadCallBack", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            SnsMethodCalculate.markEndTimeMs("clearDownloadCallBack", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            pp ppVarG2 = this.f157718z.g();
            ppVarG2.getClass();
            SnsMethodCalculate.markStartTimeMs("removeLikedCallback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            ppVarG2.f160262t.clear();
            SnsMethodCalculate.markEndTimeMs("removeLikedCallback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            this.f157718z.g().a();
        }
        Map map2 = ws.f161476a;
        synchronized (ws.class) {
            SnsMethodCalculate.markStartTimeMs("clean", "com.tencent.mm.plugin.sns.ui.SnsTimeUtil");
            ws.f161477b.clear();
            ws.f161478c.clear();
            SnsMethodCalculate.markEndTimeMs("clean", "com.tencent.mm.plugin.sns.ui.SnsTimeUtil");
        }
        this.B1.dead();
        rg0.j1.i();
        if (rg0.j1.b().m()) {
            com.tencent.mm.plugin.sns.model.i1 i1VarNa = com.tencent.mm.plugin.sns.model.l4.Na();
            i1VarNa.getClass();
            SnsMethodCalculate.markStartTimeMs("cleanShowPlay", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            i1VarNa.f154492j.clear();
            SnsMethodCalculate.markEndTimeMs("cleanShowPlay", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        }
        this.f157718z.k().removeVendingDataChangedCallback(this.C1);
        this.C1 = null;
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.T(this.f157718z.getCount());
        this.f157718z = null;
        this.G = null;
        SnsMethodCalculate.markStartTimeMs("reportBigPicClick", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        com.tencent.mm.plugin.sns.model.l4.xd().post(new fy3.e0());
        SnsMethodCalculate.markEndTimeMs("reportBigPicClick", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        Set set = com.tencent.mm.plugin.sns.abtest.g.f152816a;
        SnsMethodCalculate.markStartTimeMs("endABTestWhenExitTimeline", "com.tencent.mm.plugin.sns.abtest.SellerABTestManager");
        com.tencent.mm.plugin.sns.abtest.g.f152817b.dead();
        ((HashSet) com.tencent.mm.plugin.sns.abtest.g.f152816a).clear();
        SnsMethodCalculate.markEndTimeMs("endABTestWhenExitTimeline", "com.tencent.mm.plugin.sns.abtest.SellerABTestManager");
        ex3.d dVarSb2 = com.tencent.mm.plugin.sns.model.l4.sb();
        dVarSb2.getClass();
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
        rg0.j1.i();
        rg0.j1.n().f345592b.s(291, dVarSb2);
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.newabtest.SnSABTestMgr");
        IListener iListener = com.tencent.mm.plugin.sns.abtest.a.f152811b;
        SnsMethodCalculate.markStartTimeMs("clean", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
        com.tencent.mm.plugin.sns.abtest.a.f152810a = 0L;
        IListener iListener2 = com.tencent.mm.plugin.sns.abtest.a.f152811b;
        com.tencent.mm.plugin.sns.abtest.a.f152811b.dead();
        com.tencent.mm.plugin.sns.abtest.a.f152812c.dead();
        SnsMethodCalculate.markEndTimeMs("clean", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
        this.mUIAction.v();
        super.onDestroy();
        xg0.c.f423322b.a();
        gy3.f fVar = this.f157715y;
        fVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onRelease", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
        fVar.f257054a.getClass();
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineNetworkManager");
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineNetworkManager");
        fVar.f257055b = null;
        fVar.f257057d = false;
        SnsMethodCalculate.markEndTimeMs("onRelease", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
        mt3.m1 m1Var = mt3.m1.f306743c;
        m1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("cleanCache", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
        m1Var.f306744a.clear();
        boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimelineAdResourceMgr", "clean cache", new com.tencent.mm.sdk.platformtools.c4());
        try {
            if (m1Var.a()) {
                m1Var.f306745b.c(-1);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("cleanCache", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
        com.tencent.mm.plugin.sns.model.m0 m0VarZb = com.tencent.mm.plugin.sns.model.l4.Zb();
        m0VarZb.getClass();
        SnsMethodCalculate.markStartTimeMs("clearReporter", "com.tencent.mm.plugin.sns.model.DownloadManager");
        ConcurrentHashMap concurrentHashMap = m0VarZb.f154697r;
        if (!concurrentHashMap.isEmpty()) {
            concurrentHashMap.clear();
        }
        SnsMethodCalculate.markEndTimeMs("clearReporter", "com.tencent.mm.plugin.sns.model.DownloadManager");
        com.tencent.mm.plugin.sns.model.m0 m0VarZb2 = com.tencent.mm.plugin.sns.model.l4.Zb();
        m0VarZb2.getClass();
        SnsMethodCalculate.markStartTimeMs("clearMediaList", "com.tencent.mm.plugin.sns.model.DownloadManager");
        CopyOnWriteArrayList copyOnWriteArrayList = m0VarZb2.f154698s;
        if (!copyOnWriteArrayList.isEmpty()) {
            copyOnWriteArrayList.clear();
        }
        SnsMethodCalculate.markEndTimeMs("clearMediaList", "com.tencent.mm.plugin.sns.model.DownloadManager");
        com.tencent.mm.plugin.sns.model.l4.Nc().f154311s = false;
        com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var2.getClass();
        SnsMethodCalculate.markStartTimeMs("clearRptCache", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        ((HashMap) l0Var2.f155138p).clear();
        ((HashMap) l0Var2.f155139q).clear();
        SnsMethodCalculate.markEndTimeMs("clearRptCache", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (l0Var2.G().f58378k > 0) {
            SnsMethodCalculate.markStartTimeMs("reportExposeReEditStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            TimelineTrashReEditStruct timelineTrashReEditStruct = l0Var2.N;
            timelineTrashReEditStruct.f58371d = 1L;
            timelineTrashReEditStruct.k();
            l0Var2.N = new TimelineTrashReEditStruct();
            SnsMethodCalculate.markEndTimeMs("reportExposeReEditStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        }
        com.tencent.mm.plugin.sns.storage.a1 a1Var = com.tencent.mm.plugin.sns.storage.a1.f156194a;
        SnsMethodCalculate.markStartTimeMs("clearTask", "com.tencent.mm.plugin.sns.storage.FinderSnsLiveStatusSyncSaver");
        a1Var.a().removeMessages(1);
        SnsMethodCalculate.markEndTimeMs("clearTask", "com.tencent.mm.plugin.sns.storage.FinderSnsLiveStatusSyncSaver");
        com.tencent.mm.feature.finder.live.v4 v4Var = (com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class));
        v4Var.getClass();
        ah0.v.V(new com.tencent.mm.feature.finder.live.b2(v4Var, 3));
        lp1.f fVar2 = lp1.g.f299044a;
        lp1.b[] bVarArr = lp1.b.f299031d;
        fVar2.c("MomentsTogetherTailActionTimeline", MomentsTogetherTailActionStruct.class.getCanonicalName(), true);
        com.tencent.mm.plugin.sns.ui.widget.c3.a();
        com.tencent.mm.plugin.sns.ui.widget.c3.f161246e.h(null);
        com.tencent.mm.plugin.sns.ui.widget.p2.a();
        com.tencent.mm.plugin.sns.ui.widget.p2.f161374d.e(null);
        if (pg.a.g(iw1.d0.clicfg_sns_destory_recycle_bitmap_v2, true)) {
            com.tencent.mm.memory.c.f64948e.c();
        }
        c74.f fVar3 = c74.f.f20241a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPredictDataReport", "clear", null);
        c74.f.f20242b.clear();
        xw3.o oVar = xw3.o.f428008a;
        if (oVar.a() && oVar.c() == 1) {
            xw3.m mVar = xw3.m.f427995a;
            SnsMethodCalculate.markStartTimeMs("stopKaraPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsKaraOptionConfig", "stopKaraPredict", null);
            xw3.m.f428004j = false;
            SnsMethodCalculate.markEndTimeMs("stopKaraPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        }
        fw3.d.f233933a.b();
        uu3.z3.c().b();
        ((v80.u1) ((w80.z1) bv4.n0.c(w80.z1.class))).getClass();
        gc5.r0.f237424h.e();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onDrag() {
        SnsMethodCalculate.markStartTimeMs("onDrag", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        super.onDrag();
        SnsMethodCalculate.markEndTimeMs("onDrag", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onKeyboardStateChanged() {
        l1 l1Var;
        SnsCommentFooter snsCommentFooter;
        SnsMethodCalculate.markStartTimeMs("onKeyboardStateChanged", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        super.onKeyboardStateChanged();
        com.tencent.mm.sdk.platformtools.x3.h(new xr(this));
        if (keyboardState() == 2) {
            l1 l1Var2 = this.G;
            if (l1Var2 != null && (snsCommentFooter = l1Var2.f159697l) != null && !snsCommentFooter.u()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onKeyBoardStateChange find", null);
            }
        } else if (keyboardState() == 1 && (l1Var = this.G) != null) {
            SnsMethodCalculate.markStartTimeMs("onKeyBoardUp", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            if (l1Var.f159690e) {
                l1Var.f159690e = false;
                l1Var.f159699n.e();
            }
            SnsMethodCalculate.markEndTimeMs("onKeyBoardUp", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        }
        SnsMethodCalculate.markEndTimeMs("onKeyboardStateChanged", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onNewIntent", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        super.onNewIntent(intent);
        Bundle bundleExtra = intent.getBundleExtra("key_finder_bundle_info");
        if (bundleExtra != null) {
            Intent intent2 = new Intent();
            String string = bundleExtra.getString("key_context_id");
            long j16 = bundleExtra.getLong("key_finder_post_local_id");
            ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Db(intent);
            intent2.putExtra("key_finder_post_local_id", j16);
            intent2.putExtra("KEY_POST_DIRECTLY_FROM_SNS", true);
            intent2.putExtra("key_finder_sns_post_within_30s", bundleExtra.getBoolean("key_finder_sns_post_within_30s", false));
            if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                intent2.putExtra("key_context_id", string);
            }
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1.f11528a.y(getContext(), intent2);
            finish();
        }
        SnsMethodCalculate.markEndTimeMs("onNewIntent", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity, com.tencent.mm.kiss.WxPresenterActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        ri.m mVar;
        com.tencent.mm.plugin.sns.model.s7 s7Var;
        mt3.a1 a1Var;
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (this.f157689f2 == 0) {
            int lastVisiblePosition = this.mUIAction.f157757d.getLastVisiblePosition();
            this.f157688e2 = lastVisiblePosition;
            this.f157689f2 = lastVisiblePosition;
        }
        this.C.clearAnimation();
        WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcSNSScrollEnable(), this.R);
        this.R = 0;
        List list = com.tencent.mm.plugin.sns.model.c3.f154326h;
        SnsMethodCalculate.markStartTimeMs("removeNotifyListener", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        ((LinkedList) com.tencent.mm.plugin.sns.model.c3.f154326h).remove(this);
        SnsMethodCalculate.markEndTimeMs("removeNotifyListener", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        com.tencent.mm.plugin.sns.model.l4.Na().V(null);
        fy3.z zVar = this.f157718z;
        if (zVar != null) {
            zVar.g().u();
        }
        l1 l1Var = this.G;
        if (l1Var != null && (a1Var = l1Var.f159688c) != null) {
            a1Var.r();
        }
        l1 l1Var2 = this.G;
        if (l1Var2 != null && (s7Var = l1Var2.f159689d) != null) {
            s7Var.a().q(false);
        }
        this.mUIAction.z();
        super.onPause();
        uy3.b bVar = this.f157711w1;
        if (bVar != null) {
            bVar.a();
        }
        pp2.b8 b8Var = (pp2.b8) bv4.n0.c(pp2.b8.class);
        if (b8Var != null) {
            ((com.tencent.mm.plugin.finder.service.l3) b8Var).Fa();
        }
        n04.e0.d().j();
        n04.g.a().c();
        this.F1.dead();
        this.E1.dead();
        this.T1.dead();
        if (pg.d.c() && pg.d.d().a(ki.b.class) != null && (mVar = ((ki.b) pg.d.d().a(ki.b.class)).f289571n) != null) {
            this.f157694k2 = Math.max(0L, ((int) mVar.f346064e) - this.f157694k2);
        }
        this.f157696l2 = com.tencent.mm.sdk.platformtools.x8.i1() > this.f157696l2 ? com.tencent.mm.sdk.platformtools.x8.i1() - this.f157696l2 : 1L;
        WXHardCoderJNI.getInstance().reportFPS(701, WXHardCoderJNI.getInstance().getHcSNSScrollAction(), 1, this.f157694k2, this.f157696l2);
        this.f157694k2 = 0L;
        this.f157696l2 = 0L;
        if (((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).aa() != null) {
            ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).aa().d(101, false, false);
        }
        SnsTimelineUIStatusEvent snsTimelineUIStatusEvent = new SnsTimelineUIStatusEvent();
        snsTimelineUIStatusEvent.f52185g.f214785a = Boolean.FALSE;
        snsTimelineUIStatusEvent.b(Looper.getMainLooper());
        gx3.r0 r0Var = gx3.r0.f256900a;
        SnsMethodCalculate.markStartTimeMs("reportAll", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        ah0.v.N("MicroMsg.Image.SnsImageLoadReporter", gx3.i0.f256854d);
        SnsMethodCalculate.markEndTimeMs("reportAll", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        SnsMethodCalculate.markStartTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            SnsMethodCalculate.markEndTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 == 18) {
            if (iArr[0] == 0) {
                SnsMethodCalculate.markStartTimeMs("doCpatureMMSight", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                r7(this, Boolean.TRUE);
                SnsMethodCalculate.markEndTimeMs("doCpatureMMSight", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            } else {
                int i17 = "android.permission.CAMERA".equals(strArr[0]) ? R.string.hh8 : R.string.hhn;
                if (iArr[0] != 0) {
                    tw4.e1.B(this, getString(i17), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new qs(this), new rs(this));
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity, com.tencent.mm.kiss.WxPresenterActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws Resources.NotFoundException {
        SnsInfo item;
        com.tencent.mm.plugin.sns.model.s7 s7Var;
        mt3.a1 a1Var;
        ri.m mVar;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        gx3.r0 r0Var = gx3.r0.f256900a;
        SnsMethodCalculate.markStartTimeMs("startSession", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        ah0.v.N("SnsImageLoadReporter", gx3.q0.f256897d);
        SnsMethodCalculate.markEndTimeMs("startSession", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        com.tencent.mm.plugin.sns.model.b7 b7VarNc = com.tencent.mm.plugin.sns.model.l4.Nc();
        b7VarNc.getClass();
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        b7VarNc.f154309q = 2;
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        yk ykVar = this.f157713x0;
        ykVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        ykVar.f161746b = ykVar.b();
        SnsMethodCalculate.markEndTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        this.f157696l2 = com.tencent.mm.sdk.platformtools.x8.i1();
        if (pg.d.c() && pg.d.d().a(ki.b.class) != null && (mVar = ((ki.b) pg.d.d().a(ki.b.class)).f289571n) != null) {
            this.f157694k2 = (int) mVar.f346064e;
        }
        this.mUIAction.A();
        super.onResume();
        uy3.b bVar = this.f157711w1;
        if (bVar != null) {
            bVar.c();
        }
        pp2.b8 b8Var = (pp2.b8) bv4.n0.c(pp2.b8.class);
        if (b8Var != null && ((com.tencent.mm.plugin.finder.service.l3) b8Var).da(this)) {
            SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        boolean zA = z04.b.f440987a.a(ykVar);
        this.Z = zA;
        z7(zA);
        com.tencent.mm.sdk.platformtools.x8.i1();
        SnsMethodCalculate.markStartTimeMs("reportFristIn", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (this.f157693j2) {
            this.f157693j2 = false;
            int count = this.f157718z.getCount();
            if (getIntent().getIntExtra("sns_enter_scene", -1) == 1) {
                Intent intent = getIntent();
                int i16 = tv0.w.f367137l;
                byte[] byteArrayExtra = intent.getByteArrayExtra("enter_log");
                if ((byteArrayExtra == null ? null : tv0.w.b(byteArrayExtra)) != null && count > 0 && (item = this.f157718z.getItem(0)) != null) {
                    pw3.x0.t0(item.field_snsId);
                }
            }
            SnsMethodCalculate.markEndTimeMs("reportFristIn", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        } else {
            SnsMethodCalculate.markEndTimeMs("reportFristIn", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        }
        SnsMethodCalculate.markStartTimeMs("initScreenSize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (this.f157692i2 != 0) {
            SnsMethodCalculate.markEndTimeMs("initScreenSize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        } else {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            this.f157692i2 = displayMetrics.widthPixels;
            com.tencent.mm.plugin.sns.statistics.c cVar = this.M;
            cVar.getClass();
            SnsMethodCalculate.markStartTimeMs("setScreen", "com.tencent.mm.plugin.sns.statistics.CaptureSnsHelper");
            cVar.getClass();
            cVar.getClass();
            SnsMethodCalculate.markEndTimeMs("setScreen", "com.tencent.mm.plugin.sns.statistics.CaptureSnsHelper");
            SnsMethodCalculate.markEndTimeMs("initScreenSize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        }
        if (com.tencent.mm.plugin.sns.model.l4.Fd()) {
            finish();
        }
        com.tencent.mm.plugin.sns.model.l4.Na().V(this.f157718z.g());
        K6().f(c14.i.class);
        List list = com.tencent.mm.plugin.sns.model.c3.f154326h;
        SnsMethodCalculate.markStartTimeMs("addNotifyListener", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        LinkedList linkedList = (LinkedList) com.tencent.mm.plugin.sns.model.c3.f154326h;
        if (!linkedList.contains(this)) {
            linkedList.add(this);
        }
        SnsMethodCalculate.markEndTimeMs("addNotifyListener", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        if (this.E) {
            this.C.post(new jr(this));
        } else {
            ss ssVar = this.I;
            ssVar.getClass();
            SnsMethodCalculate.markStartTimeMs("hide", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            SnsTimeLineUI snsTimeLineUI = ssVar.A;
            if (V6(snsTimeLineUI).getVisibility() != 0) {
                SnsMethodCalculate.markEndTimeMs("hide", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            } else {
                ssVar.a();
                AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) V6(snsTimeLineUI).getLayoutParams();
                layoutParams.y = (int) ssVar.f160606g;
                V6(snsTimeLineUI).setLayoutParams(layoutParams);
                V6(snsTimeLineUI).invalidate();
                SnsMethodCalculate.markEndTimeMs("hide", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            }
        }
        l1 l1Var = this.G;
        if (l1Var != null && (a1Var = l1Var.f159688c) != null) {
            a1Var.t();
        }
        fy3.z zVar = this.f157718z;
        if (zVar != null) {
            zVar.g().v();
        }
        l1 l1Var2 = this.G;
        if (l1Var2 != null && (s7Var = l1Var2.f159689d) != null) {
            s7Var.a().q(true);
            this.G.f159689d.a().o(false);
            this.G.f159689d.a().p(false);
            this.G.f159689d.a().m(false);
            this.G.f159689d.a().h(false);
            com.tencent.mm.plugin.sns.statistics.o oVarA = this.G.f159689d.a();
            oVarA.getClass();
            SnsMethodCalculate.markStartTimeMs("handleExitClickFeed", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
            oVarA.g(false);
            oVarA.i(false);
            oVarA.j(false);
            oVarA.d(false);
            oVarA.k(false);
            oVarA.d(false);
            oVarA.f(false);
            oVarA.l(false);
            oVarA.d(false);
            oVarA.c(false);
            oVarA.s(false);
            oVarA.e(false);
            oVarA.n(false);
            SnsMethodCalculate.markEndTimeMs("handleExitClickFeed", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        }
        com.tencent.mm.plugin.sns.model.i1 i1VarNa = com.tencent.mm.plugin.sns.model.l4.Na();
        i1VarNa.getClass();
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        i1VarNa.f154496n = 0L;
        i1VarNa.f154497o = 0L;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        this.F1.alive();
        this.E1.alive();
        this.T1.alive();
        SnsTimelineUIStatusEvent snsTimelineUIStatusEvent = new SnsTimelineUIStatusEvent();
        snsTimelineUIStatusEvent.f52185g.f214785a = Boolean.TRUE;
        snsTimelineUIStatusEvent.b(Looper.getMainLooper());
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "uionSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " type = " + n1Var.getType(), null);
        if (n1Var.getType() == 218) {
            com.tencent.mm.plugin.sns.model.q2 q2Var = (com.tencent.mm.plugin.sns.model.q2) n1Var;
            if ((q2Var.O() == 1 || q2Var.O() == 6 || q2Var.O() == 4) && (r3Var = this.G.f159710y) != null) {
                r3Var.dismiss();
            }
            if (q2Var.O() == 11) {
                this.mUIAction.getClass();
            }
        }
        fy3.z zVar = this.f157718z;
        if (zVar != null) {
            zVar.a2("");
        }
        if (n1Var.getType() == 211) {
            if (((com.tencent.mm.plugin.sns.model.h3) n1Var).F()) {
                tv0.w.d(727);
                this.f157718z.getCount();
            } else {
                tv0.w.d(728);
                this.f157718z.getCount();
            }
            ss ssVar = this.I;
            if (ssVar != null) {
                this.E = false;
                ssVar.b();
            }
        }
        C7(i16, i17, str, n1Var, this);
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        pp2.b8 b8Var = (pp2.b8) bv4.n0.c(pp2.b8.class);
        if (b8Var != null) {
            ((com.tencent.mm.plugin.finder.service.l3) b8Var).Ia();
        }
        super.onStart();
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        super.onStop();
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        super.onWindowFocusChanged(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "hasFocus = " + z16, null);
        uy3.b bVar = this.f157711w1;
        if (bVar != null && z16) {
            bVar.c();
        }
        SnsMethodCalculate.markEndTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public final void p7() {
        l1 l1Var;
        SnsCommentFooter snsCommentFooter;
        l1 l1Var2;
        SnsCommentFooter snsCommentFooter2;
        SnsMethodCalculate.markStartTimeMs("addOpotionMenu", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (this.f157697m2 == 1) {
            if (this.V) {
                addIconOptionMenu(0, getString(R.string.jcp), R.raw.actionbar_list_icon, new er(this));
            } else {
                enableOptionMenu(false);
            }
            SnsMethodCalculate.markEndTimeMs("addOpotionMenu", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return;
        }
        addIconOptionMenu(0, R.string.j5r, R.raw.icons_filled_camera, new fr(this), new gr(this));
        boolean booleanExtra = getIntent().getBooleanExtra("sns_timeline_NeedShowPushlistDialog", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("sns_timeline_NeedShowPulistText", false);
        if (booleanExtra && (l1Var2 = this.G) != null && (snsCommentFooter2 = l1Var2.f159697l) != null) {
            snsCommentFooter2.postDelayed(new hr(this), 150L);
        }
        if (booleanExtra2 && (l1Var = this.G) != null && (snsCommentFooter = l1Var.f159697l) != null) {
            snsCommentFooter.postDelayed(new ir(this), 200L);
        }
        SnsMethodCalculate.markEndTimeMs("addOpotionMenu", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public final boolean q7(n04.d dVar) {
        SnsMethodCalculate.markStartTimeMs("checkItemVisible", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        Rect displayRect = dVar.getDisplayRect();
        if (displayRect == null) {
            SnsMethodCalculate.markEndTimeMs("checkItemVisible", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            return false;
        }
        int iL = this.mActionBar.l() + com.tencent.mm.ui.oj.q(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "lxl checkItemVisible actionbar height:%s, total height:%s, screenHeight:%s, top:%s, bottom:%s", Integer.valueOf(this.mActionBar.l()), Integer.valueOf(iL), Integer.valueOf(getResources().getDisplayMetrics().heightPixels), Integer.valueOf(displayRect.top), Integer.valueOf(displayRect.bottom));
        int i16 = displayRect.bottom;
        if (i16 > iL && i16 > iL + ((i16 - displayRect.top) / 2)) {
            int i17 = getResources().getDisplayMetrics().heightPixels;
            int i18 = displayRect.top;
            if (i17 - i18 > (displayRect.bottom - i18) / 2) {
                SnsMethodCalculate.markEndTimeMs("checkItemVisible", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkItemVisible", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return false;
    }

    public final int s7() {
        SnsMethodCalculate.markStartTimeMs("getExposeMaxCountByFinderStatus", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        int i16 = this.f157706s1;
        int i17 = i16 == 0 ? this.f157701p1 : i16 == 1 ? this.f157703q1 : this.f157705r1;
        SnsMethodCalculate.markEndTimeMs("getExposeMaxCountByFinderStatus", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return i17;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setActionbarColor(int i16) {
        SnsMethodCalculate.markStartTimeMs("setActionbarColor", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        super.setActionbarColor(i16);
        View view = this.W1;
        if (view != null) {
            view.setBackgroundColor(getWindow().getStatusBarColor());
            s35.n.e(getWindow());
        }
        SnsMethodCalculate.markEndTimeMs("setActionbarColor", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.plugin.secdata.ui.WxPresenterSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmPresenterActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        SnsMethodCalculate.markStartTimeMs("superImportUIComponents", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        super.superImportUIComponents(hashSet);
        hashSet.add(cz3.a.class);
        hashSet.add(qq3.c.class);
        hashSet.add(tr3.f.class);
        hashSet.add(fx3.a.class);
        SnsMethodCalculate.markEndTimeMs("superImportUIComponents", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean supportNavigationSwipeBack() {
        SnsMethodCalculate.markStartTimeMs("supportNavigationSwipeBack", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        boolean zSupportNavigationSwipeBack = super.supportNavigationSwipeBack();
        SnsMethodCalculate.markEndTimeMs("supportNavigationSwipeBack", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return zSupportNavigationSwipeBack;
    }

    public mt3.a1 t7() {
        SnsMethodCalculate.markStartTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        return this.N;
    }

    public final void v7() {
        SnsMethodCalculate.markStartTimeMs("initFinderEntranceConfig", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (com.tencent.mm.sdk.platformtools.x8.K0(((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(this))) {
            this.f157706s1 = 0;
        } else if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Je()) {
            this.f157706s1 = 2;
        } else {
            this.f157706s1 = 1;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_clip_page_finder_promotion_entrance, "", true);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strFa)) {
            try {
                JSONObject jSONObject = new JSONObject(strFa);
                f157679s2 = jSONObject.getInt("enable");
                this.f157701p1 = jSONObject.getInt("max_count_no_user");
                this.f157703q1 = jSONObject.getInt("max_count_no_feed");
                this.f157705r1 = jSONObject.getInt("max_count_normal");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsTimeLineUI", "parse SnsFinderEntranceConfig fail. %s", e16.getMessage());
            }
        }
        int i16 = yy0.o1.U;
        if (i16 > 0) {
            f157679s2 = i16;
            if (i16 == 1) {
                this.f157701p1 = -1;
                this.f157703q1 = -1;
                this.f157705r1 = -1;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "curFinderStatus:%s, finderEntranceEnable:%s, finderEntranceMaxCountNoUser:%s, finderEntranceMaxCountNoFeed:%s, finderEntranceMaxCountNormal:%s", Integer.valueOf(this.f157706s1), Integer.valueOf(f157679s2), Integer.valueOf(this.f157701p1), Integer.valueOf(this.f157703q1), Integer.valueOf(this.f157705r1));
        SnsMethodCalculate.markEndTimeMs("initFinderEntranceConfig", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    @Override // cw3.i0
    public void w2(String str, boolean z16, int i16, cw3.z zVar) {
        SnsMethodCalculate.markStartTimeMs("onFpSetSize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onFpSetSize: ", null);
        mt3.u1.b(210, (int) (System.currentTimeMillis() - this.f157702p2), zVar.m());
        this.f157686c2.removeCallbacks(this.A1);
        this.mUIAction.y();
        ((e65.q) e65.u.d()).i(new hq(this, zVar, str)).s(new gq(this, zVar, i16));
        SnsMethodCalculate.markEndTimeMs("onFpSetSize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public final void w7() {
        SnsMethodCalculate.markStartTimeMs("initOptionMenu", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        setTitleBarClickListener(new as(this), new bs(this));
        setBackBtn(this.f157698n2, R.raw.actionbar_icon_dark_back);
        SnsMethodCalculate.markEndTimeMs("initOptionMenu", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public final void y7(tv0.w wVar) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("openMMGallery", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        long jC = nt0.kc.c();
        String sessionId = pw3.x0.l();
        yi3.h hVar = yi3.h.f437076a;
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        yi3.h.f437084i = sessionId;
        yi3.h.f437085j = sessionId;
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        SecondCutShareSnsStruct secondCutShareSnsStructA = l0Var.A();
        secondCutShareSnsStructA.f57252g = secondCutShareSnsStructA.b("MonmentSessionId", sessionId, true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 2, 2, sessionId, Long.valueOf(jC));
        com.tencent.mm.plugin.sns.statistics.q0.f155239b.a(wVar);
        wVar.getClass();
        SnsUIAction snsUIAction = this.mUIAction;
        snsUIAction.getClass();
        SnsMethodCalculate.markStartTimeMs("set_701_right_btn_oplog", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        snsUIAction.W = wVar;
        SnsMethodCalculate.markEndTimeMs("set_701_right_btn_oplog", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        this.mUIAction.C(1, 1);
        us usVar = this.f157700p0;
        usVar.a(2);
        D7(usVar);
        if (this.f157699o2 != 0) {
            i16 = 2;
            l0Var.O(1, getString(R.string.btf), 2, s7(), this.f157699o2, f157679s2);
            this.f157699o2 = 0L;
        } else {
            i16 = 2;
        }
        A7(i16);
        SnsMethodCalculate.markEndTimeMs("openMMGallery", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }

    public final void z7(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("postCheckAutoPlay", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        this.mUIAction.f157757d.postDelayed(new rq(this, z16), 15L);
        SnsMethodCalculate.markEndTimeMs("postCheckAutoPlay", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
    }
}
