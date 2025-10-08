package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.VelocityTracker;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.autogen.events.GalleryPhotoInfoEvent;
import com.tencent.mm.autogen.events.SnsForwardFeedToChatRoomForDataReportEvent;
import com.tencent.mm.autogen.events.SnsForwardFeedToSingleChatForDataReportEvent;
import com.tencent.mm.autogen.events.VoipCallingStatusEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import wq4.q84;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes4.dex */
public class SnsOnlineVideoActivity extends MMActivity implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: t1 */
    public static final /* synthetic */ int f157536t1 = 0;
    public boolean E;
    public Button F;
    public boolean G;
    public String R;
    public LinearLayout S;
    public String T;
    public n04.f V;
    public AccessibilityManager W;

    /* renamed from: f */
    public String f157539f;

    /* renamed from: g */
    public String f157540g;

    /* renamed from: h */
    public String f157541h;

    /* renamed from: m */
    public boolean f157544m;

    /* renamed from: n */
    public boolean f157545n;

    /* renamed from: o */
    public SnsInfo f157546o;

    /* renamed from: p */
    public q84 f157547p;

    /* renamed from: q */
    public RelativeLayout f157550q;

    /* renamed from: q1 */
    public GestureDetector f157551q1;

    /* renamed from: r */
    public ImageView f157552r;

    /* renamed from: r1 */
    public VelocityTracker f157553r1;

    /* renamed from: s */
    public OnlineVideoView f157554s;

    /* renamed from: t */
    public FrameLayout f157556t;

    /* renamed from: u */
    public Bundle f157557u;

    /* renamed from: v */
    public m04.l1 f157558v;

    /* renamed from: y */
    public com.tencent.mm.ui.tools.n3 f157562y;

    /* renamed from: e */
    public boolean f157538e = true;

    /* renamed from: i */
    public int f157542i = 0;

    /* renamed from: w */
    public boolean f157559w = false;

    /* renamed from: x */
    public boolean f157560x = false;

    /* renamed from: z */
    public int f157564z = 0;
    public int A = 0;
    public int B = 0;
    public int C = 0;
    public int D = 0;
    public boolean H = false;
    public boolean I = true;

    /* renamed from: J */
    public boolean f157537J = false;
    public boolean K = false;
    public String L = "";
    public String M = "";
    public long N = 0;
    public int P = 2;
    public boolean Q = false;
    public boolean U = false;
    public final IListener X = new IListener<VoipCallingStatusEvent>(this) { // from class: com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity.1
        public AnonymousClass1(androidx.lifecycle.y this) {
            super(this);
            this.__eventId = 1965200980;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$1");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$1");
            if (((VoipCallingStatusEvent) iEvent).f52283g.f214197d == 11) {
                int i16 = SnsOnlineVideoActivity.f157536t1;
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
                SnsOnlineVideoActivity snsOnlineVideoActivity = SnsOnlineVideoActivity.this;
                boolean z16 = snsOnlineVideoActivity.f157545n;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
                if (!z16) {
                    SnsOnlineVideoActivity.K6(snsOnlineVideoActivity).F();
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$1");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$1");
            return false;
        }
    };
    public boolean Y = false;
    public boolean Z = false;

    /* renamed from: p0 */
    public boolean f157548p0 = false;

    /* renamed from: x0 */
    public float f157561x0 = 1.0f;

    /* renamed from: y0 */
    public int f157563y0 = 0;

    /* renamed from: l1 */
    public int f157543l1 = 0;

    /* renamed from: p1 */
    public boolean f157549p1 = false;

    /* renamed from: s1 */
    public final tw4.t4 f157555s1 = new ql(this);

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$1 */
    public class AnonymousClass1 extends IListener<VoipCallingStatusEvent> {
        public AnonymousClass1(androidx.lifecycle.y this) {
            super(this);
            this.__eventId = 1965200980;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$1");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$1");
            if (((VoipCallingStatusEvent) iEvent).f52283g.f214197d == 11) {
                int i16 = SnsOnlineVideoActivity.f157536t1;
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
                SnsOnlineVideoActivity snsOnlineVideoActivity = SnsOnlineVideoActivity.this;
                boolean z16 = snsOnlineVideoActivity.f157545n;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
                if (!z16) {
                    SnsOnlineVideoActivity.K6(snsOnlineVideoActivity).F();
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$1");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$1");
            return false;
        }
    }

    public static /* synthetic */ OnlineVideoView K6(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        OnlineVideoView onlineVideoView = snsOnlineVideoActivity.f157554s;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return onlineVideoView;
    }

    public static /* synthetic */ m04.l1 L6(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        m04.l1 l1Var = snsOnlineVideoActivity.f157558v;
        SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return l1Var;
    }

    public static /* synthetic */ SnsInfo M6(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        SnsInfo snsInfo = snsOnlineVideoActivity.f157546o;
        SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return snsInfo;
    }

    public static /* synthetic */ RelativeLayout N6(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        RelativeLayout relativeLayout = snsOnlineVideoActivity.f157550q;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return relativeLayout;
    }

    public static /* synthetic */ String O6(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        String str = snsOnlineVideoActivity.f157539f;
        SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return str;
    }

    public static /* synthetic */ boolean P6(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        boolean z16 = snsOnlineVideoActivity.Y;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return z16;
    }

    public static /* synthetic */ FrameLayout Q6(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        FrameLayout frameLayout = snsOnlineVideoActivity.f157556t;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return frameLayout;
    }

    public static /* synthetic */ boolean R6(SnsOnlineVideoActivity snsOnlineVideoActivity, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        snsOnlineVideoActivity.f157548p0 = z16;
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return z16;
    }

    public static /* synthetic */ VelocityTracker S6(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        VelocityTracker velocityTracker = snsOnlineVideoActivity.f157553r1;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return velocityTracker;
    }

    public final void T6() {
        Button button;
        SnsMethodCalculate.markStartTimeMs("addNavBarMargin", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        boolean zK = com.tencent.mm.ui.oj.k(this);
        int iJ = com.tencent.mm.ui.oj.j(this);
        if (this.E && zK && (button = this.F) != null && button.getVisibility() == 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.F.getLayoutParams();
            marginLayoutParams.bottomMargin += iJ;
            this.F.setLayoutParams(marginLayoutParams);
        }
        SnsMethodCalculate.markEndTimeMs("addNavBarMargin", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
    }

    public final void U6(int i16) {
        SnsMethodCalculate.markStartTimeMs("changeJumperVisibility", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        if (this.U && !fz3.d.f234378a.r()) {
            this.S.setVisibility(i16);
        }
        SnsMethodCalculate.markEndTimeMs("changeJumperVisibility", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
    }

    public final void V6(int i16) {
        SnsMethodCalculate.markStartTimeMs("changeVisibleWhenDrag", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        this.V.c(i16);
        U6(i16);
        SnsMethodCalculate.markEndTimeMs("changeVisibleWhenDrag", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
    }

    public final void W6(String str) {
        SnsMethodCalculate.markStartTimeMs("dealCutSameJumpView", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        LinearLayout linearLayout = this.S;
        if (linearLayout == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsOnlineVideoActivity", "mThirdJumper is null", null);
            SnsMethodCalculate.markEndTimeMs("dealCutSameJumpView", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            return;
        }
        TextView textView = (TextView) linearLayout.findViewById(R.id.onp);
        if (textView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsOnlineVideoActivity", "tvWording is null", null);
            SnsMethodCalculate.markEndTimeMs("dealCutSameJumpView", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            return;
        }
        this.U = true;
        if (fz3.d.f234378a.r()) {
            n04.r rVar = (n04.r) this.V;
            boolean z16 = this.U;
            rVar.getClass();
            SnsMethodCalculate.markStartTimeMs("setIsThirdJumperShow", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
            ExpandableHeroSeekBarView expandableHeroSeekBarView = rVar.f308034b;
            if (expandableHeroSeekBarView != null) {
                expandableHeroSeekBarView.setShowJumper(z16);
            }
            SnsMethodCalculate.markEndTimeMs("setIsThirdJumperShow", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        } else {
            n04.s sVar = (n04.s) this.V;
            boolean z17 = this.U;
            sVar.getClass();
            SnsMethodCalculate.markStartTimeMs("setShowCutSameView", "com.tencent.mm.plugin.sns.ui.video.SnsLegacyVideoSeekBar");
            pq3.u3 u3Var = sVar.f308046a;
            u3Var.getClass();
            SnsMethodCalculate.markStartTimeMs("setShowCutSameView", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
            u3Var.f330082d = z17;
            SnsMethodCalculate.markEndTimeMs("setShowCutSameView", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
            SnsMethodCalculate.markEndTimeMs("setShowCutSameView", "com.tencent.mm.plugin.sns.ui.video.SnsLegacyVideoSeekBar");
        }
        U6(0);
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.g(this.T, 1);
            String strA = kk3.j0.f290940a.a();
            if (TextUtils.isEmpty(strA)) {
                strA = is4.a.r(getContext(), R.string.je7);
            }
            if (strA.contains("X")) {
                SpannableString spannableString = new SpannableString(strA);
                Drawable drawableI = is4.a.i(getContext(), R.drawable.cf0);
                int iH = is4.a.h(getContext(), R.dimen.c9);
                drawableI.setBounds(0, 0, (drawableI.getIntrinsicWidth() * iH) / drawableI.getIntrinsicHeight(), iH);
                ImageSpan imageSpan = new ImageSpan(drawableI, 2);
                int iIndexOf = strA.indexOf("X");
                spannableString.setSpan(imageSpan, iIndexOf, iIndexOf + 1, 33);
                textView.setText(spannableString);
            } else {
                textView.setText(strA);
            }
        } else {
            textView.setText(str);
        }
        SnsMethodCalculate.markEndTimeMs("dealCutSameJumpView", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
    }

    public String X6() {
        SnsMethodCalculate.markStartTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        if (this.f157547p == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "getCurrentMaterialPath, media is null", null);
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            return null;
        }
        String str = com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), this.f157547p.f408099d) + pw3.x0.T(this.f157547p);
        if (!TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            return str;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "getCurrentMaterialPath, mediaPath is empty", null);
        SnsMethodCalculate.markEndTimeMs("getCurrentMaterialPath", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return null;
    }

    public final List Y6() {
        SnsMethodCalculate.markStartTimeMs("initMenu", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        ArrayList arrayList = new ArrayList();
        if (com.tencent.mm.sdk.platformtools.x8.D1(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SIGHTCannotTransmitForFav"), 0) == 0) {
            arrayList.add(1003);
        }
        oq4.l.g("favorite");
        arrayList.add(1006);
        SnsMethodCalculate.markEndTimeMs("initMenu", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return arrayList;
    }

    public final List Z6() {
        SnsMethodCalculate.markStartTimeMs("initSecondMenu", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        ArrayList arrayList = new ArrayList();
        arrayList.add(1013);
        boolean z16 = false;
        if (com.tencent.mm.sdk.platformtools.x8.D1(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SIGHTCannotTransmitForFav"), 0) == 0) {
            String strO = com.tencent.mm.plugin.sns.model.d7.o(this.f157539f, this.f157547p);
            if (!com.tencent.mm.vfs.w6.k(strO)) {
                strO = com.tencent.mm.plugin.sns.model.d7.m(this.f157539f);
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsOnlineVideoActivity", "initSecondMenu get relocated video path: %s", strO);
            }
            boolean zK = com.tencent.mm.vfs.w6.k(this.f157540g);
            if (!TextUtils.isEmpty(strO) && com.tencent.mm.vfs.w6.k(strO)) {
                z16 = true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "config can forward sight, thumb existed %B, video existed %B", Boolean.valueOf(zK), Boolean.valueOf(z16));
            if (zK && z16) {
                ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
                exDeviceHaveBindNetworkDeviceEvent.f51489g.f212579c = this.f157539f;
                exDeviceHaveBindNetworkDeviceEvent.e();
                if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                    arrayList.add(1008);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("initSecondMenu", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return arrayList;
    }

    public final void a7(int i16) {
        SnsMethodCalculate.markStartTimeMs("publishExitStatus", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        if (this.f157546o == null) {
            SnsMethodCalculate.markEndTimeMs("publishExitStatus", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            return;
        }
        GalleryPhotoInfoEvent galleryPhotoInfoEvent = new GalleryPhotoInfoEvent();
        int i17 = this.D;
        dl.he heVar = galleryPhotoInfoEvent.f51700g;
        heVar.f213026a = i17;
        heVar.f213030e = i16;
        heVar.f213029d = this.f157546o.getLocalid();
        galleryPhotoInfoEvent.e();
        SnsMethodCalculate.markEndTimeMs("publishExitStatus", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
    }

    public final void b7() {
        SnsMethodCalculate.markStartTimeMs("registerMenu", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        if (this.f157544m) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "it is preview mode, don't register menu.", null);
            SnsMethodCalculate.markEndTimeMs("registerMenu", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        } else {
            this.f157556t.setOnLongClickListener(new hl(this));
            SnsMethodCalculate.markEndTimeMs("registerMenu", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        }
    }

    public void c7() {
        int i16;
        SnsMethodCalculate.markStartTimeMs("runExitAnimation", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        Button button = this.F;
        if (button != null && button.getVisibility() == 0) {
            this.F.setVisibility(8);
        }
        U6(8);
        this.V.c(4);
        int width = this.f157550q.getWidth();
        int height = this.f157550q.getHeight();
        if (this.f157561x0 == 1.0f) {
            this.f157562y.f197289r = -(this.V.a() * 2);
        }
        int i17 = this.B;
        if (i17 != 0 && (i16 = this.C) != 0) {
            height = (int) ((width / i17) * i16);
        }
        com.tencent.mm.ui.tools.n3 n3Var = this.f157562y;
        if (n3Var != null) {
            n3Var.f197277f = width;
            n3Var.f197278g = height;
            n3Var.e(this.A, this.f157564z, i17, this.C);
            if (this.f157561x0 != 1.0d) {
                int iA = this.V.a();
                this.f157562y.f197285n = 1.0f / this.f157561x0;
                if (this.f157563y0 != 0 || this.f157543l1 != 0) {
                    int width2 = ((int) ((this.f157550q.getWidth() / 2) * (1.0f - this.f157561x0))) + this.f157563y0;
                    int height2 = (int) (((this.f157550q.getHeight() / 2) + this.f157543l1) - (((height / 2) + iA) * this.f157561x0));
                    com.tencent.mm.ui.tools.n3 n3Var2 = this.f157562y;
                    n3Var2.f197286o = width2;
                    n3Var2.f197287p = height2;
                }
            }
            this.f157562y.d(this.f157556t, this.f157552r, false, new pl(this), null);
        }
        SnsMethodCalculate.markEndTimeMs("runExitAnimation", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0) {
            c7();
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            return true;
        }
        boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return zDispatchKeyEvent;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return R.layout.cux;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        SnsMethodCalculate.markStartTimeMs("importUIComponents", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        if (fz3.d.f234378a.r()) {
            rl rlVar = new rl(this, super.importUIComponents());
            SnsMethodCalculate.markEndTimeMs("importUIComponents", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            return rlVar;
        }
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        SnsMethodCalculate.markEndTimeMs("importUIComponents", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        return setImportUIComponents;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws IOException {
        String str;
        SnsInfo snsInfoJ1;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        String str2 = "MicroMsg.SnsOnlineVideoActivity";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "on activity result reqCode %d resultCode %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (4097 != i16) {
            if (4098 == i16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "REQUEST_CODE_CUT_SAME callback ", null);
                if (intent != null) {
                    String stringExtra = intent.getStringExtra("key_export_video_path");
                    String stringExtra2 = intent.getStringExtra("key_export_video_cover_path");
                    if (TextUtils.isEmpty(stringExtra)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsOnlineVideoActivity", "template video path is null", null);
                        finish();
                        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
                        return;
                    }
                    try {
                        Intent intent2 = new Intent();
                        intent2.putExtra("KSightPath", stringExtra);
                        intent2.putExtra("KSightThumbPath", kk3.c0.f290904a.e(stringExtra2, stringExtra, ((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).ga() ? 288 : -1));
                        intent2.putExtra("Ksnsupload_type", 14);
                        intent2.putExtra("KSnsVideoTempalteInfo", intent.getByteArrayExtra("key_video_template_info"));
                        intent2.putExtra("key_extra_data", intent.getBundleExtra("key_extra_data"));
                        intent2.putExtra("KSnsFrom", 20);
                        oq4.l.j(getContext(), "sns", ".ui.SnsUploadUI", intent2, null);
                        finish();
                    } catch (Exception unused) {
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "REQUEST_CODE_TEMPLATE_VIDEO path:%s, mjCoverPath:%s", stringExtra, stringExtra2);
                }
            }
            super.onActivityResult(i16, i17, intent);
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        }
        if (-1 == i17) {
            String stringExtra3 = intent.getStringExtra("Select_Conv_User");
            String stringExtra4 = intent.getStringExtra("custom_send_text");
            if (TextUtils.isEmpty(stringExtra3)) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
                return;
            }
            Iterator it = com.tencent.mm.sdk.platformtools.x8.P1(stringExtra3.split(",")).iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (this.f157542i == 0 && (snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(this.f157539f)) != null) {
                    if (com.tencent.mm.storage.d3.E4(str3)) {
                        SnsForwardFeedToChatRoomForDataReportEvent snsForwardFeedToChatRoomForDataReportEvent = new SnsForwardFeedToChatRoomForDataReportEvent();
                        String strV = pw3.x0.V(snsInfoJ1);
                        dl.rv rvVar = snsForwardFeedToChatRoomForDataReportEvent.f52151g;
                        rvVar.f214022a = strV;
                        snsInfoJ1.getLocalid();
                        rvVar.getClass();
                        snsForwardFeedToChatRoomForDataReportEvent.e();
                    } else {
                        SnsForwardFeedToSingleChatForDataReportEvent snsForwardFeedToSingleChatForDataReportEvent = new SnsForwardFeedToSingleChatForDataReportEvent();
                        String strV2 = pw3.x0.V(snsInfoJ1);
                        dl.sv svVar = snsForwardFeedToSingleChatForDataReportEvent.f52152g;
                        svVar.f214127a = strV2;
                        snsInfoJ1.getLocalid();
                        svVar.getClass();
                        snsForwardFeedToSingleChatForDataReportEvent.e();
                    }
                }
                TimeLineObject timeLine = this.f157546o.getTimeLine();
                String strO = com.tencent.mm.plugin.sns.model.d7.o(this.f157539f, this.f157547p);
                int iU = pw3.x0.U(strO);
                String strQ = com.tencent.mm.sdk.platformtools.x8.K0(this.f157540g) ? com.tencent.mm.plugin.sns.model.d7.q(this.f157547p) : this.f157540g;
                this.f157540g = strQ;
                q84 q84Var = this.f157547p;
                com.tencent.mm.sdk.platformtools.m2.j(str2, "send sight to %s, videopath %s, thumbpath %s url: %s time: %d, duration: %s", str3, strO, strQ, q84Var.f408126x, Integer.valueOf(q84Var.A), Integer.valueOf(iU));
                if (com.tencent.mm.vfs.w6.k(strO)) {
                    str = strO;
                } else {
                    String strM = com.tencent.mm.plugin.sns.model.d7.m(this.f157539f);
                    com.tencent.mm.sdk.platformtools.m2.s(str2, "shareSendVideo get relocated video path: %s", strM);
                    str = strM;
                }
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.f157540g) || !com.tencent.mm.vfs.w6.k(str) || !com.tencent.mm.vfs.w6.k(this.f157540g)) {
                    com.tencent.mm.sdk.platformtools.m2.e(str2, "send video error", null);
                    if (com.tencent.mm.plugin.sns.model.j4.e()) {
                        com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.ihu), null, this, null, null);
                    }
                    SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
                    return;
                }
                String str4 = stringExtra4;
                String str5 = str2;
                ((b45.u5) p53.s1.a()).Na(this, str3, str, this.f157540g, 43, iU, false, false, timeLine.statExtStr, null);
                ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).da(this.f157546o.getLocalid());
                if (str4 != null) {
                    ((b45.u5) p53.s1.a()).ma(str4, str3);
                }
                com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.fw6), null, this, null, null);
                stringExtra4 = str4;
                str2 = str5;
            }
        }
        super.onActivityResult(i16, i17, intent);
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        this.Q = true;
        super.onBackPressed();
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        super.onConfigurationChanged(configuration);
        this.V.onConfigurationChanged(configuration);
        int i16 = configuration.orientation;
        if (i16 == 1) {
            SnsMethodCalculate.markStartTimeMs("handleVerticalUI", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            T6();
            SnsMethodCalculate.markEndTimeMs("handleVerticalUI", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            return;
        }
        if (i16 != 2) {
            SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("handleHorizontalUI", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        Button button = this.F;
        if (button != null && button.getVisibility() == 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.F.getLayoutParams();
            if (marginLayoutParams.bottomMargin != getResources().getDimensionPixelSize(R.dimen.aaa)) {
                marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.aaa);
                this.F.setLayoutParams(marginLayoutParams);
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleHorizontalUI", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x07ca  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r21) {
        /*
            Method dump skipped, instructions count: 2019
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "onDestroy fromPlayingVideo %s", Boolean.valueOf(this.K));
        this.X.dead();
        this.V.destroy();
        this.f157554s.E();
        if (this.K) {
            n04.e0.d().i(this);
            this.f157554s.y();
            OnlineVideoView onlineVideoView = this.f157554s;
            onlineVideoView.getClass();
            SnsMethodCalculate.markStartTimeMs("disableSnsEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            onlineVideoView.J1 = null;
            onlineVideoView.K1 = false;
            SnsMethodCalculate.markEndTimeMs("disableSnsEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            FrameLayout frameLayout = this.f157556t;
            if (frameLayout != null) {
                frameLayout.removeView(this.f157554s);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "onDestroy remove videoView = " + this.f157554s.toString(), null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsOnlineVideoActivity", "onDestroy videoViewContainer = null, undo remove videoView", null);
            }
            if (!this.Q) {
                n04.e0.d().j();
            }
        } else {
            this.f157554s.y();
        }
        try {
            getWindow().clearFlags(128);
        } catch (Exception unused) {
        }
        super.onDestroy();
        SnsInfo snsInfo = this.f157546o;
        if (snsInfo != null && snsInfo.getTimeLine().ContentObj.f408750h.size() > 0) {
            ((rd5.t0) rd5.t0.f344539d).p(new jl(this, ((q84) this.f157546o.getTimeLine().ContentObj.f408750h.get(0)).f408102g, this.f157546o.getTimeLine().sightFolded, this.f157554s.getPlayVideoDuration()));
        }
        lp1.g.f299044a.j("SnsPublishProcess", "mediaPreviewPageStaytime_", Long.valueOf(getActivityBrowseTimeMs()), jp1.u.f281697e);
        if (!this.f157544m && com.tencent.mm.plugin.sns.model.j4.d()) {
            SnsInfo snsInfo2 = this.f157546o;
            String strT0 = snsInfo2 != null ? pw3.x0.t0(snsInfo2.field_snsId) : "";
            int i16 = this.f157542i;
            if (i16 == 0) {
                gx3.w0.f256930a.b(3, 2, strT0, 0);
            } else if (i16 == 1) {
                gx3.w0.f256930a.b(4, 2, strT0, 0);
            }
        }
        this.W.removeTouchExplorationStateChangeListener(this);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        getWindow().setFlags(2048, 2048);
        if (this.K) {
            ((SnsTimelineVideoView) this.f157554s).g0();
        } else {
            OnlineVideoView onlineVideoView = this.f157554s;
            onlineVideoView.getClass();
            SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            onlineVideoView.hashCode();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            onlineVideoView.q();
            com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = onlineVideoView.B;
            if (w3Var != null) {
                w3Var.stop();
            }
            onlineVideoView.f156710q1 = false;
            onlineVideoView.S = false;
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        }
        if (!this.f157559w) {
            SnsMethodCalculate.markStartTimeMs("closePopup", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            if (this.G) {
                new com.tencent.mm.sdk.platformtools.q3().postDelayed(new kl(this), 500L);
            } else {
                new com.tencent.mm.sdk.platformtools.q3().post(new ll(this));
            }
            SnsMethodCalculate.markEndTimeMs("closePopup", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        }
        super.onPause();
        if (this.f157549p1) {
            this.f157549p1 = false;
            a7(2);
        }
        ji1.h0.b();
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().m0();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        getWindow().clearFlags(2048);
        if (this.K) {
            this.f157554s.H();
        } else if (!this.f157538e) {
            this.f157554s.z();
        }
        this.f157538e = false;
        if (this.f157559w) {
            this.f157559w = false;
        }
        super.onResume();
        ji1.h0.a(true, true, true);
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().e0();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        Bundle bundle = this.f157557u;
        SnsMethodCalculate.markStartTimeMs("handleAnimation", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        if (this.f157560x) {
            SnsMethodCalculate.markEndTimeMs("handleAnimation", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        } else {
            this.f157560x = true;
            this.f157564z = getIntent().getIntExtra("img_gallery_top", 0);
            this.A = getIntent().getIntExtra("img_gallery_left", 0);
            this.B = getIntent().getIntExtra("img_gallery_width", 0);
            int intExtra = getIntent().getIntExtra("img_gallery_height", 0);
            this.C = intExtra;
            com.tencent.mm.ui.tools.n3 n3Var = this.f157562y;
            if (n3Var != null) {
                n3Var.e(this.A, this.f157564z, this.B, intExtra);
            }
            if (bundle == null) {
                this.f157556t.getViewTreeObserver().addOnPreDrawListener(new nl(this));
            }
            SnsMethodCalculate.markEndTimeMs("handleAnimation", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        }
        super.onStart();
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public void onTouchExplorationStateChanged(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onTouchExplorationStateChanged", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        this.V.onTouchExplorationStateChanged(z16);
        SnsMethodCalculate.markEndTimeMs("onTouchExplorationStateChanged", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
    }
}
