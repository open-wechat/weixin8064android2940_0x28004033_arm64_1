package mu3;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import bv3.t0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashSet;
import java.util.Set;
import pw3.b0;
import pw3.x0;
import rg0.j1;
import tw4.u7;
import vr.v1;

/* loaded from: classes4.dex */
public class f implements i, PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final Context f307150d;

    /* renamed from: e */
    public pu3.b f307151e;

    /* renamed from: f */
    public View f307152f;

    /* renamed from: g */
    public final d f307153g;

    /* renamed from: h */
    public final a f307154h;

    /* renamed from: i */
    public com.tencent.mm.plugin.sns.ui.listener.i f307155i;

    /* renamed from: m */
    public final Set f307156m = new HashSet();

    /* renamed from: n */
    public final boolean f307157n;

    /* renamed from: o */
    public final int f307158o;

    public f(Context context) {
        this.f307157n = false;
        this.f307158o = 0;
        this.f307150d = context;
        a aVar = new a();
        this.f307154h = aVar;
        this.f307153g = new d(context, aVar, this);
        this.f307158o = context.getResources().getDimensionPixelOffset(R.dimen.a_c);
        if (context instanceof SnsCommentDetailUI) {
            this.f307157n = true;
            SnsMethodCalculate.markStartTimeMs("setSource", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            aVar.f307126c = 1;
            SnsMethodCalculate.markEndTimeMs("setSource", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        }
    }

    @Override // mu3.i
    public void a() {
        SnsMethodCalculate.markStartTimeMs("cleanReasonIds", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        Set set = this.f307156m;
        if (set != null) {
            ((HashSet) set).clear();
        }
        SnsMethodCalculate.markEndTimeMs("cleanReasonIds", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
    }

    @Override // mu3.i
    public void b(View view, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onAction", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        try {
            if (i16 == 5) {
                h(view, obj);
            } else {
                if (i16 == 1) {
                    j(view);
                } else if (i16 == 2) {
                    f();
                } else if (i16 == 3) {
                    g();
                } else if (i16 == 4) {
                    i(view, obj);
                }
                g0.INSTANCE.y(1962, i16 + 10);
            }
        } catch (Throwable unused) {
            m2.e("FeedbackPromptManager", "onAction failed : actionId = " + i16, null);
        }
        SnsMethodCalculate.markEndTimeMs("onAction", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
    }

    public final int c(View view, View view2) {
        SnsMethodCalculate.markStartTimeMs("adjustWindowPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        view2.measure(View.MeasureSpec.makeMeasureSpec(this.f307158o, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = view2.getMeasuredHeight();
        SnsMethodCalculate.markStartTimeMs("getAnchorViewRect", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        int i16 = iArr[0];
        rect.left = i16;
        rect.top = iArr[1];
        rect.right = i16 + view.getWidth();
        rect.bottom = rect.top + view.getHeight();
        SnsMethodCalculate.markEndTimeMs("getAnchorViewRect", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        Rect rect2 = new Rect();
        view.getWindowVisibleDisplayFrame(rect2);
        if (rect.bottom + measuredHeight <= rect2.height()) {
            SnsMethodCalculate.markEndTimeMs("adjustWindowPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
            return 0;
        }
        int i17 = -(measuredHeight + rect.height());
        SnsMethodCalculate.markEndTimeMs("adjustWindowPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        return i17;
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("dismissWindow", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        pu3.b bVar = this.f307151e;
        if (bVar != null) {
            bVar.dismiss();
        }
        SnsMethodCalculate.markEndTimeMs("dismissWindow", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
    }

    @Override // mu3.i
    public void dismiss() {
        SnsMethodCalculate.markStartTimeMs("dismiss", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        d();
        SnsMethodCalculate.markEndTimeMs("dismiss", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
    }

    public final void e() {
        SnsMethodCalculate.markStartTimeMs("ensurePopupWindow", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        if (this.f307151e == null) {
            Context context = this.f307150d;
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.cos, (ViewGroup) null);
            pu3.b bVar = new pu3.b(context);
            this.f307151e = bVar;
            bVar.setContentView(viewInflate);
            this.f307151e.setWidth(this.f307158o);
            this.f307151e.setHeight(-2);
            this.f307151e.setFocusable(true);
            this.f307151e.setBackgroundDrawable(new ColorDrawable(0));
            this.f307151e.setOnDismissListener(this);
        }
        SnsMethodCalculate.markEndTimeMs("ensurePopupWindow", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
    }

    public final void f() {
        nu3.a aVar;
        SnsMethodCalculate.markStartTimeMs("onApprove", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        m(true);
        d();
        a aVar2 = this.f307154h;
        if (aVar2 != null) {
            aVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("getApproveChannelReport", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            SnsInfo snsInfo = aVar2.f307125b;
            ADXml aDXmlD = aVar2.d();
            ADInfo aDInfoC = aVar2.c();
            if (snsInfo == null || aDXmlD == null || aDInfoC == null) {
                SnsMethodCalculate.markEndTimeMs("getApproveChannelReport", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                aVar = null;
            } else {
                SnsMethodCalculate.markStartTimeMs("createAdApprovedChannelData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdApprovedFeedbackChannelData");
                aVar = new nu3.a();
                aVar.f314758a = snsInfo.field_snsId;
                aVar.f314760c = this.f307157n ? 2 : 1;
                aVar.f314759b = b0.a(aDInfoC.uxInfo);
                aVar.f314761d = aDXmlD.adExtInfo;
                SnsMethodCalculate.markEndTimeMs("createAdApprovedChannelData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdApprovedFeedbackChannelData");
                SnsMethodCalculate.markEndTimeMs("getApproveChannelReport", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            }
            t0.a(aVar);
        }
        SnsMethodCalculate.markEndTimeMs("onApprove", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
    }

    public final void g() {
        SnsMethodCalculate.markStartTimeMs("onComplaint", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        d();
        SnsMethodCalculate.markStartTimeMs("complaint", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        try {
            Context context = this.f307150d;
            if (context != null) {
                Intent intentE = this.f307154h.e();
                if (c2.c(intentE, "complaint_weapp", false)) {
                    n(intentE);
                } else {
                    ((ur.d) ((v1) n0.c(v1.class))).f375172d.z(intentE, context);
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("complaint", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        SnsMethodCalculate.markEndTimeMs("onComplaint", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
    }

    public final void h(View view, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onComplaintReason", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        Set set = this.f307156m;
        if (set != null && (obj instanceof nu3.c)) {
            int i16 = ((nu3.c) obj).f314771a;
            if (view == null || !view.isSelected()) {
                ((HashSet) set).remove(Integer.valueOf(i16));
            } else {
                ((HashSet) set).add(Integer.valueOf(i16));
            }
        }
        SnsMethodCalculate.markEndTimeMs("onComplaintReason", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
    }

    public final void i(View view, Object obj) {
        q2 q2VarK;
        SnsMethodCalculate.markStartTimeMs("onConfirm", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        m(obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false);
        d();
        com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f307155i;
        if (iVar != null) {
            iVar.H(view);
        }
        a aVar = this.f307154h;
        if (aVar != null && (q2VarK = aVar.k(this.f307156m)) != null) {
            j1.i();
            j1.n().f345592b.g(q2VarK);
        }
        SnsMethodCalculate.markEndTimeMs("onConfirm", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(android.view.View r12) {
        /*
            r11 = this;
            java.lang.String r0 = "onNoInterestingClick"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.util.Set r2 = r11.f307156m
            if (r2 == 0) goto L11
            java.util.HashSet r2 = (java.util.HashSet) r2
            r2.clear()
        L11:
            r2 = 0
            mu3.a r3 = r11.f307154h
            if (r3 == 0) goto L8e
            r3.getClass()
            java.lang.String r4 = "hasNoInterestingReason"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
            com.tencent.mm.plugin.sns.storage.ADInfo r6 = r3.c()     // Catch: java.lang.Throwable -> L5a
            if (r6 == 0) goto L5a
            com.tencent.mm.plugin.sns.storage.d r6 = r6.adUnlikeInfo     // Catch: java.lang.Throwable -> L5a
            if (r6 == 0) goto L5a
            java.util.List r6 = r6.a()     // Catch: java.lang.Throwable -> L5a
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L5a
            r7.<init>()     // Catch: java.lang.Throwable -> L5a
            r8 = r2
        L34:
            int r9 = r6.size()     // Catch: java.lang.Throwable -> L5a
            if (r8 >= r9) goto L52
            java.lang.Object r9 = r6.get(r8)     // Catch: java.lang.Throwable -> L5a
            com.tencent.mm.plugin.sns.storage.c r9 = (com.tencent.mm.plugin.sns.storage.c) r9     // Catch: java.lang.Throwable -> L5a
            int r9 = r9.f156230d     // Catch: java.lang.Throwable -> L5a
            r10 = 10006(0x2716, float:1.4021E-41)
            if (r9 == r10) goto L4f
            java.lang.Object r9 = r6.get(r8)     // Catch: java.lang.Throwable -> L5a
            com.tencent.mm.plugin.sns.storage.c r9 = (com.tencent.mm.plugin.sns.storage.c) r9     // Catch: java.lang.Throwable -> L5a
            r7.add(r9)     // Catch: java.lang.Throwable -> L5a
        L4f:
            int r8 = r8 + 1
            goto L34
        L52:
            boolean r6 = bv3.b0.e(r7)     // Catch: java.lang.Throwable -> L5a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            goto L5e
        L5a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            r6 = r2
        L5e:
            if (r6 == 0) goto L8e
            pu3.b r4 = r11.f307151e
            if (r4 == 0) goto L8e
            android.view.View r12 = r11.f307152f
            android.view.View r4 = r4.getContentView()
            int r8 = r11.c(r12, r4)
            r11.k(r8)
            pu3.b r5 = r11.f307151e
            android.view.View r6 = r11.f307152f
            r7 = 0
            r9 = -1
            r10 = -1
            r5.update(r6, r7, r8, r9, r10)
            com.tencent.mm.plugin.sns.model.q2 r12 = r3.j(r2)
            if (r12 == 0) goto Lb0
            rg0.j1.i()
            rg0.y r2 = rg0.j1.n()
            com.tencent.mm.modelbase.s1 r2 = r2.f345592b
            r2.g(r12)
            goto Lb0
        L8e:
            r11.m(r2)
            r11.d()
            com.tencent.mm.plugin.sns.ui.listener.i r2 = r11.f307155i
            if (r2 == 0) goto L9b
            r2.H(r12)
        L9b:
            if (r3 == 0) goto Lb0
            r12 = 1
            com.tencent.mm.plugin.sns.model.q2 r12 = r3.j(r12)
            if (r12 == 0) goto Lb0
            rg0.j1.i()
            rg0.y r2 = rg0.j1.n()
            com.tencent.mm.modelbase.s1 r2 = r2.f345592b
            r2.g(r12)
        Lb0:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mu3.f.j(android.view.View):void");
    }

    public final void k(int i16) {
        SnsMethodCalculate.markStartTimeMs("showArrowByWindowPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        d dVar = this.f307153g;
        if (dVar != null) {
            dVar.getClass();
            SnsMethodCalculate.markStartTimeMs("showArrowByWindowPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
            WeImageView weImageView = dVar.f307132f;
            if (weImageView != null && dVar.f307133g != null) {
                if (i16 < 0) {
                    weImageView.setVisibility(8);
                    dVar.f307133g.setVisibility(0);
                } else {
                    weImageView.setVisibility(0);
                    dVar.f307133g.setVisibility(8);
                }
            }
            SnsMethodCalculate.markEndTimeMs("showArrowByWindowPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDisplayer");
        }
        SnsMethodCalculate.markEndTimeMs("showArrowByWindowPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
    }

    public boolean l(View view, SnsInfo snsInfo) {
        pw3.i iVar;
        boolean z16;
        Object parent;
        int i16;
        float f16;
        ADXml aDXmlD;
        a aVar = this.f307154h;
        SnsMethodCalculate.markStartTimeMs("showFeedback", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("showFeedback", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
            return false;
        }
        try {
            SnsMethodCalculate.markStartTimeMs("obtainAdUnlikeTag", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
            Object tag = view.getTag();
            if (tag instanceof pw3.i) {
                iVar = (pw3.i) tag;
                SnsMethodCalculate.markEndTimeMs("obtainAdUnlikeTag", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
            } else {
                m2.s("FeedbackPromptManager", "the tag is not AdUnlikeTag", null);
                SnsMethodCalculate.markEndTimeMs("obtainAdUnlikeTag", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
                iVar = null;
            }
            if (iVar == null) {
                m2.e("FeedbackPromptManager", "the unlike tag is null. there is no data for showing window!", null);
                SnsMethodCalculate.markEndTimeMs("showFeedback", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
                return false;
            }
            aVar.o(iVar, snsInfo);
            SnsMethodCalculate.markStartTimeMs("shouldUseNewFeedbackPanel", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            try {
                aDXmlD = aVar.d();
            } catch (Throwable unused) {
            }
            if (aDXmlD != null) {
                z16 = aDXmlD.newFeedbackPanel > 0;
                SnsMethodCalculate.markEndTimeMs("shouldUseNewFeedbackPanel", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            } else {
                SnsMethodCalculate.markEndTimeMs("shouldUseNewFeedbackPanel", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                z16 = false;
            }
            if (!z16) {
                SnsMethodCalculate.markEndTimeMs("showFeedback", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
                return false;
            }
            e();
            if (this.f307151e.isShowing()) {
                SnsMethodCalculate.markEndTimeMs("showFeedback", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
                return true;
            }
            SnsMethodCalculate.markStartTimeMs("obtainRealAnchor", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
            if ((view instanceof ViewGroup) || (parent = view.getParent()) == null) {
                SnsMethodCalculate.markEndTimeMs("obtainRealAnchor", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
            } else {
                view = (View) parent;
                SnsMethodCalculate.markEndTimeMs("obtainRealAnchor", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
            }
            this.f307152f = view;
            this.f307153g.d(this.f307151e.getContentView());
            int iC = c(this.f307152f, this.f307151e.getContentView());
            k(iC);
            pu3.b bVar = this.f307151e;
            SnsMethodCalculate.markStartTimeMs("getAnimationStyle", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
            if (iC < 0) {
                SnsMethodCalculate.markEndTimeMs("getAnimationStyle", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
                i16 = R.style.pp;
            } else {
                SnsMethodCalculate.markEndTimeMs("getAnimationStyle", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
                i16 = R.style.pq;
            }
            bVar.setAnimationStyle(i16);
            this.f307151e.showAsDropDown(this.f307152f, 0, iC, 8388613);
            pu3.b bVar2 = this.f307151e;
            SnsMethodCalculate.markStartTimeMs("getDimAccount", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
            if (oj.C()) {
                SnsMethodCalculate.markEndTimeMs("getDimAccount", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
                f16 = 0.1f;
            } else {
                SnsMethodCalculate.markEndTimeMs("getDimAccount", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
                f16 = 0.5f;
            }
            bVar2.a(f16);
            SnsMethodCalculate.markEndTimeMs("showFeedback", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
            return true;
        } catch (Throwable unused2) {
            m2.e("FeedbackPromptManager", "show feedback window has something wrong!", null);
            SnsMethodCalculate.markEndTimeMs("showFeedback", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
            return false;
        }
    }

    public final void m(boolean z16) {
        boolean zIsNewStyleFeedback;
        SnsMethodCalculate.markStartTimeMs("thanks", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        try {
            a aVar = this.f307154h;
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("hasNewStyleFlag", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            SnsInfo snsInfo = aVar.f307125b;
            if (snsInfo != null) {
                zIsNewStyleFeedback = ADInfo.isNewStyleFeedback(snsInfo.getAdInfo());
                SnsMethodCalculate.markEndTimeMs("hasNewStyleFlag", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            } else {
                SnsMethodCalculate.markEndTimeMs("hasNewStyleFlag", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                zIsNewStyleFeedback = false;
            }
            m2.j("FeedbackPromptManager", "thanks, hasNewStyleFlag=" + zIsNewStyleFeedback, null);
            Context context = this.f307150d;
            if (zIsNewStyleFeedback) {
                u7.h(context, z16 ? context.getString(R.string.ls7) : context.getString(R.string.ls4));
            } else {
                u7.h(context, z16 ? context.getString(R.string.j8_) : context.getString(R.string.j8a));
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("thanks", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
    }

    public final void n(Intent intent) {
        SnsMethodCalculate.markStartTimeMs("toWeApp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        String strL = c2.l(intent, "appUserName");
        String strL2 = c2.l(intent, "appPagePath");
        String strL3 = c2.l(intent, "appVersion");
        String strL4 = c2.l(intent, "aId");
        String strL5 = c2.l(intent, "traceId");
        String strL6 = c2.l(intent, "sceneNote");
        String strL7 = c2.l(intent, "uxInfo");
        int iG = c2.g(intent, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1045);
        SnsMethodCalculate.markStartTimeMs("toWeApp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        if (TextUtils.isEmpty(strL)) {
            m2.s("FeedbackPromptManager", "the app user name is empty", null);
            SnsMethodCalculate.markEndTimeMs("toWeApp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        } else {
            x0.r0(strL, strL2, strL3, strL4, strL5, strL6, strL7, iG);
            SnsMethodCalculate.markEndTimeMs("toWeApp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        }
        SnsMethodCalculate.markEndTimeMs("toWeApp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
        this.f307151e = null;
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager");
    }
}
