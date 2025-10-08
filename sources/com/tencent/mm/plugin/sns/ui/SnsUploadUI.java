package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.HellBizIdEvent;
import com.tencent.mm.autogen.mmdata.rpt.TimelineGroupUserBehaviorStruct;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView;
import com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter;
import com.tencent.mm.plugin.sns.ui.widget.SnsEditTipsWidget;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.pulldown.NestedBounceView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.e74;
import wq4.i24;

@rg0.a2
@tw4.a(17)
/* loaded from: classes4.dex */
public class SnsUploadUI extends MMSecDataActivity implements f5 {

    /* renamed from: r1 */
    public static final /* synthetic */ int f157791r1 = 0;
    public gx3.u0 R;
    public com.tencent.mm.ui.widget.dialog.c4 U;

    /* renamed from: e */
    public WrapScollview f157793e;

    /* renamed from: f */
    public View f157794f;

    /* renamed from: g */
    public d55.g f157795g;

    /* renamed from: h */
    public LinearLayout f157796h;

    /* renamed from: i */
    public String f157797i;

    /* renamed from: m */
    public AtContactWidget f157799m;

    /* renamed from: n */
    public LocationWidget f157800n;

    /* renamed from: o */
    public BaseRangeWidget f157801o;

    /* renamed from: p */
    public AbsSnsUploadSayFooter f157802p;

    /* renamed from: q */
    public SnsUploadConfigView f157805q;

    /* renamed from: r */
    public DynamicGridView f157807r;

    /* renamed from: x0 */
    public String f157814x0;

    /* renamed from: s */
    public int f157808s = 0;

    /* renamed from: t */
    public boolean f157809t = false;

    /* renamed from: u */
    public long f157810u = 0;

    /* renamed from: v */
    public z4 f157811v = null;

    /* renamed from: w */
    public String f157812w = "";

    /* renamed from: x */
    public String f157813x = "";

    /* renamed from: y */
    public String f157815y = "";

    /* renamed from: z */
    public String f157817z = "";
    public ArrayList A = new ArrayList();
    public ArrayList B = new ArrayList();
    public int C = 0;
    public int D = 0;
    public boolean E = false;
    public boolean F = false;
    public boolean G = false;
    public boolean H = false;
    public String I = null;

