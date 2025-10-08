package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MusicCheckErrorEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.autogen.events.SnsUserUINotifyEvent;
import com.tencent.mm.autogen.mmdata.rpt.SnsUserBehaviourInfoStruct;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsUserUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@p55.d(0)
/* loaded from: classes4.dex */
public class SnsUserUI extends MMActivity implements cw3.i0 {
    public static final /* synthetic */ int U = 0;
    public View C;
    public View P;
    public final IListener R;
    public final IListener S;
    public final IListener T;

    /* renamed from: e */
    public mm f157870e;

    /* renamed from: g */
    public SnsUIAction f157872g;

    /* renamed from: h */
    public com.tencent.mm.plugin.sns.model.d6 f157873h;

    /* renamed from: i */
    public String f157874i;

    /* renamed from: m */
    public String f157875m;
    private s35.k mStatusBarHeightCallback;

    /* renamed from: n */
    public boolean f157876n;

    /* renamed from: o */
    public boolean f157877o;

    /* renamed from: p */
    public int f157878p;

    /* renamed from: q */
    public int f157879q;

    /* renamed from: r */
    public int f157880r;

    /* renamed from: t */
    public xt f157882t;

    /* renamed from: f */
    public boolean f157871f = false;

    /* renamed from: s */
    public boolean f157881s = false;

    /* renamed from: u */
    public ImageView f157883u = null;

    /* renamed from: v */
    public FrameLayout f157884v = null;

    /* renamed from: w */
    public RelativeLayout f157885w = null;

    /* renamed from: x */
    public TextView f157886x = null;

    /* renamed from: y */
    public ImageView f157887y = null;

    /* renamed from: z */
    public RelativeLayout f157888z = null;
    public RelativeLayout A = null;
    public LinearLayout B = null;
    public int D = 0;
    public int E = 0;
    public Long F = 0L;
    public int G = -1;
    public boolean H = false;
    public pw3.p0 I = new pw3.p0();

