package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CancelRecogImageFileEvent;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.autogen.events.NotifyDealQBarStrResultEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.autogen.events.SnsFavFeedForDataReportEvent;
import com.tencent.mm.autogen.events.SnsLivePhotoMenuEvent;
import com.tencent.mm.autogen.events.SnsOCRImageEvent;
import com.tencent.mm.autogen.events.SnsTranslateImageEvent;
import com.tencent.mm.autogen.events.SnsVideoMenuEvent;
import com.tencent.mm.autogen.mmdata.rpt.ChatImageWebSearchActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.MsgFullScreenOperateReportStruct;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sendtowework.ImgData;
import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class FlipView extends LinearLayout implements com.tencent.mm.plugin.sns.model.h0 {
    public static final /* synthetic */ int U = 0;
    public ArrayList A;
    public ImageQBarDataBean B;
    public com.tencent.mm.storage.w6 C;
    public int D;
    public e3 E;
    public View.OnLongClickListener F;
    public f3 G;
    public Long H;
    public Long I;

    /* renamed from: J */
    public Long f156542J;
    public final a3 K;
    public final IListener L;
    public final IListener M;
    public final IListener N;
    public String P;
    public q84 Q;
    public List R;
    public List S;
    public List T;

    /* renamed from: d */
    public double f156543d;

    /* renamed from: e */
    public double f156544e;

    /* renamed from: f */
    public long f156545f;

    /* renamed from: g */
    public r4 f156546g;

    /* renamed from: h */
    public m4 f156547h;

    /* renamed from: i */
    public com.tencent.mm.sdk.platformtools.q3 f156548i;

    /* renamed from: m */
    public int f156549m;

    /* renamed from: n */
    public Context f156550n;

    /* renamed from: o */
    public boolean f156551o;

    /* renamed from: p */
    public long f156552p;

    /* renamed from: q */
    public String f156553q;

    /* renamed from: r */
    public boolean f156554r;

    /* renamed from: s */
    public boolean f156555s;

    /* renamed from: t */
    public boolean f156556t;

    /* renamed from: u */
    public m04.l1 f156557u;

    /* renamed from: v */
    public String f156558v;

    /* renamed from: w */
    public String f156559w;

    /* renamed from: x */
    public String f156560x;

    /* renamed from: y */
    public q84 f156561y;

    /* renamed from: z */
    public long f156562z;

    /* renamed from: com.tencent.mm.plugin.sns.ui.FlipView$5 */
    public class AnonymousClass5 extends IListener<RecogQBarOfImageFileResultEvent> {
        public AnonymousClass5(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 812146647;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            String str;
            String str2;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
            int i16 = FlipView.U;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
            FlipView flipView = FlipView.this;
            boolean z16 = flipView.f156554r;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "no need to scan image", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
            } else if (FlipView.a(flipView) == null || FlipView.b(flipView) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not in recoging", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
            } else if (recogQBarOfImageFileResultEvent == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "receive invalid callbak", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
            } else if (recogQBarOfImageFileResultEvent.f52010g.f212846a.equals(FlipView.b(flipView))) {
                flipView.H = Long.valueOf(System.currentTimeMillis());
                long jCurrentTimeMillis = System.currentTimeMillis();
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.FlipView");
                Long l16 = flipView.f156542J;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.FlipView");
                flipView.I = Long.valueOf(jCurrentTimeMillis - l16.longValue());
                flipView.A = com.tencent.mm.pluginsdk.ui.tools.i6.f181266a.a(recogQBarOfImageFileResultEvent);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "recog result: " + flipView.A.size(), null);
                FlipView.c(flipView, FlipView.b(flipView), flipView.A);
                if (com.tencent.mm.sdk.platformtools.x8.L0(flipView.A)) {
                    str = "com.tencent.mm.plugin.sns.ui.FlipView";
                } else {
                    if (FlipView.a(flipView) != null) {
                        m04.l1 l1VarA = FlipView.a(flipView);
                        View currentImageView = flipView.getCurrentImageView();
                        ArrayList imageQBarDataList = flipView.A;
                        SnsInfo snsInfoD = FlipView.d(flipView);
                        SnsMethodCalculate.markStartTimeMs("fetchCodeInfo", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
                        kotlin.jvm.internal.o.g(l1VarA, "<this>");
                        kotlin.jvm.internal.o.g(imageQBarDataList, "imageQBarDataList");
                        ImageQBarDataBean imageQBarDataBeanB = m04.r0.b(l1VarA, currentImageView, imageQBarDataList);
                        if (imageQBarDataBeanB != null) {
                            String str3 = imageQBarDataBeanB.f149281d;
                            w80.x1 x1Var = new w80.x1(str3);
                            if (snsInfoD != null) {
                                String userName = snsInfoD.getUserName();
                                str2 = "com.tencent.mm.plugin.sns.ui.FlipView";
                                String strValueOf = String.valueOf(snsInfoD.field_snsId);
                                w80.x1 x1Var2 = new w80.x1(str3);
                                x1Var2.f389784b = 3;
                                x1Var2.f389785c = userName;
                                x1Var2.f389786d = strValueOf;
                                x1Var = x1Var2;
                            } else {
                                str2 = "com.tencent.mm.plugin.sns.ui.FlipView";
                            }
                            ((ScanCodeSheetItemLogic) l1VarA.e()).k(imageQBarDataBeanB.f149282e, x1Var, new m04.p0(l1VarA, currentImageView, imageQBarDataList));
                            SnsMethodCalculate.markEndTimeMs("fetchCodeInfo", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
                        } else {
                            str2 = "com.tencent.mm.plugin.sns.ui.FlipView";
                            int size = imageQBarDataList.size();
                            if (size == 1) {
                                Object obj = imageQBarDataList.get(0);
                                kotlin.jvm.internal.o.f(obj, "get(...)");
                                ImageQBarDataBean imageQBarDataBean = (ImageQBarDataBean) obj;
                                w80.g2 g2VarE = l1VarA.e();
                                String str4 = imageQBarDataBean.f149281d;
                                w80.x1 x1Var3 = new w80.x1(str4);
                                if (snsInfoD != null) {
                                    String userName2 = snsInfoD.getUserName();
                                    String strValueOf2 = String.valueOf(snsInfoD.field_snsId);
                                    w80.x1 x1Var4 = new w80.x1(str4);
                                    x1Var4.f389784b = 3;
                                    x1Var4.f389785c = userName2;
                                    x1Var4.f389786d = strValueOf2;
                                    x1Var3 = x1Var4;
                                }
                                ((ScanCodeSheetItemLogic) g2VarE).k(imageQBarDataBean.f149282e, x1Var3, new m04.q0(l1VarA, currentImageView, imageQBarDataList));
                            } else if (size > 1 && l1VarA.d().i()) {
                                SnsMethodCalculate.markStartTimeMs("setShowQbar", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
                                l1VarA.f301768e = true;
                                SnsMethodCalculate.markEndTimeMs("setShowQbar", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
                                m04.r0.a(l1VarA, currentImageView, imageQBarDataList);
                                l1VarA.m();
                            }
                            SnsMethodCalculate.markEndTimeMs("fetchCodeInfo", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
                        }
                    } else {
                        str2 = "com.tencent.mm.plugin.sns.ui.FlipView";
                    }
                    str = str2;
                    SnsMethodCalculate.markStartTimeMs("access$700", str);
                    q84 q84Var = flipView.f156561y;
                    SnsMethodCalculate.markEndTimeMs("access$700", str);
                    String strB = FlipView.b(flipView);
                    SnsMethodCalculate.markStartTimeMs("access$800", str);
                    String str5 = flipView.f156559w;
                    SnsMethodCalculate.markEndTimeMs("access$800", str);
                    SnsMethodCalculate.markStartTimeMs("access$900", str);
                    String str6 = flipView.f156560x;
                    SnsMethodCalculate.markEndTimeMs("access$900", str);
                    flipView.x(q84Var, strB, str5, str6, 2);
                }
                SnsMethodCalculate.markStartTimeMs("access$302", str);
                flipView.f156558v = null;
                SnsMethodCalculate.markEndTimeMs("access$302", str);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not same filepath", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.FlipView$6 */
    public class AnonymousClass6 extends IListener<RecogQBarOfImageFileFailedEvent> {
        public AnonymousClass6(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1700407223;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
            RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent = (RecogQBarOfImageFileFailedEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
            int i16 = FlipView.U;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
            FlipView flipView = FlipView.this;
            boolean z16 = flipView.f156554r;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "no need to scan image", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
            } else if (FlipView.a(flipView) == null || FlipView.b(flipView) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not in recoging", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
            } else if (recogQBarOfImageFileFailedEvent.f52009g.f212733a.equals(FlipView.b(flipView))) {
                dl.eq eqVar = recogQBarOfImageFileFailedEvent.f52009g;
                if (eqVar.f212735c && eqVar.f212734b == 2) {
                    SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.FlipView");
                    q84 q84Var = flipView.f156561y;
                    SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.FlipView");
                    String strB = FlipView.b(flipView);
                    SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.FlipView");
                    String str = flipView.f156559w;
                    SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.FlipView");
                    SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.FlipView");
                    String str2 = flipView.f156560x;
                    SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.FlipView");
                    flipView.x(q84Var, strB, str, str2, 3);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                } else {
                    FlipView.c(flipView, FlipView.b(flipView), null);
                    SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.FlipView");
                    flipView.f156558v = null;
                    SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.FlipView");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not same filepath", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.FlipView$7 */
    /* loaded from: classes3.dex */
    public class AnonymousClass7 extends IListener<NotifyDealQBarStrResultEvent> {
        public AnonymousClass7(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1280295539;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ImageQBarDataBean imageQBarDataBean;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
            NotifyDealQBarStrResultEvent notifyDealQBarStrResultEvent = (NotifyDealQBarStrResultEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
            int i16 = FlipView.U;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
            FlipView flipView = FlipView.this;
            boolean z16 = flipView.f156554r;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "no need to scan image", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
            } else if (notifyDealQBarStrResultEvent != null) {
                dl.kl klVar = notifyDealQBarStrResultEvent.f51885g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "notify Event: %d", Integer.valueOf(klVar.f213423c));
                Activity activity = klVar.f213422b;
                SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.FlipView");
                Context context = flipView.f156550n;
                SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.FlipView");
                if (activity == ((Activity) context) && (imageQBarDataBean = flipView.B) != null && klVar.f213421a.equals(imageQBarDataBean.f149281d)) {
                    if (klVar.f213423c == 3) {
                        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.FlipView");
                        Context context2 = flipView.f156550n;
                        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.FlipView");
                        ((Activity) context2).finish();
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not the same", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "event is null or not a instant of NotifyDealQBarStrResultEvent", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
            return false;
        }
    }

    public FlipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156543d = 0.0d;
        this.f156544e = 0.0d;
        this.f156545f = 0L;
        this.f156551o = false;
        this.f156552p = 0L;
        this.f156554r = false;
        this.f156555s = false;
        this.f156556t = false;
        this.A = new ArrayList();
        this.B = null;
        this.C = com.tencent.mm.storage.w6.f183865k;
        this.D = 0;
        this.H = 0L;
        this.I = 0L;
        this.f156542J = 0L;
        this.K = new a3(this);
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.L = new IListener<RecogQBarOfImageFileResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.FlipView.5
            public AnonymousClass5(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String str;
                String str2;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                int i16 = FlipView.U;
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
                FlipView flipView = FlipView.this;
                boolean z16 = flipView.f156554r;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "no need to scan image", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                } else if (FlipView.a(flipView) == null || FlipView.b(flipView) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not in recoging", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                } else if (recogQBarOfImageFileResultEvent == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "receive invalid callbak", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                } else if (recogQBarOfImageFileResultEvent.f52010g.f212846a.equals(FlipView.b(flipView))) {
                    flipView.H = Long.valueOf(System.currentTimeMillis());
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.FlipView");
                    Long l16 = flipView.f156542J;
                    SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.FlipView");
                    flipView.I = Long.valueOf(jCurrentTimeMillis - l16.longValue());
                    flipView.A = com.tencent.mm.pluginsdk.ui.tools.i6.f181266a.a(recogQBarOfImageFileResultEvent);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "recog result: " + flipView.A.size(), null);
                    FlipView.c(flipView, FlipView.b(flipView), flipView.A);
                    if (com.tencent.mm.sdk.platformtools.x8.L0(flipView.A)) {
                        str = "com.tencent.mm.plugin.sns.ui.FlipView";
                    } else {
                        if (FlipView.a(flipView) != null) {
                            m04.l1 l1VarA = FlipView.a(flipView);
                            View currentImageView = flipView.getCurrentImageView();
                            ArrayList imageQBarDataList = flipView.A;
                            SnsInfo snsInfoD = FlipView.d(flipView);
                            SnsMethodCalculate.markStartTimeMs("fetchCodeInfo", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
                            kotlin.jvm.internal.o.g(l1VarA, "<this>");
                            kotlin.jvm.internal.o.g(imageQBarDataList, "imageQBarDataList");
                            ImageQBarDataBean imageQBarDataBeanB = m04.r0.b(l1VarA, currentImageView, imageQBarDataList);
                            if (imageQBarDataBeanB != null) {
                                String str3 = imageQBarDataBeanB.f149281d;
                                w80.x1 x1Var = new w80.x1(str3);
                                if (snsInfoD != null) {
                                    String userName = snsInfoD.getUserName();
                                    str2 = "com.tencent.mm.plugin.sns.ui.FlipView";
                                    String strValueOf = String.valueOf(snsInfoD.field_snsId);
                                    w80.x1 x1Var2 = new w80.x1(str3);
                                    x1Var2.f389784b = 3;
                                    x1Var2.f389785c = userName;
                                    x1Var2.f389786d = strValueOf;
                                    x1Var = x1Var2;
                                } else {
                                    str2 = "com.tencent.mm.plugin.sns.ui.FlipView";
                                }
                                ((ScanCodeSheetItemLogic) l1VarA.e()).k(imageQBarDataBeanB.f149282e, x1Var, new m04.p0(l1VarA, currentImageView, imageQBarDataList));
                                SnsMethodCalculate.markEndTimeMs("fetchCodeInfo", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
                            } else {
                                str2 = "com.tencent.mm.plugin.sns.ui.FlipView";
                                int size = imageQBarDataList.size();
                                if (size == 1) {
                                    Object obj = imageQBarDataList.get(0);
                                    kotlin.jvm.internal.o.f(obj, "get(...)");
                                    ImageQBarDataBean imageQBarDataBean = (ImageQBarDataBean) obj;
                                    w80.g2 g2VarE = l1VarA.e();
                                    String str4 = imageQBarDataBean.f149281d;
                                    w80.x1 x1Var3 = new w80.x1(str4);
                                    if (snsInfoD != null) {
                                        String userName2 = snsInfoD.getUserName();
                                        String strValueOf2 = String.valueOf(snsInfoD.field_snsId);
                                        w80.x1 x1Var4 = new w80.x1(str4);
                                        x1Var4.f389784b = 3;
                                        x1Var4.f389785c = userName2;
                                        x1Var4.f389786d = strValueOf2;
                                        x1Var3 = x1Var4;
                                    }
                                    ((ScanCodeSheetItemLogic) g2VarE).k(imageQBarDataBean.f149282e, x1Var3, new m04.q0(l1VarA, currentImageView, imageQBarDataList));
                                } else if (size > 1 && l1VarA.d().i()) {
                                    SnsMethodCalculate.markStartTimeMs("setShowQbar", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
                                    l1VarA.f301768e = true;
                                    SnsMethodCalculate.markEndTimeMs("setShowQbar", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
                                    m04.r0.a(l1VarA, currentImageView, imageQBarDataList);
                                    l1VarA.m();
                                }
                                SnsMethodCalculate.markEndTimeMs("fetchCodeInfo", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
                            }
                        } else {
                            str2 = "com.tencent.mm.plugin.sns.ui.FlipView";
                        }
                        str = str2;
                        SnsMethodCalculate.markStartTimeMs("access$700", str);
                        q84 q84Var = flipView.f156561y;
                        SnsMethodCalculate.markEndTimeMs("access$700", str);
                        String strB = FlipView.b(flipView);
                        SnsMethodCalculate.markStartTimeMs("access$800", str);
                        String str5 = flipView.f156559w;
                        SnsMethodCalculate.markEndTimeMs("access$800", str);
                        SnsMethodCalculate.markStartTimeMs("access$900", str);
                        String str6 = flipView.f156560x;
                        SnsMethodCalculate.markEndTimeMs("access$900", str);
                        flipView.x(q84Var, strB, str5, str6, 2);
                    }
                    SnsMethodCalculate.markStartTimeMs("access$302", str);
                    flipView.f156558v = null;
                    SnsMethodCalculate.markEndTimeMs("access$302", str);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not same filepath", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                return false;
            }
        };
        this.M = new IListener<RecogQBarOfImageFileFailedEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.FlipView.6
            public AnonymousClass6(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1700407223;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent = (RecogQBarOfImageFileFailedEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                int i16 = FlipView.U;
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
                FlipView flipView = FlipView.this;
                boolean z16 = flipView.f156554r;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "no need to scan image", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                } else if (FlipView.a(flipView) == null || FlipView.b(flipView) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not in recoging", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                } else if (recogQBarOfImageFileFailedEvent.f52009g.f212733a.equals(FlipView.b(flipView))) {
                    dl.eq eqVar = recogQBarOfImageFileFailedEvent.f52009g;
                    if (eqVar.f212735c && eqVar.f212734b == 2) {
                        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.FlipView");
                        q84 q84Var = flipView.f156561y;
                        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.FlipView");
                        String strB = FlipView.b(flipView);
                        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.FlipView");
                        String str = flipView.f156559w;
                        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.FlipView");
                        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.FlipView");
                        String str2 = flipView.f156560x;
                        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.FlipView");
                        flipView.x(q84Var, strB, str, str2, 3);
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                    } else {
                        FlipView.c(flipView, FlipView.b(flipView), null);
                        SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.FlipView");
                        flipView.f156558v = null;
                        SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.FlipView");
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not same filepath", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                return false;
            }
        };
        this.N = new IListener<NotifyDealQBarStrResultEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.FlipView.7
            public AnonymousClass7(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1280295539;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ImageQBarDataBean imageQBarDataBean;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                NotifyDealQBarStrResultEvent notifyDealQBarStrResultEvent = (NotifyDealQBarStrResultEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                int i16 = FlipView.U;
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
                FlipView flipView = FlipView.this;
                boolean z16 = flipView.f156554r;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "no need to scan image", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                } else if (notifyDealQBarStrResultEvent != null) {
                    dl.kl klVar = notifyDealQBarStrResultEvent.f51885g;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "notify Event: %d", Integer.valueOf(klVar.f213423c));
                    Activity activity = klVar.f213422b;
                    SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.FlipView");
                    Context context2 = flipView.f156550n;
                    SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.FlipView");
                    if (activity == ((Activity) context2) && (imageQBarDataBean = flipView.B) != null && klVar.f213421a.equals(imageQBarDataBean.f149281d)) {
                        if (klVar.f213423c == 3) {
                            SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.FlipView");
                            Context context22 = flipView.f156550n;
                            SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.FlipView");
                            ((Activity) context22).finish();
                        }
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not the same", null);
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "event is null or not a instant of NotifyDealQBarStrResultEvent", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                return false;
            }
        };
        this.P = null;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = null;
        p(context);
    }

    public static /* synthetic */ m04.l1 a(FlipView flipView) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.FlipView");
        m04.l1 l1Var = flipView.f156557u;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.FlipView");
        return l1Var;
    }

    public static /* synthetic */ String b(FlipView flipView) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.FlipView");
        String str = flipView.f156558v;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.FlipView");
        return str;
    }

    public static void c(final FlipView flipView, final String str, final List list) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.FlipView");
        flipView.getClass();
        SnsMethodCalculate.markStartTimeMs("dispatchCodeScanned", "com.tencent.mm.plugin.sns.ui.FlipView");
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.FlipView$$g
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = FlipView.U;
                FlipView flipView2 = this.f156580d;
                flipView2.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$dispatchCodeScanned$5", "com.tencent.mm.plugin.sns.ui.FlipView");
                if (flipView2.R == null) {
                    SnsMethodCalculate.markEndTimeMs("lambda$dispatchCodeScanned$5", "com.tencent.mm.plugin.sns.ui.FlipView");
                    return;
                }
                Iterator it = new ArrayList(flipView2.R).iterator();
                while (it.hasNext()) {
                    m04.b0 b0Var = (m04.b0) ((d3) it.next());
                    b0Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("onCodeScanned", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3$isGranted$2$scanCodeListener$1");
                    StringBuilder sb6 = new StringBuilder("onCodeScanned, mediaPath: ");
                    String str2 = str;
                    sb6.append(str2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_FlipView", sb6.toString(), null);
                    if (kotlin.jvm.internal.o.b(str2, b0Var.f301677a)) {
                        ((di5.l) b0Var.f301678b.f292782d).invoke(Boolean.valueOf(((ra1.p) b0Var.f301679c).aa(list)));
                        SnsMethodCalculate.markEndTimeMs("onCodeScanned", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3$isGranted$2$scanCodeListener$1");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("onCodeScanned", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3$isGranted$2$scanCodeListener$1");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("lambda$dispatchCodeScanned$5", "com.tencent.mm.plugin.sns.ui.FlipView");
            }
        };
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        }
        ((rd5.t0) rd5.t0.f344539d).B(runnable);
        SnsMethodCalculate.markEndTimeMs("dispatchCodeScanned", "com.tencent.mm.plugin.sns.ui.FlipView");
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    public static /* synthetic */ SnsInfo d(FlipView flipView) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.FlipView");
        SnsInfo snsInfo = flipView.getSnsInfo();
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.FlipView");
        return snsInfo;
    }

    private String getMediaPath() {
        SnsMethodCalculate.markStartTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.FlipView");
        String strB = m04.x0.b(this.P, this.Q);
        SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.FlipView");
        return strB;
    }

    private ImageQBarDataBean getQBarDataOnCurrentDisplay() {
        SnsMethodCalculate.markStartTimeMs("getQBarDataOnCurrentDisplay", "com.tencent.mm.plugin.sns.ui.FlipView");
        Object obj = com.tencent.mm.plugin.scanner.b0.a(this.f156550n, getCurrentImageView(), this.A, 0).f319907d;
        ImageQBarDataBean imageQBarDataBean = ((ArrayList) obj).size() == 1 ? (ImageQBarDataBean) ((ArrayList) obj).get(0) : null;
        SnsMethodCalculate.markEndTimeMs("getQBarDataOnCurrentDisplay", "com.tencent.mm.plugin.sns.ui.FlipView");
        return imageQBarDataBean;
    }

    private SnsInfo getSnsInfo() {
        SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.FlipView");
        if (this instanceof SnsInfoFlip) {
            if (((SnsInfoFlip) this).getFromScene().f183870a.equals(com.tencent.mm.storage.w6.f183857c.f183870a)) {
                SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(this.f156559w);
                SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.FlipView");
                return snsInfoJ1;
            }
            String str = this.f156559w;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "getFetchCodeInfoParam of SnsInfoFlip, getSnsInfo failed: ".concat(str), null);
        }
        SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.FlipView");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m(java.lang.String r12, android.content.Context r13) {
        /*
            java.lang.String r0 = "MicroMsg.FlipView"
            java.lang.String r1 = "getImagePath"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ui.FlipView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            r3 = 0
            if (r12 == 0) goto Lba
            java.lang.String r4 = ""
            boolean r5 = r12.equals(r4)
            if (r5 != 0) goto Lba
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = vj0.b.m()
            r5.append(r6)
            int r6 = r12.hashCode()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.String r7 = "jpg"
            java.lang.String r8 = "image"
            java.lang.Object[] r6 = new java.lang.Object[]{r8, r6, r7}
            java.lang.String r7 = "%s%d.%s"
            java.lang.String r6 = java.lang.String.format(r7, r6)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.vfs.r6 r6 = new com.tencent.mm.vfs.r6
            android.content.Context r7 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.io.File r7 = r7.getCacheDir()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "tmp"
            r8.<init>(r9)
            long r9 = java.lang.System.currentTimeMillis()
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r6.<init>(r7, r8)
            java.lang.String r6 = r6.o()
            r7 = 0
            long r8 = com.tencent.mm.vfs.w6.d(r12, r6, r7)
            r10 = 0
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 >= 0) goto L6f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r3
        L6f:
            boolean r8 = com.tencent.mm.sdk.platformtools.MMNativeJpeg.isProgressive(r6)
            if (r8 == 0) goto La4
            android.graphics.Bitmap r8 = com.tencent.mm.sdk.platformtools.MMNativeJpeg.decodeAsBitmap(r6)     // Catch: java.lang.Throwable -> L8a java.lang.OutOfMemoryError -> L8c java.io.FileNotFoundException -> L93
            if (r8 == 0) goto L85
            com.tencent.mm.plugin.sns.ui.z2 r9 = new com.tencent.mm.plugin.sns.ui.z2     // Catch: java.lang.Throwable -> L8a java.lang.OutOfMemoryError -> L8c java.io.FileNotFoundException -> L93
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L8a java.lang.OutOfMemoryError -> L8c java.io.FileNotFoundException -> L93
            com.tencent.mm.sdk.platformtools.x.k0(r5, r9)     // Catch: java.lang.Throwable -> L8a java.lang.OutOfMemoryError -> L8c java.io.FileNotFoundException -> L93
            r0 = 1
            goto L86
        L85:
            r0 = r7
        L86:
            com.tencent.mm.vfs.w6.h(r6)
            goto La5
        L8a:
            r12 = move-exception
            goto L9d
        L8c:
            r8 = move-exception
            java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L8a
            com.tencent.mm.sdk.platformtools.m2.n(r0, r8, r4, r9)     // Catch: java.lang.Throwable -> L8a
            goto L99
        L93:
            r8 = move-exception
            java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L8a
            com.tencent.mm.sdk.platformtools.m2.n(r0, r8, r4, r9)     // Catch: java.lang.Throwable -> L8a
        L99:
            com.tencent.mm.vfs.w6.h(r6)
            goto La4
        L9d:
            com.tencent.mm.vfs.w6.h(r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            throw r12
        La4:
            r0 = r7
        La5:
            if (r0 != 0) goto Lb3
            long r6 = com.tencent.mm.vfs.w6.d(r12, r5, r7)
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 >= 0) goto Lb3
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r3
        Lb3:
            mt4.c.f(r5, r13)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r5
        Lba:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.FlipView.m(java.lang.String, android.content.Context):java.lang.String");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.FlipView");
        if (motionEvent.getAction() == 0) {
            this.f156543d = motionEvent.getX();
            this.f156544e = motionEvent.getY();
            this.f156545f = System.currentTimeMillis();
            if (motionEvent.getPointerCount() == 1) {
                this.f156551o = false;
            }
        }
        if (motionEvent.getPointerCount() > 1) {
            this.f156551o = true;
        }
        if (motionEvent.getAction() == 1 && !this.f156551o) {
            System.currentTimeMillis();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j16 = jElapsedRealtime - this.f156552p;
            a3 a3Var = this.K;
            if (j16 < 300) {
                this.f156548i.removeCallbacks(a3Var);
                this.f156548i.post(new w2(this));
                boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.FlipView");
                return zDispatchTouchEvent;
            }
            this.f156552p = jElapsedRealtime;
            if (System.currentTimeMillis() - this.f156545f < 500 && Math.abs(motionEvent.getX() - this.f156543d) <= 10.0d && Math.abs(motionEvent.getY() - this.f156544e) <= 10.0d && motionEvent.getY() > 110.0f && motionEvent.getY() < this.f156549m - 100) {
                float x16 = motionEvent.getX();
                float y16 = motionEvent.getY();
                a3Var.getClass();
                SnsMethodCalculate.markStartTimeMs("setXY", "com.tencent.mm.plugin.sns.ui.FlipView$ClickRunnable");
                a3Var.f157989d = x16;
                a3Var.f157990e = y16;
                SnsMethodCalculate.markEndTimeMs("setXY", "com.tencent.mm.plugin.sns.ui.FlipView$ClickRunnable");
                this.f156548i.postDelayed(a3Var, 10L);
            }
        }
        boolean zDispatchTouchEvent2 = super.dispatchTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.FlipView");
        return zDispatchTouchEvent2;
    }

    public void e(c3 c3Var) {
        SnsMethodCalculate.markStartTimeMs("addMediaChangeListener", "com.tencent.mm.plugin.sns.ui.FlipView");
        if (this.T == null) {
            this.T = new ArrayList();
        }
        this.T.add(c3Var);
        SnsMethodCalculate.markEndTimeMs("addMediaChangeListener", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    public final void f(List list, List list2, List list3, final q84 q84Var, final SnsInfo snsInfo, final String str, final String str2, final String str3, int i16) {
        SnsMethodCalculate.markStartTimeMs("dealSheetInternal", "com.tencent.mm.plugin.sns.ui.FlipView");
        this.f156557u.n(list, list2, new FlipView$$b());
        this.f156557u.k(new di5.a() { // from class: com.tencent.mm.plugin.sns.ui.FlipView$$c
            @Override // di5.a
            public final Object invoke() {
                int i17 = FlipView.U;
                FlipView flipView = this.f156565d;
                flipView.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$dealSheetInternal$1", "com.tencent.mm.plugin.sns.ui.FlipView");
                e3 e3Var = flipView.E;
                if (e3Var != null) {
                    e3Var.b();
                }
                CancelRecogImageFileEvent cancelRecogImageFileEvent = new CancelRecogImageFileEvent();
                cancelRecogImageFileEvent.f51373g.f213968a = flipView.f156562z;
                cancelRecogImageFileEvent.e();
                flipView.f156557u = null;
                flipView.f156558v = null;
                flipView.f156559w = "";
                flipView.f156560x = null;
                flipView.f156561y = null;
                flipView.B = null;
                flipView.A.clear();
                SnsMethodCalculate.markEndTimeMs("lambda$dealSheetInternal$1", "com.tencent.mm.plugin.sns.ui.FlipView");
                return null;
            }
        });
        this.f156557u.j(new tw4.t4() { // from class: com.tencent.mm.plugin.sns.ui.FlipView$$d
            @Override // tw4.t4
            public final void onMMMenuItemSelected(MenuItem menuItem, int i17) throws Resources.NotFoundException {
                int i18 = FlipView.U;
                FlipView flipView = this.f156566d;
                flipView.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$dealSheetInternal$2", "com.tencent.mm.plugin.sns.ui.FlipView");
                boolean zW = flipView.w();
                String str4 = str3;
                q84 q84Var2 = q84Var;
                if (zW) {
                    flipView.j(snsInfo, str4, menuItem, q84Var2);
                } else {
                    SnsMethodCalculate.markStartTimeMs("doFootSheetClick", "com.tencent.mm.plugin.sns.ui.FlipView");
                    flipView.j(com.tencent.mm.plugin.sns.model.l4.ic().J1(str2), str4, menuItem, q84Var2);
                    SnsMethodCalculate.markEndTimeMs("doFootSheetClick", "com.tencent.mm.plugin.sns.ui.FlipView");
                }
                SnsMethodCalculate.markEndTimeMs("lambda$dealSheetInternal$2", "com.tencent.mm.plugin.sns.ui.FlipView");
            }
        });
        this.f156557u.l(new tw4.t4() { // from class: com.tencent.mm.plugin.sns.ui.FlipView$$e
            @Override // tw4.t4
            public final void onMMMenuItemSelected(MenuItem menuItem, int i17) {
                q84 q84Var2 = q84Var;
                String str4 = str2;
                SnsInfo snsInfo2 = snsInfo;
                String str5 = str;
                String str6 = str3;
                int i18 = FlipView.U;
                FlipView flipView = this.f156571d;
                flipView.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$dealSheetInternal$3", "com.tencent.mm.plugin.sns.ui.FlipView");
                if (flipView.w()) {
                    flipView.t(q84Var2, menuItem, str4, snsInfo2, str5, str6);
                } else {
                    SnsMethodCalculate.markStartTimeMs("onMenuItemSelected", "com.tencent.mm.plugin.sns.ui.FlipView");
                    flipView.t(q84Var2, menuItem, str4, com.tencent.mm.plugin.sns.model.l4.ic().J1(str4), str5, str6);
                    SnsMethodCalculate.markEndTimeMs("onMenuItemSelected", "com.tencent.mm.plugin.sns.ui.FlipView");
                }
                SnsMethodCalculate.markEndTimeMs("lambda$dealSheetInternal$3", "com.tencent.mm.plugin.sns.ui.FlipView");
            }
        });
        this.f156557u.m();
        e3 e3Var = this.E;
        if (e3Var != null) {
            e3Var.a(list3);
        }
        if (this.f156554r && i16 != 2) {
            rg0.j1.i();
            if (rg0.j1.n().f345592b.o() != 0) {
                this.f156558v = str;
                this.f156559w = str2;
                this.f156560x = str3;
                this.f156561y = q84Var;
                this.f156562z = System.currentTimeMillis();
                this.f156542J = Long.valueOf(System.currentTimeMillis());
                z04.d.a(this.f156550n, this.f156562z, getCurrentImageView(), str, i16 == 3, str3, q84Var);
            }
        }
        SnsMethodCalculate.markEndTimeMs("dealSheetInternal", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(com.tencent.mm.plugin.scanner.ImageQBarDataBean r11, com.tencent.mm.plugin.sns.storage.SnsInfo r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.FlipView.g(com.tencent.mm.plugin.scanner.ImageQBarDataBean, com.tencent.mm.plugin.sns.storage.SnsInfo, java.lang.String):void");
    }

    public com.tencent.mm.ui.widget.dialog.i1 getBottomSheet() {
        SnsMethodCalculate.markStartTimeMs("getBottomSheet", "com.tencent.mm.plugin.sns.ui.FlipView");
        m04.l1 l1Var = this.f156557u;
        if (l1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "getBottomSheet, mShareSheet is null", null);
            SnsMethodCalculate.markEndTimeMs("getBottomSheet", "com.tencent.mm.plugin.sns.ui.FlipView");
            return null;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1VarD = l1Var.d();
        SnsMethodCalculate.markEndTimeMs("getBottomSheet", "com.tencent.mm.plugin.sns.ui.FlipView");
        return i1VarD;
    }

    public q84 getCntMedia() {
        SnsMethodCalculate.markStartTimeMs("getCntMedia", "com.tencent.mm.plugin.sns.ui.FlipView");
        SnsMethodCalculate.markEndTimeMs("getCntMedia", "com.tencent.mm.plugin.sns.ui.FlipView");
        return null;
    }

    public View getCurrentImageView() {
        SnsMethodCalculate.markStartTimeMs("getCurrentImageView", "com.tencent.mm.plugin.sns.ui.FlipView");
        SnsMethodCalculate.markEndTimeMs("getCurrentImageView", "com.tencent.mm.plugin.sns.ui.FlipView");
        return null;
    }

    public m04.g getCurrentMaterialInfo() {
        SnsMethodCalculate.markStartTimeMs("getCurrentMaterialInfo", "com.tencent.mm.plugin.sns.ui.FlipView");
        String str = this.P;
        q84 q84Var = this.Q;
        m04.r rVar = m04.r.f301827a;
        SnsMethodCalculate.markStartTimeMs("buildMaterialInfo", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
        m04.g gVarA = m04.r.a(m04.x0.d(str), q84Var);
        SnsMethodCalculate.markEndTimeMs("buildMaterialInfo", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
        SnsMethodCalculate.markEndTimeMs("getCurrentMaterialInfo", "com.tencent.mm.plugin.sns.ui.FlipView");
        return gVarA;
    }

    public String getCurrentMaterialPath() {
        SnsMethodCalculate.markStartTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.FlipView");
        String mediaPath = getMediaPath();
        SnsMethodCalculate.markEndTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.FlipView");
        return mediaPath;
    }

    public abstract MMViewPager getGallery();

    public abstract int getPosition();

    public abstract String getSelectedMediaId();

    public abstract long getSnsId();

    public final void h(final String str, final boolean z16) {
        SnsMethodCalculate.markStartTimeMs("dispatchDownloadFinish", "com.tencent.mm.plugin.sns.ui.FlipView");
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.FlipView$$f
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = FlipView.U;
                FlipView flipView = this.f156577d;
                flipView.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$dispatchDownloadFinish$6", "com.tencent.mm.plugin.sns.ui.FlipView");
                if (flipView.S == null) {
                    SnsMethodCalculate.markEndTimeMs("lambda$dispatchDownloadFinish$6", "com.tencent.mm.plugin.sns.ui.FlipView");
                    return;
                }
                Iterator it = new ArrayList(flipView.S).iterator();
                while (it.hasNext()) {
                    ((b3) it.next()).q(str, z16);
                }
                SnsMethodCalculate.markEndTimeMs("lambda$dispatchDownloadFinish$6", "com.tencent.mm.plugin.sns.ui.FlipView");
            }
        };
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
            SnsMethodCalculate.markEndTimeMs("dispatchDownloadFinish", "com.tencent.mm.plugin.sns.ui.FlipView");
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(runnable);
            SnsMethodCalculate.markEndTimeMs("dispatchDownloadFinish", "com.tencent.mm.plugin.sns.ui.FlipView");
        }
    }

    public abstract boolean i(float f16, float f17);

    public final void j(SnsInfo snsInfo, String str, MenuItem menuItem, q84 q84Var) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("doFootSheetClick", "com.tencent.mm.plugin.sns.ui.FlipView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "request deal QBAR string", null);
        m04.l1 l1Var = this.f156557u;
        if (l1Var != null && l1Var.g()) {
            this.f156557u.d().t();
        }
        if (snsInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "error beacause info null", null);
            SnsMethodCalculate.markEndTimeMs("doFootSheetClick", "com.tencent.mm.plugin.sns.ui.FlipView");
        } else if (menuItem.getItemId() == 1021) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1.f11528a.n(getContext(), q84Var.f408133z1.f404697d, true);
            SnsMethodCalculate.markEndTimeMs("doFootSheetClick", "com.tencent.mm.plugin.sns.ui.FlipView");
        } else {
            if (this.A.size() > 0) {
                com.tencent.mm.plugin.scanner.b0.b(this.f156550n, getCurrentImageView(), this.A, 0, new y2(this, snsInfo, str));
            }
            SnsMethodCalculate.markEndTimeMs("doFootSheetClick", "com.tencent.mm.plugin.sns.ui.FlipView");
        }
    }

    public List k(String str) {
        SnsMethodCalculate.markStartTimeMs("getCodeScanResult", "com.tencent.mm.plugin.sns.ui.FlipView");
        String mediaPath = getMediaPath();
        if (!str.equals(mediaPath)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "getCodeScanResult, mediaPath: %s, curMediaPath: %s", str, mediaPath);
            SnsMethodCalculate.markEndTimeMs("getCodeScanResult", "com.tencent.mm.plugin.sns.ui.FlipView");
            return null;
        }
        if (this.f156558v != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "getCodeScanResult, recognizingFilePath not null", null);
            SnsMethodCalculate.markEndTimeMs("getCodeScanResult", "com.tencent.mm.plugin.sns.ui.FlipView");
            return null;
        }
        ArrayList arrayList = this.A;
        SnsMethodCalculate.markEndTimeMs("getCodeScanResult", "com.tencent.mm.plugin.sns.ui.FlipView");
        return arrayList;
    }

    public boolean l(String str) {
        SnsMethodCalculate.markStartTimeMs("getDownloadResult", "com.tencent.mm.plugin.sns.ui.FlipView");
        String mediaPath = getMediaPath();
        if (str.equals(mediaPath)) {
            boolean zK = com.tencent.mm.vfs.w6.k(str);
            SnsMethodCalculate.markEndTimeMs("getDownloadResult", "com.tencent.mm.plugin.sns.ui.FlipView");
            return zK;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "getDownloadResult, mediaPath: %s, curMediaPath: %s", str, mediaPath);
        SnsMethodCalculate.markEndTimeMs("getDownloadResult", "com.tencent.mm.plugin.sns.ui.FlipView");
        return false;
    }

    public void n(String str) {
        SnsMethodCalculate.markStartTimeMs("gotoPhotoEditUI", "com.tencent.mm.plugin.sns.ui.FlipView");
        if (com.tencent.mm.vfs.w6.k(str)) {
            RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(str, "");
            if (this.C != null) {
                VideoCaptureReportInfo videoCaptureReportInfo = new VideoCaptureReportInfo();
                videoCaptureReportInfo.f146476d = -1;
                recordConfigProviderB.I = videoCaptureReportInfo;
            }
            ri3.e.f346385a.a(recordConfigProviderB);
            gi3.i.f247264a.f(getContext(), 0, R.anim.e0, -1, recordConfigProviderB, 1, 2);
        }
        SnsMethodCalculate.markEndTimeMs("gotoPhotoEditUI", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    public void o(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("gotoPhotoEditUI", "com.tencent.mm.plugin.sns.ui.FlipView");
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("gotoPhotoEditUI", "com.tencent.mm.plugin.sns.ui.FlipView");
            return;
        }
        String strL = com.tencent.mm.plugin.sns.model.i1.l(q84Var);
        if (com.tencent.mm.vfs.w6.k(strL)) {
            n(strL);
        }
        SnsMethodCalculate.markEndTimeMs("gotoPhotoEditUI", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.FlipView");
        h(m04.x0.a(str), z16);
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.FlipView");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.FlipView");
        h(m04.x0.a(str), z16);
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.FlipView");
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.FlipView");
        SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.FlipView");
        return true;
    }

    public final void p(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.FlipView");
        this.f156550n = context;
        this.f156548i = new com.tencent.mm.sdk.platformtools.q3();
        SnsMethodCalculate.markStartTimeMs("initDM", "com.tencent.mm.plugin.sns.ui.FlipView");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) this.f156550n).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.f156549m = displayMetrics.heightPixels;
        SnsMethodCalculate.markEndTimeMs("initDM", "com.tencent.mm.plugin.sns.ui.FlipView");
        this.L.alive();
        this.M.alive();
        this.N.alive();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    public final List q(String str, SnsInfo snsInfo, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("initMenuItem", "com.tencent.mm.plugin.sns.ui.FlipView");
        ArrayList arrayList = new ArrayList();
        if (snsInfo.getTypeFlag() != 21) {
            arrayList.add(1003);
            oq4.l.g("favorite");
            arrayList.add(1006);
            if (snsInfo.isPhoto()) {
                ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
                if (pw3.x0.o0(this.D)) {
                    ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
                    if (!mh4.l2.l()) {
                        if (snsInfo.getTimeLine().isExcerpt || !((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).ma(2, 2)) {
                            arrayList.add(1010);
                        } else {
                            arrayList.add(Integer.valueOf(TXLiveConstants.PUSH_EVT_ROOM_USERLIST));
                            if (z16) {
                                ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).sa(2, 2, tb0.o0.f362981d);
                            }
                        }
                        m04.l1 l1Var = this.f156557u;
                        l1Var.getClass();
                        SnsMethodCalculate.markStartTimeMs("getShowQbar", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
                        boolean z17 = l1Var.f301768e;
                        SnsMethodCalculate.markEndTimeMs("getShowQbar", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
                        if (!z17) {
                            ChatImageWebSearchActionStruct chatImageWebSearchActionStruct = new ChatImageWebSearchActionStruct();
                            chatImageWebSearchActionStruct.t("");
                            chatImageWebSearchActionStruct.r(pw3.x0.t0(getSnsId()));
                            chatImageWebSearchActionStruct.f52909f = pw3.x0.J(this.D);
                            chatImageWebSearchActionStruct.f52908e = 1;
                            chatImageWebSearchActionStruct.f52910g = 81;
                            chatImageWebSearchActionStruct.q("");
                            chatImageWebSearchActionStruct.p("");
                            chatImageWebSearchActionStruct.s(rj.k.e(str));
                            chatImageWebSearchActionStruct.f52916m = System.currentTimeMillis();
                            chatImageWebSearchActionStruct.k();
                            ((sb0.w2) ((tb0.z0) bv4.n0.c(tb0.z0.class))).getClass();
                            mh4.e3.m(chatImageWebSearchActionStruct);
                        }
                    }
                }
            }
        } else if (!snsInfo.getUserName().equals(nt0.w1.s())) {
            arrayList.add(1004);
        }
        SnsMethodCalculate.markEndTimeMs("initMenuItem", "com.tencent.mm.plugin.sns.ui.FlipView");
        return arrayList;
    }

    public final List r(String str, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("initSecondMenu", "com.tencent.mm.plugin.sns.ui.FlipView");
        ArrayList arrayList = new ArrayList();
        int i16 = snsInfo.field_type;
        if (i16 == 15 || i16 == 5) {
            arrayList.add(1002);
        } else if (snsInfo.isPhoto()) {
            arrayList.add(1002);
            if (!com.tencent.mm.plugin.sns.storage.r2.e(str)) {
                arrayList.add(1012);
            }
            if (this.f156555s) {
                arrayList.add(1009);
                GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
                galleryTranslateReportStruct.f55481e = 2L;
                if (s()) {
                    galleryTranslateReportStruct.f55482f = 6L;
                } else {
                    galleryTranslateReportStruct.f55482f = 7L;
                }
                q84 cntMedia = getCntMedia();
                if (cntMedia != null) {
                    galleryTranslateReportStruct.q(cntMedia.f408102g);
                }
                galleryTranslateReportStruct.k();
            }
            if (this.f156556t) {
                arrayList.add(1011);
            }
        } else {
            arrayList.add(1014);
        }
        ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
        exDeviceHaveBindNetworkDeviceEvent.f51489g.f212579c = str;
        exDeviceHaveBindNetworkDeviceEvent.e();
        if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
            arrayList.add(1008);
        }
        SnsMethodCalculate.markEndTimeMs("initSecondMenu", "com.tencent.mm.plugin.sns.ui.FlipView");
        return arrayList;
    }

    public abstract boolean s();

    public void setNeedOCRImg(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setNeedOCRImg", "com.tencent.mm.plugin.sns.ui.FlipView");
        this.f156556t = z16;
        SnsMethodCalculate.markEndTimeMs("setNeedOCRImg", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    public void setNeedScanImage(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setNeedScanImage", "com.tencent.mm.plugin.sns.ui.FlipView");
        this.f156554r = z16;
        SnsMethodCalculate.markEndTimeMs("setNeedScanImage", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    public void setNeedTranslationImg(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setNeedTranslationImg", "com.tencent.mm.plugin.sns.ui.FlipView");
        this.f156555s = z16;
        SnsMethodCalculate.markEndTimeMs("setNeedTranslationImg", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        SnsMethodCalculate.markStartTimeMs("setOnLongClickListener", "com.tencent.mm.plugin.sns.ui.FlipView");
        this.F = onLongClickListener;
        SnsMethodCalculate.markEndTimeMs("setOnLongClickListener", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    public void setOnMenuShowListener(e3 e3Var) {
        SnsMethodCalculate.markStartTimeMs("setOnMenuShowListener", "com.tencent.mm.plugin.sns.ui.FlipView");
        this.E = e3Var;
        SnsMethodCalculate.markEndTimeMs("setOnMenuShowListener", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    public void setOnMultiCodeListener(f3 f3Var) {
        SnsMethodCalculate.markStartTimeMs("setOnMultiCodeListener", "com.tencent.mm.plugin.sns.ui.FlipView");
        this.G = f3Var;
        SnsMethodCalculate.markEndTimeMs("setOnMultiCodeListener", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    public final void t(q84 q84Var, MenuItem menuItem, String str, SnsInfo snsInfo, final String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemSelected", "com.tencent.mm.plugin.sns.ui.FlipView");
        e3 e3Var = this.E;
        if (e3Var != null) {
            e3Var.b();
        }
        if (snsInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "error beacause info null", null);
            SnsMethodCalculate.markEndTimeMs("onMenuItemSelected", "com.tencent.mm.plugin.sns.ui.FlipView");
            return;
        }
        int itemId = menuItem.getItemId();
        if (itemId != 1006) {
            if (itemId != 1020) {
                switch (itemId) {
                    case 1002:
                        if (snsInfo.field_type == 15) {
                            SnsMethodCalculate.markStartTimeMs("saveVideo", "com.tencent.mm.plugin.sns.ui.FlipView");
                            SnsVideoMenuEvent snsVideoMenuEvent = new SnsVideoMenuEvent();
                            dl.fx fxVar = snsVideoMenuEvent.f52191g;
                            fxVar.f212870a = 3;
                            fxVar.f212873d = str;
                            snsVideoMenuEvent.e();
                            SnsMethodCalculate.markEndTimeMs("saveVideo", "com.tencent.mm.plugin.sns.ui.FlipView");
                            SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 2 6", null);
                            MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct = new MsgFullScreenOperateReportStruct();
                            msgFullScreenOperateReportStruct.f56364e = 2;
                            msgFullScreenOperateReportStruct.f56363d = 6;
                            msgFullScreenOperateReportStruct.f56365f = 3L;
                            msgFullScreenOperateReportStruct.k();
                            SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                            break;
                        } else {
                            SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 1 6", null);
                            MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct2 = new MsgFullScreenOperateReportStruct();
                            msgFullScreenOperateReportStruct2.f56364e = 1;
                            msgFullScreenOperateReportStruct2.f56363d = 6;
                            msgFullScreenOperateReportStruct2.f56365f = 3L;
                            msgFullScreenOperateReportStruct2.k();
                            SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                            if (snsInfo.field_type == 54 && q84Var.X != null) {
                                fz3.e eVar = fz3.e.f234392a;
                                SnsMethodCalculate.markStartTimeMs("enableSaveLivePhoto", "com.tencent.mm.plugin.sns.ui.improve.config.SnsLivePhotoConfig");
                                boolean z16 = eVar.a() && fz3.e.f234398g;
                                SnsMethodCalculate.markEndTimeMs("enableSaveLivePhoto", "com.tencent.mm.plugin.sns.ui.improve.config.SnsLivePhotoConfig");
                                if (z16) {
                                    int i16 = q84Var.Y;
                                    SnsMethodCalculate.markStartTimeMs("saveLivePhoto", "com.tencent.mm.plugin.sns.ui.FlipView");
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "saveLivePhoto position %d index: %d", Integer.valueOf(getPosition()), Integer.valueOf(i16));
                                    SnsLivePhotoMenuEvent snsLivePhotoMenuEvent = new SnsLivePhotoMenuEvent();
                                    dl.cw cwVar = snsLivePhotoMenuEvent.f52162g;
                                    cwVar.f212518a = 3;
                                    cwVar.f212519b = str;
                                    cwVar.f212520c = i16;
                                    snsLivePhotoMenuEvent.e();
                                    SnsMethodCalculate.markEndTimeMs("saveLivePhoto", "com.tencent.mm.plugin.sns.ui.FlipView");
                                    SnsMethodCalculate.markEndTimeMs("onMenuItemSelected", "com.tencent.mm.plugin.sns.ui.FlipView");
                                    return;
                                }
                            }
                            pw3.x0.z0(str2, this.f156550n);
                            SnsMethodCalculate.markStartTimeMs("reportExportAsync", "com.tencent.mm.plugin.sns.ui.FlipView");
                            ((rd5.t0) rd5.t0.f344539d).h(new x2(this), "SnsImgExportReport");
                            SnsMethodCalculate.markEndTimeMs("reportExportAsync", "com.tencent.mm.plugin.sns.ui.FlipView");
                            break;
                        }
                    case 1003:
                        if (snsInfo.field_type == 15) {
                            com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), str3);
                            pw3.x0.W((q84) snsInfo.getTimeLine().ContentObj.f408750h.get(0));
                            SnsMethodCalculate.markStartTimeMs("sendVideo", "com.tencent.mm.plugin.sns.ui.FlipView");
                            SnsVideoMenuEvent snsVideoMenuEvent2 = new SnsVideoMenuEvent();
                            dl.fx fxVar2 = snsVideoMenuEvent2.f52191g;
                            fxVar2.f212870a = 1;
                            fxVar2.f212874e = 2;
                            fxVar2.f212873d = str;
                            snsVideoMenuEvent2.e();
                            SnsMethodCalculate.markEndTimeMs("sendVideo", "com.tencent.mm.plugin.sns.ui.FlipView");
                            SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 2 5", null);
                            MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct3 = new MsgFullScreenOperateReportStruct();
                            msgFullScreenOperateReportStruct3.f56364e = 2;
                            msgFullScreenOperateReportStruct3.f56363d = 5;
                            msgFullScreenOperateReportStruct3.f56365f = 3L;
                            msgFullScreenOperateReportStruct3.k();
                            SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                            break;
                        } else {
                            Intent intent = new Intent();
                            intent.putExtra("Select_Data_Send_To_WeWork", new ImgData(str2));
                            intent.putExtra("content_type_forward_to_wework", 2);
                            intent.putExtra("Retr_File_Name", str2);
                            intent.putExtra("Retr_Compress_Type", 0);
                            intent.putExtra("Retr_Msg_Type", 0);
                            if (snsInfo.getTimeLine() != null && snsInfo.getTimeLine().isExcerpt) {
                                intent.putExtra("img_source_url", snsInfo.getTimeLine().snsExcerptUrl);
                            }
                            intent.putExtra("Retr_FromMainTimeline", s());
                            intent.putExtra("Retr_KSnsId", pw3.x0.V(snsInfo));
                            intent.putExtra("scene_from", 15);
                            intent.putExtra("msg_forward_sns_obj_id", str);
                            if (this.f156550n instanceof AppCompatActivity) {
                                ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
                                ey4.a aVar = new ey4.a();
                                aVar.s(str2);
                                aVar.set(aVar.f25376d + 4, str);
                                ds2.r rVar = new ds2.r();
                                rVar.f215816a = true;
                                rVar.f215819d.f215830a = 7;
                                ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(this.f156550n, aVar, rVar);
                            } else {
                                intent.putExtra("KEY_START_TIME", nt0.kc.c());
                                intent.putExtra("KEY_REPORT_PAGE_ID", 0);
                                intent.putExtra("KEY_REPORT_SCENE_TYPE", 1);
                                intent.putExtra("KEY_REPORT_MSG_TYPE", 3);
                                ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).db(5);
                                ((v80.d2) ((w80.i2) bv4.n0.c(w80.i2.class))).fa(intent, z04.d.b(q84Var != null ? q84Var.W : null));
                                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.s(intent, this.f156550n);
                            }
                            com.tencent.mm.plugin.sns.model.q7.f154857a.c(snsInfo, 1);
                            SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 1 5", null);
                            MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct4 = new MsgFullScreenOperateReportStruct();
                            msgFullScreenOperateReportStruct4.f56364e = 1;
                            msgFullScreenOperateReportStruct4.f56363d = 5;
                            msgFullScreenOperateReportStruct4.f56365f = 3L;
                            msgFullScreenOperateReportStruct4.k();
                            SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                            break;
                        }
                        break;
                    case 1004:
                        Intent intent2 = new Intent();
                        intent2.putExtra("k_expose_msg_id", getSnsId());
                        SnsInfo snsInfoE1 = com.tencent.mm.plugin.sns.model.l4.ic().e1(getSnsId());
                        intent2.putExtra("k_username", snsInfoE1 == null ? "" : snsInfoE1.field_userName);
                        intent2.putExtra("showShare", false);
                        StringBuilder sb6 = new StringBuilder();
                        String str4 = com.tencent.mm.ui.p2.f196340a;
                        sb6.append(str4);
                        sb6.append(33);
                        intent2.putExtra("rawUrl", sb6.toString());
                        intent2.putExtra("rawUrl", String.format(str4, 33));
                        oq4.l.j(this.f156550n, "webview", ".ui.tools.WebViewUI", intent2, null);
                        break;
                    default:
                        com.tencent.mm.sdk.platformtools.i9 i9Var = com.tencent.mm.sdk.platformtools.i9.ContextTranslate;
                        switch (itemId) {
                            case 1008:
                                if (snsInfo.getTimeLine().ContentObj.f408750h.size() != 0) {
                                    Intent intent3 = new Intent();
                                    if (snsInfo.isPhoto()) {
                                        String strM = m(str2, this.f156550n);
                                        if (strM == null) {
                                            SnsMethodCalculate.markEndTimeMs("onMenuItemSelected", "com.tencent.mm.plugin.sns.ui.FlipView");
                                            return;
                                        } else {
                                            intent3.putExtra("sns_send_data_ui_image_path", strM);
                                            intent3.putExtra("sns_send_data_ui_image_media_id", getSelectedMediaId());
                                        }
                                    }
                                    intent3.putExtra("sns_send_data_ui_activity", true);
                                    intent3.putExtra("sns_local_id", str);
                                    oq4.l.u(this.f156550n, ".ui.chatting.ChattingSendDataToDeviceUI", intent3, null);
                                    break;
                                } else {
                                    SnsMethodCalculate.markEndTimeMs("onMenuItemSelected", "com.tencent.mm.plugin.sns.ui.FlipView");
                                    return;
                                }
                            case 1009:
                                if (i9Var.k(getContext(), null)) {
                                    SnsTranslateImageEvent snsTranslateImageEvent = new SnsTranslateImageEvent();
                                    snsTranslateImageEvent.f52187g.f212449a = str3;
                                    snsTranslateImageEvent.e();
                                    GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
                                    galleryTranslateReportStruct.f55481e = 3L;
                                    if (s()) {
                                        galleryTranslateReportStruct.f55482f = 6L;
                                    } else {
                                        galleryTranslateReportStruct.f55482f = 7L;
                                    }
                                    q84 cntMedia = getCntMedia();
                                    if (cntMedia != null) {
                                        galleryTranslateReportStruct.q(cntMedia.f408102g);
                                    }
                                    galleryTranslateReportStruct.k();
                                    SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 1 12", null);
                                    MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct5 = new MsgFullScreenOperateReportStruct();
                                    msgFullScreenOperateReportStruct5.f56364e = 1;
                                    msgFullScreenOperateReportStruct5.f56363d = 12;
                                    msgFullScreenOperateReportStruct5.f56365f = 3L;
                                    msgFullScreenOperateReportStruct5.k();
                                    SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                                    break;
                                }
                                break;
                            case 1010:
                                mh4.c1 c1Var = new mh4.c1();
                                c1Var.f305043b = this.f156550n;
                                c1Var.f305048g = str2;
                                c1Var.f305047f = snsInfo.field_userName;
                                c1Var.f305046e = pw3.x0.t0(getSnsId());
                                c1Var.f305045d = pw3.x0.J(this.D);
                                c1Var.f305049h = getCntMedia();
                                ((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ma(c1Var);
                                SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 1 26", null);
                                MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct6 = new MsgFullScreenOperateReportStruct();
                                msgFullScreenOperateReportStruct6.f56364e = 1;
                                msgFullScreenOperateReportStruct6.f56363d = 26;
                                msgFullScreenOperateReportStruct6.f56365f = 3L;
                                msgFullScreenOperateReportStruct6.k();
                                SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                                break;
                            case 1011:
                                if (i9Var.k(getContext(), null)) {
                                    SnsOCRImageEvent snsOCRImageEvent = new SnsOCRImageEvent();
                                    snsOCRImageEvent.f52165g.f212867a = pw3.x0.S(this.D);
                                    dl.fw fwVar = snsOCRImageEvent.f52165g;
                                    fwVar.f212868b = str3;
                                    fwVar.f212869c = snsInfo.getUserName();
                                    snsOCRImageEvent.e();
                                    SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 1 19", null);
                                    MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct7 = new MsgFullScreenOperateReportStruct();
                                    msgFullScreenOperateReportStruct7.f56364e = 1;
                                    msgFullScreenOperateReportStruct7.f56363d = 19;
                                    msgFullScreenOperateReportStruct7.f56365f = 3L;
                                    msgFullScreenOperateReportStruct7.k();
                                    SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                                    break;
                                }
                                break;
                            case 1012:
                                if (q84Var.X != null) {
                                    Context context = this.f156550n;
                                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.FlipView$$h
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i17) {
                                            int i18 = FlipView.U;
                                            FlipView flipView = this.f156583d;
                                            flipView.getClass();
                                            SnsMethodCalculate.markStartTimeMs("lambda$onMenuItemSelected$4", "com.tencent.mm.plugin.sns.ui.FlipView");
                                            flipView.n(str2);
                                            SnsMethodCalculate.markEndTimeMs("lambda$onMenuItemSelected$4", "com.tencent.mm.plugin.sns.ui.FlipView");
                                        }
                                    };
                                    SnsMethodCalculate.markStartTimeMs("showEditLiveAlert", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoUIHelper");
                                    kotlin.jvm.internal.o.g(context, "context");
                                    tw4.e1.B(context, is4.a.r(context, R.string.o9i), "", is4.a.r(context, R.string.o9h), is4.a.r(context, R.string.sg), false, onClickListener, a14.c.f576d);
                                    SnsMethodCalculate.markEndTimeMs("showEditLiveAlert", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoUIHelper");
                                } else {
                                    n(str2);
                                }
                                SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 1 7", null);
                                MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct8 = new MsgFullScreenOperateReportStruct();
                                msgFullScreenOperateReportStruct8.f56364e = 1;
                                msgFullScreenOperateReportStruct8.f56363d = 7;
                                msgFullScreenOperateReportStruct8.f56365f = 3L;
                                msgFullScreenOperateReportStruct8.k();
                                SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                                break;
                        }
                }
            } else {
                HashMap map = new HashMap();
                map.put("imgPath", str2);
                map.put("snsMediaMid", str3);
                map.put("snsMediaTid", pw3.x0.t0(getSnsId()));
                ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).da(this.f156550n, 2, 2, map);
                SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 1 26", null);
                MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct9 = new MsgFullScreenOperateReportStruct();
                msgFullScreenOperateReportStruct9.f56364e = 1;
                msgFullScreenOperateReportStruct9.f56363d = 26;
                msgFullScreenOperateReportStruct9.f56365f = 3L;
                msgFullScreenOperateReportStruct9.k();
                SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
            }
        } else if (snsInfo.field_type != 15) {
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            if (w()) {
                dy3.a.d(doFavoriteEvent, snsInfo, str3);
            } else {
                dy3.a.d(doFavoriteEvent, com.tencent.mm.plugin.sns.model.l4.ic().J1(str), str3);
            }
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212569m = 13;
            d4Var.f212565i = (Activity) this.f156550n;
            doFavoriteEvent.e();
            if (s()) {
                SnsFavFeedForDataReportEvent snsFavFeedForDataReportEvent = new SnsFavFeedForDataReportEvent();
                snsFavFeedForDataReportEvent.f52146g.f213616a = pw3.x0.V(snsInfo);
                snsFavFeedForDataReportEvent.f52146g.f213617b = snsInfo.getLocalid();
                snsFavFeedForDataReportEvent.e();
            }
            SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 1 8", null);
            MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct10 = new MsgFullScreenOperateReportStruct();
            msgFullScreenOperateReportStruct10.f56364e = 1;
            msgFullScreenOperateReportStruct10.f56363d = 8;
            msgFullScreenOperateReportStruct10.f56365f = 3L;
            msgFullScreenOperateReportStruct10.k();
            SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
        } else {
            if (snsInfo.isAd()) {
                DoFavoriteEvent doFavoriteEvent2 = new DoFavoriteEvent();
                dy3.a.e(doFavoriteEvent2, snsInfo);
                dl.d4 d4Var2 = doFavoriteEvent2.f51437g;
                d4Var2.f212569m = 14;
                d4Var2.f212565i = (Activity) this.f156550n;
                doFavoriteEvent2.e();
            } else {
                boolean zS = s();
                String localid = snsInfo.getLocalid();
                SnsMethodCalculate.markStartTimeMs("favVideo", "com.tencent.mm.plugin.sns.ui.FlipView");
                SnsVideoMenuEvent snsVideoMenuEvent3 = new SnsVideoMenuEvent();
                dl.fx fxVar3 = snsVideoMenuEvent3.f52191g;
                fxVar3.f212870a = 2;
                fxVar3.f212871b = 14;
                fxVar3.f212872c = zS;
                fxVar3.f212873d = localid;
                snsVideoMenuEvent3.e();
                SnsMethodCalculate.markEndTimeMs("favVideo", "com.tencent.mm.plugin.sns.ui.FlipView");
            }
            if (s()) {
                SnsFavFeedForDataReportEvent snsFavFeedForDataReportEvent2 = new SnsFavFeedForDataReportEvent();
                snsFavFeedForDataReportEvent2.f52146g.f213616a = pw3.x0.V(snsInfo);
                snsFavFeedForDataReportEvent2.f52146g.f213617b = snsInfo.getLocalid();
                snsFavFeedForDataReportEvent2.e();
            }
            SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 2 8", null);
            MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct11 = new MsgFullScreenOperateReportStruct();
            msgFullScreenOperateReportStruct11.f56364e = 2;
            msgFullScreenOperateReportStruct11.f56363d = 8;
            msgFullScreenOperateReportStruct11.f56365f = 3L;
            msgFullScreenOperateReportStruct11.k();
            SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
        }
        SnsMethodCalculate.markEndTimeMs("onMenuItemSelected", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    public void u(b3 b3Var) {
        SnsMethodCalculate.markStartTimeMs("removeDownloadListener", "com.tencent.mm.plugin.sns.ui.FlipView");
        List list = this.S;
        if (list == null) {
            SnsMethodCalculate.markEndTimeMs("removeDownloadListener", "com.tencent.mm.plugin.sns.ui.FlipView");
            return;
        }
        list.remove(b3Var);
        if (this.S.isEmpty()) {
            this.S = null;
        }
        SnsMethodCalculate.markEndTimeMs("removeDownloadListener", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    public void v(c3 c3Var) {
        SnsMethodCalculate.markStartTimeMs("removeMediaChangeListener", "com.tencent.mm.plugin.sns.ui.FlipView");
        List list = this.T;
        if (list == null) {
            SnsMethodCalculate.markEndTimeMs("removeMediaChangeListener", "com.tencent.mm.plugin.sns.ui.FlipView");
            return;
        }
        list.remove(c3Var);
        if (this.T.isEmpty()) {
            this.T = null;
        }
        SnsMethodCalculate.markEndTimeMs("removeMediaChangeListener", "com.tencent.mm.plugin.sns.ui.FlipView");
    }

    public boolean w() {
        SnsMethodCalculate.markStartTimeMs("shouldIgnoreLocalId", "com.tencent.mm.plugin.sns.ui.FlipView");
        boolean z16 = this.D == 8;
        SnsMethodCalculate.markEndTimeMs("shouldIgnoreLocalId", "com.tencent.mm.plugin.sns.ui.FlipView");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0181 A[PHI: r0
  0x0181: PHI (r0v9 java.util.List) = (r0v8 java.util.List), (r0v20 java.util.List), (r0v20 java.util.List) binds: [B:90:0x0130, B:97:0x0169, B:99:0x0171] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void x(wq4.q84 r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, int r28) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.FlipView.x(wq4.q84, java.lang.String, java.lang.String, java.lang.String, int):void");
    }

    public boolean y(String str) {
        SnsMethodCalculate.markStartTimeMs("startDownloadVideo", "com.tencent.mm.plugin.sns.ui.FlipView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "startDownloadVideo, mediaPath: %s", str);
        MMViewPager gallery = getGallery();
        if (gallery == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FlipView", "startDownloadVideo, viewPager is null", null);
            SnsMethodCalculate.markEndTimeMs("startDownloadVideo", "com.tencent.mm.plugin.sns.ui.FlipView");
            return false;
        }
        View selectedView = gallery.getSelectedView();
        if (selectedView instanceof OnlineVideoView) {
            boolean zQ = ((OnlineVideoView) selectedView).Q(str);
            SnsMethodCalculate.markEndTimeMs("startDownloadVideo", "com.tencent.mm.plugin.sns.ui.FlipView");
            return zQ;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FlipView", "startDownloadVideo, curView not OnlineVideoView", null);
        SnsMethodCalculate.markEndTimeMs("startDownloadVideo", "com.tencent.mm.plugin.sns.ui.FlipView");
        return false;
    }

    public FlipView(Context context) {
        super(context);
        this.f156543d = 0.0d;
        this.f156544e = 0.0d;
        this.f156545f = 0L;
        this.f156551o = false;
        this.f156552p = 0L;
        this.f156554r = false;
        this.f156555s = false;
        this.f156556t = false;
        this.A = new ArrayList();
        this.B = null;
        this.C = com.tencent.mm.storage.w6.f183865k;
        this.D = 0;
        this.H = 0L;
        this.I = 0L;
        this.f156542J = 0L;
        this.K = new a3(this);
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.L = new IListener<RecogQBarOfImageFileResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.FlipView.5
            public AnonymousClass5(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String str;
                String str2;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                int i16 = FlipView.U;
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
                FlipView flipView = FlipView.this;
                boolean z16 = flipView.f156554r;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "no need to scan image", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                } else if (FlipView.a(flipView) == null || FlipView.b(flipView) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not in recoging", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                } else if (recogQBarOfImageFileResultEvent == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "receive invalid callbak", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                } else if (recogQBarOfImageFileResultEvent.f52010g.f212846a.equals(FlipView.b(flipView))) {
                    flipView.H = Long.valueOf(System.currentTimeMillis());
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.FlipView");
                    Long l16 = flipView.f156542J;
                    SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.FlipView");
                    flipView.I = Long.valueOf(jCurrentTimeMillis - l16.longValue());
                    flipView.A = com.tencent.mm.pluginsdk.ui.tools.i6.f181266a.a(recogQBarOfImageFileResultEvent);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "recog result: " + flipView.A.size(), null);
                    FlipView.c(flipView, FlipView.b(flipView), flipView.A);
                    if (com.tencent.mm.sdk.platformtools.x8.L0(flipView.A)) {
                        str = "com.tencent.mm.plugin.sns.ui.FlipView";
                    } else {
                        if (FlipView.a(flipView) != null) {
                            m04.l1 l1VarA = FlipView.a(flipView);
                            View currentImageView = flipView.getCurrentImageView();
                            ArrayList imageQBarDataList = flipView.A;
                            SnsInfo snsInfoD = FlipView.d(flipView);
                            SnsMethodCalculate.markStartTimeMs("fetchCodeInfo", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
                            kotlin.jvm.internal.o.g(l1VarA, "<this>");
                            kotlin.jvm.internal.o.g(imageQBarDataList, "imageQBarDataList");
                            ImageQBarDataBean imageQBarDataBeanB = m04.r0.b(l1VarA, currentImageView, imageQBarDataList);
                            if (imageQBarDataBeanB != null) {
                                String str3 = imageQBarDataBeanB.f149281d;
                                w80.x1 x1Var = new w80.x1(str3);
                                if (snsInfoD != null) {
                                    String userName = snsInfoD.getUserName();
                                    str2 = "com.tencent.mm.plugin.sns.ui.FlipView";
                                    String strValueOf = String.valueOf(snsInfoD.field_snsId);
                                    w80.x1 x1Var2 = new w80.x1(str3);
                                    x1Var2.f389784b = 3;
                                    x1Var2.f389785c = userName;
                                    x1Var2.f389786d = strValueOf;
                                    x1Var = x1Var2;
                                } else {
                                    str2 = "com.tencent.mm.plugin.sns.ui.FlipView";
                                }
                                ((ScanCodeSheetItemLogic) l1VarA.e()).k(imageQBarDataBeanB.f149282e, x1Var, new m04.p0(l1VarA, currentImageView, imageQBarDataList));
                                SnsMethodCalculate.markEndTimeMs("fetchCodeInfo", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
                            } else {
                                str2 = "com.tencent.mm.plugin.sns.ui.FlipView";
                                int size = imageQBarDataList.size();
                                if (size == 1) {
                                    Object obj = imageQBarDataList.get(0);
                                    kotlin.jvm.internal.o.f(obj, "get(...)");
                                    ImageQBarDataBean imageQBarDataBean = (ImageQBarDataBean) obj;
                                    w80.g2 g2VarE = l1VarA.e();
                                    String str4 = imageQBarDataBean.f149281d;
                                    w80.x1 x1Var3 = new w80.x1(str4);
                                    if (snsInfoD != null) {
                                        String userName2 = snsInfoD.getUserName();
                                        String strValueOf2 = String.valueOf(snsInfoD.field_snsId);
                                        w80.x1 x1Var4 = new w80.x1(str4);
                                        x1Var4.f389784b = 3;
                                        x1Var4.f389785c = userName2;
                                        x1Var4.f389786d = strValueOf2;
                                        x1Var3 = x1Var4;
                                    }
                                    ((ScanCodeSheetItemLogic) g2VarE).k(imageQBarDataBean.f149282e, x1Var3, new m04.q0(l1VarA, currentImageView, imageQBarDataList));
                                } else if (size > 1 && l1VarA.d().i()) {
                                    SnsMethodCalculate.markStartTimeMs("setShowQbar", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
                                    l1VarA.f301768e = true;
                                    SnsMethodCalculate.markEndTimeMs("setShowQbar", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
                                    m04.r0.a(l1VarA, currentImageView, imageQBarDataList);
                                    l1VarA.m();
                                }
                                SnsMethodCalculate.markEndTimeMs("fetchCodeInfo", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt");
                            }
                        } else {
                            str2 = "com.tencent.mm.plugin.sns.ui.FlipView";
                        }
                        str = str2;
                        SnsMethodCalculate.markStartTimeMs("access$700", str);
                        q84 q84Var = flipView.f156561y;
                        SnsMethodCalculate.markEndTimeMs("access$700", str);
                        String strB = FlipView.b(flipView);
                        SnsMethodCalculate.markStartTimeMs("access$800", str);
                        String str5 = flipView.f156559w;
                        SnsMethodCalculate.markEndTimeMs("access$800", str);
                        SnsMethodCalculate.markStartTimeMs("access$900", str);
                        String str6 = flipView.f156560x;
                        SnsMethodCalculate.markEndTimeMs("access$900", str);
                        flipView.x(q84Var, strB, str5, str6, 2);
                    }
                    SnsMethodCalculate.markStartTimeMs("access$302", str);
                    flipView.f156558v = null;
                    SnsMethodCalculate.markEndTimeMs("access$302", str);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not same filepath", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$5");
                return false;
            }
        };
        this.M = new IListener<RecogQBarOfImageFileFailedEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.FlipView.6
            public AnonymousClass6(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1700407223;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent = (RecogQBarOfImageFileFailedEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                int i16 = FlipView.U;
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
                FlipView flipView = FlipView.this;
                boolean z16 = flipView.f156554r;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "no need to scan image", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                } else if (FlipView.a(flipView) == null || FlipView.b(flipView) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not in recoging", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                } else if (recogQBarOfImageFileFailedEvent.f52009g.f212733a.equals(FlipView.b(flipView))) {
                    dl.eq eqVar = recogQBarOfImageFileFailedEvent.f52009g;
                    if (eqVar.f212735c && eqVar.f212734b == 2) {
                        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.FlipView");
                        q84 q84Var = flipView.f156561y;
                        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.FlipView");
                        String strB = FlipView.b(flipView);
                        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.FlipView");
                        String str = flipView.f156559w;
                        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.FlipView");
                        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.FlipView");
                        String str2 = flipView.f156560x;
                        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.FlipView");
                        flipView.x(q84Var, strB, str, str2, 3);
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                    } else {
                        FlipView.c(flipView, FlipView.b(flipView), null);
                        SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.FlipView");
                        flipView.f156558v = null;
                        SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.FlipView");
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not same filepath", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$6");
                return false;
            }
        };
        this.N = new IListener<NotifyDealQBarStrResultEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.FlipView.7
            public AnonymousClass7(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1280295539;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ImageQBarDataBean imageQBarDataBean;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                NotifyDealQBarStrResultEvent notifyDealQBarStrResultEvent = (NotifyDealQBarStrResultEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                int i16 = FlipView.U;
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
                FlipView flipView = FlipView.this;
                boolean z16 = flipView.f156554r;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FlipView");
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "no need to scan image", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                } else if (notifyDealQBarStrResultEvent != null) {
                    dl.kl klVar = notifyDealQBarStrResultEvent.f51885g;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlipView", "notify Event: %d", Integer.valueOf(klVar.f213423c));
                    Activity activity = klVar.f213422b;
                    SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.FlipView");
                    Context context2 = flipView.f156550n;
                    SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.FlipView");
                    if (activity == ((Activity) context2) && (imageQBarDataBean = flipView.B) != null && klVar.f213421a.equals(imageQBarDataBean.f149281d)) {
                        if (klVar.f213423c == 3) {
                            SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.FlipView");
                            Context context22 = flipView.f156550n;
                            SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.FlipView");
                            ((Activity) context22).finish();
                        }
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "not the same", null);
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlipView", "event is null or not a instant of NotifyDealQBarStrResultEvent", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$7");
                return false;
            }
        };
        this.P = null;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = null;
        p(context);
    }
}