    /* renamed from: J */
    public String f157792J = "";
    public boolean K = false;
    public boolean L = false;
    public boolean M = false;
    public final Map N = new HashMap();
    public final ConcurrentHashMap P = new ConcurrentHashMap();
    public final Map Q = new HashMap();
    public final lg S = new lg();
    public boolean T = false;
    public String V = "";
    public String W = "";
    public long X = 3000;
    public final Runnable Y = new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.1
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z4 z4Var;
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$1");
            SnsUploadUI snsUploadUI = SnsUploadUI.this;
            if (snsUploadUI.f157795g != null && (z4Var = snsUploadUI.f157811v) != null && z4Var.j()) {
                Parcel parcelObtain = Parcel.obtain();
                snsUploadUI.getIntent().putExtra("Kdescription", snsUploadUI.f157795g.getText().toString());
                snsUploadUI.getIntent().putExtra("KparseLen", snsUploadUI.f157795g.getPasterLen());
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markStartTimeMs("resetIntent", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                snsUploadUI.getIntent().putExtra("Kis_retry_edit", false);
                SnsMethodCalculate.markEndTimeMs("resetIntent", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                snsUploadUI.getIntent().writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                String strB = com.tencent.mm.sdk.platformtools.z2.b(bArrMarshall);
                snsUploadUI.f157811v.d(true);
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                String str = snsUploadUI.W;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                if (!com.tencent.mm.sdk.platformtools.x8.D0(str, strB)) {
                    SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    snsUploadUI.W = strB;
                    SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    SnsUploadUI.N6(snsUploadUI, bArrMarshall, 1);
                }
                com.tencent.mm.sdk.platformtools.q3 q3VarSd = com.tencent.mm.plugin.sns.model.l4.sd();
                Runnable runnableO6 = SnsUploadUI.O6(snsUploadUI);
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                long j16 = snsUploadUI.X;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                q3VarSd.postDelayed(runnableO6, j16);
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$1");
        }
    };
    public FrameLayout Z = null;

    /* renamed from: p0 */
    public long f157803p0 = 0;

    /* renamed from: y0 */
    public long f157816y0 = 0;

    /* renamed from: l1 */
    public int f157798l1 = 0;

    /* renamed from: p1 */
    public int f157804p1 = 0;

    /* renamed from: q1 */
    public final IListener f157806q1 = new IListener<HellBizIdEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.26
        public AnonymousClass26(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 184294137;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$26");
            HellBizIdEvent hellBizIdEvent = (HellBizIdEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$26");
            if (hellBizIdEvent != null) {
                dl.jh jhVar = hellBizIdEvent.f51780g;
                if (com.tencent.mm.sdk.platformtools.x8.D0(jhVar.f213279a, SnsUploadUI.this.hashCode() + "")) {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SNS_POST_BIZ_ID_STRING, jhVar.f213280b);
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$26");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$26");
            return false;
        }
    };

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z4 z4Var;
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$1");
            SnsUploadUI snsUploadUI = SnsUploadUI.this;
            if (snsUploadUI.f157795g != null && (z4Var = snsUploadUI.f157811v) != null && z4Var.j()) {
                Parcel parcelObtain = Parcel.obtain();
                snsUploadUI.getIntent().putExtra("Kdescription", snsUploadUI.f157795g.getText().toString());
                snsUploadUI.getIntent().putExtra("KparseLen", snsUploadUI.f157795g.getPasterLen());
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markStartTimeMs("resetIntent", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                snsUploadUI.getIntent().putExtra("Kis_retry_edit", false);
                SnsMethodCalculate.markEndTimeMs("resetIntent", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                snsUploadUI.getIntent().writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                String strB = com.tencent.mm.sdk.platformtools.z2.b(bArrMarshall);
                snsUploadUI.f157811v.d(true);
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                String str = snsUploadUI.W;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                if (!com.tencent.mm.sdk.platformtools.x8.D0(str, strB)) {
                    SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    snsUploadUI.W = strB;
                    SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    SnsUploadUI.N6(snsUploadUI, bArrMarshall, 1);
                }
                com.tencent.mm.sdk.platformtools.q3 q3VarSd = com.tencent.mm.plugin.sns.model.l4.sd();
                Runnable runnableO6 = SnsUploadUI.O6(snsUploadUI);
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                long j16 = snsUploadUI.X;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                q3VarSd.postDelayed(runnableO6, j16);
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$1");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$10 */
    class AnonymousClass10 implements MenuItem.OnMenuItemClickListener {
        public AnonymousClass10() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$10");
            int i16 = SnsUploadUI.f157791r1;
            SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsUploadUI.this.U6();
            SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$10");
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$11 */
    class AnonymousClass11 implements MenuItem.OnMenuItemClickListener {

        /* renamed from: d */
        public final /* synthetic */ boolean[] f157824d;

        /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$11$1 */
        class AnonymousClass1 implements a45.e {

            /* renamed from: d */
            public final /* synthetic */ int f157826d;

            public AnonymousClass1(int i16) {
                this.f157826d = i16;
            }

            @Override // a45.e
            public void K5(String str) {
                SnsMethodCalculate.markStartTimeMs("doWhenLess", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$11$1");
                SnsMethodCalculate.markEndTimeMs("doWhenLess", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$11$1");
            }

            @Override // a45.e
            public void f1(String str) {
                SnsMethodCalculate.markStartTimeMs("doWhenOK", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$11$1");
                com.tencent.mm.ui.widget.dialog.c4 c4VarC = null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "commit after check", null);
                if (SnsUploadUI.this.getIntent().getBooleanExtra("sns_upload_is_show_dialog", false)) {
                    SnsUploadUI snsUploadUI = SnsUploadUI.this;
                    int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                    com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(snsUploadUI);
                    b4Var.f198353c = snsUploadUI.getString(R.string.yi, "");
                    b4Var.b(R.raw.toast_ok);
                    c4VarC = b4Var.c();
                }
                SnsUploadUI snsUploadUI2 = SnsUploadUI.this;
                int i17 = SnsUploadUI.f157791r1;
                SnsMethodCalculate.markStartTimeMs("access$1802", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                snsUploadUI2.U = c4VarC;
                SnsMethodCalculate.markEndTimeMs("access$1802", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                long j16 = SnsUploadUI.M6(SnsUploadUI.this) != null ? 1000L : 0L;
                rd5.u0 u0Var = rd5.t0.f344539d;
                Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI$11$1$$a
                    /* JADX WARN: Removed duplicated region for block: B:77:0x0260  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 694
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUploadUI$11$1$$a.run():void");
                    }
                };
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(runnable, j16, false);
                SnsMethodCalculate.markEndTimeMs("doWhenOK", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$11$1");
            }

            @Override // a45.e
            public void z0(String str) {
                SnsMethodCalculate.markStartTimeMs("doWhenMore", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$11$1");
                AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                Integer numValueOf = Integer.valueOf(com.tencent.mm.ui.tools.q3.f(SnsUploadUI.this.f157795g.getText().toString()));
                int i16 = this.f157826d;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUploadUI", "user click post failed, count over, currentCharacterCount:%d, maxCount:%d", numValueOf, Integer.valueOf(i16));
                SnsUploadUI snsUploadUI = SnsUploadUI.this;
                AppCompatActivity context = snsUploadUI.getContext();
                String strR = is4.a.r(snsUploadUI.getContext(), R.string.jh4);
                SnsMethodCalculate.markStartTimeMs("characterCount2TextCount", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                int iCeil = (int) Math.ceil(i16 / 2.0d);
                SnsMethodCalculate.markEndTimeMs("characterCount2TextCount", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                tw4.u7.m(context, String.format(strR, Integer.valueOf(iCeil)));
                SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                gx3.u0 u0VarV6 = snsUploadUI.V6();
                SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                u0VarV6.getClass();
                SnsMethodCalculate.markStartTimeMs("hitWordLimitToast", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
                u0VarV6.f256922h++;
                SnsMethodCalculate.markEndTimeMs("hitWordLimitToast", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
                SnsMethodCalculate.markEndTimeMs("doWhenMore", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$11$1");
            }
        }

        public AnonymousClass11(boolean[] zArr) {
            this.f157824d = zArr;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$11");
            SnsUploadUI snsUploadUI = SnsUploadUI.this;
            if (snsUploadUI.isFinishing()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUploadUI", "skip commit, activity is finishing", null);
                SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$11");
                return false;
            }
            z4 z4Var = snsUploadUI.f157811v;
            if (z4Var != null && !z4Var.h()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUploadUI", "skip commit, beforeCommit: false", null);
                SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$11");
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            long j16 = snsUploadUI.f157803p0;
            SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            if (jCurrentTimeMillis - j16 < 500) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUploadUI", "skip commit, click frequently", null);
                SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$11");
                return false;
            }
            if (snsUploadUI.H) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUploadUI", "skip commit, has commited", null);
                SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$11");
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "user click send.", null);
            com.tencent.mm.plugin.sns.model.l4.sd().removeCallbacks(SnsUploadUI.O6(snsUploadUI));
            Parcel parcelObtain = Parcel.obtain();
            snsUploadUI.getIntent().putExtra("Kdescription", snsUploadUI.f157795g.getText().toString());
            snsUploadUI.getIntent().putExtra("KparseLen", snsUploadUI.f157795g.getPasterLen());
            z4 z4Var2 = snsUploadUI.f157811v;
            if (z4Var2 instanceof t04.a) {
                z4Var2.d(true);
            }
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markStartTimeMs("resetIntent", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.getIntent().putExtra("Kis_retry_edit", false);
            SnsMethodCalculate.markEndTimeMs("resetIntent", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.getIntent().writeToParcel(parcelObtain, 0);
            SnsUploadUI.N6(snsUploadUI, parcelObtain.marshall(), 2);
            SnsUploadUI.P6(snsUploadUI);
            boolean[] zArr = this.f157824d;
            if (zArr[0]) {
                zArr[0] = false;
            } else {
                xc3.r rVar = xc3.r.INSTANCE;
                rVar.m7("ce_sns_upload", "<SnsUpload>");
                rVar.r2("ce_sns_upload", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
                rVar.G9("ce_sns_upload");
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("access$1702", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.f157803p0 = jCurrentTimeMillis2;
            SnsMethodCalculate.markEndTimeMs("access$1702", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            com.tencent.mm.plugin.report.service.f0.a(22);
            int iM = ho.c.m();
            kx3.b.f294493a.d("view_clk");
            d55.h hVarG = d55.h.g(snsUploadUI.f157795g);
            int iM2 = ho.c.m();
            hVarG.f1004f = 0;
            hVarG.f1003e = iM2;
            hVarG.f999a = true;
            hVarG.d(new AnonymousClass1(iM));
            SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$11");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$12 */
    /* loaded from: classes2.dex */
    class AnonymousClass12 implements View.OnTouchListener {

        /* renamed from: d */
        public final /* synthetic */ boolean[] f157828d;

        public AnonymousClass12(SnsUploadUI snsUploadUI, boolean[] zArr) {
            zArr = zArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
            /*
                r12 = this;
                java.lang.String r0 = "onTouch"
                java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsUploadUI$12"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                java.lang.String r2 = "com/tencent/mm/plugin/sns/ui/SnsUploadUI$12"
                java.lang.String r3 = "android/view/View$OnTouchListener"
                java.lang.String r4 = "onTouch"
                java.lang.String r5 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                r6.add(r13)
                r6.add(r14)
                java.lang.Object[] r7 = r6.toArray()
                r6.clear()
                r6 = r12
                ie0.a.b(r2, r3, r4, r5, r6, r7)
                int r13 = r14.getAction()
                xc3.r r2 = xc3.r.INSTANCE
                r3 = 0
                r4 = 1
                java.lang.String r5 = "ce_sns_upload"
                if (r13 == 0) goto L43
                if (r13 == r4) goto L3c
                r6 = 5
                if (r13 == r6) goto L43
                r4 = 6
                if (r13 == r4) goto L3c
                goto L4c
            L3c:
                r2.r2(r5, r14)
                r2.G9(r5)
                goto L4c
            L43:
                boolean[] r13 = r2
                r13[r3] = r4
                java.lang.String r13 = "<SnsUpload>"
                r2.m7(r5, r13)
            L4c:
                java.lang.String r8 = "com/tencent/mm/plugin/sns/ui/SnsUploadUI$12"
                java.lang.String r9 = "android/view/View$OnTouchListener"
                java.lang.String r10 = "onTouch"
                java.lang.String r11 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                r6 = 0
                r7 = r12
                ie0.a.i(r6, r7, r8, r9, r10, r11)
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUploadUI.AnonymousClass12.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$13 */
    class AnonymousClass13 implements View.OnTouchListener {
        public AnonymousClass13() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$13");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUploadUI$13", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
            if (SnsUploadUI.this.d7()) {
                ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/SnsUploadUI$13", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$13");
                return true;
            }
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/SnsUploadUI$13", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$13");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$14 */
    class AnonymousClass14 implements p55.i {
        public AnonymousClass14() {
        }

        @Override // p55.i
        public void e(int i16) {
            SnsMethodCalculate.markStartTimeMs("onBounceOffsetChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$14");
            SnsMethodCalculate.markEndTimeMs("onBounceOffsetChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$14");
        }

        @Override // p55.i
        public void v(int i16) {
            SnsMethodCalculate.markStartTimeMs("onBounceStart", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$14");
            SnsUploadUI.this.d7();
            SnsMethodCalculate.markEndTimeMs("onBounceStart", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$14");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$15 */
    class AnonymousClass15 implements k55.u {
        public AnonymousClass15() {
        }

        @Override // k55.u
        public void a(View view, k55.t tVar, String str) {
            SnsMethodCalculate.markStartTimeMs("onMenuItemClicked", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$15");
            long jE = nt0.kc.e();
            if (tVar.f286518b == 2) {
                SnsUploadUI snsUploadUI = SnsUploadUI.this;
                snsUploadUI.f157795g.getText().insert(snsUploadUI.f157795g.getSelectionStart(), snsUploadUI.f157795g.o().getString(R.string.jo7));
                SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                String str2 = snsUploadUI.f157814x0;
                SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsUploadUI.a7(2, "", "", jE, str2);
            }
            SnsMethodCalculate.markEndTimeMs("onMenuItemClicked", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$15");
        }

        @Override // k55.u
        public void b(List list, int i16) {
            SnsMethodCalculate.markStartTimeMs("onMenuInit", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$15");
            long jE = nt0.kc.e();
            ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
            if (i16 != 8 && i16 != 1) {
                ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
                if (!mh4.l2.l()) {
                    SnsUploadUI snsUploadUI = SnsUploadUI.this;
                    list.add(new k55.t(snsUploadUI.f157795g.o().getString(R.string.jo7), 2));
                    SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    String str = snsUploadUI.f157814x0;
                    SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    SnsUploadUI.a7(1, "", "", jE, str);
                }
            }
            SnsMethodCalculate.markEndTimeMs("onMenuInit", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$15");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$16 */
    class AnonymousClass16 implements k55.q {

        /* renamed from: a */
        public final /* synthetic */ p55.j f157832a;

        public AnonymousClass16(SnsUploadUI snsUploadUI, p55.j jVar) {
            jVar = jVar;
        }

        @Override // k55.q
        public k55.s a(k55.s sVar) {
            SnsMethodCalculate.markStartTimeMs("onAppend", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$16");
            sVar.f286514h = true;
            sVar.f286515i = jVar;
            SnsMethodCalculate.markEndTimeMs("onAppend", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$16");
            return sVar;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$17 */
    class AnonymousClass17 implements TextWatcher {

        /* renamed from: d */
        public final List f157833d = new LinkedList();

        public AnonymousClass17() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) throws Resources.NotFoundException {
            SnsMethodCalculate.markStartTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$17");
            SnsUploadUI snsUploadUI = SnsUploadUI.this;
            Editable text = snsUploadUI.f157795g.getText();
            List list = this.f157833d;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                text.removeSpan((ForegroundColorSpan) it.next());
            }
            ((LinkedList) list).clear();
            String string = snsUploadUI.f157795g.getText().toString();
            ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
            Matcher matcher = com.tencent.mm.pluginsdk.ui.span.z.f180870u.matcher(string);
            while (matcher.find()) {
                matcher.group();
                int iStart = matcher.start();
                int iEnd = matcher.end();
                snsUploadUI.getClass();
                SnsMethodCalculate.markStartTimeMs("getTopicSpanLinkColor", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                int color = snsUploadUI.getResources().getColor(R.color.Link_100);
                SnsMethodCalculate.markEndTimeMs("getTopicSpanLinkColor", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(color);
                ((LinkedList) list).add(foregroundColorSpan);
                text.setSpan(foregroundColorSpan, iStart, iEnd, 33);
            }
            SnsMethodCalculate.markEndTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$17");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
            SnsMethodCalculate.markStartTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$17");
            SnsMethodCalculate.markEndTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$17");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
            SnsMethodCalculate.markStartTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$17");
            SnsMethodCalculate.markEndTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$17");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$18 */
    class AnonymousClass18 implements Runnable {
        public AnonymousClass18() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$18");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "onResume run: refreshContentHeight", null);
            eo.w.l(SnsUploadUI.this);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$18");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$19 */
    class AnonymousClass19 implements qo3.q {
        public AnonymousClass19(SnsUploadUI snsUploadUI) {
        }

        @Override // qo3.q
        public void a(int i16, boolean z16, gl.t9 t9Var, com.tencent.mm.protobuf.f fVar) {
            SnsMethodCalculate.markStartTimeMs("onActionDone", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$19");
            SnsMethodCalculate.markStartTimeMs("onActionDone", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$19");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "PluginSecData onActionDone %s %b", Integer.valueOf(i16), Boolean.valueOf(z16));
            SnsMethodCalculate.markEndTimeMs("onActionDone", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$19");
            SnsMethodCalculate.markEndTimeMs("onActionDone", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$19");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$2 */
    class AnonymousClass2 implements Runnable {

        /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$2$1 */
        class AnonymousClass1 implements View.OnDragListener {
            public AnonymousClass1() {
            }

            /* JADX WARN: Removed duplicated region for block: B:171:0x0187 A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:187:0x01b9 A[PHI: r3
  0x01b9: PHI (r3v10 java.lang.String) = (r3v9 java.lang.String), (r3v11 java.lang.String), (r3v11 java.lang.String) binds: [B:160:0x015a, B:170:0x0185, B:171:0x0187] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:189:0x01bc A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:194:0x01c6  */
            /* JADX WARN: Removed duplicated region for block: B:206:0x0235  */
            @Override // android.view.View.OnDragListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean onDrag(android.view.View r27, android.view.DragEvent r28) {
                /*
                    Method dump skipped, instructions count: 597
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUploadUI.AnonymousClass2.AnonymousClass1.onDrag(android.view.View, android.view.DragEvent):boolean");
            }
        }

        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$2");
            AnonymousClass1 anonymousClass1 = new View.OnDragListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.2.1
                public AnonymousClass1() {
                }

                @Override // android.view.View.OnDragListener
                public boolean onDrag(View v16, DragEvent v17) {
                    /*
                        Method dump skipped, instructions count: 597
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUploadUI.AnonymousClass2.AnonymousClass1.onDrag(android.view.View, android.view.DragEvent):boolean");
                }
            };
            int i16 = SnsUploadUI.f157791r1;
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsUploadUI snsUploadUI = SnsUploadUI.this;
            FrameLayout frameLayout = snsUploadUI.Z;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            if (frameLayout != null) {
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                FrameLayout frameLayout2 = snsUploadUI.Z;
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                frameLayout2.setOnDragListener(anonymousClass1);
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$2");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$20 */
    class AnonymousClass20 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ List f157838d;

        /* renamed from: e */
        public final /* synthetic */ List f157839e;

        /* renamed from: f */
        public final /* synthetic */ int f157840f;

        /* renamed from: g */
        public final /* synthetic */ List f157841g;

        public AnonymousClass20(List list, List list2, int i16, List list3) {
            list = list;
            list = list2;
            i = i16;
            list = list3;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z16;
            Iterator it;
            TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct;
            TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct2;
            TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct3;
            Iterator it5;
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$20");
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
            List<String> list = list;
            SnsUploadUI snsUploadUI = SnsUploadUI.this;
            if (z16) {
                int i16 = 0;
                ArrayList arrayList = new ArrayList();
                int i17 = SnsUploadUI.f157791r1;
                SnsMethodCalculate.markStartTimeMs("access$2302", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                snsUploadUI.B = arrayList;
                SnsMethodCalculate.markEndTimeMs("access$2302", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                if (!com.tencent.mm.sdk.platformtools.x8.L0(list)) {
                    ArrayList arrayList2 = new ArrayList(list);
                    SnsMethodCalculate.markStartTimeMs("access$2302", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    snsUploadUI.B = arrayList2;
                    SnsMethodCalculate.markEndTimeMs("access$2302", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                }
                SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                ArrayList arrayList3 = snsUploadUI.A;
                SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markStartTimeMs("updateLabelReportStructByLabelIdList", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                ConcurrentHashMap concurrentHashMap = snsUploadUI.P;
                concurrentHashMap.clear();
                if (arrayList3 != null && arrayList3.size() > 0) {
                    Iterator it6 = arrayList3.iterator();
                    com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                    int i18 = i;
                    Set setZ = l0Var.z(i18);
                    if (setZ == null) {
                        setZ = new HashSet();
                    }
                    while (it6.hasNext()) {
                        String str = (String) it6.next();
                        List<String> listJ = ((kz2.b) lz2.a.a()).j(str);
                        if (listJ == null || listJ.size() == 0) {
                            it = it6;
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUploadUI", "[updateLabelReportStructByLabelIdList] namList empty, labelId is %s", str);
                        } else {
                            it = it6;
                            String strG = ((kz2.b) lz2.a.a()).g(str);
                            for (String str2 : listJ) {
                            }
                            if (strG == null) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUploadUI", "[updateLabelReportStructByLabelIdList] labelName empty, labelId is %s", str);
                            } else {
                                if (setZ.contains(str)) {
                                    i16++;
                                }
                                concurrentHashMap.put(strG, listJ);
                            }
                        }
                        it6 = it;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "updateLabelReportStructByLabelIdList: selectVisibleState:%d, matchCountFromSearch:%d", Integer.valueOf(i18), Integer.valueOf(i16));
                    com.tencent.mm.plugin.sns.statistics.l0.f155111l0.E().M = i16;
                }
                SnsMethodCalculate.markEndTimeMs("updateLabelReportStructByLabelIdList", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            } else {
                int i19 = SnsUploadUI.f157791r1;
                SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                snsUploadUI.getClass();
                SnsMethodCalculate.markStartTimeMs("getContactNamesFromLabelsAndOtherUserName", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                snsUploadUI.B = new ArrayList();
                snsUploadUI.C = 0;
                ConcurrentHashMap concurrentHashMap2 = snsUploadUI.P;
                concurrentHashMap2.clear();
                List list2 = list;
                if (list2 != null && list2.size() > 0) {
                    Iterator it7 = list2.iterator();
                    HashSet hashSet = new HashSet();
                    while (it7.hasNext()) {
                        String str3 = (String) it7.next();
                        Iterator it8 = it7;
                        List listJ2 = ((kz2.b) lz2.a.a()).j(((kz2.b) lz2.a.a()).e(str3));
                        if (listJ2 == null || listJ2.size() == 0) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUploadUI", "dz: getContactNamesFromLabelsAndOtherUserName,namelist get bu label is null", null);
                            break;
                        }
                        for (Iterator it9 = listJ2.iterator(); it9.hasNext(); it9 = it9) {
                            hashSet.add((String) it9.next());
                            snsUploadUI.C++;
                        }
                        concurrentHashMap2.put(str3, listJ2);
                        it7 = it8;
                    }
                    snsUploadUI.B = new ArrayList(hashSet);
                }
                if (list2 != null) {
                    Iterator it10 = list2.iterator();
                    int i26 = 0;
                    while (it10.hasNext()) {
                        if (!com.tencent.mm.sdk.platformtools.x8.K0((String) it10.next())) {
                            i26++;
                        }
                    }
                    snsUploadUI.C = i26;
                }
                snsUploadUI.D = 0;
                if (list != null && list.size() > 0) {
                    for (String str4 : list) {
                        if (!snsUploadUI.B.contains(str4)) {
                            snsUploadUI.B.add(str4);
                            snsUploadUI.D++;
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("getContactNamesFromLabelsAndOtherUserName", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            }
            int i27 = SnsUploadUI.f157791r1;
            SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.getClass();
            SnsMethodCalculate.markStartTimeMs("getContactNamesFromChatroom", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            Map map = snsUploadUI.Q;
            List list3 = list;
            if (list3 == null || list3.isEmpty()) {
                SnsMethodCalculate.markEndTimeMs("getContactNamesFromChatroom", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            } else {
                HashMap map2 = (HashMap) map;
                map2.clear();
                Iterator it11 = list3.iterator();
                while (it11.hasNext()) {
                    String str5 = (String) it11.next();
                    ArrayList arrayList4 = new ArrayList();
                    ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
                    List<String> listN = nt0.s1.n(str5);
                    if (listN != null) {
                        ((LinkedList) listN).size();
                        for (String str6 : listN) {
                            if (snsUploadUI.B.contains(str6) || !nt0.b2.H(str6)) {
                                it5 = it11;
                            } else {
                                it5 = it11;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "getContactNamesFromChatroom memberName:%s", str6);
                                snsUploadUI.B.add(str6);
                                snsUploadUI.D++;
                            }
                            if (nt0.b2.H(str6)) {
                                arrayList4.add(str6);
                            }
                            it11 = it5;
                        }
                        arrayList4.size();
                        map2.put(str5, arrayList4);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("getContactNamesFromChatroom", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            }
            SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            ConcurrentHashMap concurrentHashMap3 = snsUploadUI.P;
            SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            if (concurrentHashMap3 != null) {
                SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                if (!concurrentHashMap3.isEmpty()) {
                    com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                    SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    ArrayList arrayList5 = snsUploadUI.A;
                    SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    l0Var2.getClass();
                    SnsMethodCalculate.markStartTimeMs("updateSelectedLabelReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                    if (concurrentHashMap3 != null && !concurrentHashMap3.isEmpty() && (timelineGroupUserBehaviorStruct3 = l0Var2.f155135m) != null) {
                        timelineGroupUserBehaviorStruct3.f58333w = concurrentHashMap3.keySet().size();
                        StringBuilder sb6 = new StringBuilder();
                        for (Map.Entry entry : concurrentHashMap3.entrySet()) {
                            List list4 = (List) entry.getValue();
                            if (list4 != null) {
                                sb6.append((String) entry.getKey());
                                sb6.append("|");
                                sb6.append(list4.size());
                                sb6.append(";");
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsReportHelper", "[updateSelectedLabelReport] SelectedLabelList size:%d", Integer.valueOf(concurrentHashMap3.size()));
                        TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct4 = l0Var2.f155135m;
                        timelineGroupUserBehaviorStruct4.f58334x = timelineGroupUserBehaviorStruct4.b("SelectedLabelList", sb6.toString(), true);
                    }
                    if (!com.tencent.mm.sdk.platformtools.x8.L0(arrayList5) && (timelineGroupUserBehaviorStruct2 = l0Var2.f155135m) != null) {
                        timelineGroupUserBehaviorStruct2.C = timelineGroupUserBehaviorStruct2.b("SelectedLabelidList", com.tencent.mm.sdk.platformtools.x8.c1(arrayList5, ";"), true);
                    }
                    SnsMethodCalculate.markEndTimeMs("updateSelectedLabelReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                }
            }
            SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            if (map != null) {
                SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                if (!((HashMap) map).isEmpty()) {
                    com.tencent.mm.plugin.sns.statistics.l0 l0Var3 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                    SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    l0Var3.getClass();
                    SnsMethodCalculate.markStartTimeMs("updateSelectedChatroomReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                    if (map != null) {
                        HashMap map3 = (HashMap) map;
                        if (!map3.isEmpty() && (timelineGroupUserBehaviorStruct = l0Var3.f155135m) != null) {
                            timelineGroupUserBehaviorStruct.f58327q = map3.keySet().size();
                            StringBuilder sb7 = new StringBuilder();
                            for (Map.Entry entry2 : map3.entrySet()) {
                                List list5 = (List) entry2.getValue();
                                if (list5 != null) {
                                    sb7.append((String) entry2.getKey());
                                    sb7.append("|");
                                    sb7.append(list5.size());
                                    sb7.append(";");
                                }
                            }
                            TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct5 = l0Var3.f155135m;
                            timelineGroupUserBehaviorStruct5.f58328r = timelineGroupUserBehaviorStruct5.b("SelectedChatroomList", sb7.toString(), true);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("updateSelectedChatroomReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                }
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$20");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$21 */
    /* loaded from: classes.dex */
    class AnonymousClass21 implements DialogInterface.OnClickListener {
        public AnonymousClass21() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$21");
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            AppCompatActivity context = SnsUploadUI.this.getContext();
            ((g70.f) jVar).getClass();
            pp4.u.g(context);
            dialogInterface.dismiss();
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$21");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$22 */
    /* loaded from: classes.dex */
    class AnonymousClass22 implements DialogInterface.OnClickListener {
        public AnonymousClass22(SnsUploadUI snsUploadUI) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$22");
            dialogInterface.dismiss();
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$22");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$23 */
    class AnonymousClass23 implements TextWatcher {
        public AnonymousClass23() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SnsMethodCalculate.markStartTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$23");
            SnsMethodCalculate.markEndTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$23");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
            SnsMethodCalculate.markStartTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$23");
            SnsMethodCalculate.markEndTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$23");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
            View viewFindViewById;
            SnsMethodCalculate.markStartTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$23");
            SnsUploadUI snsUploadUI = SnsUploadUI.this;
            if (snsUploadUI.f157795g.getText().toString().trim().length() > 10 && (viewFindViewById = snsUploadUI.findViewById(R.id.n91)) != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsUploadUI$23", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SnsUploadUI$23", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            SnsMethodCalculate.markEndTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$23");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$24 */
    class AnonymousClass24 implements View.OnTouchListener {
        public AnonymousClass24() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$24");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUploadUI$24", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
            boolean zD7 = SnsUploadUI.this.d7();
            ie0.a.i(zD7, this, "com/tencent/mm/plugin/sns/ui/SnsUploadUI$24", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$24");
            return zD7;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$25 */
    class AnonymousClass25 implements View.OnTouchListener {
        public AnonymousClass25() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$25");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUploadUI$25", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
            boolean zD7 = SnsUploadUI.this.d7();
            ie0.a.i(zD7, this, "com/tencent/mm/plugin/sns/ui/SnsUploadUI$25", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$25");
            return zD7;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$26 */
    public class AnonymousClass26 extends IListener<HellBizIdEvent> {
        public AnonymousClass26(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 184294137;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$26");
            HellBizIdEvent hellBizIdEvent = (HellBizIdEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$26");
            if (hellBizIdEvent != null) {
                dl.jh jhVar = hellBizIdEvent.f51780g;
                if (com.tencent.mm.sdk.platformtools.x8.D0(jhVar.f213279a, SnsUploadUI.this.hashCode() + "")) {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SNS_POST_BIZ_ID_STRING, jhVar.f213280b);
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$26");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$26");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$27 */
    class AnonymousClass27 implements TextWatcher {
        public AnonymousClass27() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SnsMethodCalculate.markStartTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$27");
            SnsMethodCalculate.markEndTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$27");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
            SnsMethodCalculate.markStartTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$27");
            SnsMethodCalculate.markEndTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$27");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
            SnsMethodCalculate.markStartTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$27");
            SnsUploadUI snsUploadUI = SnsUploadUI.this;
            snsUploadUI.enableOptionMenu(y6.o(snsUploadUI.f157795g.getText().toString()));
            SnsMethodCalculate.markEndTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$27");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$3 */
    class AnonymousClass3 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ byte[] f157849d;

        /* renamed from: e */
        public final /* synthetic */ int f157850e;

        public AnonymousClass3(byte[] bArr, int i16) {
            this.f157849d = bArr;
            this.f157850e = i16;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$3");
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.sns.storage.x1 x1VarGc = com.tencent.mm.plugin.sns.model.l4.gc();
            int i16 = SnsUploadUI.f157791r1;
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsUploadUI snsUploadUI = SnsUploadUI.this;
            String str = snsUploadUI.V;
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            x1VarGc.R0(str, this.f157849d, this.f157850e);
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            String str2 = snsUploadUI.V;
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "saveDraft draftKey:%s, cost time:%s", str2, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$3");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$4 */
    class AnonymousClass4 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ boolean f157852d;

        /* renamed from: e */
        public final /* synthetic */ String f157853e;

        public AnonymousClass4(boolean z16, String str) {
            z = z16;
            str = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$4");
            SnsUploadUI snsUploadUI = SnsUploadUI.this;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "exitAndSave shareType:%s realtimeType:%s", Integer.valueOf(snsUploadUI.f157808s), Integer.valueOf(snsUploadUI.getIntent().getIntExtra("Ksnsupload_type", -1)));
            SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.f157798l1 = 1;
            SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.f157811v.d(true);
            Parcel parcelObtain = Parcel.obtain();
            snsUploadUI.getIntent().putExtra("Kdescription", snsUploadUI.f157795g.getText().toString());
            snsUploadUI.getIntent().putExtra("KparseLen", snsUploadUI.f157795g.getPasterLen());
            Intent intent = snsUploadUI.getIntent();
            com.tencent.mm.plugin.sns.statistics.b0 b0Var = com.tencent.mm.plugin.sns.statistics.c0.f155083a;
            SnsMethodCalculate.markStartTimeMs("getContactTypeListJSON", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion");
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : b0Var.h().entrySet()) {
                jSONObject.put((String) entry.getKey(), ((Number) entry.getValue()).intValue());
            }
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            SnsMethodCalculate.markEndTimeMs("getContactTypeListJSON", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion");
            intent.putExtra("K_with_together_stat", string);
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markStartTimeMs("resetIntent", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.getIntent().putExtra("Kis_retry_edit", false);
            SnsMethodCalculate.markEndTimeMs("resetIntent", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.getIntent().writeToParcel(parcelObtain, 0);
            SnsUploadUI.N6(snsUploadUI, parcelObtain.marshall(), 0);
            SnsUploadUI.P6(snsUploadUI);
            int i17 = snsUploadUI.f157808s;
            int i18 = i17 != 0 ? i17 != 9 ? i17 != 14 ? 0 : 5 : 1 : 3;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Integer numValueOf = Integer.valueOf(i18);
            SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            String str = snsUploadUI.f157792J;
            SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            g0Var.c(14247, 0, numValueOf, str, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), 1);
            SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.b7(3);
            SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.c7();
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            boolean z16 = snsUploadUI.T;
            SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            if (z16) {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var.w().f58377j = 2L;
                l0Var.M();
            }
            if (snsUploadUI.f157811v instanceof q2) {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var2.x().f54985g = 3L;
                l0Var2.d();
            }
            if (z && str.equals("wxa5e0de08d96cc09d")) {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var3 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var3.A().f57251f = 3L;
                l0Var3.f();
            }
            SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.T6(-1);
            SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$4");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$5 */
    class AnonymousClass5 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ boolean f157855d;

        /* renamed from: e */
        public final /* synthetic */ String f157856e;

        public AnonymousClass5(boolean z16, String str) {
            z = z16;
            str = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$5");
            int i17 = SnsUploadUI.f157791r1;
            SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsUploadUI snsUploadUI = SnsUploadUI.this;
            snsUploadUI.f157798l1 = 2;
            SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            com.tencent.mm.plugin.sns.model.l4.sd().removeCallbacks(SnsUploadUI.O6(snsUploadUI));
            SnsUploadUI.N6(snsUploadUI, null, 0);
            SnsUploadUI.P6(snsUploadUI);
            String stringExtra = snsUploadUI.getIntent().getStringExtra("KSightThumbPath");
            String stringExtra2 = snsUploadUI.getIntent().getStringExtra("KSightPath");
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_clear_sns_tmp_file, true)) {
                kk3.c0 c0Var = kk3.c0.f290904a;
                c0Var.l(stringExtra2);
                c0Var.l(stringExtra);
            }
            if (snsUploadUI.f157811v instanceof y6) {
                snsUploadUI.f157795g.setText("");
            }
            int i18 = snsUploadUI.f157808s;
            int i19 = i18 != 0 ? i18 != 9 ? i18 != 14 ? 0 : 6 : 2 : 4;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Integer numValueOf = Integer.valueOf(i19);
            SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            String str = snsUploadUI.f157792J;
            SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            g0Var.c(14247, 0, numValueOf, str, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), 0);
            SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.b7(2);
            SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.c7();
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            boolean z16 = snsUploadUI.T;
            SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            if (z16) {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var.w().f58377j = 3L;
                l0Var.M();
            }
            snsUploadUI.f157811v.d(false);
            if (snsUploadUI.f157811v instanceof q2) {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var2.x().f54985g = 3L;
                l0Var2.d();
            }
            if (z && str.equals("wxa5e0de08d96cc09d")) {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var3 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var3.A().f57251f = 3L;
                l0Var3.f();
            }
            SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markStartTimeMs("exit", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.T6(0);
            SnsMethodCalculate.markEndTimeMs("exit", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$5");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$6 */
    class AnonymousClass6 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ boolean f157858d;

        /* renamed from: e */
        public final /* synthetic */ String f157859e;

        public AnonymousClass6(boolean z16, String str) {
            z = z16;
            str = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$6");
            int i17 = SnsUploadUI.f157791r1;
            SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsUploadUI snsUploadUI = SnsUploadUI.this;
            snsUploadUI.f157798l1 = 4;
            SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            com.tencent.mm.plugin.sns.model.l4.sd().removeCallbacks(SnsUploadUI.O6(snsUploadUI));
            SnsUploadUI.N6(snsUploadUI, null, 0);
            SnsUploadUI.P6(snsUploadUI);
            SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.b7(2);
            SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.c7();
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            boolean z16 = snsUploadUI.T;
            SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            if (z16) {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var.w().f58377j = 3L;
                l0Var.M();
            }
            if (snsUploadUI.f157811v instanceof q2) {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var2.x().f54985g = 3L;
                l0Var2.d();
            }
            if (z && str.equals("wxa5e0de08d96cc09d")) {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var3 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var3.A().f57251f = 3L;
                l0Var3.f();
            }
            SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markStartTimeMs("exit", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            snsUploadUI.T6(0);
            SnsMethodCalculate.markEndTimeMs("exit", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$6");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$7 */
    /* loaded from: classes.dex */
    class AnonymousClass7 implements View.OnClickListener {

        /* renamed from: d */
        public long f157861d;

        public AnonymousClass7() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$7");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUploadUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            if (System.currentTimeMillis() - this.f157861d > 500) {
                SnsUploadUI.L6(SnsUploadUI.this);
            }
            this.f157861d = System.currentTimeMillis();
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsUploadUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$7");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$8 */
    /* loaded from: classes.dex */
    class AnonymousClass8 implements View.OnLongClickListener {
        public AnonymousClass8() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$8");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUploadUI$8", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
            SnsUploadUI.L6(SnsUploadUI.this);
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/SnsUploadUI$8", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$8");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$9 */
    class AnonymousClass9 implements TextWatcher {

        /* renamed from: d */
        public final /* synthetic */ boolean[] f157864d;

        public AnonymousClass9(boolean[] zArr) {
            zArr = zArr;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SnsMethodCalculate.markStartTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$9");
            SnsUploadUI snsUploadUI = SnsUploadUI.this;
            AbsSnsUploadSayFooter absSnsUploadSayFooter = snsUploadUI.f157802p;
            String string = snsUploadUI.f157795g.getText().toString();
            absSnsUploadSayFooter.getClass();
            SnsMethodCalculate.markStartTimeMs("checkTipsVisibilityByText", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
            SnsEditTipsWidget snsEditTipsWidget = absSnsUploadSayFooter.f160920m;
            if (snsEditTipsWidget != null) {
                snsEditTipsWidget.b(string);
            }
            SnsMethodCalculate.markEndTimeMs("checkTipsVisibilityByText", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
            SnsMethodCalculate.markEndTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$9");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
            SnsMethodCalculate.markStartTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$9");
            SnsMethodCalculate.markEndTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$9");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
            SnsMethodCalculate.markStartTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$9");
            boolean[] zArr = zArr;
            boolean z16 = zArr[0];
            xc3.r rVar = xc3.r.INSTANCE;
            if (z16) {
                zArr[0] = false;
                rVar.ta("ie_sns_upload");
            }
            rVar.w5("ie_sns_upload");
            SnsMethodCalculate.markEndTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$9");
        }
    }

    public static void L6(SnsUploadUI snsUploadUI) {
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        snsUploadUI.getClass();
        SnsMethodCalculate.markStartTimeMs("descTextViewOnClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        snsUploadUI.f157795g.j();
        if (snsUploadUI.f157802p.b()) {
            snsUploadUI.f157802p.g();
        }
        if (!com.tencent.mm.sdk.platformtools.d2.j(snsUploadUI)) {
            snsUploadUI.f157802p.f();
        }
        snsUploadUI.getContentView().postInvalidate();
        SnsMethodCalculate.markEndTimeMs("descTextViewOnClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    public static /* synthetic */ com.tencent.mm.ui.widget.dialog.c4 M6(SnsUploadUI snsUploadUI) {
        SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        com.tencent.mm.ui.widget.dialog.c4 c4Var = snsUploadUI.U;
        SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        return c4Var;
    }

    public static void N6(SnsUploadUI snsUploadUI, byte[] bArr, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        snsUploadUI.getClass();
        SnsMethodCalculate.markStartTimeMs("saveDraft", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        com.tencent.mm.plugin.sns.model.l4.xd().post(snsUploadUI.new AnonymousClass3(bArr, i16));
        SnsMethodCalculate.markEndTimeMs("saveDraft", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    public static /* synthetic */ Runnable O6(SnsUploadUI snsUploadUI) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        Runnable runnable = snsUploadUI.Y;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        return runnable;
    }

    public static /* synthetic */ void P6(SnsUploadUI snsUploadUI) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        snsUploadUI.S6();
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    public static void a7(int i16, String str, String str2, long j16, String str3) {
        SnsMethodCalculate.markStartTimeMs("reportInputMenu", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        ((sb0.y1) ((tb0.t0) bv4.n0.c(tb0.t0.class))).aa(null, 1, 1, nt0.w1.s(), str2, 1, "", str3, i16, str, j16);
        SnsMethodCalculate.markEndTimeMs("reportInputMenu", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:433:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x05fd  */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q6() {
        /*
            Method dump skipped, instructions count: 1570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUploadUI.Q6():void");
    }

    public void R6(Bundle bundle) {
        View viewB;
        SnsMethodCalculate.markStartTimeMs("attachWidget", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "attachWidget. share type %d, isManuSnsPost:%b", Integer.valueOf(this.f157808s), Boolean.valueOf(this.f157809t));
        int i16 = this.f157808s;
        if (i16 == 0 || i16 == 14 || i16 == 9) {
            Parcel parcelObtain = Parcel.obtain();
            getIntent().writeToParcel(parcelObtain, 0);
            parcelObtain.marshall();
            if (this.f157808s == 9) {
                setMMTitle(getContext().getResources().getString(R.string.jg3));
            } else {
                setMMTitle("");
            }
        }
        int i17 = this.f157808s;
        switch (i17) {
            case 0:
            case 28:
                this.V = "draft_normal";
                this.f157811v = W6(i17);
                this.f157795g.addTextChangedListener(new TextWatcher() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.23
                    public AnonymousClass23() {
                    }

                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable editable) {
                        SnsMethodCalculate.markStartTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$23");
                        SnsMethodCalculate.markEndTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$23");
                    }

                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence charSequence, int i162, int i172, int i18) {
                        SnsMethodCalculate.markStartTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$23");
                        SnsMethodCalculate.markEndTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$23");
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence charSequence, int i162, int i172, int i18) {
                        View viewFindViewById;
                        SnsMethodCalculate.markStartTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$23");
                        SnsUploadUI snsUploadUI = SnsUploadUI.this;
                        if (snsUploadUI.f157795g.getText().toString().trim().length() > 10 && (viewFindViewById = snsUploadUI.findViewById(R.id.n91)) != null) {
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(8);
                            Collections.reverse(arrayList);
                            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsUploadUI$23", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SnsUploadUI$23", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        SnsMethodCalculate.markEndTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$23");
                    }
                });
                break;
            case 1:
                String stringExtra = getIntent().getStringExtra("ksnsupload_bizstyle_cover_url");
                if (fz3.d.f234378a.a() && !TextUtils.isEmpty(stringExtra)) {
                    this.f157811v = new p1(this);
                    break;
                } else {
                    this.f157811v = new b5(this);
                    break;
                }
                break;
            case 2:
                this.f157811v = new f6(this);
                break;
            case 3:
                this.f157811v = new z7(this, 9);
                break;
            case 4:
                this.f157811v = new c2(this);
                break;
            case 5:
                this.f157811v = new z7(this, 14);
                break;
            case 6:
                this.f157811v = new z7(this, 12);
                break;
            case 7:
                this.f157811v = new z7(this, 13);
                break;
            case 8:
                this.f157811v = new mw(this);
                break;
            case 9:
                this.V = "draft_text";
                String stringExtra2 = getIntent().getStringExtra("Kdescription");
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                String str = stringExtra2 != null ? stringExtra2 : "";
                int iJ1 = com.tencent.mm.sdk.platformtools.x8.j1(Integer.valueOf(getIntent().getIntExtra("KparseLen", 0)), 0);
                this.f157811v = new y6(this, str);
                this.f157795g.setPasterLen(iJ1);
                this.f157795g.setText(z05.d.a(getContext(), str));
                AppCompatActivity context = getContext();
                View view = this.f157795g.view();
                SnsMethodCalculate.markStartTimeMs("launch", "com.tencent.mm.plugin.sns.ui.listener.SnsAutoShowVKBOnUICreate");
                if (view != null) {
                    view.requestFocus();
                }
                rd5.u0 u0Var = rd5.t0.f344539d;
                com.tencent.mm.plugin.sns.ui.listener.b bVar = new com.tencent.mm.plugin.sns.ui.listener.b(context, view);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(bVar, 200L, false);
                SnsMethodCalculate.markEndTimeMs("launch", "com.tencent.mm.plugin.sns.ui.listener.SnsAutoShowVKBOnUICreate");
                d55.g gVar = this.f157795g;
                gVar.setSelection(gVar.getText().length());
                SnsMethodCalculate.markStartTimeMs("watchInputTextEnablePost", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "watchInputTextEnablePost: ", null);
                this.f157795g.addTextChangedListener(new TextWatcher() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.27
                    public AnonymousClass27() {
                    }

                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable editable) {
                        SnsMethodCalculate.markStartTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$27");
                        SnsMethodCalculate.markEndTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$27");
                    }

                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence charSequence, int i162, int i172, int i18) {
                        SnsMethodCalculate.markStartTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$27");
                        SnsMethodCalculate.markEndTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$27");
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence charSequence, int i162, int i172, int i18) {
                        SnsMethodCalculate.markStartTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$27");
                        SnsUploadUI snsUploadUI = SnsUploadUI.this;
                        snsUploadUI.enableOptionMenu(y6.o(snsUploadUI.f157795g.getText().toString()));
                        SnsMethodCalculate.markEndTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$27");
                    }
                });
                SnsMethodCalculate.markEndTimeMs("watchInputTextEnablePost", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                break;
            case 10:
                this.f157811v = new a2(this);
                break;
            case 11:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 29:
            case 32:
            case 34:
            case 40:
            case 41:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 46:
                this.f157811v = new b5(this);
                break;
            case 12:
                this.f157811v = new b2(this);
                break;
            case 13:
            case 33:
                this.f157811v = new d2(this, i17);
                break;
            case 14:
                this.V = "draft_normal";
                this.f157811v = W6(i17);
                break;
            case 17:
            case 45:
                this.f157811v = new q2(this);
                break;
            case 19:
                this.f157811v = new r5(this);
                break;
            case 21:
                this.f157811v = new o2(this);
                break;
            case 23:
                this.f157811v = new x5(this);
                break;
            case 25:
            case 37:
                this.f157811v = new my(this);
                break;
            case 27:
                this.f157811v = new n2(this);
                break;
            case 30:
                this.f157811v = new v2(this);
                break;
            case 35:
                this.f157811v = new b6(this);
                break;
            case 36:
                this.f157811v = new h2(this);
                break;
            case 38:
                this.f157811v = new q2(this);
                break;
            case 44:
                if (!fz3.d.f234378a.t()) {
                    this.f157811v = new n7(this);
                    break;
                } else {
                    this.f157811v = new t04.a(this);
                    break;
                }
        }
        this.f157811v.i(bundle);
        if (this.S.c()) {
            this.V = this.S.b();
        }
        z4 z4Var = this.f157811v;
        if ((z4Var instanceof o7) && !(z4Var instanceof t2)) {
            View viewFindViewById = findViewById(R.id.n7x);
            View viewFindViewById2 = findViewById(R.id.n91);
            DynamicGridView dynamicGridView = (DynamicGridView) findViewById(R.id.naf);
            this.f157807r = dynamicGridView;
            dynamicGridView.setNeedBanTouch(this.M);
            this.f157807r.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.24
                public AnonymousClass24() {
                }

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$24");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view2);
                    arrayList.add(motionEvent);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUploadUI$24", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
                    boolean zD7 = SnsUploadUI.this.d7();
                    ie0.a.i(zD7, this, "com/tencent/mm/plugin/sns/ui/SnsUploadUI$24", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$24");
                    return zD7;
                }
            });
            viewB = ((o7) this.f157811v).s(viewFindViewById, findViewById(R.id.cry), this.f157807r, viewFindViewById2, findViewById(R.id.pmh));
            this.f157807r.setVisibility(0);
            this.S.a((RelativeLayout) this.f157807r.getParent(), this.f157807r.getPaddingLeft());
        } else if (z4Var instanceof t04.a) {
            View viewFindViewById3 = findViewById(R.id.n7x);
            View viewFindViewById4 = findViewById(R.id.n91);
            DynamicGridView dynamicGridView2 = (DynamicGridView) findViewById(R.id.naf);
            this.f157807r = dynamicGridView2;
            dynamicGridView2.setNeedBanTouch(this.M);
            this.f157807r.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.25
                public AnonymousClass25() {
                }

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$25");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view2);
                    arrayList.add(motionEvent);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUploadUI$25", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
                    boolean zD7 = SnsUploadUI.this.d7();
                    ie0.a.i(zD7, this, "com/tencent/mm/plugin/sns/ui/SnsUploadUI$25", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$25");
                    return zD7;
                }
            });
            View viewFindViewById5 = findViewById(R.id.pmh);
            t04.a aVar = (t04.a) this.f157811v;
            View viewFindViewById6 = findViewById(R.id.cry);
            DynamicGridView dynamicGridView3 = this.f157807r;
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.widget.multi_image.MultiPicWidget");
            u04.c1 c1Var = (u04.c1) aVar.k(u04.c1.class);
            c1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
            StringBuilder sb6 = new StringBuilder("initView: previewImage null[");
            sb6.append(c1Var.f368812n == null);
            sb6.append(']');
            c1Var.f(sb6.toString());
            if (c1Var.f368812n == null) {
                c1Var.f368812n = new k04.j(viewFindViewById3, viewFindViewById6, viewFindViewById4, viewFindViewById5, c1Var.c(), c1Var.m().v().e(), 9, dynamicGridView3, c1Var.f368814p, c1Var.f368815q, !c1Var.f368813o);
            } else {
                c1Var.p();
            }
            u4 u4Var = c1Var.f368812n;
            kotlin.jvm.internal.o.d(u4Var);
            SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
            SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
            viewB = ((k04.s) u4Var).f285487c;
            kotlin.jvm.internal.o.f(viewB, "getView(...)");
            SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
            SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.widget.multi_image.MultiPicWidget");
            this.f157807r.setVisibility(0);
            this.S.a((RelativeLayout) this.f157807r.getParent(), this.f157807r.getPaddingLeft());
        } else {
            viewB = z4Var.b();
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.pm_);
            this.f157796h = linearLayout;
            linearLayout.setVisibility(0);
            this.f157796h.setClipChildren(false);
            if (viewB != null) {
                this.f157796h.addView(viewB);
                lg lgVar = this.S;
                LinearLayout parent = this.f157796h;
                lgVar.getClass();
                SnsMethodCalculate.markStartTimeMs("addEcsViewToWidgetContainer", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper");
                kotlin.jvm.internal.o.g(parent, "parent");
                if (lgVar.c()) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.setMargins(0, is4.a.b(parent.getContext(), 4), 0, 0);
                    Context context2 = parent.getContext();
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    View viewD = lg.d(lgVar, context2, false, 2, null);
                    lg.f159735c.f(viewD, 15, lgVar.f159736a);
                    parent.addView(viewD, layoutParams);
                    SnsMethodCalculate.markEndTimeMs("addEcsViewToWidgetContainer", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper");
                } else {
                    SnsMethodCalculate.markEndTimeMs("addEcsViewToWidgetContainer", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper");
                }
            } else {
                this.f157796h.setVisibility(8);
            }
            int i18 = this.f157808s;
            if (i18 == 9 || i18 == 14) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "attachWidget: show view: widget_line", null);
                View viewFindViewById7 = findViewById(R.id.pmh);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewFindViewById7.getLayoutParams();
                layoutParams2.addRule(3, R.id.pm_);
                layoutParams2.topMargin = (int) (com.tencent.mm.sdk.platformtools.x.g0().density * (this.f157808s == 9 ? 128 : 96));
                viewFindViewById7.setLayoutParams(layoutParams2);
            }
        }
        z4 z4Var2 = this.f157811v;
        if ((z4Var2 instanceof b5) || (z4Var2 instanceof r5)) {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) viewB.getLayoutParams();
            layoutParams3.width = -1;
            viewB.setLayoutParams(layoutParams3);
        }
        z4 z4Var3 = this.f157811v;
        if ((z4Var3 instanceof c2) || (z4Var3 instanceof a2) || (z4Var3 instanceof b2) || (z4Var3 instanceof d2)) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) viewB.getLayoutParams();
            layoutParams4.width = -1;
            viewB.setLayoutParams(layoutParams4);
        }
        i7();
        if (this.f157808s == 0) {
            SnsMethodCalculate.markStartTimeMs("initDragDropEvent", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            z4 z4Var4 = this.f157811v;
            if ((z4Var4 instanceof o7) || (z4Var4 instanceof t04.a)) {
                com.tencent.mm.plugin.sns.model.l4.xd().post(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.2

                    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsUploadUI$2$1 */
                    class AnonymousClass1 implements View.OnDragListener {
                        public AnonymousClass1() {
                        }

                        @Override // android.view.View.OnDragListener
                        public boolean onDrag(View v16, DragEvent v17) {
                            /*
                                Method dump skipped, instructions count: 597
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUploadUI.AnonymousClass2.AnonymousClass1.onDrag(android.view.View, android.view.DragEvent):boolean");
                        }
                    }

                    public AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$2");
                        AnonymousClass1 anonymousClass1 = new View.OnDragListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.2.1
                            public AnonymousClass1() {
                            }

                            @Override // android.view.View.OnDragListener
                            public boolean onDrag(View v16, DragEvent v17) {
                                /*
                                    Method dump skipped, instructions count: 597
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUploadUI.AnonymousClass2.AnonymousClass1.onDrag(android.view.View, android.view.DragEvent):boolean");
                            }
                        };
                        int i162 = SnsUploadUI.f157791r1;
                        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        SnsUploadUI snsUploadUI = SnsUploadUI.this;
                        FrameLayout frameLayout = snsUploadUI.Z;
                        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        if (frameLayout != null) {
                            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                            FrameLayout frameLayout2 = snsUploadUI.Z;
                            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                            frameLayout2.setOnDragListener(anonymousClass1);
                        }
                        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$2");
                    }
                });
                SnsMethodCalculate.markEndTimeMs("initDragDropEvent", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUploadUI", "widget is not instanceof PicWidget", null);
                SnsMethodCalculate.markEndTimeMs("initDragDropEvent", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            }
        }
        SnsMethodCalculate.markEndTimeMs("attachWidget", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    public final void S6() {
        SnsMethodCalculate.markStartTimeMs("cleanDraftSessionId", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        if (this.f157808s == 9) {
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SNS_OPEN_UPLOAD_DRAFT_NEWTEXT_LAST_SESSIONID_STRING, this.f157792J);
        } else {
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SNS_OPEN_UPLOAD_DRAFT_LAST_SESSIONID_STRING, this.f157792J);
        }
        SnsMethodCalculate.markEndTimeMs("cleanDraftSessionId", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    public final void T6(int i16) {
        SnsMethodCalculate.markStartTimeMs("exit", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        com.tencent.mm.plugin.sns.statistics.p0.f155223a.b(i16 == -1 ? 1 : 2);
        if (this.f157795g != null) {
            gx3.u0 u0VarV6 = V6();
            u0VarV6.d(this.f157795g.getLayout());
            u0VarV6.c(1, 2);
            u0VarV6.b();
        }
        if (this.K) {
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.O(10, "", 0, 0, nt0.kc.c(), 0);
        }
        Intent intent = new Intent();
        intent.putExtra("sns_upload_is_cancel_save_draft", i16 == -1);
        setResult(0, intent);
        finish();
        pw3.x0.m();
        SnsMethodCalculate.markEndTimeMs("exit", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U6() {
        /*
            Method dump skipped, instructions count: 539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUploadUI.U6():void");
    }

    public final gx3.u0 V6() {
        SnsMethodCalculate.markStartTimeMs("getInputAreaReporter", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        if (this.R == null) {
            this.R = new gx3.u0();
        }
        gx3.u0 u0Var = this.R;
        SnsMethodCalculate.markEndTimeMs("getInputAreaReporter", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        return u0Var;
    }

    public final z4 W6(int i16) {
        SnsMethodCalculate.markStartTimeMs("getWidgetFromCache", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        Map map = this.N;
        z4 t2Var = (z4) ((HashMap) map).get(Integer.valueOf(i16));
        if (t2Var == null) {
            if (i16 == 0) {
                t2Var = fz3.d.f234378a.t() ? new t04.a(this) : new n7(this);
            } else if (i16 == 14) {
                t2Var = new i6(this);
            } else if (i16 == 28) {
                t2Var = new t2(this);
            }
            ((HashMap) map).put(Integer.valueOf(i16), t2Var);
        }
        SnsMethodCalculate.markEndTimeMs("getWidgetFromCache", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        return t2Var;
    }

    public final void X6() {
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        this.f157809t = getIntent().getBooleanExtra("KSnsPostManu", false);
        this.f157810u = getIntent().getLongExtra("KTouchCameraTime", 0L);
        int intExtra = getIntent().getIntExtra("Ksnsupload_type", 0);
        this.f157808s = intExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "initData shareType:%s", Integer.valueOf(intExtra));
        this.f157804p1 = getIntent().getBooleanExtra("Kis_take_photo", false) ? 2 : 1;
        this.F = getIntent().getBooleanExtra("need_result", false);
        this.G = getIntent().getBooleanExtra("K_go_to_SnsTimeLineUI", false);
        this.I = getIntent().getStringExtra("Ksnsupload_canvas_info");
        this.f157792J = getIntent().getStringExtra("KSessionID");
        this.K = getIntent().getBooleanExtra("ksnsupload_finder_need_report", false);
        this.L = getIntent().getBooleanExtra("need_ban_back_tips", false);
        this.M = getIntent().getBooleanExtra("need_ban_pic_touch", false);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f157792J)) {
            this.f157792J = pw3.x0.l();
            getIntent().putExtra("KSessionID", this.f157792J);
        } else {
            this.f157804p1 = 3;
        }
        ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
        this.f157814x0 = es2.n.k(79);
        jx3.s sVar = (jx3.s) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).da(this, 2, jx3.s.class);
        if (sVar != null) {
            sVar.f284558d = this.f157814x0;
        }
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Y6(Bundle bundle) {
        String string;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        this.f157793e = (WrapScollview) findViewById(R.id.mcm);
        this.f157794f = findViewById(R.id.n7x);
        SnsMethodCalculate.markStartTimeMs("customizeInputView", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        SnsMethodCalculate.markEndTimeMs("customizeInputView", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        d55.g gVar = (d55.g) findViewById(R.id.n7y);
        this.f157795g = gVar;
        gVar.setTextSize(0, is4.a.f(getContext(), R.dimen.ia) * is4.a.q(this));
        d55.h hVarG = d55.h.g(this.f157795g);
        int iM = ho.c.m();
        hVarG.f1004f = 0;
        hVarG.f1003e = iM;
        hVarG.f999a = true;
        hVarG.d(null);
        this.f157795g.b(((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ka());
        this.f157795g.getInputExtras(true).putInt("wechat_scene", 3);
        this.f157795g.getInputExtras(true).putBoolean("if_support_wx_emoji", true);
        SnsMethodCalculate.markStartTimeMs("initSelectHelper", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        p55.j bounceView = getBounceView();
        if (bounceView != 0) {
            ((NestedBounceView) bounceView).f(new p55.i() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.14
                public AnonymousClass14() {
                }

                @Override // p55.i
                public void e(int i16) {
                    SnsMethodCalculate.markStartTimeMs("onBounceOffsetChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$14");
                    SnsMethodCalculate.markEndTimeMs("onBounceOffsetChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$14");
                }

                @Override // p55.i
                public void v(int i16) {
                    SnsMethodCalculate.markStartTimeMs("onBounceStart", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$14");
                    SnsUploadUI.this.d7();
                    SnsMethodCalculate.markEndTimeMs("onBounceStart", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$14");
                }
            });
        }
        this.f157795g.a(((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ia(), com.tencent.mm.sdk.platformtools.k2.f(getContext()), new k55.u() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.15
            public AnonymousClass15() {
            }

            @Override // k55.u
            public void a(View view, k55.t tVar, String str) {
                SnsMethodCalculate.markStartTimeMs("onMenuItemClicked", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$15");
                long jE = nt0.kc.e();
                if (tVar.f286518b == 2) {
                    SnsUploadUI snsUploadUI = SnsUploadUI.this;
                    snsUploadUI.f157795g.getText().insert(snsUploadUI.f157795g.getSelectionStart(), snsUploadUI.f157795g.o().getString(R.string.jo7));
                    SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    String str2 = snsUploadUI.f157814x0;
                    SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    SnsUploadUI.a7(2, "", "", jE, str2);
                }
                SnsMethodCalculate.markEndTimeMs("onMenuItemClicked", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$15");
            }

            @Override // k55.u
            public void b(List list, int i16) {
                SnsMethodCalculate.markStartTimeMs("onMenuInit", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$15");
                long jE = nt0.kc.e();
                ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
                if (i16 != 8 && i16 != 1) {
                    ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
                    if (!mh4.l2.l()) {
                        SnsUploadUI snsUploadUI = SnsUploadUI.this;
                        list.add(new k55.t(snsUploadUI.f157795g.o().getString(R.string.jo7), 2));
                        SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        String str = snsUploadUI.f157814x0;
                        SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        SnsUploadUI.a7(1, "", "", jE, str);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("onMenuInit", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$15");
            }
        }, new k55.q(this) { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.16

            /* renamed from: a */
            public final /* synthetic */ p55.j f157832a;

            public AnonymousClass16(final SnsUploadUI this, p55.j bounceView2) {
                jVar = bounceView2;
            }

            @Override // k55.q
            public k55.s a(k55.s sVar) {
                SnsMethodCalculate.markStartTimeMs("onAppend", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$16");
                sVar.f286514h = true;
                sVar.f286515i = jVar;
                SnsMethodCalculate.markEndTimeMs("onAppend", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$16");
                return sVar;
            }
        });
        this.f157795g.addTextChangedListener(new TextWatcher() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.17

            /* renamed from: d */
            public final List f157833d = new LinkedList();

            public AnonymousClass17() {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) throws Resources.NotFoundException {
                SnsMethodCalculate.markStartTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$17");
                SnsUploadUI snsUploadUI = SnsUploadUI.this;
                Editable text = snsUploadUI.f157795g.getText();
                List list = this.f157833d;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    text.removeSpan((ForegroundColorSpan) it.next());
                }
                ((LinkedList) list).clear();
                String string2 = snsUploadUI.f157795g.getText().toString();
                ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
                Matcher matcher = com.tencent.mm.pluginsdk.ui.span.z.f180870u.matcher(string2);
                while (matcher.find()) {
                    matcher.group();
                    int iStart = matcher.start();
                    int iEnd = matcher.end();
                    snsUploadUI.getClass();
                    SnsMethodCalculate.markStartTimeMs("getTopicSpanLinkColor", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    int color = snsUploadUI.getResources().getColor(R.color.Link_100);
                    SnsMethodCalculate.markEndTimeMs("getTopicSpanLinkColor", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(color);
                    ((LinkedList) list).add(foregroundColorSpan);
                    text.setSpan(foregroundColorSpan, iStart, iEnd, 33);
                }
                SnsMethodCalculate.markEndTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$17");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
                SnsMethodCalculate.markStartTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$17");
                SnsMethodCalculate.markEndTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$17");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
                SnsMethodCalculate.markStartTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$17");
                SnsMethodCalculate.markEndTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$17");
            }
        });
        SnsMethodCalculate.markEndTimeMs("initSelectHelper", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(getIntent().getStringExtra("Kdescription"))) {
            this.f157795g.setText(z05.d.a(getContext(), getIntent().getStringExtra("Kdescription")));
        } else if (this.f157795g != null && bundle != null && (string = bundle.getString("contentdesc")) != null) {
            this.f157795g.setText(string);
        }
        if (this.f157808s == 8) {
            this.f157795g.setText(z05.d.a(getContext(), getIntent().getStringExtra("Kdescription")));
        }
        this.f157795g.setPasterLen(getIntent().getIntExtra("KparseLen", 0));
        AbsSnsUploadSayFooter absSnsUploadSayFooter = (AbsSnsUploadSayFooter) findViewById(R.id.m9x);
        this.f157802p = absSnsUploadSayFooter;
        absSnsUploadSayFooter.setMMEditText(this.f157795g);
        this.f157802p.setVisibility(4);
        this.Z = (FrameLayout) findViewById(R.id.m7m);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        com.tencent.mm.plugin.sns.model.l4.mc().P3(displayMetrics.widthPixels, displayMetrics.heightPixels);
        this.f157795g.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.7

            /* renamed from: d */
            public long f157861d;

            public AnonymousClass7() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$7");
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUploadUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                if (System.currentTimeMillis() - this.f157861d > 500) {
                    SnsUploadUI.L6(SnsUploadUI.this);
                }
                this.f157861d = System.currentTimeMillis();
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsUploadUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$7");
            }
        });
        this.f157795g.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.8
            public AnonymousClass8() {
            }

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$8");
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUploadUI$8", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
                SnsUploadUI.L6(SnsUploadUI.this);
                ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/SnsUploadUI$8", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$8");
                return false;
            }
        });
        boolean[] zArr = {false};
        this.f157795g.addTextChangedListener(new TextWatcher() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.9

            /* renamed from: d */
            public final /* synthetic */ boolean[] f157864d;

            public AnonymousClass9(boolean[] zArr2) {
                zArr = zArr2;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                SnsMethodCalculate.markStartTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$9");
                SnsUploadUI snsUploadUI = SnsUploadUI.this;
                AbsSnsUploadSayFooter absSnsUploadSayFooter2 = snsUploadUI.f157802p;
                String string2 = snsUploadUI.f157795g.getText().toString();
                absSnsUploadSayFooter2.getClass();
                SnsMethodCalculate.markStartTimeMs("checkTipsVisibilityByText", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
                SnsEditTipsWidget snsEditTipsWidget = absSnsUploadSayFooter2.f160920m;
                if (snsEditTipsWidget != null) {
                    snsEditTipsWidget.b(string2);
                }
                SnsMethodCalculate.markEndTimeMs("checkTipsVisibilityByText", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
                SnsMethodCalculate.markEndTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$9");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
                SnsMethodCalculate.markStartTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$9");
                SnsMethodCalculate.markEndTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$9");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
                SnsMethodCalculate.markStartTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$9");
                boolean[] zArr2 = zArr;
                boolean z162 = zArr2[0];
                xc3.r rVar = xc3.r.INSTANCE;
                if (z162) {
                    zArr2[0] = false;
                    rVar.ta("ie_sns_upload");
                }
                rVar.w5("ie_sns_upload");
                SnsMethodCalculate.markEndTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$9");
            }
        });
        this.f157793e.setContentView(this.f157795g.view());
        this.f157793e.setDoComputeScrollDeltaToGetChildRectOnScreen(false);
        String stringExtra = getIntent().getStringExtra("reportSessionId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        SnsUploadConfigView snsUploadConfigView = (SnsUploadConfigView) findViewById(R.id.c9w);
        this.f157805q = snsUploadConfigView;
        boolean z17 = this.f157808s == 14 && !stringExtra.contains("wx5dfbe0a95623607b");
        snsUploadConfigView.getClass();
        SnsMethodCalculate.markStartTimeMs("initSettings", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        snsUploadConfigView.f157788n = z17;
        if (z17) {
            rg0.j1.i();
            rg0.j1.n().f345592b.a(2842, snsUploadConfigView);
            com.tencent.mm.plugin.sns.model.h2 h2Var = new com.tencent.mm.plugin.sns.model.h2(-1216949095);
            rg0.j1.i();
            rg0.j1.n().f345592b.g(h2Var);
        }
        i24 i24Var = snsUploadConfigView.f157790p;
        i24Var.f401271e = -1000.0f;
        i24Var.f401270d = -1000.0f;
        SnsMethodCalculate.markStartTimeMs("restoreSyncFlagStatus", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        if (snsUploadConfigView.f157785h) {
            SnsMethodCalculate.markEndTimeMs("restoreSyncFlagStatus", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        } else {
            rg0.j1.i();
            com.tencent.mm.sdk.platformtools.x8.q1((Integer) rg0.j1.u().d().l(68404, null));
            SnsMethodCalculate.markEndTimeMs("restoreSyncFlagStatus", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        }
        snsUploadConfigView.a();
        snsUploadConfigView.b();
        SnsMethodCalculate.markEndTimeMs("initSettings", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        if (this.f157808s != 0) {
            SnsUploadConfigView snsUploadConfigView2 = this.f157805q;
            snsUploadConfigView2.getClass();
            SnsMethodCalculate.markStartTimeMs("setSyncGone", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
            snsUploadConfigView2.f157781d.setVisibility(8);
            snsUploadConfigView2.f157782e.setVisibility(8);
            snsUploadConfigView2.f157786i = false;
            SnsMethodCalculate.markEndTimeMs("setSyncGone", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        }
        if (this.f157808s == 9) {
            SnsUploadConfigView snsUploadConfigView3 = this.f157805q;
            snsUploadConfigView3.getClass();
            SnsMethodCalculate.markStartTimeMs("showQzone", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
            if (snsUploadConfigView3.f157783f && snsUploadConfigView3.f157784g) {
                snsUploadConfigView3.f157781d.setVisibility(0);
            }
            SnsMethodCalculate.markEndTimeMs("showQzone", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        }
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.10
            public AnonymousClass10() {
            }

            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$10");
                int i16 = SnsUploadUI.f157791r1;
                SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsUploadUI.this.U6();
                SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$10");
                return true;
            }
        });
        kx3.b.f294493a.d("view_exp");
        addTextOptionMenu(0, getString(R.string.je8), new AnonymousClass11(zArr), null, new View.OnTouchListener(this) { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.12

            /* renamed from: d */
            public final /* synthetic */ boolean[] f157828d;

            public AnonymousClass12(final SnsUploadUI this, boolean[] zArr2) {
                zArr = zArr2;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v16, MotionEvent v17) {
                /*
                    this = this;
                    java.lang.String r0 = "onTouch"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsUploadUI$12"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    java.lang.String r2 = "com/tencent/mm/plugin/sns/ui/SnsUploadUI$12"
                    java.lang.String r3 = "android/view/View$OnTouchListener"
                    java.lang.String r4 = "onTouch"
                    java.lang.String r5 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                    java.util.ArrayList r6 = new java.util.ArrayList
                    r6.<init>()
                    r6.add(r13)
                    r6.add(r14)
                    java.lang.Object[] r7 = r6.toArray()
                    r6.clear()
                    r6 = r12
                    ie0.a.b(r2, r3, r4, r5, r6, r7)
                    int r13 = r14.getAction()
                    xc3.r r2 = xc3.r.INSTANCE
                    r3 = 0
                    r4 = 1
                    java.lang.String r5 = "ce_sns_upload"
                    if (r13 == 0) goto L43
                    if (r13 == r4) goto L3c
                    r6 = 5
                    if (r13 == r6) goto L43
                    r4 = 6
                    if (r13 == r4) goto L3c
                    goto L4c
                L3c:
                    r2.r2(r5, r14)
                    r2.G9(r5)
                    goto L4c
                L43:
                    boolean[] r13 = r2
                    r13[r3] = r4
                    java.lang.String r13 = "<SnsUpload>"
                    r2.m7(r5, r13)
                L4c:
                    java.lang.String r8 = "com/tencent/mm/plugin/sns/ui/SnsUploadUI$12"
                    java.lang.String r9 = "android/view/View$OnTouchListener"
                    java.lang.String r10 = "onTouch"
                    java.lang.String r11 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                    r6 = 0
                    r7 = r12
                    ie0.a.i(r6, r7, r8, r9, r10, r11)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUploadUI.AnonymousClass12.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        }, com.tencent.mm.ui.xa.GREEN);
        findViewById(R.id.otq).setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.13
            public AnonymousClass13() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$13");
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUploadUI$13", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
                if (SnsUploadUI.this.d7()) {
                    ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/SnsUploadUI$13", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$13");
                    return true;
                }
                ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/SnsUploadUI$13", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$13");
                return false;
            }
        });
        com.tencent.mm.plugin.sns.model.x7 x7VarVc = com.tencent.mm.plugin.sns.model.l4.Vc();
        boolean z18 = !this.f157809t;
        x7VarVc.getClass();
        SnsMethodCalculate.markStartTimeMs("setIsReportShareFlag", "com.tencent.mm.plugin.sns.model.UploadManager");
        x7VarVc.f155014c = z18;
        SnsMethodCalculate.markEndTimeMs("setIsReportShareFlag", "com.tencent.mm.plugin.sns.model.UploadManager");
        SnsMethodCalculate.markStartTimeMs("setupInputScrollWithV2Config", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        lu luVar = new lu(getContext());
        int iH = is4.a.h(getContext(), R.dimen.bu);
        SnsMethodCalculate.markStartTimeMs("setExtraPadding", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        luVar.f159875d = iH;
        SnsMethodCalculate.markEndTimeMs("setExtraPadding", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        View containerView = findViewById(R.id.otq);
        d55.g inputView = this.f157795g;
        WrapScollview scrollView = this.f157793e;
        AbsSnsUploadSayFooter footer = this.f157802p;
        SnsMethodCalculate.markStartTimeMs("setUpView", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(inputView, "inputView");
        kotlin.jvm.internal.o.g(scrollView, "scrollView");
        kotlin.jvm.internal.o.g(footer, "footer");
        containerView.setOnTouchListener(null);
        luVar.f159878g = inputView;
        luVar.f159879h = scrollView;
        luVar.f159880i = footer;
        scrollView.setCheckInterceptTouchEventByCheckArea(false);
        inputView.view().setOnTouchListener(new iu(footer, scrollView, luVar));
        inputView.setSelectionChangedListener(new ju(luVar, footer, inputView));
        footer.setUploadFooterPanelChangeListener(new ku(inputView, footer, luVar));
        SnsMethodCalculate.markEndTimeMs("setUpView", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        SnsMethodCalculate.markEndTimeMs("setupInputScrollWithV2Config", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        AtContactWidget atContactWidget = (AtContactWidget) findViewById(R.id.a5o);
        this.f157799m = atContactWidget;
        SnsUploadConfigView snsUploadConfigView4 = this.f157805q;
        atContactWidget.getClass();
        SnsMethodCalculate.markStartTimeMs("initWidget", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        atContactWidget.f156512m = snsUploadConfigView4;
        SnsMethodCalculate.markEndTimeMs("initWidget", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        LocationWidget locationWidget = (LocationWidget) findViewById(R.id.io1);
        this.f157800n = locationWidget;
        locationWidget.setLocationWidgetListener(this);
        switch (this.f157808s) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 27:
            case 28:
            case 29:
            case 30:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 40:
            case 41:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 44:
            case 45:
            case 46:
                ViewStub viewStub = (ViewStub) findViewById(R.id.li1);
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
                viewStub.setLayoutResource(z16 ? R.layout.cun : R.layout.cuo);
                this.f157801o = (BaseRangeWidget) viewStub.inflate();
                break;
        }
        this.f157801o.a(this.f157805q);
        this.f157801o.setRangeTipClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI$$b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z19;
                Iterator it;
                boolean z26;
                Object obj;
                boolean z27;
                boolean z28;
                int i16 = SnsUploadUI.f157791r1;
                SnsUploadUI snsUploadUI = this.f157819d;
                snsUploadUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUploadUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", snsUploadUI, array);
                SnsMethodCalculate.markStartTimeMs("lambda$initView$1", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUploadUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", snsUploadUI, array2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "restoreLastRangeInfo", null);
                SnsMethodCalculate.markStartTimeMs("restoreLastRangeInfo", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                jx3.v vVarG = com.tencent.mm.plugin.sns.model.l4.Vc().g();
                Iterator it5 = vVarG.f284572d.iterator();
                boolean z29 = true;
                boolean z36 = true;
                while (it5.hasNext()) {
                    jx3.w wVar = (jx3.w) it5.next();
                    int i17 = wVar.f284576e;
                    if (i17 == 2) {
                        rg0.j1.i();
                        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(wVar.f284575d, z29);
                        z19 = z36;
                        if (d3VarN != null && ((int) d3VarN.f61774x2) != 0) {
                            arrayList3.add(wVar.f284575d);
                        }
                        it = it5;
                        z26 = true;
                        obj = null;
                    } else {
                        z19 = z36;
                        if (i17 == z29) {
                            if (z19) {
                                snsUploadUI.A.clear();
                                z36 = false;
                            } else {
                                z36 = z19;
                            }
                            snsUploadUI.A.add(wVar.f284575d);
                            String strG = ((kz2.b) lz2.a.a()).g(wVar.f284575d);
                            if (strG != null) {
                                SnsMethodCalculate.markStartTimeMs("enableNewLabelRangeControl", "com.tencent.mm.plugin.sns.ui.config.SnsLabelRangeConfig");
                                it = it5;
                                z19 = z36;
                                int iR2 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_GROUP_INT_SYNC, 0);
                                if (iR2 == 0) {
                                    z26 = true;
                                    obj = null;
                                    boolean z37 = qy3.a.f340925a;
                                    SnsMethodCalculate.markEndTimeMs("enableNewLabelRangeControl", "com.tencent.mm.plugin.sns.ui.config.SnsLabelRangeConfig");
                                    z27 = z37;
                                } else if (iR2 != 2) {
                                    if (qy3.a.f340925a) {
                                        obj = null;
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelRangeConfig", "enableNewLabelRangeControl false", null);
                                        z28 = false;
                                        qy3.a.f340925a = false;
                                    } else {
                                        z28 = false;
                                        obj = null;
                                    }
                                    SnsMethodCalculate.markEndTimeMs("enableNewLabelRangeControl", "com.tencent.mm.plugin.sns.ui.config.SnsLabelRangeConfig");
                                    z27 = z28;
                                    z26 = true;
                                } else {
                                    obj = null;
                                    if (qy3.a.f340925a) {
                                        z26 = true;
                                    } else {
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelRangeConfig", "enableNewLabelRangeControl true", null);
                                        z26 = true;
                                        qy3.a.f340925a = true;
                                    }
                                    SnsMethodCalculate.markEndTimeMs("enableNewLabelRangeControl", "com.tencent.mm.plugin.sns.ui.config.SnsLabelRangeConfig");
                                    z27 = z26;
                                }
                                if (z27) {
                                    if (!com.tencent.mm.sdk.platformtools.x8.L0(((kz2.b) lz2.a.a()).j(wVar.f284575d))) {
                                        arrayList4.add(strG);
                                    }
                                } else {
                                    arrayList4.add(strG);
                                }
                            } else {
                                z29 = true;
                            }
                        } else {
                            it = it5;
                            z26 = z29;
                            obj = null;
                            if (i17 == 0) {
                                arrayList5.add(wVar.f284575d);
                            }
                        }
                    }
                    z29 = z26;
                    z36 = z19;
                    it5 = it;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "[restoreLastRangeInfo] mLabelIdList:%s", snsUploadUI.A);
                snsUploadUI.f157817z = com.tencent.mm.sdk.platformtools.x8.c1(arrayList3, ",");
                snsUploadUI.f157812w = com.tencent.mm.sdk.platformtools.x8.c1(arrayList4, ",");
                snsUploadUI.f157815y = com.tencent.mm.sdk.platformtools.x8.c1(arrayList5, ",");
                snsUploadUI.getIntent().putStringArrayListExtra("label_id", snsUploadUI.A);
                snsUploadUI.getIntent().putExtra("Kother_user_name_list", snsUploadUI.f157815y);
                snsUploadUI.getIntent().putExtra("Klabel_name_list", snsUploadUI.f157812w);
                snsUploadUI.getIntent().putExtra("Kchat_room_name_list", snsUploadUI.f157817z);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "[restoreLastRangeInfo] mLabelNameList size:%d", Integer.valueOf(arrayList4.size()));
                if (vVarG.f284574f) {
                    snsUploadUI.getIntent().putExtra("Ktag_range_index", 3);
                } else {
                    snsUploadUI.getIntent().putExtra("Ktag_range_index", 2);
                }
                snsUploadUI.g7(snsUploadUI.getIntent());
                SnsMethodCalculate.markEndTimeMs("restoreLastRangeInfo", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                ie0.a.h(snsUploadUI, "com/tencent/mm/plugin/sns/ui/SnsUploadUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("lambda$initView$1", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                ie0.a.h(snsUploadUI, "com/tencent/mm/plugin/sns/ui/SnsUploadUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        this.f157800n.d(10, -1, getIntent());
        this.f157799m.e(6, -1, getIntent(), this.f157801o.getLabelRange() == 0);
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var.b0(0);
        l0Var.E().f58317g = 2;
        g7(getIntent());
        hideVKB();
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    public final void Z6(Boolean bool) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        SnsMethodCalculate.markStartTimeMs("reflectSetBundleDefusable", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        if (eo.h.c(33) && ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_reflect_set_bundle_defuse, true)) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "reflectBundleDefusable: defusable:%b, build version:%d", bool, Integer.valueOf(Build.VERSION.SDK_INT));
                Method declaredMethod = BaseBundle.class.getDeclaredMethod("setShouldDefuse", Boolean.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, bool);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsUploadUI", e16, "reflectSetBundleDefusable failed", new Object[0]);
            }
        }
        SnsMethodCalculate.markEndTimeMs("reflectSetBundleDefusable", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    public final void b7(int i16) {
        SnsMethodCalculate.markStartTimeMs("reportSnsPostGroup", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStructE = l0Var.E();
        timelineGroupUserBehaviorStructE.f58314d = timelineGroupUserBehaviorStructE.b("SessionID", this.f157792J, true);
        l0Var.E().f58332v = i16;
        if (i16 == 3 || i16 == 2) {
            l0Var.Q();
        }
        SnsMethodCalculate.markEndTimeMs("reportSnsPostGroup", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    public final void c7() {
        String str;
        Map map;
        SnsMethodCalculate.markStartTimeMs("reportSnsPostInfo", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        lp1.g.f299044a.j("SnsPublishProcess", "opresult_", Integer.valueOf(this.f157798l1), jp1.u.f281696d);
        by1.g gVar = (by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class));
        gVar.ma("startTime", this.f157816y0 + "");
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(System.currentTimeMillis());
        sb6.append("");
        gVar.ma("endTime", sb6.toString());
        gVar.ma("bussinessId", this.f157792J);
        gVar.ma("shareType", this.f157808s + "");
        gVar.ma("hadLocation", this.f157800n.getShowFlag() + "");
        gVar.ma("desc", this.f157795g.getText().toString());
        gVar.ma("nextStep", this.f157798l1 + "");
        gVar.ma("beforeStep", this.f157804p1 + "");
        gVar.ma("ContactTagCount", this.C + "");
        gVar.ma("mIsBlackGroup", this.E + "");
        if (this.B != null) {
            str = this.B.size() + "";
        } else {
            str = "0";
        }
        gVar.ma("mContactNameList", str);
        z4 z4Var = this.f157811v;
        if (z4Var instanceof o7) {
            o7 o7Var = (o7) z4Var;
            o7Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getPathsSourceMap", "com.tencent.mm.plugin.sns.ui.PicWidget");
            HashMap map2 = new HashMap();
            w7 w7Var = o7Var.f160086g;
            if (w7Var != null && !w7.a(w7Var).isEmpty()) {
                Iterator it = w7.a(w7Var).iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
                    Map map3 = w7Var.f160896b;
                    SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
                    if (((Boolean) ((HashMap) map3).get(str2)) != null) {
                        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
                        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
                        map2.put(str2, (Boolean) ((HashMap) map3).get(str2));
                    }
                }
            }
            if (w7Var != null) {
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
                map = w7Var.f160896b;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
            } else {
                map = null;
            }
            SnsMethodCalculate.markEndTimeMs("getPathsSourceMap", "com.tencent.mm.plugin.sns.ui.PicWidget");
            if (map != null && !map.isEmpty()) {
                StringBuilder sb7 = new StringBuilder();
                Iterator it5 = map.values().iterator();
                while (it5.hasNext()) {
                    sb7.append(((Boolean) it5.next()).booleanValue() ? 1 : 2);
                    sb7.append("#");
                }
                gVar.ma("picSource", sb7.toString());
            }
        }
        z4 z4Var2 = this.f157811v;
        if (z4Var2 instanceof t04.a) {
            t04.a aVar = (t04.a) z4Var2;
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getPathsSourceMap", "com.tencent.mm.plugin.sns.ui.widget.multi_image.MultiPicWidget");
            v04.b bVarV = ((u04.z0) aVar.k(u04.z0.class)).v();
            bVarV.getClass();
            SnsMethodCalculate.markStartTimeMs("getPathSourceMap", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
            HashMap map4 = bVarV.f377732c;
            SnsMethodCalculate.markEndTimeMs("getPathSourceMap", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
            SnsMethodCalculate.markEndTimeMs("getPathsSourceMap", "com.tencent.mm.plugin.sns.ui.widget.multi_image.MultiPicWidget");
            if (!map4.isEmpty()) {
                StringBuilder sb8 = new StringBuilder();
                Iterator it6 = map4.values().iterator();
                while (it6.hasNext()) {
                    sb8.append(((Boolean) it6.next()).booleanValue() ? 1 : 2);
                    sb8.append("#");
                }
                gVar.ma("picSource", sb8.toString());
            }
        }
        z4 z4Var3 = this.f157811v;
        if (z4Var3 instanceof i6) {
            i6 i6Var = (i6) z4Var3;
            i6Var.getClass();
            SnsMethodCalculate.markStartTimeMs("isLocalCaptureVideo", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            e74 e74Var = i6Var.f158775p;
            boolean z17 = e74Var != null ? e74Var.f397992e : false;
            SnsMethodCalculate.markEndTimeMs("isLocalCaptureVideo", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            gVar.ma("sightSource", z17 ? "1" : "2");
        }
        SnsMethodCalculate.markEndTimeMs("reportSnsPostInfo", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    public boolean d7() {
        SnsMethodCalculate.markStartTimeMs("resetFooter", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "resetFooter: ", null);
        hideVKB();
        if (!this.f157802p.b()) {
            SnsMethodCalculate.markEndTimeMs("resetFooter", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            return false;
        }
        this.f157802p.g();
        SnsMethodCalculate.markEndTimeMs("resetFooter", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        return true;
    }

    public void e7(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("resetWidget", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "resetWidget", null);
        DynamicGridView dynamicGridView = this.f157807r;
        if (dynamicGridView != null) {
            dynamicGridView.setVisibility(8);
        }
        LinearLayout linearLayout = this.f157796h;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            this.f157796h.setVisibility(8);
        }
        z4 z4Var = this.f157811v;
        if (z4Var != null) {
            z4Var.e();
        }
        X6();
        R6(bundle);
        SnsMethodCalculate.markEndTimeMs("resetWidget", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    public void f7(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setHasCommited", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        this.H = z16;
        SnsMethodCalculate.markEndTimeMs("setHasCommited", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    public void g7(Intent intent) {
        List listAsList;
        List listAsList2;
        SnsMethodCalculate.markStartTimeMs("setRange", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        this.f157801o.b(5, -1, intent, this.f157799m);
        this.f157799m.g(this.f157801o.getLabelRange() == 0);
        int intExtra = intent.getIntExtra("Ktag_range_index", 0);
        if (intExtra >= 2) {
            this.f157812w = intent.getStringExtra("Klabel_name_list");
            this.f157813x = intent.getStringExtra("KNew_label_name_list");
            this.f157815y = intent.getStringExtra("Kother_user_name_list");
            this.f157817z = intent.getStringExtra("Kchat_room_name_list");
            this.A = intent.getStringArrayListExtra("label_id");
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f157812w)) {
                listAsList = null;
            } else {
                listAsList = Arrays.asList(this.f157812w.split(","));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "[setRange] mLabelNameList size:%d", Integer.valueOf(listAsList.size()));
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f157815y)) {
                listAsList2 = null;
            } else {
                listAsList2 = Arrays.asList(this.f157815y.split(","));
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.a0(listAsList2);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f157813x)) {
                if (listAsList2 == null) {
                    listAsList2 = Arrays.asList(this.f157813x.split(","));
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(listAsList2);
                    arrayList.addAll(Arrays.asList(this.f157813x.split(",")));
                    listAsList2 = arrayList;
                }
            }
            List listAsList3 = com.tencent.mm.sdk.platformtools.x8.K0(this.f157817z) ? null : Arrays.asList(this.f157817z.split(","));
            if (com.tencent.mm.sdk.platformtools.x8.L0(this.A)) {
                this.A = new ArrayList();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "[setRange] mLabelIdList:%s", this.A);
            com.tencent.mm.plugin.sns.model.l4.xd().post(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.20

                /* renamed from: d */
                public final /* synthetic */ List f157838d;

                /* renamed from: e */
                public final /* synthetic */ List f157839e;

                /* renamed from: f */
                public final /* synthetic */ int f157840f;

                /* renamed from: g */
                public final /* synthetic */ List f157841g;

                public AnonymousClass20(List listAsList4, List listAsList22, int intExtra2, List listAsList32) {
                    list = listAsList4;
                    list = listAsList22;
                    i = intExtra2;
                    list = listAsList32;
                }

                @Override // java.lang.Runnable
                public void run() {
                    boolean z16;
                    Iterator it;
                    TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct;
                    TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct2;
                    TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct3;
                    Iterator it5;
                    SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$20");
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
                    List<String> list = list;
                    SnsUploadUI snsUploadUI = SnsUploadUI.this;
                    if (z16) {
                        int i16 = 0;
                        ArrayList arrayList2 = new ArrayList();
                        int i17 = SnsUploadUI.f157791r1;
                        SnsMethodCalculate.markStartTimeMs("access$2302", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        snsUploadUI.B = arrayList2;
                        SnsMethodCalculate.markEndTimeMs("access$2302", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        if (!com.tencent.mm.sdk.platformtools.x8.L0(list)) {
                            ArrayList arrayList22 = new ArrayList(list);
                            SnsMethodCalculate.markStartTimeMs("access$2302", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                            snsUploadUI.B = arrayList22;
                            SnsMethodCalculate.markEndTimeMs("access$2302", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        }
                        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        ArrayList arrayList3 = snsUploadUI.A;
                        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        SnsMethodCalculate.markStartTimeMs("updateLabelReportStructByLabelIdList", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        ConcurrentHashMap concurrentHashMap = snsUploadUI.P;
                        concurrentHashMap.clear();
                        if (arrayList3 != null && arrayList3.size() > 0) {
                            Iterator it6 = arrayList3.iterator();
                            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                            int i18 = i;
                            Set setZ = l0Var.z(i18);
                            if (setZ == null) {
                                setZ = new HashSet();
                            }
                            while (it6.hasNext()) {
                                String str = (String) it6.next();
                                List<String> listJ = ((kz2.b) lz2.a.a()).j(str);
                                if (listJ == null || listJ.size() == 0) {
                                    it = it6;
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUploadUI", "[updateLabelReportStructByLabelIdList] namList empty, labelId is %s", str);
                                } else {
                                    it = it6;
                                    String strG = ((kz2.b) lz2.a.a()).g(str);
                                    for (String str2 : listJ) {
                                    }
                                    if (strG == null) {
                                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUploadUI", "[updateLabelReportStructByLabelIdList] labelName empty, labelId is %s", str);
                                    } else {
                                        if (setZ.contains(str)) {
                                            i16++;
                                        }
                                        concurrentHashMap.put(strG, listJ);
                                    }
                                }
                                it6 = it;
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "updateLabelReportStructByLabelIdList: selectVisibleState:%d, matchCountFromSearch:%d", Integer.valueOf(i18), Integer.valueOf(i16));
                            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.E().M = i16;
                        }
                        SnsMethodCalculate.markEndTimeMs("updateLabelReportStructByLabelIdList", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    } else {
                        int i19 = SnsUploadUI.f157791r1;
                        SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        snsUploadUI.getClass();
                        SnsMethodCalculate.markStartTimeMs("getContactNamesFromLabelsAndOtherUserName", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        snsUploadUI.B = new ArrayList();
                        snsUploadUI.C = 0;
                        ConcurrentHashMap concurrentHashMap2 = snsUploadUI.P;
                        concurrentHashMap2.clear();
                        List list2 = list;
                        if (list2 != null && list2.size() > 0) {
                            Iterator it7 = list2.iterator();
                            HashSet hashSet = new HashSet();
                            while (it7.hasNext()) {
                                String str3 = (String) it7.next();
                                Iterator it8 = it7;
                                List listJ2 = ((kz2.b) lz2.a.a()).j(((kz2.b) lz2.a.a()).e(str3));
                                if (listJ2 == null || listJ2.size() == 0) {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsUploadUI", "dz: getContactNamesFromLabelsAndOtherUserName,namelist get bu label is null", null);
                                    break;
                                }
                                for (Iterator it9 = listJ2.iterator(); it9.hasNext(); it9 = it9) {
                                    hashSet.add((String) it9.next());
                                    snsUploadUI.C++;
                                }
                                concurrentHashMap2.put(str3, listJ2);
                                it7 = it8;
                            }
                            snsUploadUI.B = new ArrayList(hashSet);
                        }
                        if (list2 != null) {
                            Iterator it10 = list2.iterator();
                            int i26 = 0;
                            while (it10.hasNext()) {
                                if (!com.tencent.mm.sdk.platformtools.x8.K0((String) it10.next())) {
                                    i26++;
                                }
                            }
                            snsUploadUI.C = i26;
                        }
                        snsUploadUI.D = 0;
                        if (list != null && list.size() > 0) {
                            for (String str4 : list) {
                                if (!snsUploadUI.B.contains(str4)) {
                                    snsUploadUI.B.add(str4);
                                    snsUploadUI.D++;
                                }
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("getContactNamesFromLabelsAndOtherUserName", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    }
                    int i27 = SnsUploadUI.f157791r1;
                    SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    snsUploadUI.getClass();
                    SnsMethodCalculate.markStartTimeMs("getContactNamesFromChatroom", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    Map map = snsUploadUI.Q;
                    List list3 = list;
                    if (list3 == null || list3.isEmpty()) {
                        SnsMethodCalculate.markEndTimeMs("getContactNamesFromChatroom", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    } else {
                        HashMap map2 = (HashMap) map;
                        map2.clear();
                        Iterator it11 = list3.iterator();
                        while (it11.hasNext()) {
                            String str5 = (String) it11.next();
                            ArrayList arrayList4 = new ArrayList();
                            ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
                            List<String> listN = nt0.s1.n(str5);
                            if (listN != null) {
                                ((LinkedList) listN).size();
                                for (String str6 : listN) {
                                    if (snsUploadUI.B.contains(str6) || !nt0.b2.H(str6)) {
                                        it5 = it11;
                                    } else {
                                        it5 = it11;
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "getContactNamesFromChatroom memberName:%s", str6);
                                        snsUploadUI.B.add(str6);
                                        snsUploadUI.D++;
                                    }
                                    if (nt0.b2.H(str6)) {
                                        arrayList4.add(str6);
                                    }
                                    it11 = it5;
                                }
                                arrayList4.size();
                                map2.put(str5, arrayList4);
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("getContactNamesFromChatroom", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    }
                    SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    ConcurrentHashMap concurrentHashMap3 = snsUploadUI.P;
                    SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    if (concurrentHashMap3 != null) {
                        SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        if (!concurrentHashMap3.isEmpty()) {
                            com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                            SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                            SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                            SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                            ArrayList arrayList5 = snsUploadUI.A;
                            SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                            l0Var2.getClass();
                            SnsMethodCalculate.markStartTimeMs("updateSelectedLabelReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                            if (concurrentHashMap3 != null && !concurrentHashMap3.isEmpty() && (timelineGroupUserBehaviorStruct3 = l0Var2.f155135m) != null) {
                                timelineGroupUserBehaviorStruct3.f58333w = concurrentHashMap3.keySet().size();
                                StringBuilder sb6 = new StringBuilder();
                                for (Map.Entry entry : concurrentHashMap3.entrySet()) {
                                    List list4 = (List) entry.getValue();
                                    if (list4 != null) {
                                        sb6.append((String) entry.getKey());
                                        sb6.append("|");
                                        sb6.append(list4.size());
                                        sb6.append(";");
                                    }
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsReportHelper", "[updateSelectedLabelReport] SelectedLabelList size:%d", Integer.valueOf(concurrentHashMap3.size()));
                                TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct4 = l0Var2.f155135m;
                                timelineGroupUserBehaviorStruct4.f58334x = timelineGroupUserBehaviorStruct4.b("SelectedLabelList", sb6.toString(), true);
                            }
                            if (!com.tencent.mm.sdk.platformtools.x8.L0(arrayList5) && (timelineGroupUserBehaviorStruct2 = l0Var2.f155135m) != null) {
                                timelineGroupUserBehaviorStruct2.C = timelineGroupUserBehaviorStruct2.b("SelectedLabelidList", com.tencent.mm.sdk.platformtools.x8.c1(arrayList5, ";"), true);
                            }
                            SnsMethodCalculate.markEndTimeMs("updateSelectedLabelReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                        }
                    }
                    SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                    if (map != null) {
                        SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        if (!((HashMap) map).isEmpty()) {
                            com.tencent.mm.plugin.sns.statistics.l0 l0Var3 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                            SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                            SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                            l0Var3.getClass();
                            SnsMethodCalculate.markStartTimeMs("updateSelectedChatroomReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                            if (map != null) {
                                HashMap map3 = (HashMap) map;
                                if (!map3.isEmpty() && (timelineGroupUserBehaviorStruct = l0Var3.f155135m) != null) {
                                    timelineGroupUserBehaviorStruct.f58327q = map3.keySet().size();
                                    StringBuilder sb7 = new StringBuilder();
                                    for (Map.Entry entry2 : map3.entrySet()) {
                                        List list5 = (List) entry2.getValue();
                                        if (list5 != null) {
                                            sb7.append((String) entry2.getKey());
                                            sb7.append("|");
                                            sb7.append(list5.size());
                                            sb7.append(";");
                                        }
                                    }
                                    TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct5 = l0Var3.f155135m;
                                    timelineGroupUserBehaviorStruct5.f58328r = timelineGroupUserBehaviorStruct5.b("SelectedChatroomList", sb7.toString(), true);
                                }
                            }
                            SnsMethodCalculate.markEndTimeMs("updateSelectedChatroomReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$20");
                }
            });
            if (intExtra2 == 2) {
                this.E = false;
            } else {
                this.E = true;
            }
        } else if (!com.tencent.mm.sdk.platformtools.x8.L0(this.B)) {
            this.B.clear();
        }
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.b0(intExtra2);
        SnsMethodCalculate.markEndTimeMs("setRange", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        boolean zS0 = com.tencent.mm.ui.oj.s0();
        int i16 = R.layout.cur;
        if (zS0 && com.tencent.mm.ui.oj.y()) {
            if (eo.h.c(30) && com.tencent.mm.ui.vd.a(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "getLayoutId: use v2 layout large", null);
            } else if ((com.tencent.mm.ui.oj.N(getTaskId()) || (com.tencent.mm.ui.oj.O(getContentResolver()) && !isInMultiWindowMode())) && !com.tencent.mm.ui.vd.b(getTaskId())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "getLayoutId: use v2 layout large", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "getLayoutId: use v2 layout", null);
            }
            i16 = R.layout.cuq;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "getLayoutId: use v2 layout, no magic window", null);
        }
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        return i16;
    }

    public void h7(SightCaptureResult sightCaptureResult) {
        byte[] byteArray;
        SnsMethodCalculate.markStartTimeMs("talkVideo", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        String str = sightCaptureResult.f140006g;
        String str2 = sightCaptureResult.f140007h;
        getIntent().putExtra("KSightThumbPath", sightCaptureResult.f140007h);
        getIntent().putExtra("KSnsFrom", 17);
        String strQ = sightCaptureResult.f140009m;
        if (com.tencent.mm.sdk.platformtools.x8.K0(strQ)) {
            strQ = com.tencent.mm.vfs.w6.q(str);
        }
        String str3 = strQ;
        try {
            byteArray = sightCaptureResult.f140011o.toByteArray();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "put sight extinfo to snsuploadui error: %s", e16.getMessage());
            byteArray = null;
        }
        k7(str, str2, str3, byteArray, true, true);
        e7(null);
        SnsMethodCalculate.markEndTimeMs("talkVideo", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    public void i7() {
        SnsMethodCalculate.markStartTimeMs("updateNavState", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        z4 z4Var = this.f157811v;
        boolean z16 = z4Var != null && z4Var.f();
        enableOptionMenu(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "updateNavState: enableOptionMenu=%b", Boolean.valueOf(z16));
        SnsMethodCalculate.markEndTimeMs("updateNavState", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isCallSuperOnSaveInstanceState() {
        SnsMethodCalculate.markStartTimeMs("isCallSuperOnSaveInstanceState", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_media_opt_saveinstance, true) && (com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A());
        SnsMethodCalculate.markEndTimeMs("isCallSuperOnSaveInstanceState", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        return z16;
    }

    public void j7(String str, boolean z16, int i16, ArrayList arrayList, ArrayList arrayList2, int i17, ArrayList arrayList3) {
        SnsMethodCalculate.markStartTimeMs("updatePicConfig", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "updatePicConfig", null);
        getIntent().getExtras().clear();
        getIntent().putExtra("KTouchCameraTime", com.tencent.mm.sdk.platformtools.x8.i1());
        getIntent().putExtra("KSnsPostManu", true);
        getIntent().putExtra("Ksnsupload_type", 0);
        getIntent().putExtra("KFilterId", i16);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            getIntent().putExtra("sns_kemdia_path", str);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.L0(arrayList)) {
            getIntent().putExtra("sns_kemdia_path_list", arrayList);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.L0(arrayList3) && fz3.d.f234378a.t()) {
            getIntent().putParcelableArrayListExtra("KMulti_Pic_Item_List", arrayList3);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.L0(arrayList2)) {
            getIntent().putStringArrayListExtra("sns_media_latlong_list", arrayList2);
        }
        if (z16) {
            getIntent().putExtra("Kis_take_photo", z16);
        }
        if (i17 != 0) {
            getIntent().putExtra("Ksnsupload_source", 11);
        }
        SnsMethodCalculate.markEndTimeMs("updatePicConfig", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    public void k7(String str, String str2, String str3, byte[] bArr, boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("updateSightConfig", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "updateSightConfig", null);
        getIntent().getExtras().clear();
        getIntent().putExtra("KSightPath", str);
        getIntent().putExtra("KSightThumbPath", str2);
        getIntent().putExtra("sight_md5", str3);
        getIntent().putExtra("KSnsPostManu", true);
        getIntent().putExtra("Ksnsupload_type", 14);
        getIntent().putExtra("Kis_take_photo", z17);
        getIntent().putExtra("KMMSightExtInfo", bArr);
        if (z16) {
            Intent intent = getIntent();
            StringBuilder sb6 = new StringBuilder();
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            sb6.append(System.currentTimeMillis());
            sb6.append("_");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.X(5));
            intent.putExtra("KSessionID", sb6.toString());
        }
        SnsMethodCalculate.markEndTimeMs("updateSightConfig", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        int i18;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        super.onActivityResult(i16, i17, intent);
        lp1.f fVar = lp1.g.f299044a;
        fVar.j("SnsPublishProcess", "editPageTimes", 1, jp1.u.f281697e);
        com.tencent.mm.plugin.sns.statistics.b0 b0Var = com.tencent.mm.plugin.sns.statistics.c0.f155083a;
        SnsMethodCalculate.markStartTimeMs("addTraceFromRequestCode", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion");
        switch (i16) {
            case 5:
                i18 = 4;
                break;
            case 6:
                i18 = 3;
                break;
            case 7:
                i18 = 6;
                break;
            case 8:
            default:
                i18 = -1;
                break;
            case 9:
                i18 = 7;
                break;
            case 10:
                i18 = 2;
                break;
            case 11:
                i18 = 8;
                break;
            case 12:
                i18 = 9;
                break;
        }
        if (i18 != -1) {
            fVar.j("SnsPublishProcess", "actionTrace_", Integer.valueOf(i18), jp1.u.f281698f);
        }
        SnsMethodCalculate.markEndTimeMs("addTraceFromRequestCode", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion");
        d55.g gVar = this.f157795g;
        if (gVar != null) {
            gVar.clearFocus();
        }
        if (i17 != -1) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            return;
        }
        if (i16 == 30764) {
            Bundle bundleExtra = intent.getBundleExtra("result_data");
            if (bundleExtra != null && bundleExtra.getString("go_next", "").equals("gdpr_auth_location")) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, Boolean.TRUE);
                h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                AppCompatActivity context = getContext();
                ((g70.f) jVar).getClass();
                pp4.u.i(context, "android.permission.ACCESS_FINE_LOCATION", 64);
            }
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            return;
        }
        if (this.f157811v.onActivityResult(i16, i17, intent)) {
            i7();
        }
        if (i16 != 5) {
            if (i16 != 6) {
                if (i16 == 10) {
                    if (intent == null) {
                        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                        return;
                    }
                    String stringExtra = intent.getStringExtra("get_poi_name");
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    String stringExtra2 = intent.getStringExtra("get_city");
                    String str = stringExtra2 != null ? stringExtra2 : "";
                    if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                        getIntent().removeExtra("get_poi_name");
                    }
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                        getIntent().removeExtra("get_city");
                    }
                    getIntent().putExtras(intent.getExtras());
                    this.f157800n.d(i16, i17, intent);
                }
            } else if (intent == null) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                return;
            } else {
                getIntent().putExtras(intent.getExtras());
                this.f157799m.e(i16, i17, intent, this.f157801o.getLabelRange() == 0);
                this.f157801o.f156516d = !com.tencent.mm.sdk.platformtools.x8.K0(intent.getStringExtra("Select_Contact"));
            }
        } else if (intent == null) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            return;
        } else {
            getIntent().putExtras(intent.getExtras());
            g7(intent);
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x041b  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r37) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsUploadUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        super.onDestroy();
        SnsUploadConfigView snsUploadConfigView = this.f157805q;
        if (snsUploadConfigView != null) {
            SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
            rg0.j1.i();
            rg0.j1.n().f345592b.s(2842, snsUploadConfigView);
            SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView");
        }
        z4 z4Var = this.f157811v;
        if (z4Var != null) {
            z4Var.e();
        }
        LocationWidget locationWidget = this.f157800n;
        if (locationWidget != null) {
            SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.LocationWidget");
            ru0.e eVar = locationWidget.E;
            if (eVar != null) {
                ((ru0.p) eVar).k(locationWidget.H);
            }
            SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        }
        AbsSnsUploadSayFooter absSnsUploadSayFooter = this.f157802p;
        if (absSnsUploadSayFooter != null) {
            SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
            ChatFooterPanel chatFooterPanel = absSnsUploadSayFooter.f160917g;
            if (chatFooterPanel != null) {
                chatFooterPanel.l();
                absSnsUploadSayFooter.f160917g.a();
            }
            SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        }
        com.tencent.mm.ui.widget.dialog.c4 c4Var = this.U;
        if (c4Var != null && c4Var.isShowing()) {
            this.U.cancel();
        }
        ((HashMap) this.N).clear();
        xc3.r.INSTANCE.W6("ie_sns_upload");
        pw3.x0.m();
        SnsMethodCalculate.markStartTimeMs("unregHellBizId", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        this.f157806q1.dead();
        SnsMethodCalculate.markEndTimeMs("unregHellBizId", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        d55.g gVar = this.f157795g;
        if (gVar != null) {
            gVar.destroy();
        }
        lp1.g.f299044a.j("SnsPublishProcess", "editPageStaytime_", Long.valueOf(getActivityBrowseTimeMs()), jp1.u.f281697e);
        if (this.f157798l1 != 3) {
            com.tencent.mm.plugin.sns.statistics.c0.f155083a.d(null);
        }
        ((kz2.b) lz2.a.a()).getClass();
        kz2.r.aa().G0();
        kk3.k.f290941a.d(z04.c.f440988a.a());
        Z6(Boolean.FALSE);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        if (keyEvent.getKeyCode() != 4) {
            boolean zOnKeyDown = super.onKeyDown(i16, keyEvent);
            SnsMethodCalculate.markEndTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            return zOnKeyDown;
        }
        AbsSnsUploadSayFooter absSnsUploadSayFooter = this.f157802p;
        absSnsUploadSayFooter.getClass();
        SnsMethodCalculate.markStartTimeMs("isSmileVisble", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        boolean z16 = absSnsUploadSayFooter.b() && absSnsUploadSayFooter.getVisibility() == 0;
        SnsMethodCalculate.markEndTimeMs("isSmileVisble", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "onKeyDown: back, panel & footer is visible", null);
            this.f157802p.g();
            SnsMethodCalculate.markEndTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "onKeyDown: back, start exit save", null);
        U6();
        SnsMethodCalculate.markEndTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        super.hideVKB();
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "onPause: ", null);
        d55.g gVar = this.f157795g;
        if (gVar != null) {
            gVar.onPause();
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void onPreDestroyed() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        SnsMethodCalculate.markStartTimeMs("onPreDestroyed", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        super.onPreDestroyed();
        SnsMethodCalculate.markStartTimeMs("savePostModel", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        jx3.s sVar = (jx3.s) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).da(this, 2, jx3.s.class);
        if (sVar == null || sVar.f284559e <= 0) {
            SnsMethodCalculate.markEndTimeMs("savePostModel", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        } else {
            ((so3.r) ((qr.c1) bv4.n0.c(qr.c1.class))).sa(2, "SnsPostEnd_" + sVar.f284559e, sVar, new qo3.q(this) { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.19
                public AnonymousClass19(SnsUploadUI this) {
                }

                @Override // qo3.q
                public void a(int i16, boolean z16, gl.t9 t9Var, com.tencent.mm.protobuf.f fVar) {
                    SnsMethodCalculate.markStartTimeMs("onActionDone", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$19");
                    SnsMethodCalculate.markStartTimeMs("onActionDone", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$19");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "PluginSecData onActionDone %s %b", Integer.valueOf(i16), Boolean.valueOf(z16));
                    SnsMethodCalculate.markEndTimeMs("onActionDone", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$19");
                    SnsMethodCalculate.markEndTimeMs("onActionDone", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$19");
                }
            });
            SnsMethodCalculate.markEndTimeMs("savePostModel", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        }
        SnsMethodCalculate.markEndTimeMs("onPreDestroyed", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        SnsMethodCalculate.markStartTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            SnsMethodCalculate.markEndTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 16) {
            if (i16 == 64) {
                if (iArr[0] == 0) {
                    this.f157800n.b();
                } else {
                    tw4.e1.B(this, getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.21
                        public AnonymousClass21() {
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i162) {
                            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$21");
                            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                            AppCompatActivity context = SnsUploadUI.this.getContext();
                            ((g70.f) jVar).getClass();
                            pp4.u.g(context);
                            dialogInterface.dismiss();
                            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$21");
                        }
                    }, new DialogInterface.OnClickListener(this) { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.22
                        public AnonymousClass22(SnsUploadUI this) {
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i162) {
                            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$22");
                            dialogInterface.dismiss();
                            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$22");
                        }
                    });
                }
            }
        } else if (iArr[0] == 0) {
            z4 z4Var = this.f157811v;
            if (z4Var instanceof o7) {
                ((o7) z4Var).q();
            } else if (z4Var instanceof i6) {
                ((i6) z4Var).t();
            } else if (z4Var instanceof t04.a) {
                t04.a aVar = (t04.a) z4Var;
                aVar.getClass();
                SnsMethodCalculate.markStartTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.widget.multi_image.MultiPicWidget");
                ((u04.v) aVar.k(u04.v.class)).p();
                SnsMethodCalculate.markEndTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.widget.multi_image.MultiPicWidget");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        super.onResume();
        this.f157802p.post(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.SnsUploadUI.18
            public AnonymousClass18() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$18");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "onResume run: refreshContentHeight", null);
                eo.w.l(SnsUploadUI.this);
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUploadUI$18");
            }
        });
        z4 z4Var = this.f157811v;
        if (z4Var != null && (z4Var instanceof i6)) {
            i6 i6Var = (i6) z4Var;
            i6Var.getClass();
            SnsMethodCalculate.markStartTimeMs("resume", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            if (i6Var.f158759h != null) {
                if (i6Var.A) {
                    i6Var.B();
                } else {
                    i6Var.A();
                }
            }
            SnsMethodCalculate.markEndTimeMs("resume", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        }
        this.f157795g.b(((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ka());
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onSaveInstanceState", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        if (bundle != null) {
            d55.g gVar = this.f157795g;
            if (gVar != null) {
                bundle.putString("contentdesc", gVar.getText().toString());
            }
            this.f157811v.g(bundle);
        }
        super.onSaveInstanceState(bundle);
        SnsMethodCalculate.markEndTimeMs("onSaveInstanceState", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        super.onStart();
        com.tencent.mm.plugin.sns.model.l4.sd().postDelayed(this.Y, this.X);
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadUI", "onStop: ", null);
        com.tencent.mm.plugin.sns.model.l4.sd().removeCallbacks(this.Y);
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
    }
}