    /* renamed from: J */
    public final Animation f157869J = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
    public String K = "";
    public final Runnable L = new fv(this);
    public long M = 0;
    public long N = 0;
    public final MenuItem.OnMenuItemClickListener Q = new gv(this);

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUserUI$23 */
    public class AnonymousClass23 extends IListener<MusicPlayerEvent> {
        public AnonymousClass23(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1155728636;
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x004e  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r6) {
            /*
                r5 = this;
                java.lang.String r0 = "callback"
                java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsUserUI$23"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                com.tencent.mm.autogen.events.MusicPlayerEvent r6 = (com.tencent.mm.autogen.events.MusicPlayerEvent) r6
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                boolean r2 = r6 instanceof com.tencent.mm.autogen.events.MusicPlayerEvent
                if (r2 == 0) goto L55
                dl.ik r6 = r6.f51857g
                int r6 = r6.f213155a
                com.tencent.mm.plugin.sns.ui.SnsUserUI r2 = com.tencent.mm.plugin.sns.ui.SnsUserUI.this
                if (r6 == 0) goto L4e
                r3 = 1
                if (r6 == r3) goto L4e
                r3 = 2
                if (r6 == r3) goto L4e
                r3 = 3
                if (r6 == r3) goto L4e
                r3 = 4
                if (r6 == r3) goto L28
                r3 = 7
                if (r6 == r3) goto L4e
                goto L55
            L28:
                java.lang.String r6 = "musicPlayerListener error"
                r3 = 0
                java.lang.String r4 = "MicroMsg.SnsUserUI"
                com.tencent.mm.sdk.platformtools.m2.j(r4, r6, r3)
                com.tencent.mm.plugin.sns.ui.mm r6 = com.tencent.mm.plugin.sns.ui.SnsUserUI.K6(r2)
                r6.notifyDataSetChanged()
                java.lang.String r6 = "access$2800"
                java.lang.String r2 = "com.tencent.mm.plugin.sns.ui.SnsUserUI"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r2)
                java.lang.String r3 = "processPlayError"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r2)
                x74.l r4 = x74.l.f421331a
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r2)
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r2)
                goto L55
            L4e:
                com.tencent.mm.plugin.sns.ui.mm r6 = com.tencent.mm.plugin.sns.ui.SnsUserUI.K6(r2)
                r6.notifyDataSetChanged()
            L55:
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                r6 = 0
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUserUI.AnonymousClass23.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUserUI$24 */
    public class AnonymousClass24 extends IListener<MusicCheckErrorEvent> {
        public AnonymousClass24(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1443570203;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserUI$24");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserUI$24");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "musicCheckErrorListener check error", null);
            if (((MusicCheckErrorEvent) iEvent).f51856g.f213042a == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUserUI", "musicCheckErrorListener, must has error.", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserUI$24");
            } else {
                int i16 = SnsUserUI.U;
                SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                SnsUserUI.this.getClass();
                SnsMethodCalculate.markStartTimeMs("processPlayError", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                x74.l lVar = x74.l.f421331a;
                SnsMethodCalculate.markEndTimeMs("processPlayError", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserUI$24");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserUI$24");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUserUI$25 */
    public class AnonymousClass25 extends IListener<SnsUserUINotifyEvent> {
        public AnonymousClass25(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1025439562;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserUI$25");
            final SnsUserUINotifyEvent snsUserUINotifyEvent = (SnsUserUINotifyEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserUI$25");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "uiFeedNotifyListener >> type: %d id: %s", Integer.valueOf(snsUserUINotifyEvent.f52190g.f212753a), pw3.x0.t0(com.tencent.mm.plugin.sns.storage.r2.n(snsUserUINotifyEvent.f52190g.f212754b)));
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.SnsUserUI$25$$a
                @Override // java.lang.Runnable
                public final void run() {
                    SnsUserUI.AnonymousClass25 anonymousClass25 = this.f157889d;
                    anonymousClass25.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$callback$0", "com.tencent.mm.plugin.sns.ui.SnsUserUI$25");
                    dl.ex exVar = snsUserUINotifyEvent.f52190g;
                    int i16 = exVar.f212753a;
                    boolean z16 = true;
                    SnsUserUI snsUserUI = SnsUserUI.this;
                    if (i16 == 2) {
                        mm mmVarK6 = SnsUserUI.K6(snsUserUI);
                        String str = exVar.f212754b;
                        mmVarK6.getClass();
                        SnsMethodCalculate.markStartTimeMs("updateItemBySnsId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                        pm pmVar = mmVarK6.F;
                        if (pmVar != null) {
                            SnsMethodCalculate.markStartTimeMs("updateItemBySnsId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                            SnsInfo snsInfoG1 = com.tencent.mm.plugin.sns.model.l4.ic().g1(str);
                            if (snsInfoG1 == null || snsInfoG1.getTimeLine().ContentObj == null || pmVar.f160229d.size() <= 0) {
                                SnsMethodCalculate.markEndTimeMs("updateItemBySnsId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                            } else {
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= pmVar.f160229d.size()) {
                                        z16 = false;
                                        break;
                                    } else {
                                        if (((SnsInfo) pmVar.f160229d.get(i17)).getSnsId().equals(snsInfoG1.getSnsId())) {
                                            pmVar.f160229d.remove(i17);
                                            break;
                                        }
                                        i17++;
                                    }
                                }
                                if (z16) {
                                    pmVar.f160229d.add(snsInfoG1);
                                    pmVar.f();
                                    pmVar.e();
                                    SnsMethodCalculate.markEndTimeMs("updateItemBySnsId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                                } else {
                                    SnsMethodCalculate.markEndTimeMs("updateItemBySnsId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                                }
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("updateItemBySnsId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                    } else if (i16 == 3) {
                        mm mmVarK62 = SnsUserUI.K6(snsUserUI);
                        String str2 = exVar.f212754b;
                        mmVarK62.getClass();
                        SnsMethodCalculate.markStartTimeMs("removeItemBySnsId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                        pm pmVar2 = mmVarK62.F;
                        if (pmVar2 != null) {
                            SnsMethodCalculate.markStartTimeMs("removeItemBySnsId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                            int size = pmVar2.f160229d.size();
                            int i18 = 1;
                            while (true) {
                                if (i18 >= size) {
                                    z16 = false;
                                    break;
                                }
                                SnsInfo snsInfo = (SnsInfo) pmVar2.f160229d.get(i18);
                                if (snsInfo != null && snsInfo.getSnsId().equals(str2)) {
                                    pmVar2.f160229d.remove(i18);
                                    break;
                                }
                                i18++;
                            }
                            if (z16) {
                                pmVar2.f();
                                pmVar2.e();
                            }
                            SnsMethodCalculate.markEndTimeMs("removeItemBySnsId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                        }
                        SnsMethodCalculate.markEndTimeMs("removeItemBySnsId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                    }
                    SnsMethodCalculate.markEndTimeMs("lambda$callback$0", "com.tencent.mm.plugin.sns.ui.SnsUserUI$25");
                }
            });
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserUI$25");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserUI$25");
            return false;
        }
    }

    public SnsUserUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.R = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsUserUI.23
            public AnonymousClass23(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent v16) {
                /*
                    this = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsUserUI$23"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    com.tencent.mm.autogen.events.MusicPlayerEvent r6 = (com.tencent.mm.autogen.events.MusicPlayerEvent) r6
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    boolean r2 = r6 instanceof com.tencent.mm.autogen.events.MusicPlayerEvent
                    if (r2 == 0) goto L55
                    dl.ik r6 = r6.f51857g
                    int r6 = r6.f213155a
                    com.tencent.mm.plugin.sns.ui.SnsUserUI r2 = com.tencent.mm.plugin.sns.ui.SnsUserUI.this
                    if (r6 == 0) goto L4e
                    r3 = 1
                    if (r6 == r3) goto L4e
                    r3 = 2
                    if (r6 == r3) goto L4e
                    r3 = 3
                    if (r6 == r3) goto L4e
                    r3 = 4
                    if (r6 == r3) goto L28
                    r3 = 7
                    if (r6 == r3) goto L4e
                    goto L55
                L28:
                    java.lang.String r6 = "musicPlayerListener error"
                    r3 = 0
                    java.lang.String r4 = "MicroMsg.SnsUserUI"
                    com.tencent.mm.sdk.platformtools.m2.j(r4, r6, r3)
                    com.tencent.mm.plugin.sns.ui.mm r6 = com.tencent.mm.plugin.sns.ui.SnsUserUI.K6(r2)
                    r6.notifyDataSetChanged()
                    java.lang.String r6 = "access$2800"
                    java.lang.String r2 = "com.tencent.mm.plugin.sns.ui.SnsUserUI"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r2)
                    java.lang.String r3 = "processPlayError"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r2)
                    x74.l r4 = x74.l.f421331a
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r2)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r2)
                    goto L55
                L4e:
                    com.tencent.mm.plugin.sns.ui.mm r6 = com.tencent.mm.plugin.sns.ui.SnsUserUI.K6(r2)
                    r6.notifyDataSetChanged()
                L55:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    r6 = 0
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUserUI.AnonymousClass23.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.S = new IListener<MusicCheckErrorEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsUserUI.24
            public AnonymousClass24(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1443570203;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserUI$24");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserUI$24");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "musicCheckErrorListener check error", null);
                if (((MusicCheckErrorEvent) iEvent).f51856g.f213042a == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUserUI", "musicCheckErrorListener, must has error.", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserUI$24");
                } else {
                    int i16 = SnsUserUI.U;
                    SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                    SnsUserUI.this.getClass();
                    SnsMethodCalculate.markStartTimeMs("processPlayError", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                    x74.l lVar = x74.l.f421331a;
                    SnsMethodCalculate.markEndTimeMs("processPlayError", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                    SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserUI$24");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserUI$24");
                return false;
            }
        };
        this.T = new AnonymousClass25(b0Var2);
    }

    public static /* synthetic */ mm K6(SnsUserUI snsUserUI) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        mm mmVar = snsUserUI.f157870e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        return mmVar;
    }

    public static /* synthetic */ String L6(SnsUserUI snsUserUI) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        String str = snsUserUI.f157874i;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        return str;
    }

    public static /* synthetic */ xt M6(SnsUserUI snsUserUI) {
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        xt xtVar = snsUserUI.f157882t;
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        return xtVar;
    }

    public static void N6(SnsUserUI snsUserUI) {
        SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        snsUserUI.getClass();
        SnsMethodCalculate.markStartTimeMs("showLoadingState", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "showLoadingState: ", null);
        SnsUIAction snsUIAction = snsUserUI.f157872g;
        snsUIAction.getClass();
        SnsMethodCalculate.markStartTimeMs("hideListViewBySearch", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        if (snsUIAction.getSnsListView() != null) {
            snsUIAction.getSnsListView().setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("hideListViewBySearch", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        snsUserUI.f157888z.setVisibility(0);
        snsUserUI.A.setVisibility(8);
        snsUserUI.B.setVisibility(0);
        Animation animation = snsUserUI.f157869J;
        animation.reset();
        snsUserUI.f157883u.startAnimation(animation);
        SnsMethodCalculate.markEndTimeMs("showLoadingState", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    public static /* synthetic */ boolean O6(SnsUserUI snsUserUI) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        boolean z16 = snsUserUI.f157877o;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        return z16;
    }

    public static /* synthetic */ String P6(SnsUserUI snsUserUI) {
        SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        String str = snsUserUI.K;
        SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        return str;
    }

    public static /* synthetic */ int Q6(SnsUserUI snsUserUI) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        int i16 = snsUserUI.f157878p;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        return i16;
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.model.d6 R6(SnsUserUI snsUserUI) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        com.tencent.mm.plugin.sns.model.d6 d6Var = snsUserUI.f157873h;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        return d6Var;
    }

    public static /* synthetic */ int S6(SnsUserUI snsUserUI, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        snsUserUI.G = i16;
        SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        return i16;
    }

    public static /* synthetic */ SnsUIAction T6(SnsUserUI snsUserUI) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsUIAction snsUIAction = snsUserUI.f157872g;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        return snsUIAction;
    }

    public static /* synthetic */ boolean U6(SnsUserUI snsUserUI) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        boolean z16 = snsUserUI.H;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        return z16;
    }

    @Override // cw3.i0
    public void Q2(String str, boolean z16, int i16, cw3.z zVar) {
        SnsMethodCalculate.markStartTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onNpAddSize: ", null);
        com.tencent.mm.plugin.sns.model.l4.sd().removeCallbacks(this.L);
        if (this.f157870e.M()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "skip data callback, because this is search mode now.", null);
            SnsMethodCalculate.markEndTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            return;
        }
        this.f157872g.y();
        mm mmVar = this.f157870e;
        if (mmVar != null) {
            boolean zS = zVar.s();
            SnsMethodCalculate.markStartTimeMs("setPrivacy", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            mmVar.C = zS;
            SnsMethodCalculate.markEndTimeMs("setPrivacy", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            mm mmVar2 = this.f157870e;
            mmVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("setRespMinSeq", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            mmVar2.B = str;
            SnsMethodCalculate.markEndTimeMs("setRespMinSeq", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            String strL = this.f157870e.L();
            if (str.compareTo(strL) < 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onNpAddSize addsize %s %s", str, strL);
                this.f157870e.K();
            } else if (str.compareTo(strL) > 0) {
                com.tencent.mm.plugin.sns.model.d6 d6Var = this.f157873h;
                ((lv) this.f157882t).getType();
                d6Var.f(2, this.f157874i, this.f157876n, this.f157877o, this.f157878p);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onNpAddSize addsize passed %s %s", str, strL);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onNpAddSize else passed %s %s", str, strL);
            }
            this.f157870e.O("");
        }
        if (!z16 || this.f157875m.equals(this.f157874i)) {
            if (this.f157875m.equals(this.f157874i) && zVar.g() != 0) {
                rg0.j1.i();
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SNS_RECENT_LIMITED_ID_LONG_SYNC, Long.valueOf(zVar.g()));
                mm mmVar3 = this.f157870e;
                long jG = zVar.g();
                mmVar3.getClass();
                SnsMethodCalculate.markStartTimeMs("setRecentLimitedID", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                if (0 != mmVar3.H) {
                    SnsMethodCalculate.markEndTimeMs("setRecentLimitedID", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                } else {
                    mmVar3.H = jG;
                    mmVar3.f234112q = 0L;
                    SnsMethodCalculate.markEndTimeMs("setRecentLimitedID", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                }
            }
            this.f157872g.f157769s = zVar.i();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onNpAddSize: isDownAll=[%b]", Boolean.valueOf(zVar.i()));
            if (zVar.i()) {
                this.f157872g.w(zVar.o());
            } else {
                SnsUIAction snsUIAction = this.f157872g;
                snsUIAction.getClass();
                SnsMethodCalculate.markStartTimeMs("onIsLoading", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                LoadingMoreView loadingMoreView = snsUIAction.f157765o;
                loadingMoreView.getClass();
                SnsMethodCalculate.markStartTimeMs("onLoading", "com.tencent.mm.plugin.sns.ui.LoadingMoreView");
                loadingMoreView.f156593f.setVisibility(0);
                loadingMoreView.f156594g.setVisibility(8);
                SnsMethodCalculate.markEndTimeMs("onLoading", "com.tencent.mm.plugin.sns.ui.LoadingMoreView");
                SnsMethodCalculate.markEndTimeMs("onIsLoading", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            }
        } else {
            SnsUIAction snsUIAction2 = this.f157872g;
            snsUIAction2.f157769s = true;
            snsUIAction2.x(i16, zVar.o());
        }
        SnsMethodCalculate.markEndTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    public final void V6() {
        SnsMethodCalculate.markStartTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        if (gp.b.v(this)) {
            SnsMethodCalculate.markEndTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            return;
        }
        if (gp.b.e(this)) {
            SnsMethodCalculate.markEndTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            return;
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(this, "android.permission.CAMERA", 18, "", "");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (!zA) {
            SnsMethodCalculate.markEndTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            return;
        }
        SightParams sightParams = new SightParams(2, 0);
        String strK = s63.d.k(aw0.m2.fa().da());
        String strM = s63.d.m(strK);
        com.tencent.mm.plugin.sns.statistics.k kVar = com.tencent.mm.plugin.sns.statistics.k.f155107a;
        VideoTransPara videoTransPara = sightParams.f140016f;
        RecordConfigProvider recordConfigProviderB = kVar.b(strK, strM, videoTransPara, videoTransPara.f66757h * 1000, 49);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_ignore_remux_without_edit, false)) {
            recordConfigProviderB.f146455d = 2;
        }
        VideoCaptureReportInfo videoCaptureReportInfo = new VideoCaptureReportInfo();
        videoCaptureReportInfo.f146476d = 2;
        recordConfigProviderB.I = videoCaptureReportInfo;
        ((d80.d2) ((e80.w0) bv4.n0.c(e80.w0.class))).aa(this, recordConfigProviderB, new ev(this));
        SnsMethodCalculate.markEndTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    @Override // cw3.i0
    public void W5(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    public boolean W6() {
        SnsMethodCalculate.markStartTimeMs("isShowTogether", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        if (com.tencent.mm.sdk.platformtools.r4.G().getBoolean("ShowWithTaEntrance_" + this.f157874i, false)) {
            SnsMethodCalculate.markStartTimeMs("isTogetherHistoryEntrance", "com.tencent.mm.plugin.sns.model.SnsConfig");
            SnsMethodCalculate.markEndTimeMs("isTogetherHistoryEntrance", "com.tencent.mm.plugin.sns.model.SnsConfig");
        }
        SnsMethodCalculate.markEndTimeMs("isShowTogether", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        return false;
    }

    @Override // cw3.i0
    public void X3(String str, String str2, boolean z16, int i16, cw3.z zVar, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onOtherAddSize", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        com.tencent.mm.plugin.sns.model.l4.sd().removeCallbacks(this.L);
        mm mmVar = this.f157870e;
        if (mmVar != null && mmVar.M()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onOtherAddSize: isOnRecentErr=%b, recentErrType=%d", Boolean.valueOf(z16), Integer.valueOf(i16));
            this.f157872g.y();
            if (z16 || i16 == 0 || zVar.A() != 0) {
                X6();
                if (((zVar instanceof com.tencent.mm.plugin.sns.model.n3) && zVar.A() == 1) || zVar.A() == 0) {
                    mm mmVar2 = this.f157870e;
                    com.tencent.mm.plugin.sns.model.n3 n3Var = (com.tencent.mm.plugin.sns.model.n3) zVar;
                    n3Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("getPrePageDayEndFlagFeedId", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
                    long j16 = n3Var.f154746r;
                    SnsMethodCalculate.markEndTimeMs("getPrePageDayEndFlagFeedId", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
                    mmVar2.getClass();
                    SnsMethodCalculate.markStartTimeMs("updatePrePageDayEndFlagFeedId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                    mmVar2.D = j16;
                    SnsMethodCalculate.markEndTimeMs("updatePrePageDayEndFlagFeedId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                }
                mm mmVar3 = this.f157870e;
                boolean zS = zVar.s();
                mmVar3.getClass();
                SnsMethodCalculate.markStartTimeMs("setPrivacy", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                mmVar3.C = zS;
                SnsMethodCalculate.markEndTimeMs("setPrivacy", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                this.f157870e.O("");
                zVar.i();
                zVar.H();
                if (zVar.i()) {
                    this.f157872g.w(zVar.o());
                } else if (zVar.H()) {
                    mm mmVar4 = this.f157870e;
                    mmVar4.getClass();
                    SnsMethodCalculate.markStartTimeMs("setUpAll", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                    mmVar4.f159930J = true;
                    if (mmVar4.I) {
                        rm rmVar = mmVar4.G;
                        rmVar.getClass();
                        SnsMethodCalculate.markStartTimeMs("needAddSelf", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                        rmVar.f160470h = true;
                        SnsMethodCalculate.markEndTimeMs("needAddSelf", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    }
                    SnsMethodCalculate.markEndTimeMs("setUpAll", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                    this.f157872g.E(false);
                }
            } else {
                Y6();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onOtherAddSize", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    public final void X6() {
        SnsMethodCalculate.markStartTimeMs("showListView", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "showListView: ", null);
        SnsUIAction snsUIAction = this.f157872g;
        snsUIAction.getClass();
        SnsMethodCalculate.markStartTimeMs("showListViewBySearch", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        if (snsUIAction.getSnsListView() != null) {
            snsUIAction.getSnsListView().setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("showListViewBySearch", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        this.f157888z.setVisibility(8);
        this.A.setVisibility(8);
        this.B.setVisibility(8);
        this.f157869J.cancel();
        SnsMethodCalculate.markEndTimeMs("showListView", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    public final void Y6() {
        SnsMethodCalculate.markStartTimeMs("showNetworkState", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "showNetworkState: ", null);
        SnsUIAction snsUIAction = this.f157872g;
        snsUIAction.getClass();
        SnsMethodCalculate.markStartTimeMs("hideListViewBySearch", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        if (snsUIAction.getSnsListView() != null) {
            snsUIAction.getSnsListView().setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("hideListViewBySearch", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        this.f157888z.setVisibility(0);
        this.A.setVisibility(0);
        this.B.setVisibility(8);
        this.f157869J.cancel();
        SnsMethodCalculate.markEndTimeMs("showNetworkState", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        return R.layout.ctg;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        this.f157884v = (FrameLayout) findViewById(R.id.nct);
        this.f157885w = (RelativeLayout) findViewById(R.id.ncs);
        this.f157886x = (TextView) findViewById(R.id.ncr);
        this.f157887y = (ImageView) findViewById(R.id.ncj);
        this.C = findViewById(R.id.nci);
        this.f157888z = (RelativeLayout) findViewById(R.id.nco);
        this.A = (RelativeLayout) findViewById(R.id.ncl);
        this.B = (LinearLayout) findViewById(R.id.nck);
        this.f157883u = (ImageView) findViewById(R.id.ncm);
        this.f157887y.setImageDrawable(com.tencent.mm.ui.gk.e(getContext(), R.raw.icons_filled_arrow, getContext().getResources().getColor(R.color.t_)));
        this.A.setOnClickListener(new ov(this));
        this.f157884v.post(new pv(this));
        mm mmVar = new mm(this.f157871f, this, new qv(this), this.f157874i, new vu(this));
        this.f157870e = mmVar;
        this.f157872g.f157757d.setAdapter((ListAdapter) mmVar);
        this.f157872g.f157757d.setOnItemClickListener(new wu(this));
        this.f157872g.f157757d.postDelayed(new xu(this), 500L);
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.Q;
        setBackBtn(onMenuItemClickListener, R.raw.actionbar_icon_dark_back);
        Animation animation = this.f157869J;
        animation.setDuration(1000L);
        animation.setRepeatCount(-1);
        animation.setInterpolator(new LinearInterpolator());
        SnsMethodCalculate.markStartTimeMs("resumeActionBar", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsMethodCalculate.markStartTimeMs("initOptionMenu", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        W6();
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.f155125g = fl.e.HIDE_ENTRANCE;
        if (this.f157877o) {
            addIconOptionMenu(0, getString(R.string.jcp), R.raw.icons_filled_comment, new av(this));
        }
        SnsMethodCalculate.markEndTimeMs("initOptionMenu", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        setBackBtn(onMenuItemClickListener, R.raw.actionbar_icon_dark_back);
        SnsMethodCalculate.markStartTimeMs("initMMTitle", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        if (this.f157877o) {
            setMMTitle(R.string.jh_);
        } else {
            String str = this.f157872g.f157761h;
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) com.tencent.mm.plugin.sns.model.l4.Ta()).n(this.f157874i, true);
            setMMTitle(pw3.x0.v0(d3VarN != null ? d3VarN.l2() : this.f157872g.f157761h));
        }
        SnsMethodCalculate.markEndTimeMs("initMMTitle", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsMethodCalculate.markEndTimeMs("resumeActionBar", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "on activity result, %d %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (5985 == i16 && i17 == -1) {
            finish();
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        } else {
            super.onActivityResult(i16, i17, intent);
            this.f157872g.s(i16, i17, intent);
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        if (!this.f157872g.t()) {
            finish();
        }
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x023a  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 852
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUserUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        boolean z16;
        com.tencent.mm.plugin.sns.statistics.l0 l0Var;
        long jLongValue;
        com.tencent.mm.plugin.sns.model.d6 d6Var;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        com.tencent.mm.sdk.platformtools.r4.H("SnsMMKV").C("SnsMMKVSnsUI", false);
        com.tencent.mm.plugin.sns.model.l4.Jc().b(this.f157874i);
        com.tencent.mm.plugin.sns.model.l4.sd().removeCallbacks(this.L);
        this.f157881s = true;
        tv0.w.f(getIntent());
        SnsUIAction snsUIAction = this.f157872g;
        rg0.j1.i();
        if (rg0.j1.b().m() && (d6Var = this.f157873h) != null) {
            ((lv) this.f157882t).getType();
            d6Var.c(this, 2);
        }
        SnsUIAction snsUIAction2 = this.f157872g;
        if (snsUIAction2 != null) {
            snsUIAction2.v();
        }
        int i16 = com.tencent.mm.plugin.sns.model.s5.f154916d;
        SnsMethodCalculate.markStartTimeMs("cleanSearchCache", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        com.tencent.mm.plugin.sns.model.s5.f154913a = 0L;
        com.tencent.mm.plugin.sns.model.s5.f154914b = 0L;
        SnsMethodCalculate.markEndTimeMs("cleanSearchCache", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        s35.m.b(this).f(this.mStatusBarHeightCallback);
        super.onDestroy();
        com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        String str = this.K;
        mm mmVar = this.f157870e;
        mmVar.getClass();
        SnsMethodCalculate.markStartTimeMs("isSlotShow", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        mmVar.K.getClass();
        SnsMethodCalculate.markStartTimeMs("getIsShowSlot", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
        qy3.b bVar = qy3.b.f340926a;
        if (bVar.a() && (!r9.f160728e.isEmpty())) {
            SnsMethodCalculate.markEndTimeMs("getIsShowSlot", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            z16 = true;
        } else {
            SnsMethodCalculate.markEndTimeMs("getIsShowSlot", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("isSlotShow", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        l0Var2.getClass();
        SnsMethodCalculate.markStartTimeMs("doSnsAlbumBehaviourReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct = l0Var2.f155140r;
        snsUserBehaviourInfoStruct.f57871y = l0Var2.f155125g;
        lp1.f fVar = lp1.g.f299044a;
        lp1.b[] bVarArr = lp1.b.f299031d;
        Object obj = fVar.f("SnsUserBehaviourInfo").f299033b.get("withFriendsStayTime");
        if (obj != null) {
            try {
                l0Var = l0Var2;
                jLongValue = ((Long) obj).longValue();
            } catch (Exception unused) {
            }
        } else {
            l0Var = l0Var2;
            jLongValue = 0;
        }
        snsUserBehaviourInfoStruct.f57870x = jLongValue;
        lp1.f fVar2 = lp1.g.f299044a;
        lp1.b[] bVarArr2 = lp1.b.f299031d;
        fVar2.a("SnsUserBehaviourInfo");
        l0Var.f155140r.f57854h = ((ArrayList) l0Var.f155141s).size();
        l0Var.f155140r.f57869w = ((ArrayList) l0Var.f155142t).size();
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct2 = l0Var.f155140r;
        List list = l0Var.f155143u;
        snsUserBehaviourInfoStruct2.f57855i = ((ArrayList) list).size();
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct3 = l0Var.f155140r;
        snsUserBehaviourInfoStruct3.f57866t = snsUserBehaviourInfoStruct3.b("AlbumClickFeedListStr", com.tencent.mm.sdk.platformtools.x8.c1(list, "|"), true);
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct4 = l0Var.f155140r;
        snsUserBehaviourInfoStruct4.f57856j = l0Var.A;
        snsUserBehaviourInfoStruct4.f57859m = ((ArrayList) l0Var.f155144v).size();
        l0Var.f155140r.f57860n = ((ArrayList) l0Var.f155145w).size();
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct5 = l0Var.f155140r;
        snsUserBehaviourInfoStruct5.f57861o = l0Var.C;
        snsUserBehaviourInfoStruct5.f57862p = ((ArrayList) l0Var.f155146x).size();
        l0Var.f155140r.f57863q = ((ArrayList) l0Var.f155147y).size();
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct6 = l0Var.f155140r;
        long j16 = l0Var.E;
        snsUserBehaviourInfoStruct6.f57864r = j16;
        snsUserBehaviourInfoStruct6.f57865s = l0Var.A + l0Var.C + j16;
        snsUserBehaviourInfoStruct6.f57872z = 1;
        snsUserBehaviourInfoStruct6.A = snsUserBehaviourInfoStruct6.b("albumSessionid", str, true);
        if (z16) {
            l0Var.f155140r.B = 1L;
        } else {
            l0Var.f155140r.B = 0L;
        }
        l0Var.f155140r.n();
        l0Var.f155140r.k();
        l0Var.f155140r = new SnsUserBehaviourInfoStruct();
        l0Var.U();
        SnsMethodCalculate.markEndTimeMs("doSnsAlbumBehaviourReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        this.H = false;
        gx3.r0 r0Var = gx3.r0.f256900a;
        SnsMethodCalculate.markStartTimeMs("reportAll", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        ah0.v.N("MicroMsg.Image.SnsImageLoadReporter", gx3.i0.f256854d);
        SnsMethodCalculate.markEndTimeMs("reportAll", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        mm mmVar2 = this.f157870e;
        if (mmVar2 != null) {
            SnsMethodCalculate.markStartTimeMs("destroy", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            uu uuVar = mmVar2.K;
            if (uuVar != null) {
                SnsMethodCalculate.markStartTimeMs("destroy", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserStarSlotHelper", "destroy", null);
                if (bVar.a()) {
                    uuVar.f160732i.dead();
                }
                kotlinx.coroutines.y0.e(uuVar.f160731h, null, 1, null);
                SnsMethodCalculate.markEndTimeMs("destroy", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            }
            SnsMethodCalculate.markEndTimeMs("destroy", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        }
        this.T.dead();
        ((v80.u1) ((w80.z1) bv4.n0.c(w80.z1.class))).getClass();
        gc5.r0.f237424h.e();
        pw3.x0.f331600d = "";
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onDrag() {
        SnsMethodCalculate.markStartTimeMs("onDrag", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        super.onDrag();
        SnsMethodCalculate.markEndTimeMs("onDrag", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        ri.m mVar;
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcSNSUserScrollEnable(), this.f157880r);
        this.f157880r = 0;
        this.f157872g.z();
        super.onPause();
        if (pg.d.c() && pg.d.d().a(ki.b.class) != null && (mVar = ((ki.b) pg.d.d().a(ki.b.class)).f289571n) != null) {
            this.M = Math.max(0L, ((int) mVar.f346064e) - this.M);
        }
        this.N = com.tencent.mm.sdk.platformtools.x8.i1() > this.N ? com.tencent.mm.sdk.platformtools.x8.i1() - this.N : 1L;
        WXHardCoderJNI.getInstance().reportFPS(704, WXHardCoderJNI.getInstance().getHcSNSUserScrollAction(), 1, this.M, this.N);
        this.M = 0L;
        this.N = 0L;
        this.R.dead();
        this.S.dead();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        SnsMethodCalculate.markStartTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            SnsMethodCalculate.markEndTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 == 18) {
            if (iArr[0] == 0) {
                V6();
            } else {
                int i17 = "android.permission.CAMERA".equals(strArr[0]) ? R.string.hh8 : R.string.hhn;
                if (iArr[0] != 0) {
                    tw4.e1.B(this, getString(i17), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new hv(this), new iv(this));
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws Resources.NotFoundException {
        ri.m mVar;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        this.N = com.tencent.mm.sdk.platformtools.x8.i1();
        if (pg.d.c() && pg.d.d().a(ki.b.class) != null && (mVar = ((ki.b) pg.d.d().a(ki.b.class)).f289571n) != null) {
            this.M = (int) mVar.f346064e;
        }
        mm mmVar = this.f157870e;
        if (mmVar != null) {
            mmVar.notifyDataSetChanged();
        }
        this.f157872g.A();
        this.f157872g.r();
        this.R.alive();
        this.S.alive();
        super.onResume();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        super.onStart();
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("albumPageStart", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        l0Var.f155148z = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("albumPageStart", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        super.onStop();
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("albumPageStop", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (l0Var.f155148z != 0) {
            l0Var.A += System.currentTimeMillis() - l0Var.f155148z;
            l0Var.f155148z = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("albumPageStop", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setActionbarColor(int i16) {
        SnsMethodCalculate.markStartTimeMs("setActionbarColor", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        super.setActionbarColor(i16);
        View view = this.P;
        if (view != null) {
            view.setBackgroundColor(getWindow().getStatusBarColor());
            s35.n.e(getWindow());
        }
        SnsMethodCalculate.markEndTimeMs("setActionbarColor", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        SnsMethodCalculate.markStartTimeMs("superImportUIComponents", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        super.superImportUIComponents(hashSet);
        hashSet.add(qq3.j.class);
        SnsMethodCalculate.markEndTimeMs("superImportUIComponents", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean supportNavigationSwipeBack() {
        SnsMethodCalculate.markStartTimeMs("supportNavigationSwipeBack", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        boolean zSupportNavigationSwipeBack = super.supportNavigationSwipeBack();
        SnsMethodCalculate.markEndTimeMs("supportNavigationSwipeBack", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        return zSupportNavigationSwipeBack;
    }

    @Override // cw3.i0
    public void w2(String str, boolean z16, int i16, cw3.z zVar) {
        SnsMethodCalculate.markStartTimeMs("onFpSetSize", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        if (this.f157870e.M()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "skip data callback, because this is search mode now.", null);
            SnsMethodCalculate.markEndTimeMs("onFpSetSize", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onFpSetSize: ", null);
        this.f157872g.y();
        mm mmVar = this.f157870e;
        if (mmVar != null) {
            SnsMethodCalculate.markStartTimeMs("setRespMinSeq", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            mmVar.B = str;
            SnsMethodCalculate.markEndTimeMs("setRespMinSeq", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            String strL = this.f157870e.L();
            if (str.compareTo(strL) < 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onFpSetSize addsize %s %s isNeedNP %s", str, strL, Boolean.valueOf(zVar.j()));
                this.f157870e.K();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onFpSetSize addsize passed %s %s isNeedNP %s", str, strL, Boolean.valueOf(zVar.j()));
            }
            mm mmVar2 = this.f157870e;
            mmVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("setUpAll", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            mmVar2.f159930J = true;
            if (mmVar2.I) {
                rm rmVar = mmVar2.G;
                rmVar.getClass();
                SnsMethodCalculate.markStartTimeMs("needAddSelf", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                rmVar.f160470h = true;
                SnsMethodCalculate.markEndTimeMs("needAddSelf", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
            }
            SnsMethodCalculate.markEndTimeMs("setUpAll", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            this.f157870e.O("");
        }
        W6();
        if ((z16 || !com.tencent.mm.sdk.platformtools.x8.K0(zVar.o())) && !this.f157875m.equals(this.f157874i)) {
            SnsUIAction snsUIAction = this.f157872g;
            snsUIAction.f157769s = true;
            snsUIAction.x(i16, zVar.o());
        } else {
            if (this.f157875m.equals(this.f157874i) && zVar.g() != 0) {
                rg0.j1.i();
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SNS_RECENT_LIMITED_ID_LONG_SYNC, Long.valueOf(zVar.g()));
                mm mmVar3 = this.f157870e;
                long jG = zVar.g();
                mmVar3.getClass();
                SnsMethodCalculate.markStartTimeMs("setRecentLimitedID", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                if (0 != mmVar3.H) {
                    SnsMethodCalculate.markEndTimeMs("setRecentLimitedID", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                } else {
                    mmVar3.H = jG;
                    mmVar3.f234112q = 0L;
                    SnsMethodCalculate.markEndTimeMs("setRecentLimitedID", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                }
            }
            this.f157872g.f157769s = zVar.i();
            if (zVar.i()) {
                this.f157872g.w(zVar.o());
            } else if (zVar.j()) {
                com.tencent.mm.plugin.sns.model.d6 d6Var = this.f157873h;
                ((lv) this.f157882t).getType();
                d6Var.f(2, this.f157874i, this.f157876n, this.f157877o, this.f157878p);
            }
            if (i16 == 207) {
                SnsUIAction snsUIAction2 = this.f157872g;
                snsUIAction2.f157769s = true;
                snsUIAction2.x(i16, zVar.o());
            }
        }
        this.f157872g.r();
        SnsMethodCalculate.markEndTimeMs("onFpSetSize", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
    }
}
