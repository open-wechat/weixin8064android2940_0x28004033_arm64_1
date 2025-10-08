package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent;
import com.tencent.mm.autogen.events.FullScreenHelperEvent;
import com.tencent.mm.autogen.events.GalleryPhotoInfoEvent;
import com.tencent.mm.autogen.events.MusicCheckErrorEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.autogen.events.ReportDelGameMsgEvent;
import com.tencent.mm.autogen.events.SnsAdListScrollEvent;
import com.tencent.mm.autogen.events.SnsAdLivingStreamJumpEvent;
import com.tencent.mm.autogen.events.SnsCommentUpdateEvent;
import com.tencent.mm.autogen.events.SnsLuckyPayNotifyEvent;
import com.tencent.mm.autogen.events.SnsTranslateFinishEvent;
import com.tencent.mm.autogen.events.SnsTranslateStartEvent;
import com.tencent.mm.autogen.events.SnsUnTranslateEvent;
import com.tencent.mm.autogen.events.SnsUserUINotifyEvent;
import com.tencent.mm.autogen.events.UIStatusChangedEvent;
import com.tencent.mm.autogen.mmdata.rpt.MomentsTogetherTailActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsAlbumFeedBehaviourStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsRabbiot2023ExposeStruct;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.patmsg.ui.PatPopupWindow;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.sight.decode.ui.SightPlayImageView;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic;
import com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog;
import com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView;
import com.tencent.mm.plugin.ting.widget.MusicView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.widget.pulldown.NestedBounceView;
import com.tencent.tmassistantsdk.common.TMAssistantDownloadSDKErrorCode;
import dl.jz;
import gf5.n20;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import wq4.a21;
import wq4.i24;
import wq4.jp1;
import wq4.kc5;
import wq4.l94;
import wq4.mv5;
import wq4.nh5;
import wq4.q84;
import wq4.r50;
import wq4.s12;
import wq4.um2;

@rg0.a2
/* loaded from: classes4.dex */
public class SnsCommentDetailUI extends MMSecDataActivity implements com.tencent.mm.plugin.sns.model.h0, com.tencent.mm.modelbase.u0, cw3.i0 {
    public static final /* synthetic */ int C2 = 0;
    public v1 A1;
    public CommonShakeLogic A2;
    public TextView B1;
    public final boolean B2;
    public mh C;
    public boolean C1;
    public sk D;
    public boolean D1;
    public String E;
    public boolean E1;
    public String F;
    public volatile int F1;
    public int G;
    public uy3.b G1;
    public com.tencent.mm.storage.h7 H;
    public boolean H1;
    public String I;
    public boolean I1;

    /* renamed from: J */
    public final View.OnTouchListener f157107J;
    public boolean J1;
    public com.tencent.mm.ui.widget.dialog.r3 K;
    public boolean K1;
    public ImageView L;
    public SnsGroupDialog L1;
    public WeImageView M;
    public final com.tencent.mm.plugin.sns.model.k5 M1;
    public MusicView N;
    public final pq3.p N1;
    public boolean O1;
    public q1 P;
    public String P1;
    public String Q;
    public boolean Q1;
    public boolean R;
    public yu3.b R1;
    public long S;
    public boolean S1;
    public o55.r T;
    public View T1;
    public rw U;
    public boolean U1;
    public int V;
    public final IListener V1;
    public int W;
    public final IListener W1;
    public final int X;
    public final IListener X1;
    public int Y;
    public final IListener Y1;
    public ry3.v Z;
    public final IListener Z1;

    /* renamed from: a2 */
    public final IListener f157108a2;

    /* renamed from: b2 */
    public final IListener f157109b2;

    /* renamed from: c2 */
    public final ScrollUp f157110c2;

    /* renamed from: d2 */
    public final Runnable f157111d2;

    /* renamed from: e2 */
    public final View.OnClickListener f157113e2;

    /* renamed from: f2 */
    public final View.OnClickListener f157115f2;

    /* renamed from: g */
    public View f157116g;

    /* renamed from: g2 */
    public final View.OnClickListener f157117g2;

    /* renamed from: h */
    public TextView f157118h;

    /* renamed from: h2 */
    public boolean f157119h2;

    /* renamed from: i */
    public RelativeLayout f157120i;

    /* renamed from: i2 */
    public final IListener f157121i2;

    /* renamed from: j2 */
    public final IListener f157122j2;

    /* renamed from: k2 */
    public final IListener f157123k2;

    /* renamed from: l1 */
    public m7 f157124l1;

    /* renamed from: l2 */
    public final IListener f157125l2;

    /* renamed from: m */
    public LinearLayout f157126m;

    /* renamed from: m2 */
    public com.tencent.mm.plugin.sns.model.h0 f157127m2;

    /* renamed from: n */
    public LinearLayout f157128n;

    /* renamed from: n2 */
    public boolean f157129n2;

    /* renamed from: o */
    public SnsDetailLuckyHeader f157130o;

    /* renamed from: o2 */
    public LinearLayout f157131o2;

    /* renamed from: p */
    public LinearLayout f157132p;

    /* renamed from: p0 */
    public mt3.a1 f157133p0;

    /* renamed from: p1 */
    public SnsTranslateResultView f157134p1;

    /* renamed from: p2 */
    public int f157135p2;

    /* renamed from: q */
    public ListView f157136q;

    /* renamed from: q1 */
    public boolean f157137q1;

    /* renamed from: q2 */
    public boolean f157138q2;

    /* renamed from: r */
    public View f157139r;

    /* renamed from: r1 */
    public Dialog f157140r1;

    /* renamed from: r2 */
    public PhotosContent f157141r2;

    /* renamed from: s */
    public LinearLayout f157142s;

    /* renamed from: s1 */
    public boolean f157143s1;

    /* renamed from: s2 */
    public ViewStub f157144s2;

    /* renamed from: t */
    public CommentListAdapter f157145t;

    /* renamed from: t1 */
    public String f157146t1;

    /* renamed from: t2 */
    public cr3.k f157147t2;

    /* renamed from: u */
    public ScaleAnimation f157148u;

    /* renamed from: u1 */
    public boolean f157149u1;

    /* renamed from: u2 */
    public int f157150u2;

    /* renamed from: v */
    public ScaleAnimation f157151v;

    /* renamed from: v1 */
    public int f157152v1;

    /* renamed from: v2 */
    public final nt0.y7 f157153v2;

    /* renamed from: w */
    public LinearLayout f157154w;

    /* renamed from: w1 */
    public boolean f157155w1;

    /* renamed from: w2 */
    public FrameLayout f157156w2;

    /* renamed from: x */
    public LinearLayout f157157x;

    /* renamed from: x0 */
    public com.tencent.mm.plugin.sns.ui.listener.i f157158x0;

    /* renamed from: x1 */
    public int f157159x1;

    /* renamed from: x2 */
    public FrameLayout f157160x2;

    /* renamed from: y */
    public LinkedList f157161y;

    /* renamed from: y0 */
    public j f157162y0;

    /* renamed from: y1 */
    public boolean f157163y1;

    /* renamed from: y2 */
    public qw f157164y2;

    /* renamed from: z */
    public SnsCommentFooter f157165z;

    /* renamed from: z1 */
    public boolean f157166z1;

    /* renamed from: z2 */
    public final com.tencent.mm.pluginsdk.ui.span.a f157167z2;

    /* renamed from: e */
    public boolean f157112e = true;

    /* renamed from: f */
    public long f157114f = 0;
    public int A = -1;
    public boolean B = false;

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$1 */
    public class AnonymousClass1 extends IListener<SnsTranslateFinishEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 2139223297;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$1");
            SnsTranslateFinishEvent snsTranslateFinishEvent = (SnsTranslateFinishEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$1");
            if (snsTranslateFinishEvent instanceof SnsTranslateFinishEvent) {
                dl.ax axVar = snsTranslateFinishEvent.f52186g;
                String str = axVar.f212349b;
                String str2 = axVar.f212350c;
                String str3 = axVar.f212351d;
                int i16 = axVar.f212348a;
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                if (i16 == 1) {
                    int i17 = SnsCommentDetailUI.C2;
                    SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    snsCommentDetailUI.getClass();
                    SnsMethodCalculate.markStartTimeMs("finishPostDescTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsInfo snsInfoN7 = snsCommentDetailUI.n7(false);
                    if (snsInfoN7 == null || !snsInfoN7.getSnsId().equals(str)) {
                        SnsMethodCalculate.markEndTimeMs("finishPostDescTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    } else {
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                            snsCommentDetailUI.f157134p1.setVisibility(8);
                        } else {
                            com.tencent.mm.plugin.sns.model.s6.a(str, 4);
                            com.tencent.mm.plugin.sns.model.r6 r6VarF = com.tencent.mm.plugin.sns.model.s6.f(str);
                            snsCommentDetailUI.f157134p1.setVisibility(0);
                            snsCommentDetailUI.f157134p1.d(r6VarF, 1, str2, str3, r6VarF.f154893h);
                        }
                        snsCommentDetailUI.f157118h.setTag(new fm(snsCommentDetailUI.E, snsInfoN7.getLocalid(), true, false, 2));
                        SnsMethodCalculate.markEndTimeMs("finishPostDescTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    }
                    SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                } else if (i16 == 2) {
                    int i18 = SnsCommentDetailUI.C2;
                    SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    snsCommentDetailUI.getClass();
                    SnsMethodCalculate.markStartTimeMs("finishCommentTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    com.tencent.mm.plugin.sns.model.s6.a(str, 4);
                    CommentListAdapter commentListAdapter = snsCommentDetailUI.f157145t;
                    if (commentListAdapter != null) {
                        commentListAdapter.notifyDataSetChanged();
                    }
                    SnsMethodCalculate.markEndTimeMs("finishCommentTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$1");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$1");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$10 */
    public class AnonymousClass10 implements View.OnClickListener {
        public AnonymousClass10() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str;
            SnsAdClick snsAdClick;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            ADXml adXml;
            int i16;
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$10");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            String str8 = (String) view.getTag();
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            SnsInfo snsInfoN7 = snsCommentDetailUI.n7(true);
            Object tag = view.getTag(R.id.n23);
            boolean zBooleanValue = tag instanceof Boolean ? ((Boolean) tag).booleanValue() : false;
            Object tag2 = view.getTag(R.id.n3k);
            boolean zBooleanValue2 = tag2 instanceof Boolean ? ((Boolean) tag2).booleanValue() : false;
            if (snsInfoN7 == null || !snsInfoN7.isAd() || (!zBooleanValue && !zBooleanValue2)) {
                Intent intent = new Intent();
                intent.putExtra("Contact_User", str8);
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent, snsCommentDetailUI);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$10");
                return;
            }
            try {
                TimeLineObject timeLine = snsInfoN7.getTimeLine();
                if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(snsInfoN7) && ((i16 = timeLine.ContentObj.f408747e) == 15 || i16 == 5)) {
                    SnsAdLivingStreamJumpEvent snsAdLivingStreamJumpEvent = new SnsAdLivingStreamJumpEvent();
                    snsAdLivingStreamJumpEvent.f52135g.f212446a = pw3.x0.V(snsInfoN7);
                    snsAdLivingStreamJumpEvent.e();
                }
                if (snsInfoN7.isValidAdHeadStateInfo()) {
                    uv3.c.c(snsInfoN7);
                }
            } catch (Throwable unused) {
            }
            SnsAdClick snsAdClick2 = new SnsAdClick(snsCommentDetailUI.s7(), 2, snsInfoN7.field_snsId, 1, 0);
            pw3.l0.e(snsAdClick2, SnsCommentDetailUI.N6(snsCommentDetailUI), snsInfoN7, 1);
            if (zBooleanValue2) {
                SnsMethodCalculate.markStartTimeMs("setSnsAdClickPos", "com.tencent.mm.plugin.sns.ad.utils.SnsAdClickUtil");
                snsAdClick2.f67323g = 43;
                SnsMethodCalculate.markEndTimeMs("setSnsAdClickPos", "com.tencent.mm.plugin.sns.ad.utils.SnsAdClickUtil");
            }
            if (str8 == null || !str8.equals(snsInfoN7.getUserName()) || (adXml = snsInfoN7.getAdXml()) == null) {
                str = str8;
                snsAdClick = snsAdClick2;
                str2 = "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$10";
                str3 = "android/view/View$OnClickListener";
                str4 = "(Landroid/view/View;)V";
                str5 = "Contact_User";
                str6 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$10";
                str7 = "onClick";
            } else {
                if (adXml.headClickType == 1 && !com.tencent.mm.sdk.platformtools.x8.K0(adXml.headClickParam)) {
                    String strB = adXml.headClickParam;
                    SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    ADInfo aDInfoO7 = snsCommentDetailUI.o7(snsInfoN7);
                    SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    if (aDInfoO7 != null) {
                        strB = pw3.x0.b(strB, aDInfoO7.uxInfo);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "headClickParam url " + strB + " " + adXml.headClickRightBarShow, null);
                    Intent intent2 = new Intent();
                    boolean z16 = adXml.headClickRightBarShow == 0;
                    SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    ADInfo aDInfoO72 = snsCommentDetailUI.o7(snsInfoN7);
                    SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    intent2.putExtra("KsnsViewId", aDInfoO72.viewId);
                    intent2.putExtra("KRightBtn", z16);
                    intent2.putExtra("jsapiargs", new Bundle());
                    intent2.putExtra("rawUrl", strB);
                    intent2.putExtra("useJs", true);
                    pw3.x0.a(intent2, 82);
                    ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.z(intent2, snsCommentDetailUI);
                    pw3.x0.x0(snsAdClick2);
                    ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$10");
                    return;
                }
                zt3.d dVar = new zt3.d();
                dVar.b("ext_sns_ad_click", snsAdClick2);
                str = str8;
                str2 = "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$10";
                snsAdClick = snsAdClick2;
                str3 = "android/view/View$OnClickListener";
                str4 = "(Landroid/view/View;)V";
                str5 = "Contact_User";
                str6 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$10";
                if (nr3.i4.f313689a.b(view, snsCommentDetailUI, snsInfoN7, snsCommentDetailUI.s7(), adXml, SnsCommentDetailUI.N6(snsCommentDetailUI), dVar)) {
                    ie0.a.h(this, str2, str3, "onClick", str4);
                    SnsMethodCalculate.markEndTimeMs("onClick", str6);
                    return;
                }
                zt3.c cVarC = zt3.a.c(snsCommentDetailUI);
                if (cVarC != null) {
                    str7 = "onClick";
                    if (cVarC.a(view, snsCommentDetailUI.s7(), snsInfoN7, dVar)) {
                        ie0.a.h(this, str2, str3, str7, str4);
                        SnsMethodCalculate.markEndTimeMs(str7, str6);
                        return;
                    }
                } else {
                    str7 = "onClick";
                }
            }
            SnsAdClick snsAdClick3 = snsAdClick;
            bv3.u0.a(snsAdClick3, 40);
            pw3.x0.x0(snsAdClick3);
            Intent intent3 = new Intent();
            intent3.putExtra(str5, str);
            intent3.putExtra("Contact_Scene", 37);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent3, snsCommentDetailUI);
            ie0.a.h(this, str2, str3, str7, str4);
            SnsMethodCalculate.markEndTimeMs(str7, str6);
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$11 */
    public class AnonymousClass11 implements View.OnClickListener {
        public AnonymousClass11() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$11");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "header scrollTopClickListener", null);
            int i16 = SnsCommentDetailUI.C2;
            SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            snsCommentDetailUI.J7();
            SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            boolean z16 = snsCommentDetailUI.B;
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            if (!z16) {
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$11");
                return;
            }
            SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsMethodCalculate.markStartTimeMs("scrollDown", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            snsCommentDetailUI.H7(true);
            SnsMethodCalculate.markEndTimeMs("scrollDown", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$11");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$12 */
    class AnonymousClass12 implements tw4.c1 {

        /* renamed from: a */
        public final /* synthetic */ Object[] f157202a;

        public AnonymousClass12(Object[] objArr) {
            objArr = objArr;
        }

        @Override // tw4.c1
        public void l(int i16) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$12");
            if (i16 == 0) {
                Object[] objArr = objArr;
                mv5 mv5Var = (mv5) objArr[1];
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                SnsCommentDetailUI.M6(snsCommentDetailUI).D(0);
                SnsCommentDetailUI.M6(snsCommentDetailUI).o();
                SnsCommentDetailUI.M6(snsCommentDetailUI).setCommentHint(snsCommentDetailUI.getString(R.string.je0) + objArr[3]);
                SnsCommentDetailUI.M6(snsCommentDetailUI).setCommentInfo(mv5Var);
                SnsCommentDetailUI.M6(snsCommentDetailUI).K(false);
                SnsCommentDetailUI.M6(snsCommentDetailUI).setToSendTextColor(true);
                SnsCommentDetailUI.M6(snsCommentDetailUI).N(true);
                int iIntValue = ((Integer) objArr[0]).intValue();
                SnsInfo snsInfoN7 = snsCommentDetailUI.n7(false);
                if (com.tencent.mm.plugin.sns.model.s5.e(snsInfoN7).LikeUserList.size() > 0 && (iIntValue = iIntValue + 1) > SnsCommentDetailUI.L6(snsCommentDetailUI).getCount()) {
                    iIntValue = SnsCommentDetailUI.L6(snsCommentDetailUI).getCount() - 1;
                }
                SnsCommentFooter snsCommentFooterM6 = SnsCommentDetailUI.M6(snsCommentDetailUI);
                snsCommentFooterM6.getClass();
                SnsMethodCalculate.markStartTimeMs("isInEnlargeStatus", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                boolean z16 = snsCommentFooterM6.H && snsCommentFooterM6.W && snsCommentFooterM6.B != 0;
                SnsMethodCalculate.markEndTimeMs("isInEnlargeStatus", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                if (!z16) {
                    SnsCommentDetailUI.O6(snsCommentDetailUI).a(iIntValue);
                    SnsCommentDetailUI.O6(snsCommentDetailUI).run();
                }
                if (snsInfoN7 != null) {
                    com.tencent.mm.plugin.sns.ui.widget.e3.f161263a.c(pw3.x0.t0(snsInfoN7.field_snsId), mv5Var);
                }
            }
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$12");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$13 */
    class AnonymousClass13 implements tw4.c1 {

        /* renamed from: a */
        public final /* synthetic */ mv5 f157204a;

        public AnonymousClass13(mv5 mv5Var) {
            mv5Var = mv5Var;
        }

        @Override // tw4.c1
        public void l(int i16) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$13");
            if (i16 == 0) {
                SnsCommentDetailUI.P6(SnsCommentDetailUI.this, mv5Var);
            }
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$13");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$14 */
    class AnonymousClass14 implements tw4.c1 {

        /* renamed from: a */
        public final /* synthetic */ CharSequence f157206a;

        /* renamed from: b */
        public final /* synthetic */ mv5 f157207b;

        public AnonymousClass14(CharSequence charSequence, mv5 mv5Var) {
            charSequence = charSequence;
            mv5Var = mv5Var;
        }

        @Override // tw4.c1
        public void l(int i16) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$14");
            mv5 mv5Var = mv5Var;
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (i16 == 0) {
                CharSequence charSequence = charSequence;
                if (com.tencent.mm.sdk.platformtools.b0.f(charSequence)) {
                    tw4.e1.S(snsCommentDetailUI.getContext(), snsCommentDetailUI.getContext().getString(R.string.st));
                    String strQ0 = com.tencent.mm.sdk.platformtools.x8.q0(com.tencent.mm.plugin.sns.storage.r2.n(SnsCommentDetailUI.e7(snsCommentDetailUI)));
                    if (mv5Var != null && charSequence != null && strQ0 != null) {
                        yo3.a.INSTANCE.C8(4, strQ0 + ":" + mv5Var.f405210m, com.tencent.mm.sdk.platformtools.x8.n0(charSequence.toString()));
                    }
                } else {
                    tw4.e1.S(snsCommentDetailUI.getContext(), snsCommentDetailUI.getContext().getString(R.string.ss));
                }
            } else if (i16 == 1) {
                SnsCommentDetailUI.P6(snsCommentDetailUI, mv5Var);
            }
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$14");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$15 */
    class AnonymousClass15 implements DialogInterface.OnCancelListener {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.sns.model.q2 f157209d;

        public AnonymousClass15(SnsCommentDetailUI snsCommentDetailUI, com.tencent.mm.plugin.sns.model.q2 q2Var) {
            q2Var = q2Var;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            SnsMethodCalculate.markStartTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$15");
            rg0.j1.i();
            rg0.j1.n().f345592b.d(q2Var);
            SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$15");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$16 */
    public class AnonymousClass16 implements View.OnClickListener {
        public AnonymousClass16() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z16;
            boolean z17;
            String str;
            String str2;
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$16");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "itemView scrollTopClickListener", null);
            int i16 = SnsCommentDetailUI.C2;
            SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            snsCommentDetailUI.getClass();
            SnsMethodCalculate.markStartTimeMs("processItemClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            CommentListAdapter.ViewHolder viewHolder = view.getTag() instanceof u1 ? (CommentListAdapter.ViewHolder) ((u1) view.getTag()).f160680f : null;
            if (viewHolder == null) {
                SnsMethodCalculate.markEndTimeMs("processItemClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            } else {
                Object obj = viewHolder.f157324g;
                if (obj instanceof mv5) {
                    if (snsCommentDetailUI.B) {
                        snsCommentDetailUI.H7(false);
                    }
                    mv5 mv5Var = (mv5) viewHolder.f157324g;
                    String string = viewHolder.f157321d.getText().toString();
                    SnsMethodCalculate.markStartTimeMs("showAlert", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    if (com.tencent.mm.plugin.sns.ui.widget.q2.g(mv5Var.f405217t, 64)) {
                        tw4.e1.e(snsCommentDetailUI.getContext(), null, new String[]{snsCommentDetailUI.getContext().getString(R.string.t0)}, null, snsCommentDetailUI.getContext().getString(R.string.sg), new tw4.c1() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.13

                            /* renamed from: a */
                            public final /* synthetic */ mv5 f157204a;

                            public AnonymousClass13(mv5 mv5Var2) {
                                mv5Var = mv5Var2;
                            }

                            @Override // tw4.c1
                            public void l(int i162) {
                                SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$13");
                                if (i162 == 0) {
                                    SnsCommentDetailUI.P6(SnsCommentDetailUI.this, mv5Var);
                                }
                                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$13");
                            }
                        });
                    } else {
                        tw4.e1.e(snsCommentDetailUI.getContext(), null, new String[]{snsCommentDetailUI.getContext().getString(R.string.sr), snsCommentDetailUI.getContext().getString(R.string.t0)}, null, snsCommentDetailUI.getContext().getString(R.string.sg), new tw4.c1() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.14

                            /* renamed from: a */
                            public final /* synthetic */ CharSequence f157206a;

                            /* renamed from: b */
                            public final /* synthetic */ mv5 f157207b;

                            public AnonymousClass14(CharSequence string2, mv5 mv5Var2) {
                                charSequence = string2;
                                mv5Var = mv5Var2;
                            }

                            @Override // tw4.c1
                            public void l(int i162) {
                                SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$14");
                                mv5 mv5Var2 = mv5Var;
                                SnsCommentDetailUI snsCommentDetailUI2 = SnsCommentDetailUI.this;
                                if (i162 == 0) {
                                    CharSequence charSequence = charSequence;
                                    if (com.tencent.mm.sdk.platformtools.b0.f(charSequence)) {
                                        tw4.e1.S(snsCommentDetailUI2.getContext(), snsCommentDetailUI2.getContext().getString(R.string.st));
                                        String strQ0 = com.tencent.mm.sdk.platformtools.x8.q0(com.tencent.mm.plugin.sns.storage.r2.n(SnsCommentDetailUI.e7(snsCommentDetailUI2)));
                                        if (mv5Var2 != null && charSequence != null && strQ0 != null) {
                                            yo3.a.INSTANCE.C8(4, strQ0 + ":" + mv5Var2.f405210m, com.tencent.mm.sdk.platformtools.x8.n0(charSequence.toString()));
                                        }
                                    } else {
                                        tw4.e1.S(snsCommentDetailUI2.getContext(), snsCommentDetailUI2.getContext().getString(R.string.ss));
                                    }
                                } else if (i162 == 1) {
                                    SnsCommentDetailUI.P6(snsCommentDetailUI2, mv5Var2);
                                }
                                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$14");
                            }
                        });
                    }
                    SnsMethodCalculate.markEndTimeMs("showAlert", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsInfo snsInfoN7 = snsCommentDetailUI.n7(false);
                    if (snsInfoN7 != null) {
                        com.tencent.mm.plugin.sns.ui.widget.e3.f161263a.c(pw3.x0.t0(snsInfoN7.field_snsId), mv5Var2);
                    }
                } else if (obj instanceof Object[]) {
                    Object[] objArr = (Object[]) obj;
                    SnsCommentFooter snsCommentFooter = snsCommentDetailUI.f157165z;
                    String str3 = (String) objArr[2];
                    snsCommentFooter.getClass();
                    SnsMethodCalculate.markStartTimeMs("isReplyingTheSameUser", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                    mv5 mv5Var2 = snsCommentFooter.f157358u;
                    if ((mv5Var2 == null || (str2 = mv5Var2.f405204d) == null || !str2.equals(str3)) && !snsCommentFooter.v()) {
                        SnsMethodCalculate.markEndTimeMs("isReplyingTheSameUser", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                        z16 = false;
                    } else {
                        SnsMethodCalculate.markEndTimeMs("isReplyingTheSameUser", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                        z16 = true;
                    }
                    if (z16) {
                        mv5 mv5Var3 = (mv5) objArr[1];
                        SnsInfo snsInfoN72 = snsCommentDetailUI.n7(false);
                        snsCommentDetailUI.f157165z.D(0);
                        snsCommentDetailUI.f157165z.setCommentHint(snsCommentDetailUI.getString(R.string.je0) + objArr[3]);
                        if (snsInfoN72 != null && snsInfoN72.isAd() && (str = mv5Var3.f405204d) != null && str.equals(snsInfoN72.getUserName())) {
                            snsCommentDetailUI.f157165z.D(1);
                        }
                        snsCommentDetailUI.f157165z.setCommentInfo(mv5Var3);
                        snsCommentDetailUI.f157165z.setSnsInfo(snsInfoN72);
                        snsCommentDetailUI.f157165z.K(false);
                        snsCommentDetailUI.f157165z.setToSendTextColor(true);
                        snsCommentDetailUI.f157165z.N(true);
                        int iIntValue = ((Integer) objArr[0]).intValue();
                        if (com.tencent.mm.plugin.sns.model.s5.e(snsInfoN72).LikeUserList.size() <= 0 || (iIntValue = iIntValue + 1) <= snsCommentDetailUI.f157145t.getCount()) {
                            z17 = true;
                        } else {
                            z17 = true;
                            iIntValue = snsCommentDetailUI.f157145t.getCount() - 1;
                        }
                        ScrollUp scrollUp = snsCommentDetailUI.f157110c2;
                        scrollUp.a(iIntValue);
                        int height = view.getHeight();
                        SnsMethodCalculate.markStartTimeMs("setItemHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$ScrollUp");
                        scrollUp.f157336h = height;
                        SnsMethodCalculate.markEndTimeMs("setItemHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$ScrollUp");
                        SnsCommentFooter snsCommentFooter2 = snsCommentDetailUI.f157165z;
                        snsCommentFooter2.getClass();
                        SnsMethodCalculate.markStartTimeMs("isInEnlargeStatus", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                        boolean z18 = (snsCommentFooter2.H && snsCommentFooter2.W && snsCommentFooter2.B != 0) ? z17 : false;
                        SnsMethodCalculate.markEndTimeMs("isInEnlargeStatus", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                        if (!z18) {
                            snsCommentDetailUI.I7();
                        }
                        if (snsInfoN72 != null) {
                            com.tencent.mm.plugin.sns.ui.widget.e3.f161263a.c(pw3.x0.t0(snsInfoN72.field_snsId), mv5Var3);
                        }
                    } else {
                        tw4.e1.e(snsCommentDetailUI, null, new String[]{snsCommentDetailUI.getString(R.string.je0) + objArr[3]}, null, snsCommentDetailUI.getString(R.string.sg), new tw4.c1() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.12

                            /* renamed from: a */
                            public final /* synthetic */ Object[] f157202a;

                            public AnonymousClass12(Object[] objArr2) {
                                objArr = objArr2;
                            }

                            @Override // tw4.c1
                            public void l(int i162) {
                                SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$12");
                                if (i162 == 0) {
                                    Object[] objArr2 = objArr;
                                    mv5 mv5Var4 = (mv5) objArr2[1];
                                    SnsCommentDetailUI snsCommentDetailUI2 = SnsCommentDetailUI.this;
                                    SnsCommentDetailUI.M6(snsCommentDetailUI2).D(0);
                                    SnsCommentDetailUI.M6(snsCommentDetailUI2).o();
                                    SnsCommentDetailUI.M6(snsCommentDetailUI2).setCommentHint(snsCommentDetailUI2.getString(R.string.je0) + objArr2[3]);
                                    SnsCommentDetailUI.M6(snsCommentDetailUI2).setCommentInfo(mv5Var4);
                                    SnsCommentDetailUI.M6(snsCommentDetailUI2).K(false);
                                    SnsCommentDetailUI.M6(snsCommentDetailUI2).setToSendTextColor(true);
                                    SnsCommentDetailUI.M6(snsCommentDetailUI2).N(true);
                                    int iIntValue2 = ((Integer) objArr2[0]).intValue();
                                    SnsInfo snsInfoN73 = snsCommentDetailUI2.n7(false);
                                    if (com.tencent.mm.plugin.sns.model.s5.e(snsInfoN73).LikeUserList.size() > 0 && (iIntValue2 = iIntValue2 + 1) > SnsCommentDetailUI.L6(snsCommentDetailUI2).getCount()) {
                                        iIntValue2 = SnsCommentDetailUI.L6(snsCommentDetailUI2).getCount() - 1;
                                    }
                                    SnsCommentFooter snsCommentFooterM6 = SnsCommentDetailUI.M6(snsCommentDetailUI2);
                                    snsCommentFooterM6.getClass();
                                    SnsMethodCalculate.markStartTimeMs("isInEnlargeStatus", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                                    boolean z162 = snsCommentFooterM6.H && snsCommentFooterM6.W && snsCommentFooterM6.B != 0;
                                    SnsMethodCalculate.markEndTimeMs("isInEnlargeStatus", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                                    if (!z162) {
                                        SnsCommentDetailUI.O6(snsCommentDetailUI2).a(iIntValue2);
                                        SnsCommentDetailUI.O6(snsCommentDetailUI2).run();
                                    }
                                    if (snsInfoN73 != null) {
                                        com.tencent.mm.plugin.sns.ui.widget.e3.f161263a.c(pw3.x0.t0(snsInfoN73.field_snsId), mv5Var4);
                                    }
                                }
                                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$12");
                            }
                        });
                    }
                }
                SnsMethodCalculate.markEndTimeMs("processItemClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            }
            SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$16");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17 */
    class AnonymousClass17 extends com.tencent.mm.plugin.sns.ui.listener.i {
        public AnonymousClass17(int i16, Activity activity, com.tencent.mm.plugin.sns.model.k4 k4Var) {
            super(i16, activity, k4Var);
        }

        @Override // com.tencent.mm.plugin.sns.ui.listener.i
        public void A(View view) {
            zx3.p pVar;
            SnsMethodCalculate.markStartTimeMs("onCommentClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            SnsInfo snsInfoN7 = snsCommentDetailUI.n7(true);
            if (snsInfoN7 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "In SnsCommentDetailUI, do onCommentClick but snsInfo is null", null);
                SnsMethodCalculate.markEndTimeMs("onCommentClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                return;
            }
            if (SnsCommentDetailUI.M6(snsCommentDetailUI) == null || SnsCommentDetailUI.S6(snsCommentDetailUI) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "In SnsCommentDetailUI, do onCommentClick but commentFooter or commentContainer is null", null);
                SnsMethodCalculate.markEndTimeMs("onCommentClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                return;
            }
            try {
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "In SnsCommentDetailUI, do onCommentClick and exp is " + th6.toString(), null);
            }
            if (!uw3.k.c(snsInfoN7.getLocalid())) {
                ww3.d.a(snsCommentDetailUI.getContext(), snsCommentDetailUI.f157141r2.g(0));
                SnsMethodCalculate.markEndTimeMs("onCommentClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                return;
            }
            SnsCommentDetailUI.M6(snsCommentDetailUI).setCommentInfo(null);
            SnsCommentDetailUI.M6(snsCommentDetailUI).setCommentFlag(0);
            SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            String strP7 = snsCommentDetailUI.p7(snsInfoN7);
            SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            if (snsInfoN7.isFireworkCheerAd()) {
                zx3.c cVar = snsInfoN7.getAdXml().adSocialInfo;
                if (cVar != null && (pVar = cVar.f447926m) != null && !com.tencent.mm.sdk.platformtools.x8.K0(pVar.b())) {
                    strP7 = cVar.f447926m.b();
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimelineClickListener", "firework ad comment click: reset comment " + strP7, null);
            }
            SnsCommentDetailUI.M6(snsCommentDetailUI).setCommentHint(strP7);
            SnsCommentDetailUI.M6(snsCommentDetailUI).setCommentInfo(new mv5());
            SnsCommentDetailUI.M6(snsCommentDetailUI).setToSendTextColor(true);
            SnsCommentDetailUI.M6(snsCommentDetailUI).N(true);
            if (!snsInfoN7.isAd() || (snsInfoN7.getTimeLine().ContentObj.f408751i & 8) == 0) {
                SnsCommentDetailUI.M6(snsCommentDetailUI).K(false);
            } else {
                SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                boolean zX7 = snsCommentDetailUI.x7(snsInfoN7);
                SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                if (zX7) {
                    SnsCommentDetailUI.M6(snsCommentDetailUI).K(true);
                } else {
                    SnsCommentDetailUI.M6(snsCommentDetailUI).K(false);
                }
            }
            View viewS6 = SnsCommentDetailUI.S6(snsCommentDetailUI);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewS6, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$17", "onCommentClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewS6.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewS6, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$17", "onCommentClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsCommentDetailUI.T6(snsCommentDetailUI);
            SnsMethodCalculate.markEndTimeMs("onCommentClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
        }

        @Override // com.tencent.mm.plugin.sns.ui.listener.i
        public void B(View view) {
            SnsMethodCalculate.markStartTimeMs("onLikeClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            SnsInfo snsInfoN7 = snsCommentDetailUI.n7(true);
            if (snsInfoN7 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "In SnsCommentDetailUI, do onLikeClick but snsInfo is null", null);
                SnsMethodCalculate.markEndTimeMs("onLikeClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                return;
            }
            try {
                if (this.f159800h != null && snsInfoN7.getLikeFlag() == 0) {
                    this.f159800h.c(snsInfoN7.field_snsId);
                }
                if (view instanceof LinearLayout) {
                    SnsCommentDetailUI.Q6(snsCommentDetailUI, (LinearLayout) view);
                }
                if (iv3.f4.e()) {
                    pw3.l0.m0();
                }
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X().f57541s = 3L;
                if (SnsCommentDetailUI.R6(snsCommentDetailUI) != null && snsInfoN7.isSocialAttitudeAd()) {
                    SnsCommentDetailUI.R6(snsCommentDetailUI).j();
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "In SnsCommentDetailUI, do onLikeClick and exp is " + th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("onLikeClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
        }

        @Override // com.tencent.mm.plugin.sns.ui.listener.i
        public void C() {
            SnsMethodCalculate.markStartTimeMs("onNotifyData", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            SnsMethodCalculate.markEndTimeMs("onNotifyData", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
        }

        @Override // com.tencent.mm.plugin.sns.ui.listener.i
        public void D(View view) {
            SnsMethodCalculate.markStartTimeMs("onOpenIMTagClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            SnsCommentDetailUI.U6(SnsCommentDetailUI.this).e();
            SnsMethodCalculate.markEndTimeMs("onOpenIMTagClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
        }

        @Override // com.tencent.mm.plugin.sns.ui.listener.i
        public void E(View view) {
            SnsMethodCalculate.markStartTimeMs("onOpenIMUnlikeClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            int i16 = SnsCommentDetailUI.C2;
            SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            m7 m7Var = snsCommentDetailUI.f157124l1;
            SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            m7Var.c();
            snsCommentDetailUI.finish();
            SnsMethodCalculate.markEndTimeMs("onOpenIMUnlikeClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
        }

        @Override // com.tencent.mm.plugin.sns.ui.listener.i
        public void F(Object obj) {
            SnsMethodCalculate.markStartTimeMs("onPhotoClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            int i16 = SnsCommentDetailUI.C2;
            SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            snsCommentDetailUI.J7();
            SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            mh mhVar = snsCommentDetailUI.C;
            SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            View view = (View) obj;
            mhVar.d(view, 2, snsCommentDetailUI.s7());
            if (view.getTag() instanceof qh) {
                qh qhVar = (qh) view.getTag();
                String str = qhVar.f160373a;
                int i17 = qhVar.f160374b;
                SnsInfo snsInfoB = com.tencent.mm.plugin.sns.storage.g1.b(str);
                SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                boolean z16 = snsCommentDetailUI.O1;
                SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                if (z16) {
                    gx3.y0 y0Var = gx3.y0.f256936a;
                    SnsMethodCalculate.markStartTimeMs("browseDetailMedia", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
                    if (snsInfoB != null) {
                        String str2 = pw3.x0.s0(snsInfoB.field_snsId) + '_' + i17;
                        ArrayList arrayList = gx3.y0.f256943h;
                        if (!arrayList.contains(str2)) {
                            arrayList.add(str2);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("browseDetailMedia", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
                } else {
                    com.tencent.mm.plugin.sns.statistics.l0.f155111l0.b(snsInfoB, i17);
                }
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.t(snsInfoB, i17);
            }
            SnsMethodCalculate.markEndTimeMs("onPhotoClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
        }

        @Override // com.tencent.mm.plugin.sns.ui.listener.i
        public void G(View view) {
            SnsMethodCalculate.markStartTimeMs("onUnLickClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            SnsCommentDetailUI.U6(SnsCommentDetailUI.this).f();
            SnsMethodCalculate.markEndTimeMs("onUnLickClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
        }

        @Override // com.tencent.mm.plugin.sns.ui.listener.i
        public void H(View view) {
            SnsMethodCalculate.markStartTimeMs("onUnLikeFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            Intent intent = new Intent();
            intent.putExtra("result_finish", true);
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            snsCommentDetailUI.setResult(-1, intent);
            try {
                if (view.getTag() != null) {
                    pw3.i iVar = (pw3.i) view.getTag();
                    SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(iVar.f331487c);
                    if (snsInfoJ1 == null || !snsInfoJ1.isAd()) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "reportAdFeedBackDel: info is null or not ad", null);
                    } else {
                        int iS7 = snsCommentDetailUI.s7();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimelineClickListener", "source = " + iS7, null);
                        pw3.b0.b(2, iVar.f331488d, snsInfoJ1.getAdInfo(iS7), snsInfoJ1.getAdXml());
                    }
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "reportAdFeedBackDel: " + th6.toString(), null);
            }
            if (view.getTag() != null && this.f159800h != null) {
                pw3.i iVar2 = (pw3.i) view.getTag();
                this.f159800h.q(iVar2.f331486b, iVar2.f331487c, iVar2.f331488d, 2);
            }
            snsCommentDetailUI.finish();
            SnsMethodCalculate.markEndTimeMs("onUnLikeFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
        }

        @Override // com.tencent.mm.plugin.sns.ui.listener.i
        public void I(View view) {
            SnsMethodCalculate.markStartTimeMs("onUnLikeFinishError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            Intent intent = new Intent();
            intent.putExtra("result_finish", true);
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            snsCommentDetailUI.setResult(-1, intent);
            snsCommentDetailUI.finish();
            SnsMethodCalculate.markEndTimeMs("onUnLikeFinishError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
        }

        @Override // com.tencent.mm.plugin.sns.ui.listener.i
        public void J(View view) throws Resources.NotFoundException {
            SnsMethodCalculate.markStartTimeMs("onUnLikeHelperClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            SnsCommentDetailUI.U6(snsCommentDetailUI).b(view);
            SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            m7 m7Var = snsCommentDetailUI.f157124l1;
            SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            m7Var.c();
            SnsMethodCalculate.markEndTimeMs("onUnLikeHelperClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$18 */
    class AnonymousClass18 implements yx {
        public AnonymousClass18(SnsCommentDetailUI snsCommentDetailUI) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$19 */
    /* loaded from: classes3.dex */
    class AnonymousClass19 implements View.OnTouchListener {
        public AnonymousClass19() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$19");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$19", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (SnsCommentDetailUI.U6(snsCommentDetailUI) != null) {
                SnsCommentDetailUI.U6(snsCommentDetailUI).e();
            }
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$19", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$19");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$2 */
    public class AnonymousClass2 extends IListener<SnsTranslateStartEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1200144606;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$2");
            SnsTranslateStartEvent snsTranslateStartEvent = (SnsTranslateStartEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$2");
            if (snsTranslateStartEvent instanceof SnsTranslateStartEvent) {
                dl.cx cxVar = snsTranslateStartEvent.f52188g;
                String str = cxVar.f212522b;
                int i16 = cxVar.f212521a;
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                if (i16 == 1) {
                    int i17 = SnsCommentDetailUI.C2;
                    SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    snsCommentDetailUI.getClass();
                    SnsMethodCalculate.markStartTimeMs("startPostDescTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    if (snsCommentDetailUI.n7(false).getSnsId().equals(str)) {
                        snsCommentDetailUI.f157134p1.setVisibility(0);
                        snsCommentDetailUI.f157134p1.j(1);
                        SnsMethodCalculate.markEndTimeMs("startPostDescTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("startPostDescTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    }
                    SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                } else if (i16 == 2) {
                    int i18 = SnsCommentDetailUI.C2;
                    SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    snsCommentDetailUI.getClass();
                    SnsMethodCalculate.markStartTimeMs("startCommentTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    com.tencent.mm.plugin.sns.model.s6.a(str, 4);
                    CommentListAdapter commentListAdapter = snsCommentDetailUI.f157145t;
                    if (commentListAdapter != null) {
                        commentListAdapter.notifyDataSetChanged();
                    }
                    SnsMethodCalculate.markEndTimeMs("startCommentTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$2");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$2");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$20 */
    class AnonymousClass20 implements MenuItem.OnMenuItemClickListener {

        /* renamed from: d */
        public final /* synthetic */ SnsInfo f157213d;

        public AnonymousClass20(SnsInfo snsInfo) {
            snsInfo = snsInfo;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            SnsInfo snsInfo = snsInfo;
            SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$20");
            try {
                SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(snsInfo.getLocalid());
                int i16 = SnsCommentDetailUI.C2;
                SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                v1 v1Var = snsCommentDetailUI.A1;
                SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsMethodCalculate.markStartTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                String str = snsCommentDetailUI.I;
                SnsMethodCalculate.markEndTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                v1Var.a(com.tencent.mm.sdk.platformtools.x8.D0(str, snsInfo.getUserName()), snsInfoJ1);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsCommentDetailUI", e16, "", new Object[0]);
            }
            SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$20");
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$21 */
    class AnonymousClass21 implements p55.i {

        /* renamed from: d */
        public final /* synthetic */ p55.j f157215d;

        public AnonymousClass21(p55.j jVar) {
            jVar = jVar;
        }

        @Override // p55.i
        public void e(int i16) {
            SnsMethodCalculate.markStartTimeMs("onBounceOffsetChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$21");
            SnsMethodCalculate.markEndTimeMs("onBounceOffsetChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$21");
        }

        @Override // p55.i
        public void v(int i16) {
            SnsMethodCalculate.markStartTimeMs("onBounceStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$21");
            ((NestedBounceView) jVar).mBounceOffsetChangedListeners.remove(this);
            ((SnsAvatarImageView) SnsCommentDetailUI.W6(SnsCommentDetailUI.this).findViewById(R.id.od)).r();
            SnsMethodCalculate.markEndTimeMs("onBounceStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$21");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22 */
    class AnonymousClass22 implements Runnable {

        /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22$1 */
        class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
            public AnonymousClass1() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                SnsMethodCalculate.markStartTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22$1");
                AnonymousClass22 anonymousClass22 = AnonymousClass22.this;
                SnsCommentDetailUI.W6(SnsCommentDetailUI.this).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                SnsCommentDetailUI.X6(SnsCommentDetailUI.this);
                SnsMethodCalculate.markEndTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22$1");
            }
        }

        public AnonymousClass22() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (SnsCommentDetailUI.W6(snsCommentDetailUI).getHeight() > 0) {
                SnsCommentDetailUI.X6(snsCommentDetailUI);
            } else {
                SnsCommentDetailUI.W6(snsCommentDetailUI).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.22.1
                    public AnonymousClass1() {
                    }

                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        SnsMethodCalculate.markStartTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22$1");
                        AnonymousClass22 anonymousClass22 = AnonymousClass22.this;
                        SnsCommentDetailUI.W6(SnsCommentDetailUI.this).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        SnsCommentDetailUI.X6(SnsCommentDetailUI.this);
                        SnsMethodCalculate.markEndTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22$1");
                    }
                });
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23 */
    class AnonymousClass23 implements Runnable {

        /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ SnsAvatarImageView f157220d;

            public AnonymousClass1(AnonymousClass23 anonymousClass23, SnsAvatarImageView snsAvatarImageView) {
                snsAvatarImageView = snsAvatarImageView;
            }

            @Override // java.lang.Runnable
            public void run() {
                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23$1");
                snsAvatarImageView.r();
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23$1");
            }
        }

        public AnonymousClass23() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23");
            SnsAvatarImageView snsAvatarImageView = (SnsAvatarImageView) SnsCommentDetailUI.W6(SnsCommentDetailUI.this).findViewById(R.id.od);
            snsAvatarImageView.getClass();
            SnsMethodCalculate.markStartTimeMs("setupPopWindow", "com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView");
            if (snsAvatarImageView.f161003q == null) {
                PatPopupWindow patPopupWindow = new PatPopupWindow(com.tencent.mm.ui.ad.b(com.tencent.mm.sdk.platformtools.a3.f181960a).inflate(R.layout.ec_, (ViewGroup) null));
                snsAvatarImageView.f161003q = patPopupWindow;
                patPopupWindow.setAnimationStyle(R.style.ne);
                snsAvatarImageView.f161003q.setOutsideTouchable(false);
            }
            SnsMethodCalculate.markEndTimeMs("setupPopWindow", "com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView");
            SnsMethodCalculate.markStartTimeMs("showPatTipView", "com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView");
            if (snsAvatarImageView.f161003q == null) {
                SnsMethodCalculate.markEndTimeMs("showPatTipView", "com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView");
            } else {
                int[] iArr = new int[2];
                snsAvatarImageView.getLocationOnScreen(iArr);
                int dimensionPixelSize = iArr[0] - com.tencent.mm.sdk.platformtools.a3.f181964e.getDimensionPixelSize(R.dimen.dv);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.rightMargin = dimensionPixelSize;
                layoutParams.leftMargin = dimensionPixelSize;
                snsAvatarImageView.f161003q.a(snsAvatarImageView, 0, 2, layoutParams, false, false, true);
                snsAvatarImageView.post(new com.tencent.mm.plugin.sns.ui.widget.d1(snsAvatarImageView, iArr));
                SnsMethodCalculate.markEndTimeMs("showPatTipView", "com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView");
            }
            SnsInfo snsInfoN7 = SnsCommentDetailUI.this.n7(false);
            if (snsInfoN7 != null) {
                String feedId = pw3.x0.t0(snsInfoN7.field_snsId);
                SnsMethodCalculate.markStartTimeMs("reportSnsDetailCallMsgExp", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
                kotlin.jvm.internal.o.g(feedId, "feedId");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSpring33050Reporter", "reportSnsDetailCallMsgExp >> feedId: ".concat(feedId), null);
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("pay_new_year_call_to_you", "view_exp", ph5.b1.d(new oh5.l("sns_feed_id", feedId)), 33050);
                SnsMethodCalculate.markEndTimeMs("reportSnsDetailCallMsgExp", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            AnonymousClass1 anonymousClass1 = new Runnable(this) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.23.1

                /* renamed from: d */
                public final /* synthetic */ SnsAvatarImageView f157220d;

                public AnonymousClass1(AnonymousClass23 this, SnsAvatarImageView snsAvatarImageView2) {
                    snsAvatarImageView = snsAvatarImageView2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23$1");
                    snsAvatarImageView.r();
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23$1");
                }
            };
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(anonymousClass1, 5000L, false);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$24 */
    /* loaded from: classes3.dex */
    public class AnonymousClass24 extends IListener<SnsLuckyPayNotifyEvent> {
        public AnonymousClass24(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -702066263;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws Exception {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$24");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$24");
            SnsCommentDetailUI.this.M7();
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$24");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$24");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$25 */
    public class AnonymousClass25 extends IListener<MusicPlayerEvent> {
        public AnonymousClass25(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1155728636;
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x0057  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r8) {
            /*
                r7 = this;
                java.lang.String r0 = "callback"
                java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$25"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                com.tencent.mm.autogen.events.MusicPlayerEvent r8 = (com.tencent.mm.autogen.events.MusicPlayerEvent) r8
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                boolean r2 = r8 instanceof com.tencent.mm.autogen.events.MusicPlayerEvent
                if (r2 == 0) goto L65
                dl.ik r8 = r8.f51857g
                int r8 = r8.f213155a
                java.lang.String r2 = "access$3200"
                java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI"
                com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI r4 = com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.this
                if (r8 == 0) goto L57
                r5 = 1
                if (r8 == r5) goto L57
                r5 = 2
                if (r8 == r5) goto L57
                r5 = 3
                if (r8 == r5) goto L57
                r5 = 4
                if (r8 == r5) goto L2c
                r5 = 7
                if (r8 == r5) goto L57
                goto L65
            L2c:
                java.lang.String r8 = "musicPlayerListener error"
                r5 = 0
                java.lang.String r6 = "MicroMsg.SnsCommentDetailUI"
                com.tencent.mm.sdk.platformtools.m2.j(r6, r8, r5)
                int r8 = com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.C2
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
                r4.Q7()
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
                com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.V6(r4)
                java.lang.String r8 = "access$3800"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r3)
                java.lang.String r2 = "processPlayError"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
                x74.l r4 = x74.l.f421331a
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r3)
                goto L65
            L57:
                int r8 = com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.C2
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
                r4.Q7()
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
                com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.V6(r4)
            L65:
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                r8 = 0
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.AnonymousClass25.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$26 */
    public class AnonymousClass26 extends IListener<MusicCheckErrorEvent> {
        public AnonymousClass26(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1443570203;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$26");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$26");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "musicCheckErrorListener check error", null);
            if (((MusicCheckErrorEvent) iEvent).f51856g.f213042a == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "musicCheckErrorListener, must has error.", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$26");
            } else {
                int i16 = SnsCommentDetailUI.C2;
                SnsMethodCalculate.markStartTimeMs("access$3800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsCommentDetailUI.this.getClass();
                SnsMethodCalculate.markStartTimeMs("processPlayError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                x74.l lVar = x74.l.f421331a;
                SnsMethodCalculate.markEndTimeMs("processPlayError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsMethodCalculate.markEndTimeMs("access$3800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$26");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$26");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$27 */
    /* loaded from: classes3.dex */
    public class AnonymousClass27 extends IListener<FullScreenHelperEvent> {
        public AnonymousClass27(SnsCommentDetailUI snsCommentDetailUI, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1752709249;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$27");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$27");
            boolean z16 = ((FullScreenHelperEvent) iEvent) instanceof FullScreenHelperEvent;
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$27");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$27");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$28 */
    class AnonymousClass28 implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ SnsInfo f157224d;

        public AnonymousClass28(SnsInfo snsInfo) {
            snsInfo = snsInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$28");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            SnsInfo snsInfo = snsInfo;
            if (snsInfo.isAd()) {
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$28");
                return;
            }
            int i16 = snsInfo.getPostInfo().f408867s;
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (i16 != 2006) {
                com.tencent.mm.plugin.sns.model.s5.r(snsInfo.localid);
                com.tencent.mm.plugin.sns.model.s5.q(snsInfo.localid);
                com.tencent.mm.plugin.sns.model.l4.Vc().d();
                snsCommentDetailUI.setResult(-1, new Intent());
                int i17 = SnsCommentDetailUI.C2;
                SnsMethodCalculate.markStartTimeMs("access$4000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsMethodCalculate.markEndTimeMs("access$4000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                snsCommentDetailUI.finish();
                snsCommentDetailUI.finish();
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$28");
                return;
            }
            Context context = view.getContext();
            int i18 = SnsCommentDetailUI.C2;
            SnsMethodCalculate.markStartTimeMs("access$3900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            snsCommentDetailUI.getClass();
            SnsMethodCalculate.markStartTimeMs("replyEdit", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            com.tencent.mm.plugin.sns.model.l4.yc().d(snsInfo);
            if (snsInfo.isDieItem()) {
                com.tencent.mm.plugin.sns.model.l4.ic().S0(snsInfo.localid);
            }
            com.tencent.mm.plugin.sns.model.l4.yc().b(context);
            snsCommentDetailUI.finish();
            SnsMethodCalculate.markEndTimeMs("replyEdit", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsMethodCalculate.markEndTimeMs("access$3900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$28");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$29 */
    class AnonymousClass29 implements Runnable {
        public AnonymousClass29() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$29");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            int bottom = SnsCommentDetailUI.d7(snsCommentDetailUI).getBottom();
            SnsMethodCalculate.markStartTimeMs("access$1302", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            snsCommentDetailUI.A = bottom;
            SnsMethodCalculate.markEndTimeMs("access$1302", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$29");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$3 */
    public class AnonymousClass3 extends IListener<SnsUnTranslateEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -868441523;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$3");
            SnsUnTranslateEvent snsUnTranslateEvent = (SnsUnTranslateEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$3");
            if (snsUnTranslateEvent instanceof SnsUnTranslateEvent) {
                dl.dx dxVar = snsUnTranslateEvent.f52189g;
                String str = dxVar.f212661b;
                int i16 = dxVar.f212660a;
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                if (i16 == 1) {
                    SnsCommentDetailUI.Y6(snsCommentDetailUI, str);
                } else if (i16 == 2) {
                    int i17 = SnsCommentDetailUI.C2;
                    SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    snsCommentDetailUI.getClass();
                    SnsMethodCalculate.markStartTimeMs("unTranslateComment", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    com.tencent.mm.plugin.sns.model.s6.k(str, 4);
                    CommentListAdapter commentListAdapter = snsCommentDetailUI.f157145t;
                    if (commentListAdapter != null) {
                        commentListAdapter.notifyDataSetChanged();
                    }
                    SnsMethodCalculate.markEndTimeMs("unTranslateComment", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$3");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$3");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$30 */
    class AnonymousClass30 implements AbsListView.OnScrollListener {

        /* renamed from: d */
        public final /* synthetic */ SnsInfo f157228d;

        public AnonymousClass30(SnsInfo snsInfo) {
            snsInfo = snsInfo;
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x00c4  */
        @Override // android.widget.AbsListView.OnScrollListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onScroll(android.widget.AbsListView r9, int r10, int r11, int r12) throws java.lang.Exception {
            /*
                r8 = this;
                java.lang.String r0 = "onScroll"
                java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$30"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                java.lang.String r2 = "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$30"
                java.lang.String r3 = "android/widget/AbsListView$OnScrollListener"
                java.lang.String r4 = "onScroll"
                java.lang.String r5 = "(Landroid/widget/AbsListView;III)V"
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                r6.add(r9)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
                r6.add(r9)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r11)
                r6.add(r9)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r12)
                r6.add(r9)
                java.lang.Object[] r7 = r6.toArray()
                r6.clear()
                r6 = r8
                ie0.a.b(r2, r3, r4, r5, r6, r7)
                if (r11 <= 0) goto Ld0
                java.lang.String r9 = "access$4102"
                java.lang.String r11 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI"
                r12 = 0
                com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI r2 = com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.this
                if (r10 != 0) goto Lc4
                int r3 = com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.C2
                java.lang.String r3 = "access$4100"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r11)
                boolean r4 = r2.f157149u1
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r11)
                if (r4 != 0) goto Lc4
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r11)
                r10 = 1
                r2.f157149u1 = r10
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r11)
                ry3.v r9 = com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.R6(r2)
                if (r9 == 0) goto Lba
                java.lang.String r9 = "MicroMsg.SnsCommentDetailUI"
                java.lang.String r10 = "comment detail onScroll and need refreshView"
                r3 = 0
                com.tencent.mm.sdk.platformtools.m2.j(r9, r10, r3)
                java.lang.String r9 = "access$4200"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r11)
                java.lang.String r10 = "refreshAdView"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r10, r11)
                com.tencent.mm.plugin.sns.ui.qw r3 = r2.f157164y2
                if (r3 == 0) goto Lac
                com.tencent.mm.plugin.sns.storage.SnsInfo r3 = r2
                boolean r4 = r3.isAd()
                if (r4 == 0) goto La5
                com.tencent.mm.plugin.sns.storage.ADXml r4 = r3.getAdXml()
                boolean r5 = r3.isValidGeneralPAGInfo()
                if (r5 == 0) goto L90
                boolean r5 = r3.isValidSingleProductInfo()
                if (r5 != 0) goto L96
            L90:
                boolean r5 = r3.isValidAdBrandTopicInfo()
                if (r5 == 0) goto Lac
            L96:
                com.tencent.mm.plugin.sns.ui.qw r5 = r2.f157164y2
                com.tencent.mm.plugin.sns.storage.ADInfo r6 = r2.o7(r3)
                r5.b(r3, r4, r6, r12)
                com.tencent.mm.plugin.sns.ui.qw r3 = r2.f157164y2
                r3.p(r12)
                goto Lac
            La5:
                com.tencent.mm.plugin.sns.ui.qw r12 = r2.f157164y2
                r3 = 8
                r12.p(r3)
            Lac:
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r10, r11)
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r11)
                ry3.v r9 = com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.R6(r2)
                r9.j()
                goto Ld0
            Lba:
                android.view.View r9 = com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.W6(r2)
                if (r9 == 0) goto Ld0
                r2.M7()
                goto Ld0
            Lc4:
                if (r10 <= 0) goto Ld0
                int r10 = com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.C2
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r11)
                r2.f157149u1 = r12
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r11)
            Ld0:
                java.lang.String r9 = "(Landroid/widget/AbsListView;III)V"
                java.lang.String r10 = "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$30"
                java.lang.String r11 = "android/widget/AbsListView$OnScrollListener"
                ie0.a.h(r8, r10, r11, r0, r9)
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.AnonymousClass30.onScroll(android.widget.AbsListView, int, int, int):void");
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i16) {
            SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$30");
            ArrayList arrayList = new ArrayList();
            arrayList.add(absListView);
            arrayList.add(Integer.valueOf(i16));
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$30", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            int i17 = SnsCommentDetailUI.C2;
            SnsMethodCalculate.markStartTimeMs("access$4302", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            snsCommentDetailUI.F1 = i16;
            SnsMethodCalculate.markEndTimeMs("access$4302", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            if (i16 == 1) {
                SnsCommentDetailUI.this.hideVKB();
                SnsCommentDetailUI.Z6(SnsCommentDetailUI.this);
            }
            if (i16 == 0) {
                if (SnsCommentDetailUI.N6(SnsCommentDetailUI.this) != null) {
                    SnsCommentDetailUI.N6(SnsCommentDetailUI.this).f(true);
                }
                if (SnsCommentDetailUI.R6(SnsCommentDetailUI.this) != null) {
                    SnsCommentDetailUI.R6(SnsCommentDetailUI.this).h();
                }
                SnsCommentDetailUI snsCommentDetailUI2 = SnsCommentDetailUI.this;
                SnsMethodCalculate.markStartTimeMs("access$4500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                CommonShakeLogic commonShakeLogic = snsCommentDetailUI2.A2;
                SnsMethodCalculate.markEndTimeMs("access$4500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                if (commonShakeLogic != null) {
                    SnsCommentDetailUI snsCommentDetailUI3 = SnsCommentDetailUI.this;
                    SnsMethodCalculate.markStartTimeMs("access$4500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    CommonShakeLogic commonShakeLogic2 = snsCommentDetailUI3.A2;
                    SnsMethodCalculate.markEndTimeMs("access$4500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    commonShakeLogic2.d2();
                }
            }
            SnsCommentDetailUI snsCommentDetailUI4 = SnsCommentDetailUI.this;
            SnsMethodCalculate.markStartTimeMs("access$4600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            boolean z16 = snsCommentDetailUI4.f157119h2;
            SnsMethodCalculate.markEndTimeMs("access$4600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            if (z16) {
                ((SnsAvatarImageView) SnsCommentDetailUI.W6(SnsCommentDetailUI.this).findViewById(R.id.od)).r();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$30", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
            SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$30");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$31 */
    class AnonymousClass31 extends s65.n0 {

        /* renamed from: a */
        public final /* synthetic */ SnsInfo f157230a;

        public AnonymousClass31(SnsCommentDetailUI snsCommentDetailUI, SnsInfo snsInfo) {
            snsInfo = snsInfo;
        }

        @Override // s65.n0
        public long getExposedId(View view) {
            SnsMethodCalculate.markStartTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$31");
            long j16 = snsInfo.localid;
            SnsMethodCalculate.markEndTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$31");
            return j16;
        }

        @Override // s65.n0
        public void onViewExposed(View view, long j16, long j17, boolean z16) {
            SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$31");
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "SnsCommentDetailUI finder post view exposed", null);
                ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).vb(false, snsInfo.field_snsId, "", r13.localid, true, true);
            }
            SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$31");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$32 */
    class AnonymousClass32 implements xf {

        /* renamed from: a */
        public final /* synthetic */ SnsInfo f157231a;

        public AnonymousClass32(SnsInfo snsInfo) {
            this.f157231a = snsInfo;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$33 */
    class AnonymousClass33 implements zf {
        public AnonymousClass33() {
        }

        public void a() {
            SnsMethodCalculate.markStartTimeMs("onShow", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$33");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (SnsCommentDetailUI.M6(snsCommentDetailUI).f157353r1) {
                SnsMethodCalculate.markEndTimeMs("onShow", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$33");
                return;
            }
            SnsMethodCalculate.markStartTimeMs("enableUseAdjustNothingConfig", "com.tencent.mm.plugin.sns.model.config.SnsCommentFooterConfig");
            boolean z16 = xw3.e.f427988a;
            SnsMethodCalculate.markEndTimeMs("enableUseAdjustNothingConfig", "com.tencent.mm.plugin.sns.model.config.SnsCommentFooterConfig");
            if (z16) {
                ((AnonymousClass9) snsCommentDetailUI.f157111d2).run();
                SnsCommentDetailUI.M6(snsCommentDetailUI).f157353r1 = true;
            } else {
                SnsCommentDetailUI.T6(snsCommentDetailUI);
            }
            SnsMethodCalculate.markEndTimeMs("onShow", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$33");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$34 */
    class AnonymousClass34 implements yf {

        /* renamed from: a */
        public final /* synthetic */ SnsInfo f157234a;

        public AnonymousClass34(SnsInfo snsInfo) {
            snsInfo = snsInfo;
        }

        @Override // com.tencent.mm.plugin.sns.ui.yf
        public void a(ny3.a aVar) throws NoSuchAlgorithmException {
            int i16;
            SnsMethodCalculate.markStartTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$34");
            if (!aVar.f()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "content data is inValid", null);
                SnsMethodCalculate.markEndTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$34");
                return;
            }
            SnsInfo snsInfo = snsInfo;
            boolean zC = uw3.k.c(snsInfo.getLocalid());
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (!zC) {
                if (snsCommentDetailUI.f157141r2.g(0) != null) {
                    ww3.d.a(snsCommentDetailUI.getContext(), snsCommentDetailUI.f157141r2.g(0));
                }
                SnsMethodCalculate.markEndTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$34");
                return;
            }
            String strD = aVar.d();
            if (snsInfo.isAd()) {
                int commentFlag = SnsCommentDetailUI.M6(snsCommentDetailUI).getCommentFlag();
                nr3.z2.f313937a.d(snsInfo);
                if (snsInfo.isAdIpInteractVideo() && !pw3.l0.n()) {
                    pw3.l0.n0();
                }
                if (snsInfo.isAdIpInteractVideo()) {
                    SnsMethodCalculate.markStartTimeMs("reportAction", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
                    wz3.c2.f418335w.c(snsInfo, 3, 2);
                    SnsMethodCalculate.markEndTimeMs("reportAction", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
                }
                i16 = commentFlag;
            } else {
                i16 = 0;
            }
            if (com.tencent.mm.plugin.sns.ui.widget.q2.g(i16, 8)) {
                aVar.i(strD.substring(SnsCommentDetailUI.M6(snsCommentDetailUI).getCommentAtPrefix().length()));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "send atFriend ad detail comment", null);
                com.tencent.mm.plugin.sns.model.d6.q(snsInfo, 16, aVar, SnsCommentDetailUI.M6(snsCommentDetailUI).getCommentInfo(), i16, snsCommentDetailUI.s7());
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "send detail comment", null);
                com.tencent.mm.plugin.sns.model.d6.q(snsInfo, snsInfo.isAd() ? 8 : 2, aVar, SnsCommentDetailUI.M6(snsCommentDetailUI).getCommentInfo(), i16, snsCommentDetailUI.s7());
            }
            SnsCommentDetailUI.M6(snsCommentDetailUI).setText("");
            SnsCommentDetailUI.M6(snsCommentDetailUI).N(false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "comment send imp!", null);
            SnsMethodCalculate.markStartTimeMs("access$4802", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            snsCommentDetailUI.J1 = true;
            SnsMethodCalculate.markEndTimeMs("access$4802", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X().f57540r = 3L;
            SnsCommentDetailUI.Z6(snsCommentDetailUI);
            SnsMethodCalculate.markEndTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$34");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$35 */
    class AnonymousClass35 implements Runnable {
        public AnonymousClass35() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$35");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            snsCommentDetailUI.hideVKB();
            ScrollUp scrollUpO6 = SnsCommentDetailUI.O6(snsCommentDetailUI);
            SnsMethodCalculate.markStartTimeMs("access$4900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            int iQ7 = snsCommentDetailUI.q7();
            SnsMethodCalculate.markEndTimeMs("access$4900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            scrollUpO6.getClass();
            SnsMethodCalculate.markStartTimeMs("setItemHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$ScrollUp");
            scrollUpO6.f157336h = iQ7;
            SnsMethodCalculate.markEndTimeMs("setItemHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$ScrollUp");
            SnsCommentDetailUI.O6(snsCommentDetailUI).run();
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$35");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$36 */
    class AnonymousClass36 implements com.tencent.mm.plugin.sns.model.h0 {

        /* renamed from: d */
        public final /* synthetic */ AtomicInteger f157237d;

        /* renamed from: e */
        public final /* synthetic */ Map f157238e;

        /* renamed from: f */
        public final /* synthetic */ List f157239f;

        /* renamed from: g */
        public final /* synthetic */ i24 f157240g;

        /* renamed from: h */
        public final /* synthetic */ Runnable f157241h;

        public AnonymousClass36(AtomicInteger atomicInteger, Map map, List list, i24 i24Var, Runnable runnable) {
            this.f157237d = atomicInteger;
            this.f157238e = map;
            this.f157239f = list;
            this.f157240g = i24Var;
            this.f157241h = runnable;
        }

        @Override // com.tencent.mm.plugin.sns.model.h0
        public void onImageFinish(final String str, int i16, final boolean z16) {
            SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$36");
            final AtomicInteger atomicInteger = this.f157237d;
            final Map map = this.f157238e;
            final List list = this.f157239f;
            final i24 i24Var = this.f157240g;
            final Runnable runnable = this.f157241h;
            SnsCommentDetailUI.this.runOnUiThread(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$36$$a
                @Override // java.lang.Runnable
                public final void run() throws NumberFormatException {
                    SnsCommentDetailUI.AnonymousClass36 anonymousClass36 = this.f157191d;
                    anonymousClass36.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$onImageFinish$0", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$36");
                    StringBuilder sb6 = new StringBuilder("current thread = ");
                    sb6.append(Thread.currentThread());
                    sb6.append(", onImageFinish mediaId = ");
                    String str2 = str;
                    sb6.append(str2);
                    sb6.append(", finalUnLocalCount = ");
                    AtomicInteger atomicInteger2 = atomicInteger;
                    sb6.append(atomicInteger2.get());
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", sb6.toString(), null);
                    if (atomicInteger2.get() != 0) {
                        Map map2 = map;
                        if (((q84) map2.get(str2)) != null && z16) {
                            atomicInteger2.getAndDecrement();
                            map2.remove(str2);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "mediaId = " + str2 + ", download image finish, current unlocal count = " + atomicInteger2.get(), null);
                        }
                    }
                    if (atomicInteger2.get() == 0) {
                        int i17 = SnsCommentDetailUI.C2;
                        SnsMethodCalculate.markStartTimeMs("access$5000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                        ArrayList arrayListU7 = snsCommentDetailUI.u7(list);
                        SnsMethodCalculate.markEndTimeMs("access$5000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        pq3.g3 g3Var = pq3.g3.f329942a;
                        String strA7 = SnsCommentDetailUI.a7(snsCommentDetailUI);
                        i24 i24Var2 = i24Var;
                        g3Var.o(strA7, i24Var2, arrayListU7, false);
                        String strA72 = SnsCommentDetailUI.a7(snsCommentDetailUI);
                        SnsMethodCalculate.markStartTimeMs("access$5200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        snsCommentDetailUI.G7(strA72, i24Var2, arrayListU7);
                        SnsMethodCalculate.markEndTimeMs("access$5200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        runnable.run();
                    }
                    SnsMethodCalculate.markEndTimeMs("lambda$onImageFinish$0", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$36");
                }
            });
            SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$36");
        }

        @Override // com.tencent.mm.plugin.sns.model.h0
        public void onSetbg() {
            SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$36");
            SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$36");
        }

        @Override // com.tencent.mm.plugin.sns.model.h0
        public void onSightFinish(String str, boolean z16) {
            SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$36");
            SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$36");
        }

        @Override // com.tencent.mm.plugin.sns.model.h0
        public void onThumbFinish(String str) {
            SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$36");
            SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$36");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$39 */
    class AnonymousClass39 implements View.OnClickListener {
        public AnonymousClass39() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$39");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$39", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            ListView listViewD7 = SnsCommentDetailUI.d7(SnsCommentDetailUI.this);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(listViewD7);
            Object obj = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$39", "onClick", "(Landroid/view/View;)V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
            com.tencent.mm.sdk.platformtools.m.a((ListView) arrayList2.get(0));
            ie0.a.f(obj, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$39", "onClick", "(Landroid/view/View;)V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$39", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$39");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$4 */
    public class AnonymousClass4 extends IListener<ChangeTranslateLanguageEvent> {
        public AnonymousClass4(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -348375692;
        }

        /* JADX WARN: Removed duplicated region for block: B:64:0x00a5  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x00af  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r22) {
            /*
                r21 = this;
                java.lang.String r0 = "callback"
                java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$4"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                r2 = r22
                com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent r2 = (com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent) r2
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                dl.a2 r3 = r2.f51382g
                java.lang.String r3 = r3.f212272a
                java.lang.Object[] r3 = new java.lang.Object[]{r3}
                java.lang.String r4 = "MicroMsg.SnsCommentDetailUI"
                java.lang.String r5 = "changeTranslateListener >> %s"
                com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r3)
                dl.a2 r2 = r2.f51382g
                java.lang.String r2 = r2.f212272a
                boolean r3 = android.text.TextUtils.isEmpty(r2)
                r4 = 0
                if (r3 != 0) goto Ld3
                java.lang.String r3 = "sns_content_"
                boolean r5 = r2.startsWith(r3)
                java.lang.String r6 = ""
                r7 = r21
                com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI r8 = com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.this
                if (r5 == 0) goto L49
                java.lang.String r2 = r2.replace(r3, r6)
                com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.Y6(r8, r2)
                com.tencent.mm.plugin.sns.storage.SnsInfo r2 = r8.n7(r4)
                if (r2 == 0) goto Ld5
                com.tencent.mm.plugin.sns.model.s6.m(r2)
                goto Ld5
            L49:
                java.lang.String r3 = "sns_comment_"
                boolean r5 = r2.startsWith(r3)
                if (r5 == 0) goto Ld5
                java.lang.String r2 = r2.replace(r3, r6)
                com.tencent.mm.plugin.sns.storage.SnsInfo r3 = r8.n7(r4)
                if (r3 == 0) goto Ld5
                java.lang.String r5 = "access$600"
                java.lang.String r6 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
                java.lang.String r9 = "getCommentInfoByStoreId"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r6)
                com.tencent.mm.plugin.sns.storage.SnsInfo r8 = r8.n7(r4)
                if (r8 == 0) goto La5
                java.lang.String r10 = ";"
                java.lang.String[] r2 = r2.split(r10)
                r10 = 1
                r2 = r2[r10]
                com.tencent.mm.protocal.protobuf.SnsObject r8 = com.tencent.mm.plugin.sns.model.s5.e(r8)
                if (r8 == 0) goto La5
                java.util.LinkedList<wq4.mv5> r8 = r8.CommentUserList
                java.util.Iterator r8 = r8.iterator()
            L83:
                boolean r10 = r8.hasNext()
                if (r10 == 0) goto La5
                java.lang.Object r10 = r8.next()
                wq4.mv5 r10 = (wq4.mv5) r10
                int r11 = r10.f405210m
                if (r11 == 0) goto L95
                long r11 = (long) r11
                goto L97
            L95:
                long r11 = r10.f405215r
            L97:
                java.lang.String r11 = java.lang.Long.toString(r11)
                boolean r11 = r11.equals(r2)
                if (r11 == 0) goto L83
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r6)
                goto La9
            La5:
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r6)
                r10 = 0
            La9:
                r14 = r10
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
                if (r14 == 0) goto Ld5
                com.tencent.mm.plugin.sns.ui.u1 r2 = new com.tencent.mm.plugin.sns.ui.u1
                r12 = 0
                java.lang.String r13 = r3.getSnsId()
                r15 = 0
                java.lang.String r5 = r14.f405208h
                r17 = 0
                r18 = 1
                java.lang.String r6 = r3.field_userName
                com.tencent.mm.protocal.protobuf.TimeLineObject r3 = r3.getTimeLine()
                java.lang.String r3 = r3.Id
                r11 = r2
                r16 = r5
                r19 = r6
                r20 = r3
                r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
                com.tencent.mm.plugin.sns.model.s6.l(r2)
                goto Ld5
            Ld3:
                r7 = r21
            Ld5:
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.AnonymousClass4.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$40 */
    class AnonymousClass40 implements MenuItem.OnMenuItemClickListener {
        public AnonymousClass40() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$40");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (SnsCommentDetailUI.M6(snsCommentDetailUI) != null) {
                SnsCommentDetailUI.M6(snsCommentDetailUI).N(false);
            }
            snsCommentDetailUI.finish();
            SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$40");
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41 */
    /* loaded from: classes3.dex */
    public class AnonymousClass41 implements nt0.y7 {

        /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ boolean f157247d;

            /* renamed from: e */
            public final /* synthetic */ String f157248e;

            public AnonymousClass1(boolean z16, String str) {
                z = z16;
                str = str;
            }

            @Override // java.lang.Runnable
            public void run() throws Exception {
                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41$1");
                boolean z16 = z;
                AnonymousClass41 anonymousClass41 = AnonymousClass41.this;
                if (z16 && !SnsCommentDetailUI.this.isFinishing() && SnsCommentDetailUI.this.f157150u2 < 5) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "setAvatar, setHeader after getContact, userName=" + str, null);
                    SnsCommentDetailUI.this.M7();
                }
                SnsCommentDetailUI.this.f157150u2++;
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41$1");
            }
        }

        public AnonymousClass41() {
        }

        @Override // nt0.y7
        public void a(String str, boolean z16) {
            SnsMethodCalculate.markStartTimeMs("getContactCallBack", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "setAvatar, getContactCallBack, userName=" + str + ", succ=" + z16 + ", retryCount=" + SnsCommentDetailUI.this.f157150u2, null);
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.41.1

                /* renamed from: d */
                public final /* synthetic */ boolean f157247d;

                /* renamed from: e */
                public final /* synthetic */ String f157248e;

                public AnonymousClass1(boolean z162, String str2) {
                    z = z162;
                    str = str2;
                }

                @Override // java.lang.Runnable
                public void run() throws Exception {
                    SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41$1");
                    boolean z162 = z;
                    AnonymousClass41 anonymousClass41 = AnonymousClass41.this;
                    if (z162 && !SnsCommentDetailUI.this.isFinishing() && SnsCommentDetailUI.this.f157150u2 < 5) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "setAvatar, setHeader after getContact, userName=" + str, null);
                        SnsCommentDetailUI.this.M7();
                    }
                    SnsCommentDetailUI.this.f157150u2++;
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41$1");
                }
            }, 500L);
            SnsMethodCalculate.markEndTimeMs("getContactCallBack", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$42 */
    public class AnonymousClass42 implements com.tencent.mm.pluginsdk.ui.span.a {
        public AnonymousClass42() {
        }

        @Override // com.tencent.mm.pluginsdk.ui.span.a
        public void a(int i16, int i17) {
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            SnsMethodCalculate.markStartTimeMs("doAdTagClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$42");
            try {
                SnsInfo snsInfoN7 = snsCommentDetailUI.n7(false);
                if (snsInfoN7 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("AdTagClickableHelper", "In SnsCommentDetailUI, snsId = " + snsInfoN7.field_snsId + ", source = " + snsCommentDetailUI.s7() + ", clickPos = " + i17, null);
                    qu3.p0.c(snsCommentDetailUI, snsCommentDetailUI.s7(), snsInfoN7, i17);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("AdTagClickableHelper", "In SnsCommentDetailUI, snsInfo is null", null);
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("AdTagClickableHelper", th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("doAdTagClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$42");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$43 */
    class AnonymousClass43 implements mx3.e0 {

        /* renamed from: a */
        public final /* synthetic */ SnsAvatarImageView f157251a;

        public AnonymousClass43(SnsCommentDetailUI snsCommentDetailUI, SnsAvatarImageView snsAvatarImageView) {
            snsAvatarImageView = snsAvatarImageView;
        }

        @Override // mx3.e0
        public void b(String str) {
            Bitmap bitmapC;
            SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$43");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "download img %s", str);
            SnsAvatarImageView snsAvatarImageView = snsAvatarImageView;
            String str2 = (String) snsAvatarImageView.getTag(R.id.nae);
            if (!com.tencent.mm.sdk.platformtools.x8.N0(str2, str) && str.equals(mx3.t0.l("adId", str2)) && (bitmapC = mt3.m1.f306743c.c(str)) != null) {
                snsAvatarImageView.setImageBitmap(bitmapC);
            }
            SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$43");
        }

        @Override // mx3.e0
        public void c() {
            SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$43");
            SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$43");
        }

        @Override // mx3.e0
        public void d() {
            SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$43");
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "onDownloadError", null);
            SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$43");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$44 */
    class AnonymousClass44 implements au3.l {
        public AnonymousClass44() {
        }

        @Override // au3.l
        public void a() {
            SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$44");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (SnsCommentDetailUI.b7(snsCommentDetailUI) != null && SnsCommentDetailUI.R6(snsCommentDetailUI) != null) {
                SnsCommentDetailUI.b7(snsCommentDetailUI).K(SnsCommentDetailUI.R6(snsCommentDetailUI));
            }
            SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$44");
        }

        @Override // au3.l
        public View b() {
            ViewGroup viewGroup;
            SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$44");
            SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$44");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (SnsCommentDetailUI.R6(snsCommentDetailUI) instanceof ry3.d0) {
                viewGroup = (ViewGroup) SnsCommentDetailUI.R6(snsCommentDetailUI).f350793f.findViewById(R.id.jdk);
                SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$44");
            } else if (SnsCommentDetailUI.R6(snsCommentDetailUI) instanceof ry3.l0) {
                viewGroup = (ViewGroup) ((ry3.l0) SnsCommentDetailUI.R6(snsCommentDetailUI)).m().f386235z;
                SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$44");
            } else {
                SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$44");
                viewGroup = null;
            }
            SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$44");
            return viewGroup;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$45 */
    class AnonymousClass45 implements mx3.e0 {

        /* renamed from: a */
        public final /* synthetic */ PhotosContent f157253a;

        /* renamed from: b */
        public final /* synthetic */ ADXml f157254b;

        /* renamed from: c */
        public final /* synthetic */ TagImageView f157255c;

        public AnonymousClass45(SnsCommentDetailUI snsCommentDetailUI, PhotosContent photosContent, ADXml aDXml, TagImageView tagImageView) {
            photosContent = photosContent;
            aDXml = aDXml;
            tagImageView = tagImageView;
        }

        @Override // mx3.e0
        public void b(String str) {
            SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$45");
            MaskImageView maskImageView = (MaskImageView) photosContent.findViewById(R.id.jdt);
            if (maskImageView != null) {
                maskImageView.setVisibility(0);
                maskImageView.setImageBitmap(com.tencent.mm.sdk.platformtools.x.F(str, null));
                ADXml aDXml = aDXml;
                float fO = mx3.z0.o(aDXml.adMediaIconWidth, 1, aDXml.adBasicRemWidth, aDXml.adBasicRootFontSize);
                float fO2 = mx3.z0.o(aDXml.adMediaIconHeight, 1, aDXml.adBasicRemWidth, aDXml.adBasicRootFontSize);
                float fO3 = mx3.z0.o(aDXml.adMediaIconPaddingRight, 1, aDXml.adBasicRemWidth, aDXml.adBasicRootFontSize);
                float fO4 = mx3.z0.o(aDXml.adMediaIconPaddingBottom, 1, aDXml.adBasicRemWidth, aDXml.adBasicRootFontSize);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) fO, (int) fO2);
                TagImageView tagImageView = tagImageView;
                layoutParams.setMargins((int) ((tagImageView.getRight() - fO3) - fO), (int) ((tagImageView.getBottom() - fO4) - fO2), 0, 0);
                maskImageView.setLayoutParams(layoutParams);
            }
            SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$45");
        }

        @Override // mx3.e0
        public void c() {
            SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$45");
            SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$45");
        }

        @Override // mx3.e0
        public void d() {
            SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$45");
            SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$45");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$46 */
    class AnonymousClass46 implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ SnsInfo f157256d;

        public AnonymousClass46(SnsInfo snsInfo) {
            snsInfo = snsInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SnsCommentDetailUI snsCommentDetailUI;
            PhotosContent photosContent;
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$46");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$46", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            if (snsInfo.isAd() && (photosContent = (snsCommentDetailUI = SnsCommentDetailUI.this).f157141r2) != null && photosContent.g(0) != null) {
                snsCommentDetailUI.f157141r2.g(0).performClick();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$46", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$46");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$47 */
    class AnonymousClass47 implements View.OnAttachStateChangeListener {

        /* renamed from: d */
        public boolean f157258d = false;

        /* renamed from: e */
        public final /* synthetic */ TimeLineObject f157259e;

        /* renamed from: f */
        public final /* synthetic */ SnsInfo f157260f;

        /* renamed from: g */
        public final /* synthetic */ LinkedList f157261g;

        public AnonymousClass47(TimeLineObject timeLineObject, SnsInfo snsInfo, LinkedList linkedList) {
            timeLineObject = timeLineObject;
            snsInfo = snsInfo;
            linkedList = linkedList;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) throws Resources.NotFoundException {
            SnsMethodCalculate.markStartTimeMs("onViewAttachedToWindow", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$47");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "onViewAttachedToWindow infoHeader %s", Boolean.valueOf(this.f157258d));
            if (!this.f157258d) {
                SnsMethodCalculate.markEndTimeMs("onViewAttachedToWindow", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$47");
                return;
            }
            this.f157258d = false;
            TimeLineObject timeLineObject = timeLineObject;
            if (timeLineObject == null) {
                SnsMethodCalculate.markEndTimeMs("onViewAttachedToWindow", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$47");
                return;
            }
            SnsInfo snsInfo = snsInfo;
            if (snsInfo == null) {
                SnsMethodCalculate.markEndTimeMs("onViewAttachedToWindow", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$47");
                return;
            }
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (snsCommentDetailUI.f157141r2 == null) {
                SnsMethodCalculate.markEndTimeMs("onViewAttachedToWindow", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$47");
                return;
            }
            SnsMethodCalculate.markStartTimeMs("access$5600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            snsCommentDetailUI.l7(snsInfo, timeLineObject);
            SnsMethodCalculate.markEndTimeMs("access$5600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsMethodCalculate.markStartTimeMs("access$5800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            sk skVar = snsCommentDetailUI.D;
            SnsMethodCalculate.markEndTimeMs("access$5800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            skVar.d(snsCommentDetailUI.f157141r2, timeLineObject, snsInfo.getLocalid(), SnsCommentDetailUI.b7(snsCommentDetailUI).f159807o, null, snsCommentDetailUI.hashCode(), SnsCommentDetailUI.c7(snsCommentDetailUI), -1, snsInfo.isSourceExist(32), false, com.tencent.mm.storage.w6.f183864j, linkedList, snsInfo.getSnsId(), snsInfo);
            PhotosContent photosContent = snsCommentDetailUI.f157141r2;
            int iC7 = SnsCommentDetailUI.c7(snsCommentDetailUI);
            SnsMethodCalculate.markStartTimeMs("access$5900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            snsCommentDetailUI.j7(snsInfo, photosContent, iC7);
            SnsMethodCalculate.markEndTimeMs("access$5900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            PhotosContent photosContent2 = snsCommentDetailUI.f157141r2;
            SnsMethodCalculate.markStartTimeMs("access$6000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            int iR7 = snsCommentDetailUI.r7(photosContent2);
            SnsMethodCalculate.markEndTimeMs("access$6000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            int iC72 = SnsCommentDetailUI.c7(snsCommentDetailUI);
            SnsMethodCalculate.markStartTimeMs("access$6100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            snsCommentDetailUI.D7(snsInfo, iR7, iC72);
            SnsMethodCalculate.markEndTimeMs("access$6100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsMethodCalculate.markEndTimeMs("onViewAttachedToWindow", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$47");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            SnsMethodCalculate.markStartTimeMs("onViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$47");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "onViewDetachedFromWindow infoHeader", null);
            this.f157258d = true;
            SnsMethodCalculate.markEndTimeMs("onViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$47");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$48 */
    /* loaded from: classes2.dex */
    class AnonymousClass48 extends s65.n0 {

        /* renamed from: a */
        public final /* synthetic */ um2 f157263a;

        /* renamed from: b */
        public final /* synthetic */ View f157264b;

        public AnonymousClass48(SnsCommentDetailUI snsCommentDetailUI, um2 um2Var, View view) {
            um2Var = um2Var;
            view = view;
        }

        @Override // s65.n0
        public void onViewExposed(View view, long j16, long j17, boolean z16) {
            SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$48");
            if (z16) {
                pp2.y9 y9Var = (pp2.y9) bv4.n0.c(pp2.y9.class);
                um2 um2Var = um2Var;
                ((wi2.o) y9Var).fa(ah0.v.Y(um2Var.getString(0)), um2Var.getString(8), 37, null, view.getContext(), false, null);
            }
            SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$48");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$49 */
    class AnonymousClass49 implements s00.u0 {

        /* renamed from: a */
        public final /* synthetic */ long f157265a;

        /* renamed from: b */
        public final /* synthetic */ s12 f157266b;

        /* renamed from: c */
        public final /* synthetic */ TimeLineObject f157267c;

        /* renamed from: d */
        public final /* synthetic */ TextView f157268d;

        /* renamed from: e */
        public final /* synthetic */ ImageView f157269e;

        /* renamed from: f */
        public final /* synthetic */ View f157270f;

        public AnonymousClass49(long j16, s12 s12Var, TimeLineObject timeLineObject, TextView textView, ImageView imageView, View view) {
            j = j16;
            s12Var = s12Var;
            timeLineObject = timeLineObject;
            textView = textView;
            imageView = imageView;
            view = view;
        }

        @Override // s00.u0
        public void onLiveStatusCallback(long j16, int i16, Object obj) {
            String str;
            String str2;
            boolean z16;
            String str3;
            String str4;
            int i17;
            int i18;
            s12 s12Var;
            s12 s12Var2;
            SnsMethodCalculate.markStartTimeMs("onLiveStatusCallback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$49");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            View viewFindViewById = SnsCommentDetailUI.W6(snsCommentDetailUI).findViewById(R.id.f4x);
            View viewFindViewById2 = SnsCommentDetailUI.W6(snsCommentDetailUI).findViewById(R.id.f7y);
            ImageView imageView = (ImageView) SnsCommentDetailUI.W6(snsCommentDetailUI).findViewById(R.id.n8n);
            if (j == j16) {
                s12 s12Var3 = s12Var;
                String string = !TextUtils.isEmpty(s12Var3.getString(5)) ? s12Var3.getString(5) : !TextUtils.isEmpty(s12Var3.getString(11)) ? s12Var3.getString(11) : "";
                jp1 jp1Var = obj instanceof a21 ? (jp1) ((a21) obj).getCustom(1) : null;
                boolean zZd = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Zd(jp1Var);
                TimeLineObject timeLineObject = timeLineObject;
                if (jp1Var == null) {
                    int integer = timeLineObject.ContentObj.f408758s.getInteger(22);
                    z16 = integer == 2 || integer == 8 || integer == 16;
                } else {
                    z16 = zZd;
                }
                boolean zIa = ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ia(timeLineObject.ContentObj.f408758s.getString(1), jp1Var);
                if (jp1Var == null) {
                    zIa = ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).ma(timeLineObject.ContentObj.f408758s);
                }
                boolean z17 = zIa;
                boolean zSa = ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).sa(jp1Var);
                boolean zJe = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Je(jp1Var, "commentDetail");
                if (jp1Var == null) {
                    zJe = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Je((jp1) timeLineObject.ContentObj.f408758s.getCustom(24), "commentDetail");
                }
                ImageView imageView2 = imageView;
                TextView textView = textView;
                int i19 = 1;
                if (i16 == 1 || ((!zJe && z17) || z16)) {
                    str3 = "onLiveStatusCallback";
                    str4 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$49";
                    i17 = 2;
                    r50 r50Var = timeLineObject.ContentObj;
                    if (r50Var != null && (s12Var = r50Var.f408758s) != null) {
                        s12Var.set(13, Integer.valueOf(i16));
                    }
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$49", "onLiveStatusCallback", "(JILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$49", "onLiveStatusCallback", "(JILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$49", "onLiveStatusCallback", "(JILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$49", "onLiveStatusCallback", "(JILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    i18 = 1;
                    if (s12Var3.getInteger(35) == 1) {
                        ((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).da(string, imageView2, oe2.o1.C);
                        if (textView != null) {
                            textView.setText(s12Var3.getString(36));
                            textView.setVisibility(0);
                        }
                    } else {
                        ((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).ga(string, imageView, oe2.o1.C);
                    }
                    ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).gf(viewFindViewById, false, z17 ? 4 : z16 ? 2 : 0, timeLineObject.ContentObj.f408758s);
                } else {
                    if (zSa || z17 || i16 == 2) {
                        r50 r50Var2 = timeLineObject.ContentObj;
                        if (r50Var2 != null && (s12Var2 = r50Var2.f408758s) != null) {
                            s12Var2.set(13, Integer.valueOf(i16));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        str3 = "onLiveStatusCallback";
                        str4 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$49";
                        i17 = 2;
                        ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$49", "onLiveStatusCallback", "(JILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$49", "onLiveStatusCallback", "(JILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(0);
                        Collections.reverse(arrayList4);
                        ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$49", "onLiveStatusCallback", "(JILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$49", "onLiveStatusCallback", "(JILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        imageView2.setVisibility(0);
                        View view = view;
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(8);
                        Collections.reverse(arrayList5);
                        ie0.a.d(view, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$49", "onLiveStatusCallback", "(JILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$49", "onLiveStatusCallback", "(JILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        if (textView != null) {
                            textView.setVisibility(8);
                        }
                        i19 = 1;
                        if (s12Var3.getInteger(35) == 1) {
                            ((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).da(string, imageView2, oe2.o1.C);
                            if (textView != null) {
                                textView.setText(s12Var3.getString(36));
                                textView.setVisibility(0);
                            }
                        } else {
                            ((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).ga(string, imageView, oe2.o1.C);
                        }
                        int i26 = zSa ? 3 : 0;
                        if (z17) {
                            ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).df(viewFindViewById2, false, 4, timeLineObject.ContentObj.f408758s);
                        } else {
                            ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).df(viewFindViewById2, true, i26, timeLineObject.ContentObj.f408758s);
                        }
                    } else {
                        str3 = "onLiveStatusCallback";
                        str4 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$49";
                        i17 = 2;
                    }
                    i18 = i19;
                }
                if (z17) {
                    String liveId = String.valueOf(j16);
                    ux1.i iVar = ux1.o.f376758a;
                    kotlin.jvm.internal.o.g(liveId, "liveId");
                    ux1.o.Q.remove(liveId);
                } else {
                    int i27 = i16 == i18 ? i18 : i17;
                    List listA = ux1.o.f376758a.a(String.valueOf(j16));
                    SnsMethodCalculate.markStartTimeMs("useSdkRouteReport", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    try {
                        Iterator it = ((ArrayList) listA).iterator();
                        while (it.hasNext()) {
                            Map map = (Map) it.next();
                            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ld(((Long) map.get("event_time")).longValue(), (String) map.get("event_id"), ux1.o.f376758a.h((Map) map.get("event_params"), i27), 26236, false);
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "err !!!" + e16.toString(), null);
                    }
                    SnsMethodCalculate.markEndTimeMs("useSdkRouteReport", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                }
                str = str3;
                str2 = str4;
            } else {
                str = "onLiveStatusCallback";
                str2 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$49";
            }
            SnsMethodCalculate.markEndTimeMs(str, str2);
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$5 */
    public class AnonymousClass5 extends IListener<GalleryPhotoInfoEvent> {
        public AnonymousClass5(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1036677180;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsInfo snsInfoN7;
            MaskImageWithLivePhotoTagView maskImageWithLivePhotoTagView;
            int i16;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$5");
            GalleryPhotoInfoEvent galleryPhotoInfoEvent = (GalleryPhotoInfoEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$5");
            if (galleryPhotoInfoEvent instanceof GalleryPhotoInfoEvent) {
                dl.he heVar = galleryPhotoInfoEvent.f51700g;
                int i17 = heVar.f213027b;
                int i18 = heVar.f213026a;
                int i19 = SnsCommentDetailUI.C2;
                SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                snsCommentDetailUI.getClass();
                SnsMethodCalculate.markStartTimeMs("getPhotoInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                if (i18 != -1 || (snsInfoN7 = snsCommentDetailUI.n7(false)) == null) {
                    SnsMethodCalculate.markEndTimeMs("getPhotoInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                } else {
                    TimeLineObject timeLine = snsInfoN7.getTimeLine();
                    if (snsInfoN7.isPhoto() && timeLine.ContentObj.f408750h.size() == 4 && i17 > 1 && (i16 = i17 + 1) < 9) {
                        i17 = i16;
                    }
                    PhotosContent photosContent = snsCommentDetailUI.f157141r2;
                    if (photosContent != null && (maskImageWithLivePhotoTagView = (MaskImageWithLivePhotoTagView) photosContent.findViewById(sk.f160590h[i17])) != null) {
                        MaskImageView imageView = maskImageWithLivePhotoTagView.getImageView();
                        int[] iArr = new int[2];
                        imageView.getLocationOnScreen(iArr);
                        int i26 = iArr[0];
                        dl.ie ieVar = galleryPhotoInfoEvent.f51701h;
                        ieVar.f213147a = i26;
                        ieVar.f213148b = iArr[1];
                        ieVar.f213149c = imageView.getWidth();
                        ieVar.f213150d = imageView.getHeight();
                    }
                    SnsMethodCalculate.markEndTimeMs("getPhotoInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$5");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$5");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$50 */
    class AnonymousClass50 implements tq1.a {

        /* renamed from: a */
        public final /* synthetic */ s12 f157273a;

        /* renamed from: b */
        public final /* synthetic */ TimeLineObject f157274b;

        public AnonymousClass50(SnsCommentDetailUI snsCommentDetailUI, s12 s12Var, TimeLineObject timeLineObject) {
            s12Var = s12Var;
            timeLineObject = timeLineObject;
        }

        @Override // tq1.a
        public Map b(String str) {
            SnsMethodCalculate.markStartTimeMs("getDynamicParams", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$50");
            HashMap map = new HashMap();
            map.put("behaviour_session_id", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya());
            ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).getClass();
            map.put("finder_context_id", fx1.b.c());
            ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).getClass();
            map.put("finder_tab_context_id", fx1.b.d());
            if (s12Var.getInteger(13) == 1) {
                map.put("live_enter_status", 1);
            } else {
                map.put("live_enter_status", 2);
            }
            map.put("share_username", timeLineObject.UserName);
            SnsMethodCalculate.markEndTimeMs("getDynamicParams", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$50");
            return map;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$51 */
    class AnonymousClass51 implements oq1.b {

        /* renamed from: a */
        public final /* synthetic */ s12 f157275a;

        /* renamed from: b */
        public final /* synthetic */ TimeLineObject f157276b;

        public AnonymousClass51(s12 s12Var, TimeLineObject timeLineObject) {
            s12Var = s12Var;
            timeLineObject = timeLineObject;
        }

        @Override // oq1.b
        public void a(long j16, String str, Map map) {
            TimeLineObject timeLineObject;
            r50 r50Var;
            s12 s12Var;
            boolean zMa;
            SnsMethodCalculate.markStartTimeMs("onEventOccur", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$51");
            int i16 = s12Var.getInteger(13) == 1 ? 1 : 2;
            ux1.i iVar = ux1.o.f376758a;
            if (!iVar.c(j16, str, map, i16) && (timeLineObject = timeLineObject) != null && (r50Var = timeLineObject.ContentObj) != null && (s12Var = r50Var.f408758s) != null) {
                jp1 jp1Var = (jp1) s12Var.getCustom(24);
                int i17 = SnsCommentDetailUI.C2;
                SnsMethodCalculate.markStartTimeMs("access$6200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsCommentDetailUI.this.getClass();
                SnsMethodCalculate.markStartTimeMs("isLiveReplay", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                if (jp1Var != null) {
                    zMa = ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ia(s12Var.getString(1), jp1Var);
                    SnsMethodCalculate.markEndTimeMs("isLiveReplay", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                } else {
                    zMa = ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).ma(s12Var);
                    SnsMethodCalculate.markEndTimeMs("isLiveReplay", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                }
                SnsMethodCalculate.markEndTimeMs("access$6200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                if (!zMa || !((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).pe(s12Var)) {
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ld(j16, str, iVar.h(map, i16), 26236, false);
                }
            }
            SnsMethodCalculate.markEndTimeMs("onEventOccur", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$51");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$52 */
    class AnonymousClass52 implements Runnable {
        public AnonymousClass52() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$52");
            SnsCommentDetailUI.N6(SnsCommentDetailUI.this).e();
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$52");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$53 */
    /* loaded from: classes.dex */
    class AnonymousClass53 implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ TimeLineObject f157279d;

        public AnonymousClass53(TimeLineObject timeLineObject) {
            timeLineObject = timeLineObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$53");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$53", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            Intent intent = new Intent();
            intent.putExtra("Contact_User", timeLineObject.publicUserName);
            intent.putExtra("Contact_Scene", 279);
            intent.putExtra("force_get_contact", true);
            intent.putExtra("key_use_new_contact_profile", true);
            oq4.l.j(SnsCommentDetailUI.this.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$53", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$53");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$54 */
    class AnonymousClass54 implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ TimeLineObject f157281d;

        public AnonymousClass54(TimeLineObject timeLineObject) {
            timeLineObject = timeLineObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str;
            String str2;
            String str3;
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$54");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$54", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            TimeLineObject timeLineObject = timeLineObject;
            long jE0 = pw3.x0.E0(timeLineObject.ContentObj.f408758s.getString(0));
            long jE02 = pw3.x0.E0(timeLineObject.ContentObj.f408758s.getString(2));
            if (jE0 == 0 || jE02 == 0) {
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$54", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$54");
                return;
            }
            if (com.tencent.mm.sdk.platformtools.x8.D0(((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(SnsCommentDetailUI.this.getContext()), timeLineObject.ContentObj.f408758s.getString(1))) {
                Intent intent = new Intent();
                intent.putExtra("KEY_PARAMS_SOURCE_TYPE", timeLineObject.ContentObj.f408758s.getInteger(15));
                str = "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$54";
                ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Ta(intent, SnsCommentDetailUI.this, jE02, Long.valueOf(jE0), timeLineObject.ContentObj.f408758s.getString(12), timeLineObject.ContentObj.f408758s.getString(4), "", "", "");
                str2 = "android/view/View$OnClickListener";
                str3 = "(Landroid/view/View;)V";
            } else {
                str = "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$54";
                String str4 = timeLineObject.UserName;
                if (str4 == null) {
                    str4 = "";
                }
                ux1.o.f376765h = str4;
                ux1.o.f376766i = timeLineObject.Id;
                ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
                ex1.a.f("temp_6");
                pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
                String string = timeLineObject.ContentObj.f408758s.getString(1);
                int i16 = timeLineObject.ContentObj.f408758s.getInteger(13) == 1 ? 1 : 2;
                ((qz.i) ((rz.n) bv4.n0.c(rz.n.class))).getClass();
                ux1.p pVar = ux1.q.f376784a;
                String strE = ay1.c.g().e();
                ((dz0.a8) i9Var).Ca(jE02, jE0, string, -1, -1, 7L, "temp_6", i16, kotlin.jvm.internal.o.b("999", strE) || kotlin.jvm.internal.o.b("101", strE) || kotlin.jvm.internal.o.b("102", strE) ? pVar.a(strE) : 0, ux1.o.f376765h, ux1.o.f376766i, System.currentTimeMillis(), 1, "", "");
                Intent intent2 = new Intent();
                intent2.putExtra("key_enter_live_param_visitor_enter_scene", 2);
                intent2.putExtra("key_enter_live_param_pull_more_type", 1);
                intent2.putExtra("key_enter_live_param_ecsource", timeLineObject.ContentObj.f408758s.getString(16) != null ? timeLineObject.ContentObj.f408758s.getString(16) : "");
                intent2.putExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_SOURCE", 4);
                ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).sb(intent2, SnsCommentDetailUI.this, jE02, Long.valueOf(jE0), timeLineObject.ContentObj.f408758s.getString(1), timeLineObject.ContentObj.f408758s.getString(12), timeLineObject.ContentObj.f408758s.getString(4), "", "", "", 4, "", 1, ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te(), SystemClock.elapsedRealtime(), null);
                str2 = "android/view/View$OnClickListener";
                str3 = "(Landroid/view/View;)V";
            }
            ie0.a.h(this, str, str2, "onClick", str3);
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$54");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$55 */
    class AnonymousClass55 implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ TimeLineObject f157283d;

        public AnonymousClass55(SnsCommentDetailUI snsCommentDetailUI, TimeLineObject timeLineObject) {
            timeLineObject = timeLineObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String string;
            FinderJumpInfo finderJumpInfoG;
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$55");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$55", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            if (!com.tencent.mm.sdk.platformtools.i9.MomentChannels.k(view.getContext(), null)) {
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$55", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$55");
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("report_scene", 3);
            intent.putExtra("key_enter_profile_type", 8);
            TimeLineObject timeLineObject = timeLineObject;
            r50 r50Var = timeLineObject.ContentObj;
            um2 um2Var = r50Var.f408754o;
            if (um2Var != null) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(um2Var.getString(1))) {
                    intent.putExtra("finder_username", "");
                    intent.putExtra("key_finder_object_Id", timeLineObject.ContentObj.f408754o.getString(0));
                    intent.putExtra("key_finder_object_nonce_id_key", timeLineObject.ContentObj.f408754o.getString(8));
                } else {
                    intent.putExtra("finder_username", timeLineObject.ContentObj.f408754o.getString(1));
                }
            } else if (r50Var.f408759t != null) {
                intent.putExtra("finder_username", "");
                intent.putExtra("key_finder_object_Id", timeLineObject.ContentObj.f408759t.getString(0));
                intent.putExtra("key_finder_object_nonce_id_key", timeLineObject.ContentObj.f408759t.getString(7));
            }
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (strYa == null) {
                strYa = "";
            }
            String str = timeLineObject.UserName;
            if (str == null) {
                str = "";
            }
            r50 r50Var2 = timeLineObject.ContentObj;
            um2 um2Var2 = r50Var2.f408754o;
            if (um2Var2 != null) {
                string = um2Var2.getString(0);
            } else {
                l94 l94Var = r50Var2.f408759t;
                string = l94Var != null ? l94Var.getString(0) : "";
            }
            String str2 = "" + strYa + "," + str + "," + string + "," + timeLineObject.Id;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "report20587, " + str2, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(20587, str2);
            intent.putExtra("key_finder_teen_mode_check", true);
            intent.putExtra("key_finder_teen_mode_scene", 3);
            intent.putExtra("key_finder_teen_mode_user_name", pw3.x0.A(timeLineObject.ContentObj.f408754o));
            intent.putExtra("key_finder_teen_mode_user_id", timeLineObject.ContentObj.f408754o.getString(1));
            String string2 = timeLineObject.ContentObj.f408754o.getString(12);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(timeLineObject.ContentObj.f408754o.getString(17))) {
                string2 = timeLineObject.ContentObj.f408754o.getString(17);
            }
            intent.putExtra("key_biz_username", string2);
            String string3 = timeLineObject.ContentObj.f408754o.getString(23);
            if (string3 != null) {
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
                finderJumpInfoG = j42.b0.g(string3);
            } else {
                finderJumpInfoG = null;
            }
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            Context context = view.getContext();
            ((dz0.w6) f5Var).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            if (!j42.b0.e(finderJumpInfoG, context, 0)) {
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, 32, intent);
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.a1.f11528a.t(view.getContext(), intent);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$55", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$55");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$56 */
    /* loaded from: classes.dex */
    class AnonymousClass56 implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ n20 f157284d;

        public AnonymousClass56(n20 n20Var) {
            n20Var = n20Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$56");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$56", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            Intent intent = new Intent();
            intent.putExtra("key_enter_profile_tab", 6);
            intent.putExtra("finder_username", n20Var.getFinderUsername());
            intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1.f11528a.t(SnsCommentDetailUI.this.getContext(), intent);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$56", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$56");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$57 */
    class AnonymousClass57 implements View.OnClickListener {

        /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$57$1 */
        public class AnonymousClass1 implements DialogInterface.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$57$1");
                AnonymousClass57 anonymousClass57 = AnonymousClass57.this;
                SnsCommentDetailUI.a7(SnsCommentDetailUI.this);
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                SnsInfo snsInfoN7 = snsCommentDetailUI.n7(false);
                if (snsInfoN7 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "try to del item fail can not get snsinfo by localid %s", SnsCommentDetailUI.a7(snsCommentDetailUI));
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$57$1");
                    return;
                }
                if (snsInfoN7.isAd()) {
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$57$1");
                    return;
                }
                if (snsInfoN7.field_snsId == 0) {
                    com.tencent.mm.plugin.sns.model.l4.ic().S0(snsInfoN7.localid);
                } else {
                    com.tencent.mm.plugin.sns.model.l4.Hb().c(snsInfoN7.field_snsId);
                    rg0.j1.i();
                    rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.q2(snsInfoN7.field_snsId, 1));
                    com.tencent.mm.plugin.sns.model.l4.ic().delete(snsInfoN7.field_snsId);
                    com.tencent.mm.plugin.sns.model.l4.Qb().x0(snsInfoN7.field_snsId);
                    com.tencent.mm.plugin.sns.storage.p1.a(snsInfoN7.field_snsId);
                }
                Intent intent = new Intent();
                intent.putExtra("sns_gallery_op_id", com.tencent.mm.plugin.sns.storage.r2.m(SnsCommentDetailUI.a7(snsCommentDetailUI)));
                snsCommentDetailUI.setResult(-1, intent);
                SnsMethodCalculate.markStartTimeMs("access$4000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                snsCommentDetailUI.getClass();
                SnsMethodCalculate.markEndTimeMs("access$4000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                TimeLineObject timeLine = snsInfoN7.getTimeLine();
                if (timeLine != null) {
                    wq4.d8 d8Var = timeLine.AppInfo;
                    String str = d8Var == null ? null : d8Var.f397209d;
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).ga(str)) {
                        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).da(str, false);
                        ReportDelGameMsgEvent reportDelGameMsgEvent = new ReportDelGameMsgEvent();
                        reportDelGameMsgEvent.f52031g.getClass();
                        reportDelGameMsgEvent.e();
                    }
                }
                SnsUserUINotifyEvent snsUserUINotifyEvent = new SnsUserUINotifyEvent();
                dl.ex exVar = snsUserUINotifyEvent.f52190g;
                exVar.f212753a = 3;
                exVar.f212754b = snsInfoN7.getSnsId();
                snsUserUINotifyEvent.e();
                snsCommentDetailUI.finish();
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$57$1");
            }
        }

        public AnonymousClass57() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$57");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$57", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            tw4.e1.n(SnsCommentDetailUI.this, R.string.jg7, R.string.yv, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.57.1
                public AnonymousClass1() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) {
                    SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$57$1");
                    AnonymousClass57 anonymousClass57 = AnonymousClass57.this;
                    SnsCommentDetailUI.a7(SnsCommentDetailUI.this);
                    SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                    SnsInfo snsInfoN7 = snsCommentDetailUI.n7(false);
                    if (snsInfoN7 == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "try to del item fail can not get snsinfo by localid %s", SnsCommentDetailUI.a7(snsCommentDetailUI));
                        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$57$1");
                        return;
                    }
                    if (snsInfoN7.isAd()) {
                        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$57$1");
                        return;
                    }
                    if (snsInfoN7.field_snsId == 0) {
                        com.tencent.mm.plugin.sns.model.l4.ic().S0(snsInfoN7.localid);
                    } else {
                        com.tencent.mm.plugin.sns.model.l4.Hb().c(snsInfoN7.field_snsId);
                        rg0.j1.i();
                        rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.q2(snsInfoN7.field_snsId, 1));
                        com.tencent.mm.plugin.sns.model.l4.ic().delete(snsInfoN7.field_snsId);
                        com.tencent.mm.plugin.sns.model.l4.Qb().x0(snsInfoN7.field_snsId);
                        com.tencent.mm.plugin.sns.storage.p1.a(snsInfoN7.field_snsId);
                    }
                    Intent intent = new Intent();
                    intent.putExtra("sns_gallery_op_id", com.tencent.mm.plugin.sns.storage.r2.m(SnsCommentDetailUI.a7(snsCommentDetailUI)));
                    snsCommentDetailUI.setResult(-1, intent);
                    SnsMethodCalculate.markStartTimeMs("access$4000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    snsCommentDetailUI.getClass();
                    SnsMethodCalculate.markEndTimeMs("access$4000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    TimeLineObject timeLine = snsInfoN7.getTimeLine();
                    if (timeLine != null) {
                        wq4.d8 d8Var = timeLine.AppInfo;
                        String str = d8Var == null ? null : d8Var.f397209d;
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).ga(str)) {
                            ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).da(str, false);
                            ReportDelGameMsgEvent reportDelGameMsgEvent = new ReportDelGameMsgEvent();
                            reportDelGameMsgEvent.f52031g.getClass();
                            reportDelGameMsgEvent.e();
                        }
                    }
                    SnsUserUINotifyEvent snsUserUINotifyEvent = new SnsUserUINotifyEvent();
                    dl.ex exVar = snsUserUINotifyEvent.f52190g;
                    exVar.f212753a = 3;
                    exVar.f212754b = snsInfoN7.getSnsId();
                    snsUserUINotifyEvent.e();
                    snsCommentDetailUI.finish();
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$57$1");
                }
            }, null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$57", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$57");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$58 */
    class AnonymousClass58 implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ SnsInfo f157288d;

        public AnonymousClass58(SnsInfo snsInfo) {
            snsInfo = snsInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            zx3.p pVar;
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$58");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$58", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            SnsInfo snsInfo = snsInfo;
            boolean zC = uw3.k.c(snsInfo.getLocalid());
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (!zC) {
                ww3.d.a(snsCommentDetailUI.getContext(), snsCommentDetailUI.f157141r2.g(0));
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$58", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$58");
                return;
            }
            SnsCommentDetailUI.M6(snsCommentDetailUI).setCommentInfo(null);
            SnsCommentDetailUI.M6(snsCommentDetailUI).setCommentFlag(0);
            snsInfo.getTimeLine();
            SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            String strP7 = snsCommentDetailUI.p7(snsInfo);
            SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            if (snsInfo.isFireworkCheerAd()) {
                zx3.c cVar = snsInfo.getAdXml().adSocialInfo;
                if (cVar != null && (pVar = cVar.f447926m) != null && !com.tencent.mm.sdk.platformtools.x8.K0(pVar.b())) {
                    strP7 = cVar.f447926m.b();
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "firework ad commentForClick: reset comment " + strP7, null);
            }
            SnsCommentDetailUI.M6(snsCommentDetailUI).setCommentHint(strP7);
            SnsCommentDetailUI.M6(snsCommentDetailUI).setCommentInfo(new mv5());
            SnsCommentDetailUI.M6(snsCommentDetailUI).setSnsInfo(snsInfo);
            SnsCommentDetailUI.M6(snsCommentDetailUI).setToSendTextColor(true);
            SnsCommentDetailUI.M6(snsCommentDetailUI).N(true);
            if (!snsInfo.isAd() || (snsInfo.getTimeLine().ContentObj.f408751i & 8) == 0) {
                SnsCommentDetailUI.M6(snsCommentDetailUI).K(false);
            } else {
                SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                boolean zX7 = snsCommentDetailUI.x7(snsInfo);
                SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                if (zX7) {
                    SnsCommentDetailUI.M6(snsCommentDetailUI).K(true);
                } else {
                    SnsCommentDetailUI.M6(snsCommentDetailUI).K(false);
                }
            }
            View viewS6 = SnsCommentDetailUI.S6(snsCommentDetailUI);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewS6, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$58", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewS6.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewS6, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$58", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsCommentDetailUI.T6(snsCommentDetailUI);
            com.tencent.mm.plugin.sns.model.q7.f154857a.b(snsInfo, 3);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$58", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$58");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$59 */
    class AnonymousClass59 implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ SnsInfo f157290d;

        public AnonymousClass59(SnsInfo snsInfo) {
            snsInfo = snsInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException, NoSuchAlgorithmException {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$59");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$59", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (SnsCommentDetailUI.N6(snsCommentDetailUI) != null) {
                SnsInfo snsInfo = snsInfo;
                if (snsInfo.getLikeFlag() == 0) {
                    SnsCommentDetailUI.N6(snsCommentDetailUI).c(snsInfo.field_snsId);
                }
            }
            SnsCommentDetailUI.Q6(snsCommentDetailUI, (LinearLayout) view);
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X().f57541s = 3L;
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$59", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$59");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$6 */
    public class AnonymousClass6 extends IListener<SnsAdListScrollEvent> {
        public AnonymousClass6(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 574649668;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$6");
            SnsAdListScrollEvent snsAdListScrollEvent = (SnsAdListScrollEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$6");
            if (snsAdListScrollEvent instanceof SnsAdListScrollEvent) {
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                if (SnsCommentDetailUI.d7(snsCommentDetailUI) != null) {
                    SnsCommentDetailUI.d7(snsCommentDetailUI).requestDisallowInterceptTouchEvent(!snsAdListScrollEvent.f52134g.f212341a);
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$6");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$6");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$60 */
    class AnonymousClass60 implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ SnsInfo f157293d;

        /* renamed from: e */
        public final /* synthetic */ TextView f157294e;

        /* renamed from: f */
        public final /* synthetic */ TextView f157295f;

        /* renamed from: g */
        public final /* synthetic */ WeImageView f157296g;

        /* renamed from: h */
        public final /* synthetic */ WeImageView f157297h;

        public AnonymousClass60(SnsInfo snsInfo, TextView textView, TextView textView2, WeImageView weImageView, WeImageView weImageView2) {
            snsInfo = snsInfo;
            textView = textView;
            textView = textView2;
            weImageView = weImageView;
            weImageView = weImageView2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$60");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$60", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            SnsCommentDetailUI.S6(snsCommentDetailUI).getVisibility();
            mt3.a1 a1VarN6 = SnsCommentDetailUI.N6(snsCommentDetailUI);
            SnsInfo snsInfo = snsInfo;
            bv3.t0.a(nu3.b.c(snsInfo, true, view, a1VarN6));
            TimeLineObject timeLine = snsInfo.getTimeLine();
            if (timeLine != null && timeLine.ContentObj.f408747e == 21 && !uw3.k.c(snsInfo.getLocalid())) {
                ww3.d.a(snsCommentDetailUI.getContext(), snsCommentDetailUI.f157141r2.g(0));
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$60", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$60");
                return;
            }
            if (SnsCommentDetailUI.S6(snsCommentDetailUI).getVisibility() == 0) {
                SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                snsCommentDetailUI.J7();
                SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            } else {
                View viewS6 = SnsCommentDetailUI.S6(snsCommentDetailUI);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewS6, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$60", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewS6.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewS6, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$60", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewS62 = SnsCommentDetailUI.S6(snsCommentDetailUI);
                SnsMethodCalculate.markStartTimeMs("access$6300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                ScaleAnimation scaleAnimation = snsCommentDetailUI.f157148u;
                SnsMethodCalculate.markEndTimeMs("access$6300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                viewS62.startAnimation(scaleAnimation);
                if (SnsCommentDetailUI.c7(snsCommentDetailUI) == 10) {
                    SnsCommentDetailUI.W6(snsCommentDetailUI).findViewById(R.id.oz).setBackgroundResource(R.drawable.cj2);
                }
                boolean zH = com.tencent.mm.plugin.sns.storage.r2.h(SnsCommentDetailUI.e7(snsCommentDetailUI));
                TextView textView = textView;
                TextView textView2 = textView;
                WeImageView weImageView = weImageView;
                if (zH) {
                    snsCommentDetailUI.f157154w.setEnabled(true);
                    weImageView.setImageResource(R.drawable.adv);
                    snsCommentDetailUI.f157157x.setEnabled(true);
                    textView2.setTextColor(snsCommentDetailUI.getResources().getColor(R.color.ab0));
                    textView.setTextColor(snsCommentDetailUI.getResources().getColor(R.color.ab0));
                    SnsInfo snsInfoA = com.tencent.mm.plugin.sns.storage.g1.a(SnsCommentDetailUI.e7(snsCommentDetailUI));
                    if (SnsCommentDetailUI.c7(snsCommentDetailUI) == 10) {
                        weImageView.setImageResource(R.drawable.alk);
                        weImageView.setImageResource(R.drawable.all);
                        textView2.setTextColor(snsCommentDetailUI.getResources().getColor(R.color.a67));
                        textView.setTextColor(snsCommentDetailUI.getResources().getColor(R.color.a67));
                    } else {
                        textView2.setTextColor(snsCommentDetailUI.getResources().getColor(R.color.ab0));
                        textView.setTextColor(snsCommentDetailUI.getResources().getColor(R.color.ab0));
                    }
                    if (snsInfoA == null || snsInfoA.getLikeFlag() != 0) {
                        if (snsCommentDetailUI.f157112e) {
                            weImageView.setImageResource(R.raw.icons_filled_like);
                            weImageView.setIconColor(view.getResources().getColor(R.color.ac));
                            weImageView.setPadding(0, 0, 0, 0);
                        }
                        textView2.setText(snsCommentDetailUI.getString(R.string.jam));
                    } else {
                        weImageView.setImageResource(R.raw.icons_outlined_like);
                        weImageView.setIconColor(view.getResources().getColor(R.color.an));
                        textView2.setText(snsCommentDetailUI.getString(R.string.jc8));
                    }
                } else {
                    snsCommentDetailUI.f157154w.setEnabled(false);
                    snsCommentDetailUI.f157157x.setEnabled(false);
                    textView2.setText(snsCommentDetailUI.getString(R.string.jc8));
                    textView2.setTextColor(snsCommentDetailUI.getResources().getColor(R.color.a5z));
                    textView.setTextColor(snsCommentDetailUI.getResources().getColor(R.color.a5z));
                    if (SnsCommentDetailUI.c7(snsCommentDetailUI) == 10) {
                        weImageView.setImageResource(R.raw.friendactivity_comment_likeicon_golden_normal);
                    } else {
                        weImageView.setImageResource(R.raw.icons_outlined_like);
                        weImageView.setIconColor(view.getResources().getColor(R.color.an));
                    }
                    SnsMethodCalculate.markStartTimeMs("access$6400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    boolean z16 = snsCommentDetailUI.Q1;
                    SnsMethodCalculate.markEndTimeMs("access$6400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    if (z16) {
                        Resources resources = snsCommentDetailUI.getResources();
                        SnsMethodCalculate.markStartTimeMs("getFeedCommentLikeIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
                        SnsMethodCalculate.markStartTimeMs("getFeedCommentLikeIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                        SnsMethodCalculate.markStartTimeMs("getFeedInValidCommentIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                        SnsMethodCalculate.markEndTimeMs("getFeedInValidCommentIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                        SnsMethodCalculate.markEndTimeMs("getFeedCommentLikeIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                        SnsMethodCalculate.markEndTimeMs("getFeedCommentLikeIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
                        int color = resources.getColor(R.color.pb);
                        weImageView.setIconColor(color);
                        textView2.setTextColor(color);
                    }
                }
            }
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$60", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$60");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$61 */
    /* loaded from: classes3.dex */
    class AnonymousClass61 implements Animation.AnimationListener {
        public AnonymousClass61() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$61");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (SnsCommentDetailUI.S6(snsCommentDetailUI) != null) {
                SnsCommentDetailUI.S6(snsCommentDetailUI).clearAnimation();
                View viewS6 = SnsCommentDetailUI.S6(snsCommentDetailUI);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewS6, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$61", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewS6.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewS6, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$61", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$61");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$61");
            SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$61");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$61");
            SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$61");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$62 */
    /* loaded from: classes3.dex */
    class AnonymousClass62 implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ WeImageView f157300a;

        /* renamed from: b */
        public final /* synthetic */ ScaleAnimation f157301b;

        public AnonymousClass62(SnsCommentDetailUI snsCommentDetailUI, WeImageView weImageView, ScaleAnimation scaleAnimation) {
            weImageView = weImageView;
            scaleAnimation = scaleAnimation;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$62");
            weImageView.startAnimation(scaleAnimation);
            SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$62");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$62");
            SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$62");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$62");
            SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$62");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$63 */
    class AnonymousClass63 implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ LinearLayout f157302a;

        /* renamed from: b */
        public final /* synthetic */ SnsInfo f157303b;

        public AnonymousClass63(LinearLayout linearLayout, SnsInfo snsInfo) {
            linearLayout = linearLayout;
            snsInfo = snsInfo;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$63");
            LinearLayout linearLayout = linearLayout;
            if (linearLayout != null) {
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                View viewS6 = SnsCommentDetailUI.S6(snsCommentDetailUI);
                SnsMethodCalculate.markStartTimeMs("access$6500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                snsCommentDetailUI.m7(viewS6);
                SnsMethodCalculate.markEndTimeMs("access$6500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                linearLayout.setPressed(false);
            }
            SnsInfo snsInfo = snsInfo;
            if (snsInfo != null && snsInfo.isAd()) {
                nr3.z2.f313937a.f(snsInfo);
            }
            SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$63");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$63");
            SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$63");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$63");
            SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$63");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$64 */
    /* loaded from: classes2.dex */
    class AnonymousClass64 implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f157305a;

        public AnonymousClass64(SnsCommentDetailUI snsCommentDetailUI, View view) {
            view = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$64");
            View view = view;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$64", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$64", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$64");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$64");
            SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$64");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$64");
            SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$64");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$65 */
    class AnonymousClass65 implements Animation.AnimationListener {
        public AnonymousClass65() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$65");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            View viewS6 = SnsCommentDetailUI.S6(snsCommentDetailUI);
            SnsMethodCalculate.markStartTimeMs("access$6500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            snsCommentDetailUI.m7(viewS6);
            SnsMethodCalculate.markEndTimeMs("access$6500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$65");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$65");
            SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$65");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$65");
            SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$65");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$66 */
    /* loaded from: classes3.dex */
    class AnonymousClass66 implements Runnable {
        public AnonymousClass66(SnsCommentDetailUI snsCommentDetailUI) {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$66");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "updateUnreadErrorNotify: ", null);
            jx3.n.f284546a.b();
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$66");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$67 */
    class AnonymousClass67 implements xv3.e {
        public AnonymousClass67() {
        }

        @Override // xv3.e
        public void a() {
            SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$67");
            int i16 = SnsCommentDetailUI.C2;
            SnsMethodCalculate.markStartTimeMs("access$7500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            snsCommentDetailUI.getClass();
            SnsMethodCalculate.markStartTimeMs("doOnShake", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            int i17 = 0;
            while (true) {
                try {
                    if (i17 >= sk.f160586d[2]) {
                        break;
                    }
                    MaskImageView imageView = ((MaskImageWithLivePhotoTagView) snsCommentDetailUI.f157141r2.findViewById(sk.f160590h[i17])).getImageView();
                    if (imageView != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "doOnShake, succ", null);
                        imageView.performClick();
                        break;
                    }
                    i17++;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "doOnShake, exp=" + e16, null);
                    pw3.p.c("doOnShake, photoAdItem", e16);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsCommentDetailUI", "doOnShake, failed", null);
            SnsMethodCalculate.markEndTimeMs("doOnShake", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsMethodCalculate.markEndTimeMs("access$7500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$67");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$7 */
    public class AnonymousClass7 extends IListener<SnsCommentUpdateEvent> {
        public AnonymousClass7(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1499688230;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$7");
            SnsCommentUpdateEvent snsCommentUpdateEvent = (SnsCommentUpdateEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$7");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            String strT0 = pw3.x0.t0(com.tencent.mm.plugin.sns.storage.r2.n(SnsCommentDetailUI.e7(snsCommentDetailUI)));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "commentUpdateListener >> idString: %s eventIdString: %s", strT0, snsCommentUpdateEvent.f52144g.f213448a);
            if (strT0.equals(snsCommentUpdateEvent.f52144g.f213448a)) {
                SnsCommentDetailUI.L6(snsCommentDetailUI).notifyDataSetChanged();
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$7");
            } else {
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$7");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$7");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$8 */
    /* loaded from: classes15.dex */
    public class AnonymousClass8 extends ij0.d {
        @Override // ij0.d, ij0.e
        public nj0.a d() {
            SnsMethodCalculate.markStartTimeMs("getHeadResourceTranscoder", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$8");
            nj0.e eVar = new nj0.e(true, 0.5f);
            eVar.f311842c = nj0.c.f311837e;
            nj0.a aVar = new nj0.a(eVar);
            SnsMethodCalculate.markEndTimeMs("getHeadResourceTranscoder", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$8");
            return aVar;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$9 */
    public class AnonymousClass9 implements Runnable {

        /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$9$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ int f157310d;

            /* renamed from: e */
            public final /* synthetic */ boolean f157311e;

            public AnonymousClass1(int i16, boolean z16) {
                i = i16;
                z = z16;
            }

            @Override // java.lang.Runnable
            public void run() {
                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$9$1");
                AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                int i16 = SnsCommentDetailUI.C2;
                SnsMethodCalculate.markStartTimeMs("access$1102", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                snsCommentDetailUI.B = true;
                SnsMethodCalculate.markEndTimeMs("access$1102", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsCommentDetailUI snsCommentDetailUI2 = SnsCommentDetailUI.this;
                ListView listViewD7 = SnsCommentDetailUI.d7(snsCommentDetailUI2);
                int i17 = i;
                listViewD7.setSelectionFromTop(i17, 0);
                boolean z16 = z;
                if (z16) {
                    SnsCommentDetailUI.M6(snsCommentDetailUI2).requestFocus();
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "scrollToCommentBottomTask: jump pos:%d, editTextHasFocus:%b", Integer.valueOf(i17), Boolean.valueOf(z16));
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$9$1");
            }
        }

        public AnonymousClass9() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int count;
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$9");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (SnsCommentDetailUI.d7(snsCommentDetailUI) != null && SnsCommentDetailUI.L6(snsCommentDetailUI) != null && (count = (SnsCommentDetailUI.L6(snsCommentDetailUI).getCount() - 1) + SnsCommentDetailUI.d7(snsCommentDetailUI).getHeaderViewsCount()) >= 0) {
                boolean zHasFocus = SnsCommentDetailUI.M6(snsCommentDetailUI).hasFocus();
                if (zHasFocus) {
                    SnsCommentDetailUI.d7(snsCommentDetailUI).requestFocus();
                }
                SnsCommentDetailUI.d7(snsCommentDetailUI).postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.9.1

                    /* renamed from: d */
                    public final /* synthetic */ int f157310d;

                    /* renamed from: e */
                    public final /* synthetic */ boolean f157311e;

                    public AnonymousClass1(int count2, boolean zHasFocus2) {
                        i = count2;
                        z = zHasFocus2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$9$1");
                        AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                        SnsCommentDetailUI snsCommentDetailUI2 = SnsCommentDetailUI.this;
                        int i16 = SnsCommentDetailUI.C2;
                        SnsMethodCalculate.markStartTimeMs("access$1102", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        snsCommentDetailUI2.B = true;
                        SnsMethodCalculate.markEndTimeMs("access$1102", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        SnsCommentDetailUI snsCommentDetailUI22 = SnsCommentDetailUI.this;
                        ListView listViewD7 = SnsCommentDetailUI.d7(snsCommentDetailUI22);
                        int i17 = i;
                        listViewD7.setSelectionFromTop(i17, 0);
                        boolean z16 = z;
                        if (z16) {
                            SnsCommentDetailUI.M6(snsCommentDetailUI22).requestFocus();
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "scrollToCommentBottomTask: jump pos:%d, editTextHasFocus:%b", Integer.valueOf(i17), Boolean.valueOf(z16));
                        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$9$1");
                    }
                }, 0L);
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$9");
        }
    }

    public class AppClickSpan extends com.tencent.mm.pluginsdk.ui.span.b1 {
        public AppClickSpan() {
        }

        @Override // com.tencent.mm.pluginsdk.ui.span.b1, com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
        public void onClick(View view) {
            SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$AppClickSpan");
            int i16 = SnsCommentDetailUI.C2;
            SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            rw rwVar = SnsCommentDetailUI.this.U;
            SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            rwVar.f160498k.onClick(view);
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$AppClickSpan");
        }

        @Override // com.tencent.mm.pluginsdk.ui.span.b1, com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) throws Resources.NotFoundException {
            SnsMethodCalculate.markStartTimeMs("updateDrawState", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$AppClickSpan");
            int color = SnsCommentDetailUI.this.getResources().getColor(R.color.a61);
            if (getPress()) {
                textPaint.bgColor = color;
            } else {
                textPaint.bgColor = 0;
            }
            SnsMethodCalculate.markEndTimeMs("updateDrawState", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$AppClickSpan");
        }
    }

    public class CommentListAdapter extends BaseAdapter {

        /* renamed from: d */
        public LinkedList f157314d;

        /* renamed from: e */
        public LinkedList f157315e;

        /* renamed from: f */
        public final Activity f157316f;

        public class ViewHolder {

            /* renamed from: a */
            public ImageView f157318a;

            /* renamed from: b */
            public TextView f157319b;

            /* renamed from: c */
            public TextView f157320c;

            /* renamed from: d */
            public TextView f157321d;

            /* renamed from: e */
            public FrameLayout f157322e;

            /* renamed from: f */
            public SnsTranslateResultView f157323f;

            /* renamed from: g */
            public Object f157324g;

            /* renamed from: h */
            public mv5 f157325h;

            /* renamed from: i */
            public String f157326i;

            public ViewHolder(CommentListAdapter commentListAdapter) {
            }
        }

        public CommentListAdapter(LinkedList linkedList, LinkedList linkedList2, Activity activity, String str) {
            this.f157314d = linkedList;
            this.f157315e = linkedList2;
            this.f157316f = activity;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$CommentListAdapter");
            if (this.f157315e.size() > 0) {
                LinkedList linkedList = this.f157314d;
                int size = (linkedList != null ? linkedList.size() : 0) + 1;
                SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$CommentListAdapter");
                return size;
            }
            LinkedList linkedList2 = this.f157314d;
            int size2 = linkedList2 != null ? linkedList2.size() : 0;
            SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$CommentListAdapter");
            return size2;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i16) {
            SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$CommentListAdapter");
            SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$CommentListAdapter");
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i16) {
            SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$CommentListAdapter");
            SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$CommentListAdapter");
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
            int i17;
            View view2;
            ViewHolder viewHolder;
            String strC;
            View view3;
            String str;
            String str2;
            String str3;
            int length;
            int length2;
            String str4;
            CharSequence charSequence;
            int i18;
            mv5 mv5Var;
            String str5;
            int i19;
            SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$CommentListAdapter");
            int size = this.f157315e.size();
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            if (size <= 0) {
                i17 = i16;
            } else {
                if (i16 == 0) {
                    int i26 = SnsCommentDetailUI.C2;
                    SnsMethodCalculate.markStartTimeMs("access$6600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    LinearLayout linearLayout = snsCommentDetailUI.f157132p;
                    SnsMethodCalculate.markEndTimeMs("access$6600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$CommentListAdapter");
                    return linearLayout;
                }
                i17 = i16 - 1;
            }
            mv5 mv5Var2 = (mv5) this.f157314d.get(i17);
            tw3.m.d(mv5Var2.f405208h);
            String str6 = mv5Var2.f405208h;
            if (str6 == null) {
                str6 = "";
            }
            mv5Var2.f405208h = str6;
            Activity activity = this.f157316f;
            if (view == null || !(view.getTag() instanceof ViewHolder)) {
                View viewInflate = com.tencent.mm.ui.ad.b(activity).inflate(R.layout.cr4, (ViewGroup) null);
                int i27 = SnsCommentDetailUI.C2;
                SnsMethodCalculate.markStartTimeMs("access$6700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                View.OnTouchListener onTouchListener = snsCommentDetailUI.f157107J;
                SnsMethodCalculate.markEndTimeMs("access$6700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                viewInflate.setOnTouchListener(onTouchListener);
                ViewHolder viewHolder2 = new ViewHolder(this);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.oy);
                viewHolder2.f157318a = imageView;
                imageView.setContentDescription(String.format(snsCommentDetailUI.getString(R.string.j1u), mv5Var2.f405205e));
                ImageView imageView2 = viewHolder2.f157318a;
                SnsMethodCalculate.markStartTimeMs("access$6800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                View.OnClickListener onClickListener = snsCommentDetailUI.f157113e2;
                SnsMethodCalculate.markEndTimeMs("access$6800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                imageView2.setOnClickListener(onClickListener);
                TextView textView = (TextView) viewInflate.findViewById(R.id.p_);
                viewHolder2.f157319b = textView;
                textView.setOnTouchListener(new p5());
                viewHolder2.f157320c = (TextView) viewInflate.findViewById(R.id.pc);
                viewHolder2.f157321d = (TextView) viewInflate.findViewById(R.id.p2);
                viewHolder2.f157322e = (FrameLayout) viewInflate.findViewById(R.id.p1);
                viewHolder2.f157321d.setOnTouchListener(new p5());
                SnsTranslateResultView snsTranslateResultView = (SnsTranslateResultView) viewInflate.findViewById(R.id.nc8);
                viewHolder2.f157323f = snsTranslateResultView;
                snsTranslateResultView.setVisibility(8);
                if (SnsCommentDetailUI.c7(snsCommentDetailUI) == 10) {
                    viewInflate.findViewById(R.id.c8b).setBackgroundResource(R.drawable.c62);
                }
                view2 = viewInflate;
                viewHolder = viewHolder2;
            } else {
                view2 = view;
                viewHolder = (ViewHolder) view.getTag();
            }
            viewHolder.f157325h = mv5Var2;
            String str7 = mv5Var2.f405204d;
            viewHolder.f157326i = str7;
            ((SnsAvatarImageView) viewHolder.f157318a).s(str7, 3);
            ((SnsAvatarImageView) viewHolder.f157318a).setWeakContext(activity);
            int i28 = SnsCommentDetailUI.c7(snsCommentDetailUI) != 10 ? 2 : 3;
            SnsCommentDetailUI.c7(snsCommentDetailUI);
            rg0.j1.i();
            com.tencent.mm.storage.d3 d3VarQ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().q(viewHolder.f157326i);
            if (i17 == 0 && this.f157315e.isEmpty()) {
                if (SnsCommentDetailUI.c7(snsCommentDetailUI) == 10) {
                    view2.setBackgroundResource(R.drawable.c63);
                } else {
                    view2.setBackgroundResource(R.drawable.adw);
                }
            } else if (SnsCommentDetailUI.c7(snsCommentDetailUI) == 10) {
                view2.setBackgroundResource(R.drawable.b1p);
            } else {
                view2.setBackgroundResource(R.drawable.b1o);
            }
            SnsMethodCalculate.markStartTimeMs("access$6400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            boolean z16 = snsCommentDetailUI.Q1;
            SnsMethodCalculate.markEndTimeMs("access$6400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            if (z16) {
                if (i17 == this.f157314d.size() - 1) {
                    view2.setBackgroundResource(R.drawable.csl);
                } else {
                    view2.setBackgroundResource(R.drawable.csm);
                }
            }
            WeImageView weImageView = (WeImageView) view2.findViewById(R.id.n7c);
            if (i17 == 0) {
                weImageView.setVisibility(0);
                View viewFindViewById = view2.findViewById(R.id.n7d);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$CommentListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$CommentListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                SnsMethodCalculate.markStartTimeMs("access$6400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                boolean z17 = snsCommentDetailUI.Q1;
                SnsMethodCalculate.markEndTimeMs("access$6400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsMethodCalculate.markStartTimeMs("getCommentIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
                SnsMethodCalculate.markStartTimeMs("getCommentIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                if (z17) {
                    kx3.g.t();
                    SnsMethodCalculate.markEndTimeMs("getCommentIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                    i19 = R.color.af9;
                } else {
                    SnsMethodCalculate.markStartTimeMs("getNormalLinkColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                    SnsMethodCalculate.markEndTimeMs("getNormalLinkColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                    SnsMethodCalculate.markEndTimeMs("getCommentIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                    i19 = R.color.Link_100;
                }
                SnsMethodCalculate.markEndTimeMs("getCommentIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
                weImageView.setIconColor(is4.a.d(snsCommentDetailUI.getContext(), i19));
                if (SnsCommentDetailUI.c7(snsCommentDetailUI) == 10) {
                    ((ImageView) view2.findViewById(R.id.n7c)).setImageResource(R.raw.friendactivity_writeicon_golden);
                }
            } else {
                weImageView.setVisibility(4);
                View viewFindViewById2 = view2.findViewById(R.id.n7d);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$CommentListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$CommentListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            SnsInfo snsInfoA = com.tencent.mm.plugin.sns.storage.g1.a(SnsCommentDetailUI.e7(snsCommentDetailUI));
            viewHolder.f157318a.setTag(mv5Var2.f405204d);
            if (!com.tencent.mm.plugin.sns.ui.widget.q2.l(viewHolder.f157318a, snsInfoA, mv5Var2.f405204d)) {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).da(viewHolder.f157318a, mv5Var2.f405204d, fz3.d.f234378a.i());
            }
            if (d3VarQ != null) {
                strC = d3VarQ.l2();
            } else {
                strC = mv5Var2.f405205e;
                if (strC == null) {
                    strC = mv5Var2.f405204d;
                }
            }
            viewHolder.f157318a.setTag(R.id.n23, Boolean.FALSE);
            if (com.tencent.mm.plugin.sns.ui.widget.q2.i(snsInfoA, mv5Var2.f405204d)) {
                strC = com.tencent.mm.plugin.sns.ui.widget.q2.c(snsInfoA.getAdXml(), strC);
                viewHolder.f157318a.setTag(R.id.n23, Boolean.TRUE);
            }
            if (snsInfoA != null) {
                String str8 = snsInfoA.field_userName;
                viewHolder.f157321d.setText(mv5Var2.f405208h + " ");
                SnsMethodCalculate.markStartTimeMs("access$6900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                q1 q1Var = snsCommentDetailUI.P;
                SnsMethodCalculate.markEndTimeMs("access$6900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                int i29 = i28;
                int i36 = snsInfoA.field_type;
                String userName = snsInfoA.getUserName();
                SnsMethodCalculate.markStartTimeMs("access$7000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                boolean z18 = snsCommentDetailUI.f157163y1;
                SnsMethodCalculate.markEndTimeMs("access$7000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsMethodCalculate.markStartTimeMs("access$7100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                boolean z19 = snsCommentDetailUI.f157166z1;
                SnsMethodCalculate.markEndTimeMs("access$7100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                ViewHolder viewHolder3 = viewHolder;
                View view4 = view2;
                int i37 = i17;
                CharSequence charSequenceE = com.tencent.mm.plugin.sns.ui.widget.q2.e(snsCommentDetailUI, mv5Var2, q1Var, i36, userName, 2, z18, z19, snsInfoA);
                if (d3VarQ != null && com.tencent.mm.storage.d3.d4(d3VarQ.h1()) && "3552365301".equals(d3VarQ.V0())) {
                    length = strC.length();
                    str3 = strC + " @" + ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(d3VarQ.V0(), d3VarQ.O0());
                    length2 = str3.length();
                } else {
                    str3 = strC;
                    length = 0;
                    length2 = 0;
                }
                viewHolder3.f157319b.setText(str3, TextView.BufferType.SPANNABLE);
                ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ta(viewHolder3.f157319b, i29);
                com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(viewHolder3.f157319b.getText());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "test %s,%s", mv5Var2.f405204d, strC);
                if (com.tencent.mm.plugin.sns.ui.widget.q2.i(snsInfoA, mv5Var2.f405204d)) {
                    pw3.g gVar = new pw3.g(snsInfoA.isAd(), mv5Var2.f405204d, snsInfoA.getLocalid(), 2, com.tencent.mm.plugin.sns.ui.widget.q2.g(mv5Var2.f405217t, 32) ? 27 : 2);
                    charSequence = charSequenceE;
                    SnsMethodCalculate.markStartTimeMs("access$6900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    str4 = "";
                    q1 q1Var2 = snsCommentDetailUI.P;
                    SnsMethodCalculate.markEndTimeMs("access$6900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    d0Var.b(new com.tencent.mm.pluginsdk.ui.span.b1(activity, gVar, q1Var2, i29), 0, strC.length() + 0, 33);
                } else {
                    str4 = "";
                    charSequence = charSequenceE;
                    String str9 = mv5Var2.f405204d;
                    SnsMethodCalculate.markStartTimeMs("access$6900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    q1 q1Var3 = snsCommentDetailUI.P;
                    SnsMethodCalculate.markEndTimeMs("access$6900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    d0Var.b(new com.tencent.mm.pluginsdk.ui.span.b1(activity, str9, q1Var3, i29), 0, strC.length() + 0, 33);
                }
                if (length >= 0 && length2 > length) {
                    d0Var.b(((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Ka(snsCommentDetailUI, d3VarQ.V0(), com.tencent.mm.ui.lk.a(snsCommentDetailUI.getContext(), 12), R.color.Orange_100), length, length2, 33);
                }
                pw3.d1.a(snsInfoA, d0Var);
                viewHolder3.f157319b.setText(d0Var, TextView.BufferType.SPANNABLE);
                long createTime = mv5Var2.f405209i;
                if (com.tencent.mm.plugin.sns.ui.widget.q2.g(mv5Var2.f405217t, 32)) {
                    createTime = snsInfoA.getCreateTime();
                }
                viewHolder3.f157320c.setText(str4 + ws.c(activity, createTime * 1000));
                if (com.tencent.mm.sdk.platformtools.x8.J0(charSequence)) {
                    i18 = 8;
                    viewHolder3.f157321d.setVisibility(8);
                } else {
                    i18 = 8;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
                    if (!com.tencent.mm.plugin.sns.ui.widget.n2.d(mv5Var2) && !com.tencent.mm.plugin.sns.ui.widget.n2.b(mv5Var2)) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    pw3.d1.a(snsInfoA, spannableStringBuilder);
                    viewHolder3.f157321d.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
                    viewHolder3.f157321d.setVisibility(0);
                    hx3.b.f265595a.b(viewHolder3.f157321d, viewHolder3.f157325h);
                }
                SnsMethodCalculate.markStartTimeMs("access$7200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                o55.r rVar = snsCommentDetailUI.T;
                SnsMethodCalculate.markEndTimeMs("access$7200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                view3 = view4;
                rVar.j(view3, SnsCommentDetailUI.b7(snsCommentDetailUI).f159816x, SnsCommentDetailUI.b7(snsCommentDetailUI).f159803k);
                SnsMethodCalculate.markStartTimeMs("access$7200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                o55.r rVar2 = snsCommentDetailUI.T;
                SnsMethodCalculate.markEndTimeMs("access$7200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                rVar2.j(viewHolder3.f157322e, SnsCommentDetailUI.b7(snsCommentDetailUI).f159816x, SnsCommentDetailUI.b7(snsCommentDetailUI).f159803k);
                int i38 = mv5Var2.f405210m;
                String strE = com.tencent.mm.plugin.sns.model.s6.e(SnsCommentDetailUI.e7(snsCommentDetailUI), String.valueOf(i38 != 0 ? i38 : mv5Var2.f405215r));
                if (com.tencent.mm.plugin.sns.model.s6.h(strE, 4) && viewHolder3.f157323f != null) {
                    com.tencent.mm.plugin.sns.model.r6 r6VarF = com.tencent.mm.plugin.sns.model.s6.f(strE);
                    if (r6VarF != null) {
                        viewHolder3.f157323f.setVisibility(0);
                        if (!r6VarF.f154889d) {
                            viewHolder3.f157323f.j(2);
                        } else if (r6VarF.f154890e) {
                            viewHolder3.f157323f.setVisibility(i18);
                        } else {
                            viewHolder3.f157323f.d(r6VarF, 2, r6VarF.f154887b, r6VarF.f154888c, r6VarF.f154893h);
                        }
                    } else {
                        viewHolder3.f157323f.setVisibility(i18);
                    }
                }
                view3.setClickable(true);
                SnsMethodCalculate.markStartTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsMethodCalculate.markEndTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsCommentDetailUI.e7(snsCommentDetailUI);
                SnsMethodCalculate.markStartTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                String str10 = snsCommentDetailUI.I;
                SnsMethodCalculate.markEndTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                if (str10.equals(mv5Var2.f405204d)) {
                    viewHolder3.f157324g = mv5Var2;
                } else {
                    viewHolder3.f157324g = new Object[]{Integer.valueOf(i37), mv5Var2, mv5Var2.f405204d, strC};
                }
                String strA7 = SnsCommentDetailUI.a7(snsCommentDetailUI);
                String strE7 = SnsCommentDetailUI.e7(snsCommentDetailUI);
                String str11 = mv5Var2.f405204d;
                String str12 = mv5Var2.f405208h;
                TextView textView2 = viewHolder3.f157321d;
                if (snsInfoA.getTimeLine() != null) {
                    str5 = snsInfoA.getTimeLine().Id;
                    mv5Var = mv5Var2;
                } else {
                    mv5Var = mv5Var2;
                    str5 = null;
                }
                u1 u1Var = new u1(strA7, strE7, mv5Var, str11, str12, textView2, 2, str8, str5);
                u1Var.f160680f = viewHolder3;
                view3.setTag(u1Var);
                viewHolder3.f157321d.setTag(u1Var);
                SnsMethodCalculate.markStartTimeMs("access$7300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                View.OnClickListener onClickListener2 = snsCommentDetailUI.f157117g2;
                SnsMethodCalculate.markEndTimeMs("access$7300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                view3.setOnClickListener(onClickListener2);
                com.tencent.mm.pluginsdk.ui.span.w0 w0Var = new com.tencent.mm.pluginsdk.ui.span.w0(snsCommentDetailUI);
                if (com.tencent.mm.plugin.sns.ui.widget.q2.i(snsInfoA, mv5Var.f405204d)) {
                    SnsMethodCalculate.markStartTimeMs("access$7400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    com.tencent.mm.pluginsdk.ui.span.a aVar = snsCommentDetailUI.f157167z2;
                    SnsMethodCalculate.markEndTimeMs("access$7400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    w0Var.f180835n = aVar;
                    w0Var.f180836o = 0;
                    w0Var.f180837p = 31;
                }
                viewHolder3.f157321d.setOnTouchListener(w0Var);
                viewHolder3.f157322e.setTag(u1Var);
                FrameLayout frameLayout = viewHolder3.f157322e;
                SnsMethodCalculate.markStartTimeMs("access$7300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsMethodCalculate.markEndTimeMs("access$7300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                frameLayout.setOnClickListener(onClickListener2);
                if (!snsInfoA.isAd() && mv5Var.f405216s > 0) {
                    d0Var.b(new ForegroundColorSpan(snsCommentDetailUI.getContext().getResources().getColor(R.color.BW_50)), 0, d0Var.length(), 33);
                    viewHolder3.f157319b.setText(d0Var);
                    TextView textView3 = viewHolder3.f157321d;
                    AppCompatActivity context = snsCommentDetailUI.getContext();
                    SnsMethodCalculate.markStartTimeMs("getDeletedCommentNoUsernameSpan", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
                    String string = context.getResources().getString(R.string.j9p);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string);
                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.BW_50)), 0, string.length(), 0);
                    spannableStringBuilder2.setSpan(new BackgroundColorSpan(context.getResources().getColor(R.color.BW_90)), 0, string.length(), 0);
                    SnsMethodCalculate.markEndTimeMs("getDeletedCommentNoUsernameSpan", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
                    textView3.setText(spannableStringBuilder2);
                    viewHolder3.f157321d.setOnTouchListener(null);
                    viewHolder3.f157322e.setOnLongClickListener(null);
                    viewHolder3.f157322e.setOnClickListener(null);
                    view3.setOnClickListener(null);
                    view3.setOnLongClickListener(null);
                }
                str2 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$CommentListAdapter";
                str = "getView";
            } else {
                view3 = view2;
                str = "getView";
                str2 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$CommentListAdapter";
            }
            SnsMethodCalculate.markEndTimeMs(str, str2);
            return view3;
        }
    }

    /* loaded from: classes.dex */
    public static class DownloadCallback implements bv3.l {

        /* renamed from: a */
        public final WeakReference f157327a;

        /* renamed from: b */
        public final int f157328b;

        /* renamed from: c */
        public final int f157329c;

        /* renamed from: d */
        public final int f157330d;

        /* renamed from: e */
        public final String f157331e;

        public DownloadCallback(ImageView imageView, String str) {
            this.f157327a = new WeakReference(imageView);
            Context context = imageView.getContext();
            this.f157328b = is4.a.b(context, 16);
            this.f157329c = com.tencent.mm.sdk.platformtools.j.d(context, 32.0f);
            this.f157330d = com.tencent.mm.sdk.platformtools.j.d(context, 6.0f);
            this.f157331e = str;
        }

        @Override // bv3.l
        public void a(Bitmap bitmap, boolean z16) {
            WeakReference weakReference;
            int i16 = this.f157329c;
            int i17 = this.f157328b;
            SnsMethodCalculate.markStartTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$DownloadCallback");
            try {
                weakReference = this.f157327a;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "onDownloadResult, exp=" + th6.toString(), null);
            }
            if (weakReference == null) {
                SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$DownloadCallback");
                return;
            }
            ImageView imageView = (ImageView) weakReference.get();
            if (imageView == null) {
                SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$DownloadCallback");
                return;
            }
            Object tag = imageView.getTag(R.id.n5q);
            boolean z17 = tag instanceof String;
            String str = this.f157331e;
            if (z17) {
                String str2 = (String) tag;
                if (!str2.equals(str)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "download img but url is not equals! ".concat(str2), null);
                    SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$DownloadCallback");
                    return;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "download img url = " + str, null);
            if (z16 && bitmap != null) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources(), bitmap);
                bitmapDrawable.setBounds(0, 0, i17, i17);
                imageView.setImageDrawable(bitmapDrawable);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i16, i16);
                layoutParams.topMargin = this.f157330d;
                int i18 = (i16 - i17) / 2;
                imageView.setPadding(i18, i18, i18, i18);
                layoutParams.gravity = 49;
                imageView.setLayoutParams(layoutParams);
            }
            SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$DownloadCallback");
        }
    }

    public class ScrollUp implements Runnable {

        /* renamed from: d */
        public int f157332d = -1;

        /* renamed from: e */
        public int f157333e = 10;

        /* renamed from: f */
        public int f157334f = 0;

        /* renamed from: g */
        public int f157335g = -1;

        /* renamed from: h */
        public int f157336h;

        public ScrollUp() {
        }

        public void a(int i16) {
            SnsMethodCalculate.markStartTimeMs("setScrollPosition", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$ScrollUp");
            this.f157335g = i16;
            SnsMethodCalculate.markEndTimeMs("setScrollPosition", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$ScrollUp");
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$ScrollUp");
            this.f157333e = 10;
            int i16 = SnsCommentDetailUI.C2;
            SnsMethodCalculate.markStartTimeMs("access$1102", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
            snsCommentDetailUI.B = true;
            SnsMethodCalculate.markEndTimeMs("access$1102", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            int top = SnsCommentDetailUI.M6(snsCommentDetailUI).getTop();
            this.f157332d = top;
            int i17 = top - this.f157336h;
            Integer numValueOf = Integer.valueOf(SnsCommentDetailUI.d7(snsCommentDetailUI).getBottom());
            SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            int i18 = snsCommentDetailUI.A;
            SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "list.bottom: %d, listOriginalBottom: %d, footerTop: %d, commentFooter.getTop: %d, topSelection: %d", numValueOf, Integer.valueOf(i18), Integer.valueOf(this.f157332d), Integer.valueOf(SnsCommentDetailUI.M6(snsCommentDetailUI).getTop()), Integer.valueOf(i17));
            if (i17 == this.f157334f) {
                SnsCommentDetailUI.d7(snsCommentDetailUI).setSelectionFromTop(SnsCommentDetailUI.d7(snsCommentDetailUI).getHeaderViewsCount() + this.f157335g, i17);
                this.f157333e = 0;
                this.f157334f = 0;
            } else {
                int i19 = this.f157333e;
                this.f157333e = i19 - 1;
                if (i19 > 0) {
                    new com.tencent.mm.sdk.platformtools.q3().postDelayed(this, 100L);
                    this.f157334f = i17;
                } else {
                    this.f157334f = 0;
                    this.f157333e = 0;
                }
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$ScrollUp");
        }
    }

    static {
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417280a = true;
        fVar.a();
        new ij0.d() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.8
            @Override // ij0.d, ij0.e
            public nj0.a d() {
                SnsMethodCalculate.markStartTimeMs("getHeadResourceTranscoder", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$8");
                nj0.e eVar = new nj0.e(true, 0.5f);
                eVar.f311842c = nj0.c.f311837e;
                nj0.a aVar = new nj0.a(eVar);
                SnsMethodCalculate.markEndTimeMs("getHeadResourceTranscoder", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$8");
                return aVar;
            }
        };
        wu0.f fVar2 = new wu0.f();
        fVar2.f417281b = true;
        fVar2.f417280a = true;
        fVar2.a();
    }

    public SnsCommentDetailUI() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f157107J = new com.tencent.mm.sdk.platformtools.s8();
        this.K = null;
        this.Q = "";
        this.R = false;
        this.S = 0L;
        this.X = 210;
        this.f157137q1 = false;
        this.f157140r1 = null;
        this.f157143s1 = false;
        this.f157146t1 = "";
        this.f157149u1 = true;
        this.f157155w1 = false;
        this.f157159x1 = 0;
        this.f157163y1 = false;
        this.f157166z1 = false;
        this.A1 = null;
        this.B1 = null;
        this.C1 = false;
        this.D1 = true;
        this.E1 = false;
        this.K1 = false;
        this.M1 = new com.tencent.mm.plugin.sns.model.k5(2);
        this.N1 = new pq3.p(this);
        this.O1 = false;
        this.P1 = "";
        this.Q1 = false;
        this.S1 = false;
        this.T1 = null;
        this.U1 = false;
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.V1 = new IListener<SnsTranslateFinishEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.1
            public AnonymousClass1(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 2139223297;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$1");
                SnsTranslateFinishEvent snsTranslateFinishEvent = (SnsTranslateFinishEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$1");
                if (snsTranslateFinishEvent instanceof SnsTranslateFinishEvent) {
                    dl.ax axVar = snsTranslateFinishEvent.f52186g;
                    String str = axVar.f212349b;
                    String str2 = axVar.f212350c;
                    String str3 = axVar.f212351d;
                    int i16 = axVar.f212348a;
                    SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                    if (i16 == 1) {
                        int i17 = SnsCommentDetailUI.C2;
                        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        snsCommentDetailUI.getClass();
                        SnsMethodCalculate.markStartTimeMs("finishPostDescTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        SnsInfo snsInfoN7 = snsCommentDetailUI.n7(false);
                        if (snsInfoN7 == null || !snsInfoN7.getSnsId().equals(str)) {
                            SnsMethodCalculate.markEndTimeMs("finishPostDescTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        } else {
                            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                                snsCommentDetailUI.f157134p1.setVisibility(8);
                            } else {
                                com.tencent.mm.plugin.sns.model.s6.a(str, 4);
                                com.tencent.mm.plugin.sns.model.r6 r6VarF = com.tencent.mm.plugin.sns.model.s6.f(str);
                                snsCommentDetailUI.f157134p1.setVisibility(0);
                                snsCommentDetailUI.f157134p1.d(r6VarF, 1, str2, str3, r6VarF.f154893h);
                            }
                            snsCommentDetailUI.f157118h.setTag(new fm(snsCommentDetailUI.E, snsInfoN7.getLocalid(), true, false, 2));
                            SnsMethodCalculate.markEndTimeMs("finishPostDescTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        }
                        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    } else if (i16 == 2) {
                        int i18 = SnsCommentDetailUI.C2;
                        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        snsCommentDetailUI.getClass();
                        SnsMethodCalculate.markStartTimeMs("finishCommentTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        com.tencent.mm.plugin.sns.model.s6.a(str, 4);
                        CommentListAdapter commentListAdapter = snsCommentDetailUI.f157145t;
                        if (commentListAdapter != null) {
                            commentListAdapter.notifyDataSetChanged();
                        }
                        SnsMethodCalculate.markEndTimeMs("finishCommentTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$1");
                return false;
            }
        };
        this.W1 = new IListener<SnsTranslateStartEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.2
            public AnonymousClass2(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1200144606;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$2");
                SnsTranslateStartEvent snsTranslateStartEvent = (SnsTranslateStartEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$2");
                if (snsTranslateStartEvent instanceof SnsTranslateStartEvent) {
                    dl.cx cxVar = snsTranslateStartEvent.f52188g;
                    String str = cxVar.f212522b;
                    int i16 = cxVar.f212521a;
                    SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                    if (i16 == 1) {
                        int i17 = SnsCommentDetailUI.C2;
                        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        snsCommentDetailUI.getClass();
                        SnsMethodCalculate.markStartTimeMs("startPostDescTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        if (snsCommentDetailUI.n7(false).getSnsId().equals(str)) {
                            snsCommentDetailUI.f157134p1.setVisibility(0);
                            snsCommentDetailUI.f157134p1.j(1);
                            SnsMethodCalculate.markEndTimeMs("startPostDescTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        } else {
                            SnsMethodCalculate.markEndTimeMs("startPostDescTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        }
                        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    } else if (i16 == 2) {
                        int i18 = SnsCommentDetailUI.C2;
                        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        snsCommentDetailUI.getClass();
                        SnsMethodCalculate.markStartTimeMs("startCommentTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        com.tencent.mm.plugin.sns.model.s6.a(str, 4);
                        CommentListAdapter commentListAdapter = snsCommentDetailUI.f157145t;
                        if (commentListAdapter != null) {
                            commentListAdapter.notifyDataSetChanged();
                        }
                        SnsMethodCalculate.markEndTimeMs("startCommentTranslate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$2");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$2");
                return false;
            }
        };
        this.X1 = new IListener<SnsUnTranslateEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.3
            public AnonymousClass3(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -868441523;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$3");
                SnsUnTranslateEvent snsUnTranslateEvent = (SnsUnTranslateEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$3");
                if (snsUnTranslateEvent instanceof SnsUnTranslateEvent) {
                    dl.dx dxVar = snsUnTranslateEvent.f52189g;
                    String str = dxVar.f212661b;
                    int i16 = dxVar.f212660a;
                    SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                    if (i16 == 1) {
                        SnsCommentDetailUI.Y6(snsCommentDetailUI, str);
                    } else if (i16 == 2) {
                        int i17 = SnsCommentDetailUI.C2;
                        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        snsCommentDetailUI.getClass();
                        SnsMethodCalculate.markStartTimeMs("unTranslateComment", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        com.tencent.mm.plugin.sns.model.s6.k(str, 4);
                        CommentListAdapter commentListAdapter = snsCommentDetailUI.f157145t;
                        if (commentListAdapter != null) {
                            commentListAdapter.notifyDataSetChanged();
                        }
                        SnsMethodCalculate.markEndTimeMs("unTranslateComment", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$3");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$3");
                return false;
            }
        };
        this.Y1 = new IListener<ChangeTranslateLanguageEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.4
            public AnonymousClass4(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -348375692;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent v16) {
                /*
                    this = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$4"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    r2 = r22
                    com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent r2 = (com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent) r2
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    dl.a2 r3 = r2.f51382g
                    java.lang.String r3 = r3.f212272a
                    java.lang.Object[] r3 = new java.lang.Object[]{r3}
                    java.lang.String r4 = "MicroMsg.SnsCommentDetailUI"
                    java.lang.String r5 = "changeTranslateListener >> %s"
                    com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r3)
                    dl.a2 r2 = r2.f51382g
                    java.lang.String r2 = r2.f212272a
                    boolean r3 = android.text.TextUtils.isEmpty(r2)
                    r4 = 0
                    if (r3 != 0) goto Ld3
                    java.lang.String r3 = "sns_content_"
                    boolean r5 = r2.startsWith(r3)
                    java.lang.String r6 = ""
                    r7 = r21
                    com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI r8 = com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.this
                    if (r5 == 0) goto L49
                    java.lang.String r2 = r2.replace(r3, r6)
                    com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.Y6(r8, r2)
                    com.tencent.mm.plugin.sns.storage.SnsInfo r2 = r8.n7(r4)
                    if (r2 == 0) goto Ld5
                    com.tencent.mm.plugin.sns.model.s6.m(r2)
                    goto Ld5
                L49:
                    java.lang.String r3 = "sns_comment_"
                    boolean r5 = r2.startsWith(r3)
                    if (r5 == 0) goto Ld5
                    java.lang.String r2 = r2.replace(r3, r6)
                    com.tencent.mm.plugin.sns.storage.SnsInfo r3 = r8.n7(r4)
                    if (r3 == 0) goto Ld5
                    java.lang.String r5 = "access$600"
                    java.lang.String r6 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
                    java.lang.String r9 = "getCommentInfoByStoreId"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r6)
                    com.tencent.mm.plugin.sns.storage.SnsInfo r8 = r8.n7(r4)
                    if (r8 == 0) goto La5
                    java.lang.String r10 = ";"
                    java.lang.String[] r2 = r2.split(r10)
                    r10 = 1
                    r2 = r2[r10]
                    com.tencent.mm.protocal.protobuf.SnsObject r8 = com.tencent.mm.plugin.sns.model.s5.e(r8)
                    if (r8 == 0) goto La5
                    java.util.LinkedList<wq4.mv5> r8 = r8.CommentUserList
                    java.util.Iterator r8 = r8.iterator()
                L83:
                    boolean r10 = r8.hasNext()
                    if (r10 == 0) goto La5
                    java.lang.Object r10 = r8.next()
                    wq4.mv5 r10 = (wq4.mv5) r10
                    int r11 = r10.f405210m
                    if (r11 == 0) goto L95
                    long r11 = (long) r11
                    goto L97
                L95:
                    long r11 = r10.f405215r
                L97:
                    java.lang.String r11 = java.lang.Long.toString(r11)
                    boolean r11 = r11.equals(r2)
                    if (r11 == 0) goto L83
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r6)
                    goto La9
                La5:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r6)
                    r10 = 0
                La9:
                    r14 = r10
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
                    if (r14 == 0) goto Ld5
                    com.tencent.mm.plugin.sns.ui.u1 r2 = new com.tencent.mm.plugin.sns.ui.u1
                    r12 = 0
                    java.lang.String r13 = r3.getSnsId()
                    r15 = 0
                    java.lang.String r5 = r14.f405208h
                    r17 = 0
                    r18 = 1
                    java.lang.String r6 = r3.field_userName
                    com.tencent.mm.protocal.protobuf.TimeLineObject r3 = r3.getTimeLine()
                    java.lang.String r3 = r3.Id
                    r11 = r2
                    r16 = r5
                    r19 = r6
                    r20 = r3
                    r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
                    com.tencent.mm.plugin.sns.model.s6.l(r2)
                    goto Ld5
                Ld3:
                    r7 = r21
                Ld5:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.AnonymousClass4.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.Z1 = new IListener<GalleryPhotoInfoEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.5
            public AnonymousClass5(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1036677180;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsInfo snsInfoN7;
                MaskImageWithLivePhotoTagView maskImageWithLivePhotoTagView;
                int i16;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$5");
                GalleryPhotoInfoEvent galleryPhotoInfoEvent = (GalleryPhotoInfoEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$5");
                if (galleryPhotoInfoEvent instanceof GalleryPhotoInfoEvent) {
                    dl.he heVar = galleryPhotoInfoEvent.f51700g;
                    int i17 = heVar.f213027b;
                    int i18 = heVar.f213026a;
                    int i19 = SnsCommentDetailUI.C2;
                    SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                    snsCommentDetailUI.getClass();
                    SnsMethodCalculate.markStartTimeMs("getPhotoInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    if (i18 != -1 || (snsInfoN7 = snsCommentDetailUI.n7(false)) == null) {
                        SnsMethodCalculate.markEndTimeMs("getPhotoInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    } else {
                        TimeLineObject timeLine = snsInfoN7.getTimeLine();
                        if (snsInfoN7.isPhoto() && timeLine.ContentObj.f408750h.size() == 4 && i17 > 1 && (i16 = i17 + 1) < 9) {
                            i17 = i16;
                        }
                        PhotosContent photosContent = snsCommentDetailUI.f157141r2;
                        if (photosContent != null && (maskImageWithLivePhotoTagView = (MaskImageWithLivePhotoTagView) photosContent.findViewById(sk.f160590h[i17])) != null) {
                            MaskImageView imageView = maskImageWithLivePhotoTagView.getImageView();
                            int[] iArr = new int[2];
                            imageView.getLocationOnScreen(iArr);
                            int i26 = iArr[0];
                            dl.ie ieVar = galleryPhotoInfoEvent.f51701h;
                            ieVar.f213147a = i26;
                            ieVar.f213148b = iArr[1];
                            ieVar.f213149c = imageView.getWidth();
                            ieVar.f213150d = imageView.getHeight();
                        }
                        SnsMethodCalculate.markEndTimeMs("getPhotoInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$5");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$5");
                return false;
            }
        };
        this.f157108a2 = new IListener<SnsAdListScrollEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.6
            public AnonymousClass6(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 574649668;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$6");
                SnsAdListScrollEvent snsAdListScrollEvent = (SnsAdListScrollEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$6");
                if (snsAdListScrollEvent instanceof SnsAdListScrollEvent) {
                    SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                    if (SnsCommentDetailUI.d7(snsCommentDetailUI) != null) {
                        SnsCommentDetailUI.d7(snsCommentDetailUI).requestDisallowInterceptTouchEvent(!snsAdListScrollEvent.f52134g.f212341a);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$6");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$6");
                return false;
            }
        };
        this.f157109b2 = new IListener<SnsCommentUpdateEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.7
            public AnonymousClass7(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1499688230;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$7");
                SnsCommentUpdateEvent snsCommentUpdateEvent = (SnsCommentUpdateEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$7");
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                String strT0 = pw3.x0.t0(com.tencent.mm.plugin.sns.storage.r2.n(SnsCommentDetailUI.e7(snsCommentDetailUI)));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "commentUpdateListener >> idString: %s eventIdString: %s", strT0, snsCommentUpdateEvent.f52144g.f213448a);
                if (strT0.equals(snsCommentUpdateEvent.f52144g.f213448a)) {
                    SnsCommentDetailUI.L6(snsCommentDetailUI).notifyDataSetChanged();
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$7");
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$7");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$7");
                return false;
            }
        };
        this.f157110c2 = new ScrollUp();
        this.f157111d2 = new AnonymousClass9();
        this.f157113e2 = new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.10
            public AnonymousClass10() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str;
                SnsAdClick snsAdClick;
                String str2;
                String str3;
                String str4;
                String str5;
                String str6;
                String str7;
                ADXml adXml;
                int i16;
                SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$10");
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                String str8 = (String) view.getTag();
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                SnsInfo snsInfoN7 = snsCommentDetailUI.n7(true);
                Object tag = view.getTag(R.id.n23);
                boolean zBooleanValue = tag instanceof Boolean ? ((Boolean) tag).booleanValue() : false;
                Object tag2 = view.getTag(R.id.n3k);
                boolean zBooleanValue2 = tag2 instanceof Boolean ? ((Boolean) tag2).booleanValue() : false;
                if (snsInfoN7 == null || !snsInfoN7.isAd() || (!zBooleanValue && !zBooleanValue2)) {
                    Intent intent = new Intent();
                    intent.putExtra("Contact_User", str8);
                    ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent, snsCommentDetailUI);
                    ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$10");
                    return;
                }
                try {
                    TimeLineObject timeLine = snsInfoN7.getTimeLine();
                    if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(snsInfoN7) && ((i16 = timeLine.ContentObj.f408747e) == 15 || i16 == 5)) {
                        SnsAdLivingStreamJumpEvent snsAdLivingStreamJumpEvent = new SnsAdLivingStreamJumpEvent();
                        snsAdLivingStreamJumpEvent.f52135g.f212446a = pw3.x0.V(snsInfoN7);
                        snsAdLivingStreamJumpEvent.e();
                    }
                    if (snsInfoN7.isValidAdHeadStateInfo()) {
                        uv3.c.c(snsInfoN7);
                    }
                } catch (Throwable unused) {
                }
                SnsAdClick snsAdClick2 = new SnsAdClick(snsCommentDetailUI.s7(), 2, snsInfoN7.field_snsId, 1, 0);
                pw3.l0.e(snsAdClick2, SnsCommentDetailUI.N6(snsCommentDetailUI), snsInfoN7, 1);
                if (zBooleanValue2) {
                    SnsMethodCalculate.markStartTimeMs("setSnsAdClickPos", "com.tencent.mm.plugin.sns.ad.utils.SnsAdClickUtil");
                    snsAdClick2.f67323g = 43;
                    SnsMethodCalculate.markEndTimeMs("setSnsAdClickPos", "com.tencent.mm.plugin.sns.ad.utils.SnsAdClickUtil");
                }
                if (str8 == null || !str8.equals(snsInfoN7.getUserName()) || (adXml = snsInfoN7.getAdXml()) == null) {
                    str = str8;
                    snsAdClick = snsAdClick2;
                    str2 = "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$10";
                    str3 = "android/view/View$OnClickListener";
                    str4 = "(Landroid/view/View;)V";
                    str5 = "Contact_User";
                    str6 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$10";
                    str7 = "onClick";
                } else {
                    if (adXml.headClickType == 1 && !com.tencent.mm.sdk.platformtools.x8.K0(adXml.headClickParam)) {
                        String strB = adXml.headClickParam;
                        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        ADInfo aDInfoO7 = snsCommentDetailUI.o7(snsInfoN7);
                        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        if (aDInfoO7 != null) {
                            strB = pw3.x0.b(strB, aDInfoO7.uxInfo);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "headClickParam url " + strB + " " + adXml.headClickRightBarShow, null);
                        Intent intent2 = new Intent();
                        boolean z162 = adXml.headClickRightBarShow == 0;
                        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        ADInfo aDInfoO72 = snsCommentDetailUI.o7(snsInfoN7);
                        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        intent2.putExtra("KsnsViewId", aDInfoO72.viewId);
                        intent2.putExtra("KRightBtn", z162);
                        intent2.putExtra("jsapiargs", new Bundle());
                        intent2.putExtra("rawUrl", strB);
                        intent2.putExtra("useJs", true);
                        pw3.x0.a(intent2, 82);
                        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.z(intent2, snsCommentDetailUI);
                        pw3.x0.x0(snsAdClick2);
                        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$10");
                        return;
                    }
                    zt3.d dVar = new zt3.d();
                    dVar.b("ext_sns_ad_click", snsAdClick2);
                    str = str8;
                    str2 = "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$10";
                    snsAdClick = snsAdClick2;
                    str3 = "android/view/View$OnClickListener";
                    str4 = "(Landroid/view/View;)V";
                    str5 = "Contact_User";
                    str6 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$10";
                    if (nr3.i4.f313689a.b(view, snsCommentDetailUI, snsInfoN7, snsCommentDetailUI.s7(), adXml, SnsCommentDetailUI.N6(snsCommentDetailUI), dVar)) {
                        ie0.a.h(this, str2, str3, "onClick", str4);
                        SnsMethodCalculate.markEndTimeMs("onClick", str6);
                        return;
                    }
                    zt3.c cVarC = zt3.a.c(snsCommentDetailUI);
                    if (cVarC != null) {
                        str7 = "onClick";
                        if (cVarC.a(view, snsCommentDetailUI.s7(), snsInfoN7, dVar)) {
                            ie0.a.h(this, str2, str3, str7, str4);
                            SnsMethodCalculate.markEndTimeMs(str7, str6);
                            return;
                        }
                    } else {
                        str7 = "onClick";
                    }
                }
                SnsAdClick snsAdClick3 = snsAdClick;
                bv3.u0.a(snsAdClick3, 40);
                pw3.x0.x0(snsAdClick3);
                Intent intent3 = new Intent();
                intent3.putExtra(str5, str);
                intent3.putExtra("Contact_Scene", 37);
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent3, snsCommentDetailUI);
                ie0.a.h(this, str2, str3, str7, str4);
                SnsMethodCalculate.markEndTimeMs(str7, str6);
            }
        };
        this.f157115f2 = new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.11
            public AnonymousClass11() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$11");
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "header scrollTopClickListener", null);
                int i16 = SnsCommentDetailUI.C2;
                SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                snsCommentDetailUI.J7();
                SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                boolean z162 = snsCommentDetailUI.B;
                SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                if (!z162) {
                    ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$11");
                    return;
                }
                SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsMethodCalculate.markStartTimeMs("scrollDown", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                snsCommentDetailUI.H7(true);
                SnsMethodCalculate.markEndTimeMs("scrollDown", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$11");
            }
        };
        this.f157117g2 = new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.16
            public AnonymousClass16() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                boolean z162;
                boolean z17;
                String str;
                String str2;
                SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$16");
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "itemView scrollTopClickListener", null);
                int i16 = SnsCommentDetailUI.C2;
                SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                snsCommentDetailUI.getClass();
                SnsMethodCalculate.markStartTimeMs("processItemClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                CommentListAdapter.ViewHolder viewHolder = view.getTag() instanceof u1 ? (CommentListAdapter.ViewHolder) ((u1) view.getTag()).f160680f : null;
                if (viewHolder == null) {
                    SnsMethodCalculate.markEndTimeMs("processItemClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                } else {
                    Object obj = viewHolder.f157324g;
                    if (obj instanceof mv5) {
                        if (snsCommentDetailUI.B) {
                            snsCommentDetailUI.H7(false);
                        }
                        mv5 mv5Var2 = (mv5) viewHolder.f157324g;
                        CharSequence string2 = viewHolder.f157321d.getText().toString();
                        SnsMethodCalculate.markStartTimeMs("showAlert", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        if (com.tencent.mm.plugin.sns.ui.widget.q2.g(mv5Var2.f405217t, 64)) {
                            tw4.e1.e(snsCommentDetailUI.getContext(), null, new String[]{snsCommentDetailUI.getContext().getString(R.string.t0)}, null, snsCommentDetailUI.getContext().getString(R.string.sg), new tw4.c1() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.13

                                /* renamed from: a */
                                public final /* synthetic */ mv5 f157204a;

                                public AnonymousClass13(mv5 mv5Var22) {
                                    mv5Var = mv5Var22;
                                }

                                @Override // tw4.c1
                                public void l(int i162) {
                                    SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$13");
                                    if (i162 == 0) {
                                        SnsCommentDetailUI.P6(SnsCommentDetailUI.this, mv5Var);
                                    }
                                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$13");
                                }
                            });
                        } else {
                            tw4.e1.e(snsCommentDetailUI.getContext(), null, new String[]{snsCommentDetailUI.getContext().getString(R.string.sr), snsCommentDetailUI.getContext().getString(R.string.t0)}, null, snsCommentDetailUI.getContext().getString(R.string.sg), new tw4.c1() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.14

                                /* renamed from: a */
                                public final /* synthetic */ CharSequence f157206a;

                                /* renamed from: b */
                                public final /* synthetic */ mv5 f157207b;

                                public AnonymousClass14(CharSequence string22, mv5 mv5Var22) {
                                    charSequence = string22;
                                    mv5Var = mv5Var22;
                                }

                                @Override // tw4.c1
                                public void l(int i162) {
                                    SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$14");
                                    mv5 mv5Var22 = mv5Var;
                                    SnsCommentDetailUI snsCommentDetailUI2 = SnsCommentDetailUI.this;
                                    if (i162 == 0) {
                                        CharSequence charSequence = charSequence;
                                        if (com.tencent.mm.sdk.platformtools.b0.f(charSequence)) {
                                            tw4.e1.S(snsCommentDetailUI2.getContext(), snsCommentDetailUI2.getContext().getString(R.string.st));
                                            String strQ0 = com.tencent.mm.sdk.platformtools.x8.q0(com.tencent.mm.plugin.sns.storage.r2.n(SnsCommentDetailUI.e7(snsCommentDetailUI2)));
                                            if (mv5Var22 != null && charSequence != null && strQ0 != null) {
                                                yo3.a.INSTANCE.C8(4, strQ0 + ":" + mv5Var22.f405210m, com.tencent.mm.sdk.platformtools.x8.n0(charSequence.toString()));
                                            }
                                        } else {
                                            tw4.e1.S(snsCommentDetailUI2.getContext(), snsCommentDetailUI2.getContext().getString(R.string.ss));
                                        }
                                    } else if (i162 == 1) {
                                        SnsCommentDetailUI.P6(snsCommentDetailUI2, mv5Var22);
                                    }
                                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$14");
                                }
                            });
                        }
                        SnsMethodCalculate.markEndTimeMs("showAlert", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        SnsInfo snsInfoN7 = snsCommentDetailUI.n7(false);
                        if (snsInfoN7 != null) {
                            com.tencent.mm.plugin.sns.ui.widget.e3.f161263a.c(pw3.x0.t0(snsInfoN7.field_snsId), mv5Var22);
                        }
                    } else if (obj instanceof Object[]) {
                        Object[] objArr2 = (Object[]) obj;
                        SnsCommentFooter snsCommentFooter = snsCommentDetailUI.f157165z;
                        String str3 = (String) objArr2[2];
                        snsCommentFooter.getClass();
                        SnsMethodCalculate.markStartTimeMs("isReplyingTheSameUser", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                        mv5 mv5Var22 = snsCommentFooter.f157358u;
                        if ((mv5Var22 == null || (str2 = mv5Var22.f405204d) == null || !str2.equals(str3)) && !snsCommentFooter.v()) {
                            SnsMethodCalculate.markEndTimeMs("isReplyingTheSameUser", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                            z162 = false;
                        } else {
                            SnsMethodCalculate.markEndTimeMs("isReplyingTheSameUser", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                            z162 = true;
                        }
                        if (z162) {
                            mv5 mv5Var3 = (mv5) objArr2[1];
                            SnsInfo snsInfoN72 = snsCommentDetailUI.n7(false);
                            snsCommentDetailUI.f157165z.D(0);
                            snsCommentDetailUI.f157165z.setCommentHint(snsCommentDetailUI.getString(R.string.je0) + objArr2[3]);
                            if (snsInfoN72 != null && snsInfoN72.isAd() && (str = mv5Var3.f405204d) != null && str.equals(snsInfoN72.getUserName())) {
                                snsCommentDetailUI.f157165z.D(1);
                            }
                            snsCommentDetailUI.f157165z.setCommentInfo(mv5Var3);
                            snsCommentDetailUI.f157165z.setSnsInfo(snsInfoN72);
                            snsCommentDetailUI.f157165z.K(false);
                            snsCommentDetailUI.f157165z.setToSendTextColor(true);
                            snsCommentDetailUI.f157165z.N(true);
                            int iIntValue = ((Integer) objArr2[0]).intValue();
                            if (com.tencent.mm.plugin.sns.model.s5.e(snsInfoN72).LikeUserList.size() <= 0 || (iIntValue = iIntValue + 1) <= snsCommentDetailUI.f157145t.getCount()) {
                                z17 = true;
                            } else {
                                z17 = true;
                                iIntValue = snsCommentDetailUI.f157145t.getCount() - 1;
                            }
                            ScrollUp scrollUp = snsCommentDetailUI.f157110c2;
                            scrollUp.a(iIntValue);
                            int height = view.getHeight();
                            SnsMethodCalculate.markStartTimeMs("setItemHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$ScrollUp");
                            scrollUp.f157336h = height;
                            SnsMethodCalculate.markEndTimeMs("setItemHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$ScrollUp");
                            SnsCommentFooter snsCommentFooter2 = snsCommentDetailUI.f157165z;
                            snsCommentFooter2.getClass();
                            SnsMethodCalculate.markStartTimeMs("isInEnlargeStatus", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                            boolean z18 = (snsCommentFooter2.H && snsCommentFooter2.W && snsCommentFooter2.B != 0) ? z17 : false;
                            SnsMethodCalculate.markEndTimeMs("isInEnlargeStatus", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                            if (!z18) {
                                snsCommentDetailUI.I7();
                            }
                            if (snsInfoN72 != null) {
                                com.tencent.mm.plugin.sns.ui.widget.e3.f161263a.c(pw3.x0.t0(snsInfoN72.field_snsId), mv5Var3);
                            }
                        } else {
                            tw4.e1.e(snsCommentDetailUI, null, new String[]{snsCommentDetailUI.getString(R.string.je0) + objArr2[3]}, null, snsCommentDetailUI.getString(R.string.sg), new tw4.c1() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.12

                                /* renamed from: a */
                                public final /* synthetic */ Object[] f157202a;

                                public AnonymousClass12(Object[] objArr22) {
                                    objArr = objArr22;
                                }

                                @Override // tw4.c1
                                public void l(int i162) {
                                    SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$12");
                                    if (i162 == 0) {
                                        Object[] objArr22 = objArr;
                                        mv5 mv5Var4 = (mv5) objArr22[1];
                                        SnsCommentDetailUI snsCommentDetailUI2 = SnsCommentDetailUI.this;
                                        SnsCommentDetailUI.M6(snsCommentDetailUI2).D(0);
                                        SnsCommentDetailUI.M6(snsCommentDetailUI2).o();
                                        SnsCommentDetailUI.M6(snsCommentDetailUI2).setCommentHint(snsCommentDetailUI2.getString(R.string.je0) + objArr22[3]);
                                        SnsCommentDetailUI.M6(snsCommentDetailUI2).setCommentInfo(mv5Var4);
                                        SnsCommentDetailUI.M6(snsCommentDetailUI2).K(false);
                                        SnsCommentDetailUI.M6(snsCommentDetailUI2).setToSendTextColor(true);
                                        SnsCommentDetailUI.M6(snsCommentDetailUI2).N(true);
                                        int iIntValue2 = ((Integer) objArr22[0]).intValue();
                                        SnsInfo snsInfoN73 = snsCommentDetailUI2.n7(false);
                                        if (com.tencent.mm.plugin.sns.model.s5.e(snsInfoN73).LikeUserList.size() > 0 && (iIntValue2 = iIntValue2 + 1) > SnsCommentDetailUI.L6(snsCommentDetailUI2).getCount()) {
                                            iIntValue2 = SnsCommentDetailUI.L6(snsCommentDetailUI2).getCount() - 1;
                                        }
                                        SnsCommentFooter snsCommentFooterM6 = SnsCommentDetailUI.M6(snsCommentDetailUI2);
                                        snsCommentFooterM6.getClass();
                                        SnsMethodCalculate.markStartTimeMs("isInEnlargeStatus", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                                        boolean z1622 = snsCommentFooterM6.H && snsCommentFooterM6.W && snsCommentFooterM6.B != 0;
                                        SnsMethodCalculate.markEndTimeMs("isInEnlargeStatus", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                                        if (!z1622) {
                                            SnsCommentDetailUI.O6(snsCommentDetailUI2).a(iIntValue2);
                                            SnsCommentDetailUI.O6(snsCommentDetailUI2).run();
                                        }
                                        if (snsInfoN73 != null) {
                                            com.tencent.mm.plugin.sns.ui.widget.e3.f161263a.c(pw3.x0.t0(snsInfoN73.field_snsId), mv5Var4);
                                        }
                                    }
                                    SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$12");
                                }
                            });
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("processItemClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                }
                SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$16");
            }
        };
        this.f157119h2 = false;
        this.f157121i2 = new IListener<SnsLuckyPayNotifyEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.24
            public AnonymousClass24(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -702066263;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Exception {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$24");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$24");
                SnsCommentDetailUI.this.M7();
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$24");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$24");
                return false;
            }
        };
        this.f157122j2 = new IListener<MusicPlayerEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.25
            public AnonymousClass25(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent v16) {
                /*
                    this = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$25"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    com.tencent.mm.autogen.events.MusicPlayerEvent r8 = (com.tencent.mm.autogen.events.MusicPlayerEvent) r8
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    boolean r2 = r8 instanceof com.tencent.mm.autogen.events.MusicPlayerEvent
                    if (r2 == 0) goto L65
                    dl.ik r8 = r8.f51857g
                    int r8 = r8.f213155a
                    java.lang.String r2 = "access$3200"
                    java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI"
                    com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI r4 = com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.this
                    if (r8 == 0) goto L57
                    r5 = 1
                    if (r8 == r5) goto L57
                    r5 = 2
                    if (r8 == r5) goto L57
                    r5 = 3
                    if (r8 == r5) goto L57
                    r5 = 4
                    if (r8 == r5) goto L2c
                    r5 = 7
                    if (r8 == r5) goto L57
                    goto L65
                L2c:
                    java.lang.String r8 = "musicPlayerListener error"
                    r5 = 0
                    java.lang.String r6 = "MicroMsg.SnsCommentDetailUI"
                    com.tencent.mm.sdk.platformtools.m2.j(r6, r8, r5)
                    int r8 = com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.C2
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
                    r4.Q7()
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
                    com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.V6(r4)
                    java.lang.String r8 = "access$3800"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r3)
                    java.lang.String r2 = "processPlayError"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
                    x74.l r4 = x74.l.f421331a
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r3)
                    goto L65
                L57:
                    int r8 = com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.C2
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
                    r4.Q7()
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
                    com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.V6(r4)
                L65:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    r8 = 0
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.AnonymousClass25.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f157123k2 = new IListener<MusicCheckErrorEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.26
            public AnonymousClass26(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1443570203;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$26");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$26");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "musicCheckErrorListener check error", null);
                if (((MusicCheckErrorEvent) iEvent).f51856g.f213042a == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "musicCheckErrorListener, must has error.", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$26");
                } else {
                    int i16 = SnsCommentDetailUI.C2;
                    SnsMethodCalculate.markStartTimeMs("access$3800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsCommentDetailUI.this.getClass();
                    SnsMethodCalculate.markStartTimeMs("processPlayError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    x74.l lVar = x74.l.f421331a;
                    SnsMethodCalculate.markEndTimeMs("processPlayError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsMethodCalculate.markEndTimeMs("access$3800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$26");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$26");
                return false;
            }
        };
        this.f157125l2 = new IListener<FullScreenHelperEvent>(this, b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.27
            public AnonymousClass27(SnsCommentDetailUI this, androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1752709249;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$27");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$27");
                boolean z162 = ((FullScreenHelperEvent) iEvent) instanceof FullScreenHelperEvent;
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$27");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$27");
                return false;
            }
        };
        this.f157129n2 = false;
        this.f157131o2 = null;
        this.f157135p2 = -1;
        this.f157138q2 = false;
        this.f157141r2 = null;
        this.f157150u2 = 0;
        this.f157153v2 = new nt0.y7() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.41

            /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41$1 */
            class AnonymousClass1 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ boolean f157247d;

                /* renamed from: e */
                public final /* synthetic */ String f157248e;

                public AnonymousClass1(boolean z162, String str2) {
                    z = z162;
                    str = str2;
                }

                @Override // java.lang.Runnable
                public void run() throws Exception {
                    SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41$1");
                    boolean z162 = z;
                    AnonymousClass41 anonymousClass41 = AnonymousClass41.this;
                    if (z162 && !SnsCommentDetailUI.this.isFinishing() && SnsCommentDetailUI.this.f157150u2 < 5) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "setAvatar, setHeader after getContact, userName=" + str, null);
                        SnsCommentDetailUI.this.M7();
                    }
                    SnsCommentDetailUI.this.f157150u2++;
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41$1");
                }
            }

            public AnonymousClass41() {
            }

            @Override // nt0.y7
            public void a(String str2, boolean z162) {
                SnsMethodCalculate.markStartTimeMs("getContactCallBack", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "setAvatar, getContactCallBack, userName=" + str2 + ", succ=" + z162 + ", retryCount=" + SnsCommentDetailUI.this.f157150u2, null);
                new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.41.1

                    /* renamed from: d */
                    public final /* synthetic */ boolean f157247d;

                    /* renamed from: e */
                    public final /* synthetic */ String f157248e;

                    public AnonymousClass1(boolean z1622, String str22) {
                        z = z1622;
                        str = str22;
                    }

                    @Override // java.lang.Runnable
                    public void run() throws Exception {
                        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41$1");
                        boolean z1622 = z;
                        AnonymousClass41 anonymousClass41 = AnonymousClass41.this;
                        if (z1622 && !SnsCommentDetailUI.this.isFinishing() && SnsCommentDetailUI.this.f157150u2 < 5) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "setAvatar, setHeader after getContact, userName=" + str, null);
                            SnsCommentDetailUI.this.M7();
                        }
                        SnsCommentDetailUI.this.f157150u2++;
                        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41$1");
                    }
                }, 500L);
                SnsMethodCalculate.markEndTimeMs("getContactCallBack", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$41");
            }
        };
        this.f157156w2 = null;
        this.f157160x2 = null;
        this.f157164y2 = null;
        this.f157167z2 = new com.tencent.mm.pluginsdk.ui.span.a() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.42
            public AnonymousClass42() {
            }

            @Override // com.tencent.mm.pluginsdk.ui.span.a
            public void a(int i16, int i17) {
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                SnsMethodCalculate.markStartTimeMs("doAdTagClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$42");
                try {
                    SnsInfo snsInfoN7 = snsCommentDetailUI.n7(false);
                    if (snsInfoN7 != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("AdTagClickableHelper", "In SnsCommentDetailUI, snsId = " + snsInfoN7.field_snsId + ", source = " + snsCommentDetailUI.s7() + ", clickPos = " + i17, null);
                        qu3.p0.c(snsCommentDetailUI, snsCommentDetailUI.s7(), snsInfoN7, i17);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("AdTagClickableHelper", "In SnsCommentDetailUI, snsInfo is null", null);
                    }
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("AdTagClickableHelper", th6.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("doAdTagClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$42");
            }
        };
        this.B2 = CommonShakeLogic.e();
    }

    public static /* synthetic */ CommentListAdapter L6(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        CommentListAdapter commentListAdapter = snsCommentDetailUI.f157145t;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return commentListAdapter;
    }

    public static /* synthetic */ SnsCommentFooter M6(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsCommentFooter snsCommentFooter = snsCommentDetailUI.f157165z;
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return snsCommentFooter;
    }

    public static /* synthetic */ mt3.a1 N6(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        mt3.a1 a1Var = snsCommentDetailUI.f157133p0;
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return a1Var;
    }

    public static /* synthetic */ ScrollUp O6(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        ScrollUp scrollUp = snsCommentDetailUI.f157110c2;
        SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return scrollUp;
    }

    public static void P6(SnsCommentDetailUI snsCommentDetailUI, mv5 mv5Var) {
        String str;
        SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        snsCommentDetailUI.getClass();
        SnsMethodCalculate.markStartTimeMs("dealWithDelete", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        StringBuilder sb6 = new StringBuilder("del snsId:");
        sb6.append(snsCommentDetailUI.E);
        sb6.append(" commentId:");
        int i16 = 0;
        sb6.append(mv5Var != null ? mv5Var.f405210m : 0);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", sb6.toString(), null);
        com.tencent.mm.plugin.sns.model.q2 q2Var = new com.tencent.mm.plugin.sns.model.q2(com.tencent.mm.plugin.sns.storage.r2.n(snsCommentDetailUI.E), com.tencent.mm.plugin.sns.storage.r2.g(snsCommentDetailUI.E) ? 4 : 6, mv5Var);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(q2Var);
        snsCommentDetailUI.K = tw4.e1.P(snsCommentDetailUI, snsCommentDetailUI.getString(R.string.yv), snsCommentDetailUI.getString(R.string.j9z), true, true, new DialogInterface.OnCancelListener(snsCommentDetailUI) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.15

            /* renamed from: d */
            public final /* synthetic */ com.tencent.mm.plugin.sns.model.q2 f157209d;

            public AnonymousClass15(SnsCommentDetailUI snsCommentDetailUI2, com.tencent.mm.plugin.sns.model.q2 q2Var2) {
                q2Var = q2Var2;
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                SnsMethodCalculate.markStartTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$15");
                rg0.j1.i();
                rg0.j1.n().f345592b.d(q2Var);
                SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$15");
            }
        });
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var.X().f57540r = 4L;
        SnsInfo snsInfoA = com.tencent.mm.plugin.sns.storage.g1.a(snsCommentDetailUI2.E);
        if (mv5Var != null) {
            i16 = mv5Var.f405210m;
            str = mv5Var.f405204d;
        } else {
            str = "";
        }
        l0Var.N(snsInfoA, i16, str, 1);
        SnsMethodCalculate.markEndTimeMs("dealWithDelete", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public static void Q6(SnsCommentDetailUI snsCommentDetailUI, View view) throws Resources.NotFoundException, NoSuchAlgorithmException {
        ry3.v vVar;
        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        snsCommentDetailUI.getClass();
        SnsMethodCalculate.markStartTimeMs("dealWithLiked", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (com.tencent.mm.plugin.sns.storage.r2.h(snsCommentDetailUI.E)) {
            SnsInfo snsInfoA = com.tencent.mm.plugin.sns.storage.g1.a(snsCommentDetailUI.E);
            if (snsInfoA != null) {
                if (snsInfoA.isSocialAttitudeAd() && (vVar = snsCommentDetailUI.Z) != null) {
                    snsInfoA = vVar.k(snsInfoA);
                }
                if (snsInfoA.getLikeFlag() == 0) {
                    snsInfoA.setLikeFlag(1);
                    snsCommentDetailUI.I1 = true;
                    com.tencent.mm.plugin.sns.storage.g1.d(snsInfoA.getSnsId(), snsInfoA);
                    com.tencent.mm.plugin.sns.model.d6.n(snsInfoA, snsInfoA.isAd() ? 7 : 1, null, snsCommentDetailUI.s7());
                    snsCommentDetailUI.f157145t.notifyDataSetChanged();
                    com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X().f57541s = 3L;
                    com.tencent.mm.plugin.sns.model.q7.f154857a.b(snsInfoA, 3);
                    if (snsInfoA.isAd()) {
                        nr3.z2.f313937a.e(snsInfoA);
                    }
                } else {
                    snsInfoA.setLikeFlag(0);
                    com.tencent.mm.plugin.sns.storage.g1.d(snsInfoA.getSnsId(), snsInfoA);
                    com.tencent.mm.plugin.sns.model.d6.a(snsInfoA.getSnsId());
                    com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X().f57541s = 5L;
                    if (snsInfoA.isAd()) {
                        nr3.z2.f313937a.k(snsInfoA);
                    }
                }
                LinearLayout linearLayout = snsCommentDetailUI.f157157x;
                if (linearLayout != null) {
                    WeImageView weImageView = (WeImageView) linearLayout.findViewById(R.id.qc);
                    TextView textView = (TextView) snsCommentDetailUI.f157157x.findViewById(R.id.qe);
                    if (snsInfoA.getLikeFlag() == 1) {
                        if (snsCommentDetailUI.f157112e) {
                            weImageView.setImageResource(R.raw.icons_filled_like);
                            weImageView.setIconColor(snsCommentDetailUI.getContext().getResources().getColor(R.color.ac));
                            weImageView.setPadding(0, 0, 0, 0);
                        }
                        if (textView != null) {
                            textView.setImportantForAccessibility(2);
                            textView.setText(R.string.jam);
                            textView.announceForAccessibility(view.getResources().getString(R.string.j5n));
                            textView.setImportantForAccessibility(1);
                        }
                        LinearLayout linearLayout2 = (LinearLayout) view;
                        SnsMethodCalculate.markStartTimeMs("doWhileSendLiked", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        WeImageView weImageView2 = (WeImageView) linearLayout2.findViewById(R.id.qc);
                        if (weImageView2 == null) {
                            SnsMethodCalculate.markEndTimeMs("doWhileSendLiked", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        } else {
                            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.5f, 1.0f, 1.5f, 1, 0.5f, 1, 0.5f);
                            ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.5f, 1.0f, 1.5f, 1.0f, 1, 0.5f, 1, 0.5f);
                            scaleAnimation.setDuration(100L);
                            scaleAnimation.setRepeatCount(0);
                            scaleAnimation.setFillAfter(true);
                            scaleAnimation2.setDuration(100L);
                            scaleAnimation2.setRepeatCount(0);
                            scaleAnimation2.setFillAfter(true);
                            weImageView2.clearAnimation();
                            weImageView2.startAnimation(scaleAnimation);
                            scaleAnimation.setAnimationListener(new Animation.AnimationListener(snsCommentDetailUI) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.62

                                /* renamed from: a */
                                public final /* synthetic */ WeImageView f157300a;

                                /* renamed from: b */
                                public final /* synthetic */ ScaleAnimation f157301b;

                                public AnonymousClass62(SnsCommentDetailUI snsCommentDetailUI2, WeImageView weImageView22, ScaleAnimation scaleAnimation22) {
                                    weImageView = weImageView22;
                                    scaleAnimation = scaleAnimation22;
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public void onAnimationEnd(Animation animation) {
                                    SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$62");
                                    weImageView.startAnimation(scaleAnimation);
                                    SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$62");
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public void onAnimationRepeat(Animation animation) {
                                    SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$62");
                                    SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$62");
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public void onAnimationStart(Animation animation) {
                                    SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$62");
                                    SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$62");
                                }
                            });
                            scaleAnimation22.setAnimationListener(new Animation.AnimationListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.63

                                /* renamed from: a */
                                public final /* synthetic */ LinearLayout f157302a;

                                /* renamed from: b */
                                public final /* synthetic */ SnsInfo f157303b;

                                public AnonymousClass63(LinearLayout linearLayout22, SnsInfo snsInfoA2) {
                                    linearLayout = linearLayout22;
                                    snsInfo = snsInfoA2;
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public void onAnimationEnd(Animation animation) {
                                    SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$63");
                                    LinearLayout linearLayout3 = linearLayout;
                                    if (linearLayout3 != null) {
                                        SnsCommentDetailUI snsCommentDetailUI2 = SnsCommentDetailUI.this;
                                        View viewS6 = SnsCommentDetailUI.S6(snsCommentDetailUI2);
                                        SnsMethodCalculate.markStartTimeMs("access$6500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                                        snsCommentDetailUI2.m7(viewS6);
                                        SnsMethodCalculate.markEndTimeMs("access$6500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                                        linearLayout3.setPressed(false);
                                    }
                                    SnsInfo snsInfo = snsInfo;
                                    if (snsInfo != null && snsInfo.isAd()) {
                                        nr3.z2.f313937a.f(snsInfo);
                                    }
                                    SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$63");
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public void onAnimationRepeat(Animation animation) {
                                    SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$63");
                                    SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$63");
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public void onAnimationStart(Animation animation) {
                                    SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$63");
                                    SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$63");
                                }
                            });
                            SnsMethodCalculate.markEndTimeMs("doWhileSendLiked", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        }
                    } else {
                        weImageView.setImageResource(R.raw.icons_outlined_like);
                        weImageView.setIconColor(snsCommentDetailUI2.getContext().getResources().getColor(R.color.an));
                        if (textView != null) {
                            textView.setImportantForAccessibility(2);
                            textView.setText(R.string.jc8);
                            textView.announceForAccessibility(view.getResources().getString(R.string.j5p));
                            textView.setImportantForAccessibility(1);
                        }
                        LinearLayout linearLayout3 = (LinearLayout) view;
                        SnsMethodCalculate.markStartTimeMs("doWhileSendUnLiked", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        if (linearLayout3 != null) {
                            snsCommentDetailUI2.m7(snsCommentDetailUI2.f157139r);
                            linearLayout3.setPressed(false);
                        }
                        SnsMethodCalculate.markEndTimeMs("doWhileSendUnLiked", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    }
                }
            }
            SnsObject snsObjectF = com.tencent.mm.plugin.sns.model.s5.f(com.tencent.mm.plugin.sns.storage.g1.a(snsCommentDetailUI2.E));
            LinkedList<mv5> linkedList = snsObjectF.LikeUserList;
            snsCommentDetailUI2.f157161y = linkedList;
            snsCommentDetailUI2.N7(linkedList, snsObjectF.CommentUserList.isEmpty());
            CommentListAdapter commentListAdapter = snsCommentDetailUI2.f157145t;
            LinkedList<mv5> linkedList2 = snsObjectF.LikeUserList;
            commentListAdapter.getClass();
            SnsMethodCalculate.markStartTimeMs("setLikedList", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$CommentListAdapter");
            commentListAdapter.f157315e = linkedList2;
            commentListAdapter.notifyDataSetChanged();
            SnsMethodCalculate.markEndTimeMs("setLikedList", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$CommentListAdapter");
            SnsMethodCalculate.markEndTimeMs("dealWithLiked", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        } else {
            SnsMethodCalculate.markEndTimeMs("dealWithLiked", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        }
        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public static /* synthetic */ ry3.v R6(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        ry3.v vVar = snsCommentDetailUI.Z;
        SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return vVar;
    }

    public static /* synthetic */ View S6(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        View view = snsCommentDetailUI.f157139r;
        SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return view;
    }

    public static void T6(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        snsCommentDetailUI.getClass();
        SnsMethodCalculate.markStartTimeMs("fixScollUp", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        int count = snsCommentDetailUI.f157145t.getCount() - 1;
        mv5 commentInfo = snsCommentDetailUI.f157165z.getCommentInfo();
        int i16 = commentInfo.f405210m;
        long j16 = i16 != 0 ? i16 : commentInfo.f405215r;
        int i17 = 0;
        while (true) {
            if (i17 >= snsCommentDetailUI.f157145t.f157314d.size()) {
                break;
            }
            mv5 mv5Var = (mv5) snsCommentDetailUI.f157145t.f157314d.get(i17);
            int i18 = mv5Var.f405210m;
            if ((i18 != 0 ? i18 : mv5Var.f405215r) == j16) {
                count = i17;
                break;
            }
            i17++;
        }
        int iQ7 = snsCommentDetailUI.q7();
        ScrollUp scrollUp = snsCommentDetailUI.f157110c2;
        scrollUp.getClass();
        SnsMethodCalculate.markStartTimeMs("setItemHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$ScrollUp");
        scrollUp.f157336h = iQ7;
        SnsMethodCalculate.markEndTimeMs("setItemHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$ScrollUp");
        if (com.tencent.mm.plugin.sns.model.s5.f(com.tencent.mm.plugin.sns.storage.g1.a(snsCommentDetailUI.E)).LikeUserList.size() > 0 && (count = count + 1) > snsCommentDetailUI.f157145t.getCount()) {
            count = snsCommentDetailUI.f157145t.getCount() - 1;
        }
        scrollUp.a(count);
        snsCommentDetailUI.I7();
        SnsMethodCalculate.markEndTimeMs("fixScollUp", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public static /* synthetic */ j U6(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        j jVar = snsCommentDetailUI.f157162y0;
        SnsMethodCalculate.markEndTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return jVar;
    }

    public static void V6(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        snsCommentDetailUI.getClass();
        SnsMethodCalculate.markStartTimeMs("updateMusicMvIconState", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        WeImageView weImageView = snsCommentDetailUI.M;
        if (weImageView == null) {
            SnsMethodCalculate.markEndTimeMs("updateMusicMvIconState", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        } else {
            weImageView.setPressed(false);
            MusicView musicView = snsCommentDetailUI.N;
            if (musicView != null) {
                musicView.a(true, vk.c(snsCommentDetailUI.Q, null));
            }
            SnsMethodCalculate.markEndTimeMs("updateMusicMvIconState", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        }
        SnsMethodCalculate.markEndTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public static /* synthetic */ View W6(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        View view = snsCommentDetailUI.f157116g;
        SnsMethodCalculate.markEndTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return view;
    }

    public static void X6(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        snsCommentDetailUI.getClass();
        SnsMethodCalculate.markStartTimeMs("showBlessBubble", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        rd5.u0 u0Var = rd5.t0.f344539d;
        AnonymousClass23 anonymousClass23 = new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.23

            /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23$1 */
            class AnonymousClass1 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ SnsAvatarImageView f157220d;

                public AnonymousClass1(AnonymousClass23 this, SnsAvatarImageView snsAvatarImageView2) {
                    snsAvatarImageView = snsAvatarImageView2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23$1");
                    snsAvatarImageView.r();
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23$1");
                }
            }

            public AnonymousClass23() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23");
                SnsAvatarImageView snsAvatarImageView2 = (SnsAvatarImageView) SnsCommentDetailUI.W6(SnsCommentDetailUI.this).findViewById(R.id.od);
                snsAvatarImageView2.getClass();
                SnsMethodCalculate.markStartTimeMs("setupPopWindow", "com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView");
                if (snsAvatarImageView2.f161003q == null) {
                    PatPopupWindow patPopupWindow = new PatPopupWindow(com.tencent.mm.ui.ad.b(com.tencent.mm.sdk.platformtools.a3.f181960a).inflate(R.layout.ec_, (ViewGroup) null));
                    snsAvatarImageView2.f161003q = patPopupWindow;
                    patPopupWindow.setAnimationStyle(R.style.ne);
                    snsAvatarImageView2.f161003q.setOutsideTouchable(false);
                }
                SnsMethodCalculate.markEndTimeMs("setupPopWindow", "com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView");
                SnsMethodCalculate.markStartTimeMs("showPatTipView", "com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView");
                if (snsAvatarImageView2.f161003q == null) {
                    SnsMethodCalculate.markEndTimeMs("showPatTipView", "com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView");
                } else {
                    int[] iArr = new int[2];
                    snsAvatarImageView2.getLocationOnScreen(iArr);
                    int dimensionPixelSize = iArr[0] - com.tencent.mm.sdk.platformtools.a3.f181964e.getDimensionPixelSize(R.dimen.dv);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.rightMargin = dimensionPixelSize;
                    layoutParams.leftMargin = dimensionPixelSize;
                    snsAvatarImageView2.f161003q.a(snsAvatarImageView2, 0, 2, layoutParams, false, false, true);
                    snsAvatarImageView2.post(new com.tencent.mm.plugin.sns.ui.widget.d1(snsAvatarImageView2, iArr));
                    SnsMethodCalculate.markEndTimeMs("showPatTipView", "com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView");
                }
                SnsInfo snsInfoN7 = SnsCommentDetailUI.this.n7(false);
                if (snsInfoN7 != null) {
                    String feedId = pw3.x0.t0(snsInfoN7.field_snsId);
                    SnsMethodCalculate.markStartTimeMs("reportSnsDetailCallMsgExp", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
                    kotlin.jvm.internal.o.g(feedId, "feedId");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSpring33050Reporter", "reportSnsDetailCallMsgExp >> feedId: ".concat(feedId), null);
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("pay_new_year_call_to_you", "view_exp", ph5.b1.d(new oh5.l("sns_feed_id", feedId)), 33050);
                    SnsMethodCalculate.markEndTimeMs("reportSnsDetailCallMsgExp", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
                }
                rd5.u0 u0Var2 = rd5.t0.f344539d;
                AnonymousClass1 anonymousClass1 = new Runnable(this) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.23.1

                    /* renamed from: d */
                    public final /* synthetic */ SnsAvatarImageView f157220d;

                    public AnonymousClass1(AnonymousClass23 this, SnsAvatarImageView snsAvatarImageView22) {
                        snsAvatarImageView = snsAvatarImageView22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23$1");
                        snsAvatarImageView.r();
                        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23$1");
                    }
                };
                rd5.t0 t0Var = (rd5.t0) u0Var2;
                t0Var.getClass();
                t0Var.z(anonymousClass1, 5000L, false);
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$23");
            }
        };
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(anonymousClass23, 300L, false);
        SnsMethodCalculate.markEndTimeMs("showBlessBubble", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public static void Y6(SnsCommentDetailUI snsCommentDetailUI, String str) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        snsCommentDetailUI.getClass();
        SnsMethodCalculate.markStartTimeMs("unTranslatePostDesc", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsInfo snsInfoN7 = snsCommentDetailUI.n7(false);
        if (snsInfoN7.getSnsId().equals(str)) {
            com.tencent.mm.plugin.sns.model.s6.k(str, 4);
            snsCommentDetailUI.f157134p1.setVisibility(8);
            snsCommentDetailUI.f157118h.setTag(new fm(snsCommentDetailUI.E, snsInfoN7.getLocalid(), true, false, 2));
            SnsMethodCalculate.markEndTimeMs("unTranslatePostDesc", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        } else {
            SnsMethodCalculate.markEndTimeMs("unTranslatePostDesc", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        }
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public static void Z6(SnsCommentDetailUI snsCommentDetailUI) {
        zx3.p pVar;
        SnsMethodCalculate.markStartTimeMs("access$4400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        snsCommentDetailUI.getClass();
        SnsMethodCalculate.markStartTimeMs("onTouchIdleArea", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsCommentFooter snsCommentFooter = snsCommentDetailUI.f157165z;
        if (snsCommentFooter != null) {
            snsCommentFooter.N(false);
            if (snsCommentDetailUI.f157165z.v()) {
                snsCommentDetailUI.f157165z.D(0);
                snsCommentDetailUI.f157165z.o();
                SnsInfo snsInfoN7 = snsCommentDetailUI.n7(true);
                if (snsInfoN7 != null) {
                    snsInfoN7.getTimeLine();
                }
                String strP7 = snsCommentDetailUI.p7(snsInfoN7);
                if (snsInfoN7 != null && snsInfoN7.isFireworkCheerAd()) {
                    zx3.c cVar = snsInfoN7.getAdXml().adSocialInfo;
                    if (cVar != null && (pVar = cVar.f447926m) != null && !com.tencent.mm.sdk.platformtools.x8.K0(pVar.b())) {
                        strP7 = cVar.f447926m.b();
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "firework ad onTouchIdleArea: reset comment " + strP7, null);
                }
                snsCommentDetailUI.f157165z.setCommentHint(strP7);
                if (snsInfoN7 != null) {
                    if (!snsInfoN7.isAd() || (snsInfoN7.getTimeLine().ContentObj.f408751i & 8) == 0) {
                        snsCommentDetailUI.f157165z.K(false);
                    } else if (snsCommentDetailUI.x7(snsInfoN7)) {
                        snsCommentDetailUI.f157165z.K(true);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "isAtInfoValid is false\uff01", null);
                        snsCommentDetailUI.f157165z.K(false);
                    }
                }
            } else {
                SnsCommentFooter snsCommentFooter2 = snsCommentDetailUI.f157165z;
                snsCommentFooter2.getClass();
                SnsMethodCalculate.markStartTimeMs("resetState", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                snsCommentFooter2.f157362w = 0;
                SnsMethodCalculate.markEndTimeMs("resetState", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onTouchIdleArea", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("access$4400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public static /* synthetic */ String a7(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$5100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        String str = snsCommentDetailUI.F;
        SnsMethodCalculate.markEndTimeMs("access$5100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return str;
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.ui.listener.i b7(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$5500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        com.tencent.mm.plugin.sns.ui.listener.i iVar = snsCommentDetailUI.f157158x0;
        SnsMethodCalculate.markEndTimeMs("access$5500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return iVar;
    }

    public static /* synthetic */ int c7(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$5700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        int i16 = snsCommentDetailUI.Y;
        SnsMethodCalculate.markEndTimeMs("access$5700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return i16;
    }

    public static /* synthetic */ ListView d7(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        ListView listView = snsCommentDetailUI.f157136q;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return listView;
    }

    public static /* synthetic */ String e7(SnsCommentDetailUI snsCommentDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        String str = snsCommentDetailUI.E;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return str;
    }

    public final boolean A7(kc5 kc5Var) {
        SnsMethodCalculate.markStartTimeMs("isRemindInfoValid", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (kc5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsCommentDetailUI", "isRemindInfoValid called with: remindInfo = [null]", null);
            SnsMethodCalculate.markEndTimeMs("isRemindInfoValid", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return false;
        }
        if (kc5Var.f403035d == 0 && kc5Var.f403040i == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsCommentDetailUI", "isRemindInfoValid called with: remindInfo.ADGroupId = [" + kc5Var.f403035d + "] remindInfo.ADGroupId64 = [" + kc5Var.f403040i + "]", null);
            SnsMethodCalculate.markEndTimeMs("isRemindInfoValid", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return false;
        }
        nh5 nh5Var = kc5Var.f403038g;
        if (nh5Var == null || !nh5Var.f405661g) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsCommentDetailUI", "isRemindInfoValid called with: paidInfo is blank!", null);
            SnsMethodCalculate.markEndTimeMs("isRemindInfoValid", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return false;
        }
        nh5 nh5Var2 = kc5Var.f403039h;
        if (nh5Var2 != null && nh5Var2.f405661g) {
            SnsMethodCalculate.markEndTimeMs("isRemindInfoValid", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsCommentDetailUI", "isRemindInfoValid called with: extraInfo is blank!", null);
        SnsMethodCalculate.markEndTimeMs("isRemindInfoValid", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return false;
    }

    public void B7(SnsInfo snsInfo) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("refreshAdComplianceView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("refreshAdComplianceView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return;
        }
        if (snsInfo.isAd() && ((i16 = this.Y) == 2 || i16 == 3 || i16 == 4 || i16 == 5)) {
            if (this.f157147t2 == null) {
                this.f157147t2 = new cr3.k(this.f157144s2, this.f157142s, false);
            }
            int i17 = this.Y;
            if (i17 == 3 || i17 == 4 || i17 == 5) {
                this.f157147t2.h(getContext(), snsInfo, cr3.k.e(this.Y, this.f157141r2), is4.a.b(getContext(), 1));
            } else if (i17 == 2) {
                this.f157147t2.g(getContext(), snsInfo, cr3.k.e(this.Y, this.f157141r2));
            }
        }
        SnsMethodCalculate.markEndTimeMs("refreshAdComplianceView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final void C7(jx3.l lVar) {
        SnsMethodCalculate.markStartTimeMs("refreshCommentError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        View viewFindViewById = findViewById(R.id.na6);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "refreshCommentError", "(Lcom/tencent/mm/plugin/sns/snstimeline/SnsFailComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "refreshCommentError", "(Lcom/tencent/mm/plugin/sns/snstimeline/SnsFailComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = findViewById(R.id.na7);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "refreshCommentError", "(Lcom/tencent/mm/plugin/sns/snstimeline/SnsFailComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "refreshCommentError", "(Lcom/tencent/mm/plugin/sns/snstimeline/SnsFailComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = (TextView) findViewById(R.id.l0_);
        int i16 = lVar.f284540f;
        if (i16 == 2) {
            textView.setText(R.string.je9);
        } else if (i16 == 1 || i16 == 5) {
            textView.setText(R.string.je_);
        } else if (i16 == 20 || i16 == 21) {
            textView.setText(R.string.md0);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(lVar.f284541g) && !com.tencent.mm.sdk.platformtools.x8.K0(lVar.f284542h)) {
            TextView textView2 = (TextView) findViewById(R.id.n87);
            textView2.setVisibility(0);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(lVar.f284542h);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(lVar.f284541g);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).vb(this, arrayList3, lVar.f284541g, arrayList4, textView2);
        } else if (com.tencent.mm.sdk.platformtools.x8.J0(textView.getText())) {
            View viewFindViewById3 = findViewById(R.id.na6);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "refreshCommentError", "(Lcom/tencent/mm/plugin/sns/snstimeline/SnsFailComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "refreshCommentError", "(Lcom/tencent/mm/plugin/sns/snstimeline/SnsFailComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markStartTimeMs("updateUnreadErrorNotify", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        ((rd5.t0) rd5.t0.f344539d).B(new AnonymousClass66(this));
        SnsMethodCalculate.markEndTimeMs("updateUnreadErrorNotify", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("refreshCommentError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final void D7(SnsInfo snsInfo, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("refreshCommonShakeView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        try {
            if (this.B2 && CommonShakeLogic.d(snsInfo) && i17 == 2) {
                if (this.A2 == null) {
                    v7();
                }
                CommonShakeLogic commonShakeLogic = this.A2;
                if (commonShakeLogic != null) {
                    commonShakeLogic.j(snsInfo, snsInfo.getAdInfo().commonShakeInfo, 0, i16);
                }
            } else {
                CommonShakeLogic commonShakeLogic2 = this.A2;
                if (commonShakeLogic2 != null) {
                    commonShakeLogic2.j(snsInfo, null, 0, i16);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "refreshCommonShakeView, exp=" + e16, null);
            pw3.p.c("refreshCommonShakeView, photoAdItem", e16);
        }
        SnsMethodCalculate.markEndTimeMs("refreshCommonShakeView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final void E7(View view) {
        SnsMethodCalculate.markStartTimeMs("removePageHeaderView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        this.f157136q.removeHeaderView(view);
        SnsMethodCalculate.markEndTimeMs("removePageHeaderView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public void F7(int i16) {
        SnsMethodCalculate.markStartTimeMs("reportSnsFeedDetailPageBlankState", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        HashMap map = new HashMap();
        map.put("page_name", "SnsFeedDetailPageBlankState");
        map.put("sns_feed_id", this.E);
        map.put("blank_rsn", Integer.valueOf(i16));
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        qq1.c cVar = qq1.c.MainUI;
        ((kq1.a) vVar).qc(50302, "page_in", map, 36244);
        SnsMethodCalculate.markEndTimeMs("reportSnsFeedDetailPageBlankState", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final void G7(String str, i24 i24Var, ArrayList arrayList) {
        SnsMethodCalculate.markStartTimeMs("savePhotoPostInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (fz3.d.f234378a.u()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new jx3.a0((String) it.next(), null, false));
            }
            jx3.z.f284578a.a(str, new jx3.b0(jx3.c0.f284500d, arrayList2, null, 0, null, i24Var, true));
        }
        SnsMethodCalculate.markEndTimeMs("savePhotoPostInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final void H7(boolean z16) {
        zx3.p pVar;
        SnsMethodCalculate.markStartTimeMs("scrollDown", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        this.B = false;
        if (this.f157165z.v()) {
            this.f157165z.D(0);
            this.f157165z.o();
            SnsInfo snsInfoN7 = n7(false);
            String strP7 = p7(snsInfoN7);
            if (snsInfoN7 != null && snsInfoN7.isFireworkCheerAd()) {
                zx3.c cVar = snsInfoN7.getAdXml().adSocialInfo;
                if (cVar != null && (pVar = cVar.f447926m) != null && !com.tencent.mm.sdk.platformtools.x8.K0(pVar.b())) {
                    strP7 = cVar.f447926m.b();
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "firework ad scrollDown: reset comment " + strP7, null);
            }
            this.f157165z.setCommentHint(strP7);
        }
        this.f157165z.N(false);
        if (z16) {
            ListView listView = this.f157136q;
            ArrayList arrayList = new ArrayList();
            arrayList.add(listView);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "scrollDown", "(Z)V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
            com.tencent.mm.sdk.platformtools.m.a((ListView) arrayList.get(0));
            ie0.a.f(obj, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "scrollDown", "(Z)V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
        }
        SnsMethodCalculate.markEndTimeMs("scrollDown", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final void I7() {
        SnsMethodCalculate.markStartTimeMs("scrollToKeyBoard", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (keyboardState() == 1 || this.f157165z.u()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "scrollToKeyBoard: run", null);
            this.f157110c2.run();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "scrollToKeyBoard: waitForKeyBoardUp", null);
        }
        SnsMethodCalculate.markEndTimeMs("scrollToKeyBoard", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final void J7() {
        SnsMethodCalculate.markStartTimeMs("setCommentContainerGone", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        View view = this.f157139r;
        if (view == null || view.getVisibility() == 8) {
            SnsMethodCalculate.markEndTimeMs("setCommentContainerGone", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return;
        }
        this.f157139r.startAnimation(this.f157151v);
        this.f157151v.setAnimationListener(new Animation.AnimationListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.61
            public AnonymousClass61() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$61");
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                if (SnsCommentDetailUI.S6(snsCommentDetailUI) != null) {
                    SnsCommentDetailUI.S6(snsCommentDetailUI).clearAnimation();
                    View viewS6 = SnsCommentDetailUI.S6(snsCommentDetailUI);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewS6, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$61", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewS6.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewS6, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$61", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$61");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$61");
                SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$61");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$61");
                SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$61");
            }
        });
        SnsMethodCalculate.markEndTimeMs("setCommentContainerGone", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K7(com.tencent.mm.plugin.sns.storage.SnsInfo r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.K7(com.tencent.mm.plugin.sns.storage.SnsInfo, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L7(com.tencent.mm.protocal.protobuf.SnsObject r13, com.tencent.mm.plugin.sns.storage.SnsInfo r14) {
        /*
            r12 = this;
            java.lang.String r0 = "setGroupIcon"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            android.view.View r2 = r12.f157116g
            r3 = 2131297015(0x7f0902f7, float:1.8211963E38)
            android.view.View r2 = r2.findViewById(r3)
            if (r2 != 0) goto L1f
            r13 = 0
            java.lang.String r14 = "MicroMsg.SnsCommentDetailUI"
            java.lang.String r2 = "[setGroupIcon] failed, view not found"
            com.tencent.mm.sdk.platformtools.m2.j(r14, r2, r13)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        L1f:
            r3 = 0
            if (r13 == 0) goto La4
            java.lang.String r4 = r12.I
            if (r4 == 0) goto La4
            java.lang.String r5 = r13.Username
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto La4
            pw3.c1 r4 = pw3.d1.f331405a
            java.lang.String r5 = "checkEnableShowGroupIconBySnsObject"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
            boolean r7 = r4.e(r13)
            if (r7 != 0) goto L46
            boolean r13 = r4.c(r13)
            if (r13 == 0) goto L44
            goto L46
        L44:
            r13 = r3
            goto L47
        L46:
            r13 = 1
        L47:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            if (r13 == 0) goto La4
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.lang.ThreadLocal r4 = je0.c.f279565a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r13.add(r4)
            java.util.Collections.reverse(r13)
            java.lang.Object[] r5 = r13.toArray()
            java.lang.String r6 = "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI"
            java.lang.String r7 = "setGroupIcon"
            java.lang.String r8 = "(Lcom/tencent/mm/protocal/protobuf/SnsObject;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            r4 = r2
            ie0.a.d(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r13 = r13.get(r3)
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            r2.setVisibility(r13)
            java.lang.String r5 = "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI"
            java.lang.String r6 = "setGroupIcon"
            java.lang.String r7 = "(Lcom/tencent/mm/protocal/protobuf/SnsObject;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r4 = r2
            ie0.a.f(r4, r5, r6, r7, r8, r9, r10)
            int r13 = r14.localid
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r2.setTag(r13)
            com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$$k r13 = new com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$$k
            r13.<init>()
            r2.setOnClickListener(r13)
            goto Lec
        La4:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.lang.ThreadLocal r14 = je0.c.f279565a
            r14 = 8
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r13.add(r14)
            java.util.Collections.reverse(r13)
            java.lang.Object[] r5 = r13.toArray()
            java.lang.String r6 = "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI"
            java.lang.String r7 = "setGroupIcon"
            java.lang.String r8 = "(Lcom/tencent/mm/protocal/protobuf/SnsObject;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            r4 = r2
            ie0.a.d(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r13 = r13.get(r3)
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            r2.setVisibility(r13)
            java.lang.String r5 = "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI"
            java.lang.String r6 = "setGroupIcon"
            java.lang.String r7 = "(Lcom/tencent/mm/protocal/protobuf/SnsObject;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r4 = r2
            ie0.a.f(r4, r5, r6, r7, r8, r9, r10)
        Lec:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.L7(com.tencent.mm.protocal.protobuf.SnsObject, com.tencent.mm.plugin.sns.storage.SnsInfo):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1536:0x0c4f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:1388:0x0646. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1332:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:1333:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:1336:0x036e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1339:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:1342:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:1345:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:1348:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:1351:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:1352:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:1355:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:1356:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:1363:0x0611 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1392:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:1397:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:1415:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:1419:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:1420:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:1424:0x07d3  */
    /* JADX WARN: Removed duplicated region for block: B:1460:0x0955  */
    /* JADX WARN: Removed duplicated region for block: B:1664:0x10e1  */
    /* JADX WARN: Removed duplicated region for block: B:1681:0x120d  */
    /* JADX WARN: Removed duplicated region for block: B:1750:0x165d  */
    /* JADX WARN: Removed duplicated region for block: B:1779:0x189c  */
    /* JADX WARN: Removed duplicated region for block: B:1965:0x20c0  */
    /* JADX WARN: Removed duplicated region for block: B:1968:0x20d7  */
    /* JADX WARN: Removed duplicated region for block: B:1969:0x212d  */
    /* JADX WARN: Removed duplicated region for block: B:1972:0x217e  */
    /* JADX WARN: Removed duplicated region for block: B:1976:0x2196  */
    /* JADX WARN: Removed duplicated region for block: B:2134:0x29c3  */
    /* JADX WARN: Removed duplicated region for block: B:2151:0x2a5d  */
    /* JADX WARN: Removed duplicated region for block: B:2174:0x2b3b  */
    /* JADX WARN: Removed duplicated region for block: B:2220:0x2d00  */
    /* JADX WARN: Removed duplicated region for block: B:2226:0x2d0f  */
    /* JADX WARN: Removed duplicated region for block: B:2229:0x2d65  */
    /* JADX WARN: Removed duplicated region for block: B:2230:0x2d6e  */
    /* JADX WARN: Removed duplicated region for block: B:2303:0x2ee3  */
    /* JADX WARN: Removed duplicated region for block: B:2327:0x2f72  */
    /* JADX WARN: Removed duplicated region for block: B:2342:0x2ff2  */
    /* JADX WARN: Removed duplicated region for block: B:2348:0x3041  */
    /* JADX WARN: Removed duplicated region for block: B:2350:0x3057  */
    /* JADX WARN: Removed duplicated region for block: B:2362:0x314c  */
    /* JADX WARN: Removed duplicated region for block: B:2365:0x3158  */
    /* JADX WARN: Removed duplicated region for block: B:2370:0x317f  */
    /* JADX WARN: Removed duplicated region for block: B:2376:0x318f  */
    /* JADX WARN: Removed duplicated region for block: B:2384:0x31c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:2388:0x31e4  */
    /* JADX WARN: Removed duplicated region for block: B:2393:0x3220  */
    /* JADX WARN: Removed duplicated region for block: B:2396:0x3256  */
    /* JADX WARN: Removed duplicated region for block: B:2399:0x3272  */
    /* JADX WARN: Removed duplicated region for block: B:2400:0x32a0  */
    /* JADX WARN: Removed duplicated region for block: B:2403:0x32b8 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:2404:0x32bd  */
    /* JADX WARN: Removed duplicated region for block: B:2409:0x32d4  */
    /* JADX WARN: Removed duplicated region for block: B:2426:0x3373  */
    /* JADX WARN: Removed duplicated region for block: B:2434:0x3408  */
    /* JADX WARN: Removed duplicated region for block: B:2437:0x34a9  */
    /* JADX WARN: Removed duplicated region for block: B:2439:0x34ad  */
    /* JADX WARN: Removed duplicated region for block: B:2442:0x34b5  */
    /* JADX WARN: Removed duplicated region for block: B:2449:0x34cf  */
    /* JADX WARN: Removed duplicated region for block: B:2454:0x3529  */
    /* JADX WARN: Removed duplicated region for block: B:2456:0x3575  */
    /* JADX WARN: Removed duplicated region for block: B:2460:0x35cb  */
    /* JADX WARN: Removed duplicated region for block: B:2462:0x35e0  */
    /* JADX WARN: Removed duplicated region for block: B:2464:0x35f5  */
    /* JADX WARN: Removed duplicated region for block: B:2468:0x363d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean M7() throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 13994
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.M7():boolean");
    }

    public final boolean N7(List list, boolean z16) throws Resources.NotFoundException {
        String str;
        Boolean bool;
        SnsInfo snsInfoN7;
        SnsMethodCalculate.markStartTimeMs("setLikedHeader", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        int iD = com.tencent.mm.sdk.platformtools.j.d(this, 32.0f);
        int iD2 = com.tencent.mm.sdk.platformtools.j.d(this, 6.0f);
        com.tencent.mm.sdk.platformtools.j.d(this, 10.0f);
        com.tencent.mm.sdk.platformtools.j.d(this, 17.0f);
        if (this.f157126m == null) {
            SnsMethodCalculate.markEndTimeMs("setLikedHeader", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("guessWidth", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        float width = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getWidth() - (getResources().getDimension(R.dimen.i_) * 2.0f);
        SnsMethodCalculate.markEndTimeMs("guessWidth", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (list.size() <= 0) {
            if (this.f157126m.getParent() != null) {
                this.f157126m.setVisibility(8);
            }
            this.f157126m.removeAllViews();
            this.f157126m.setVisibility(8);
            this.f157132p.setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("setLikedHeader", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return false;
        }
        this.f157126m.removeAllViews();
        this.f157126m.setVisibility(0);
        if (this.Y == 10) {
            if (this.f157137q1 && (snsInfoN7 = n7(false)) != null && this.I.equals(snsInfoN7.getUserName())) {
                this.f157126m.setBackgroundResource(R.drawable.c64);
            } else {
                this.f157126m.setBackgroundResource(R.drawable.c63);
            }
        } else if (this.Q1) {
            this.f157126m.setBackgroundResource(R.drawable.a5c);
        } else {
            this.f157126m.setBackgroundResource(R.drawable.adw);
        }
        this.f157126m.setPadding(0, iD2, 0, iD2);
        ImageView imageView = new ImageView(getContext());
        SnsInfo snsInfoN72 = n7(true);
        if (snsInfoN72 != null && snsInfoN72.isFireworkCheerAd()) {
            this.f157126m.setBackground(null);
        }
        if (this.Y == 10) {
            imageView.setImageResource(R.raw.friendactivity_likeicon_golden);
        } else if (snsInfoN72 == null || !snsInfoN72.isSocialAttitudeAd()) {
            int iH = is4.a.h(getContext(), R.dimen.cs);
            AppCompatActivity context = getContext();
            boolean z17 = this.Q1;
            SnsMethodCalculate.markStartTimeMs("getLikeIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
            Drawable drawableP = pw3.d1.f331405a.p(context, z17, iH, iH);
            SnsMethodCalculate.markEndTimeMs("getLikeIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
            imageView.setImageDrawable(drawableP);
        } else {
            String strF = snsInfoN72.getAdXml().adSocialInfo.cheerIcon;
            if (com.tencent.mm.ui.oj.C() && !com.tencent.mm.sdk.platformtools.x8.K0(snsInfoN72.getAdXml().adSocialInfo.cheerIconDark)) {
                strF = snsInfoN72.getAdXml().adSocialInfo.cheerIconDark;
            }
            if (snsInfoN72.isFireworkCheerAd()) {
                Boolean bool2 = (Boolean) iv3.e4.f272785d.c(bv3.d0.c(snsInfoN72));
                if (bool2 == null || !bool2.booleanValue()) {
                    strF = snsInfoN72.getAdXml().adSocialInfo.f447926m.f();
                    if (com.tencent.mm.ui.oj.C() && !com.tencent.mm.sdk.platformtools.x8.K0(snsInfoN72.getAdXml().adSocialInfo.f447926m.g())) {
                        strF = snsInfoN72.getAdXml().adSocialInfo.f447926m.g();
                    }
                } else {
                    strF = snsInfoN72.getAdXml().adSocialInfo.f447926m.d();
                    if (com.tencent.mm.ui.oj.C() && !com.tencent.mm.sdk.platformtools.x8.K0(snsInfoN72.getAdXml().adSocialInfo.f447926m.e())) {
                        strF = snsInfoN72.getAdXml().adSocialInfo.f447926m.e();
                    }
                }
            }
            imageView.setTag(R.id.n5q, strF);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "attitudeAd like icon url = " + strF, null);
            DownloadCallback downloadCallback = new DownloadCallback(imageView, strF);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iD, iD);
            layoutParams.topMargin = iD2;
            int iB = (iD - is4.a.b(getContext(), 16)) / 2;
            imageView.setPadding(iB, iB, iB, iB);
            layoutParams.gravity = 49;
            imageView.setLayoutParams(layoutParams);
            bv3.m.g(strF, downloadCallback);
        }
        int iH2 = is4.a.h(getContext(), R.dimen.cs);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iH2, iH2);
        layoutParams2.leftMargin = is4.a.h(getContext(), R.dimen.aaj);
        layoutParams2.rightMargin = is4.a.h(getContext(), R.dimen.bn);
        layoutParams2.topMargin = ((iD - iH2) / 2) + iD2;
        layoutParams2.gravity = 48;
        if (snsInfoN72 == null || !snsInfoN72.isSocialAttitudeAd()) {
            imageView.setLayoutParams(layoutParams2);
        }
        imageView.setClickable(false);
        imageView.setFocusable(false);
        this.f157126m.addView(imageView);
        int iB2 = (int) (width - is4.a.b(getContext(), 34));
        int i16 = iD2 + iD;
        int i17 = iB2 / i16;
        if (iB2 % i16 > iD) {
            i17++;
        }
        x0 x0Var = new x0(getContext());
        x0Var.setClipChildren(false);
        x0Var.setClipToPadding(false);
        x0Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        x0Var.setLineMaxCounte(i17);
        for (int i18 = 0; i18 < list.size(); i18++) {
            mv5 mv5Var = (mv5) list.get(i18);
            String strS = nt0.w1.s();
            if (i18 <= 0 || snsInfoN72 == null || !snsInfoN72.isFireworkCheerAd() || (str = mv5Var.f405204d) == null || !str.equals(strS) || ((bool = (Boolean) iv3.e4.f272785d.c(bv3.d0.c(snsInfoN72))) != null && bool.booleanValue())) {
                ImageView storyTouchImageView = new StoryTouchImageView(getContext(), null);
                storyTouchImageView.setContentDescription(String.format(getString(R.string.j1u), mv5Var.f405205e));
                storyTouchImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                storyTouchImageView.setImageResource(R.drawable.ady);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(iD, iD);
                layoutParams3.setMargins(0, iD2, iD2, 0);
                storyTouchImageView.setLayoutParams(layoutParams3);
                storyTouchImageView.setTag(mv5Var.f405204d);
                storyTouchImageView.setTag(R.id.n3k, Boolean.FALSE);
                boolean zI = fz3.d.f234378a.i();
                if (i18 == 0 && pw3.l0.M(snsInfoN72, mv5Var)) {
                    storyTouchImageView.setTag(R.id.n3k, Boolean.TRUE);
                    if (!com.tencent.mm.plugin.sns.ui.widget.q2.l(storyTouchImageView, snsInfoN72, mv5Var.f405204d)) {
                        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).da(storyTouchImageView, mv5Var.f405204d, zI);
                    }
                } else {
                    ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).da(storyTouchImageView, mv5Var.f405204d, zI);
                }
                storyTouchImageView.setOnClickListener(this.f157113e2);
                x0Var.addView(storyTouchImageView);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "isFireworkCheerAd likeList skip " + i18 + " !", null);
            }
        }
        this.f157126m.addView(x0Var);
        this.f157132p.setVisibility(z16 ? 8 : 0);
        SnsMethodCalculate.markEndTimeMs("setLikedHeader", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return true;
    }

    public final View O7(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("setSecurityPassTipsView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        View viewB = az3.c.f10471a.b(getContext(), snsInfo.getLocalid(), null);
        i7(viewB);
        h7(8);
        SnsCommentDetailUI$$i snsCommentDetailUI$$i = new SnsCommentDetailUI$$i(this, viewB);
        SnsMethodCalculate.markStartTimeMs("setClickCallback", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        az3.c.f10473c = snsCommentDetailUI$$i;
        SnsMethodCalculate.markEndTimeMs("setClickCallback", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        SnsMethodCalculate.markEndTimeMs("setSecurityPassTipsView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return viewB;
    }

    public final boolean P7(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("shouldHideCommentEntrance", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        boolean z16 = !pw3.d1.f331405a.j(snsInfo);
        SnsMethodCalculate.markEndTimeMs("shouldHideCommentEntrance", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return z16;
    }

    @Override // cw3.i0
    public void Q2(String str, boolean z16, int i16, cw3.z zVar) {
        SnsMethodCalculate.markStartTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final void Q7() {
        SnsMethodCalculate.markStartTimeMs("updateMusicPlaystate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        ImageView imageView = this.L;
        if (imageView == null) {
            SnsMethodCalculate.markEndTimeMs("updateMusicPlaystate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return;
        }
        imageView.setPressed(false);
        if (vk.c(this.Q, null)) {
            this.L.setImageResource(R.drawable.as6);
        } else {
            this.L.setImageResource(R.drawable.as8);
        }
        SnsMethodCalculate.markEndTimeMs("updateMusicPlaystate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final void R7(boolean z16, PhotosContent photosContent, int i16) {
        SnsMethodCalculate.markStartTimeMs("updateSnsImageTag", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (photosContent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "updateSnsImageTag, photosContent is null", null);
            SnsMethodCalculate.markEndTimeMs("updateSnsImageTag", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return;
        }
        int i17 = sk.f160586d[i16];
        for (int i18 = 0; i18 < i17; i18++) {
            TagImageView tagImageViewG = photosContent.g(i18);
            if (tagImageViewG != null) {
                Object tag = tagImageViewG.getTag();
                if (tag instanceof qh) {
                    qh qhVar = (qh) tag;
                    if (z16) {
                        qhVar.f160380h = this.f157164y2;
                    } else {
                        qhVar.f160380h = null;
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateSnsImageTag", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    @Override // cw3.i0
    public void W5(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    @Override // cw3.i0
    public void X3(String str, String str2, boolean z16, int i16, cw3.z zVar, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onOtherAddSize", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("onOtherAddSize", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final void f7(PhotosContent photosContent, int i16, SnsInfo snsInfo) {
        ImageView imageViewA;
        SnsMethodCalculate.markStartTimeMs("addAdActionIconForPics", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (photosContent == null || i16 <= 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "photosContent == null or imgNums <= 1", null);
            SnsMethodCalculate.markEndTimeMs("addAdActionIconForPics", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return;
        }
        try {
            int iB = is4.a.b(getContext(), 20);
            int i17 = 0;
            for (int i18 = 0; i18 < i16; i18++) {
                if (photosContent.g(i18).getVisibility() == 8) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "current index " + i18 + " imageView is a placeholder, so visibility is gone", null);
                } else {
                    int iQ = pw3.l0.q(snsInfo, s7(), i17);
                    if ((iQ == 1 || iQ == 2) && (imageViewA = qu3.y0.a(getContext(), photosContent, i18, iB)) != null) {
                        if (iQ == 1) {
                            imageViewA.setImageDrawable(is4.a.i(getContext(), R.drawable.bpt));
                        } else if (iQ == 2) {
                            imageViewA.setImageResource(R.drawable.csw);
                        }
                        imageViewA.setVisibility(0);
                        photosContent.addView(imageViewA);
                    }
                    i17++;
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("addAdActionIconForPics", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "finish: ", null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.E)) {
            Intent intent = new Intent();
            intent.putExtra("result_forbid_access", this.E1);
            intent.putExtra("result_access_sns_id", com.tencent.mm.plugin.sns.storage.r2.n(this.E));
            setResult(-1, intent);
        }
        super.finish();
        SnsMethodCalculate.markEndTimeMs("finish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final void g7(PhotosContent photosContent, int i16) {
        SnsMethodCalculate.markStartTimeMs("addAdWeAppIcon", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (photosContent == null) {
            SnsMethodCalculate.markEndTimeMs("addAdWeAppIcon", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return;
        }
        try {
            ImageView imageView = new ImageView(getContext());
            int iB = is4.a.b(getContext(), 24);
            int iB2 = is4.a.b(getContext(), 4);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iB, iB);
            layoutParams.leftMargin = iB2;
            layoutParams.topMargin = iB2;
            imageView.setImageResource(i16);
            imageView.setLayoutParams(layoutParams);
            photosContent.addView(imageView);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("addAdWeAppIcon", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return R.layout.cr0;
    }

    public final View h7(int i16) {
        SnsMethodCalculate.markStartTimeMs("addEmptyMarginView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        AbsListView.LayoutParams layoutParams = new AbsListView.LayoutParams(-1, com.tencent.mm.sdk.platformtools.j.d(this, i16));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutParams(layoutParams);
        i7(linearLayout);
        SnsMethodCalculate.markEndTimeMs("addEmptyMarginView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return linearLayout;
    }

    public final void i7(View view) {
        SnsMethodCalculate.markStartTimeMs("addPageHeaderView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        this.f157136q.addHeaderView(view);
        SnsMethodCalculate.markEndTimeMs("addPageHeaderView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:454:0x0890  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x08da  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x09c1  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0a13  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0ac3  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0ae0  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0b37  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0b6b  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0b6d  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0c15  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0c4e  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0cfc  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 3348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.initView():void");
    }

    public final void j7(SnsInfo snsInfo, PhotosContent photosContent, int i16) {
        View view;
        SnsMethodCalculate.markStartTimeMs("checkShowStatusIcon", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (snsInfo != null && snsInfo.isAd() && i16 == 2) {
            try {
                ADXml adXml = snsInfo.getAdXml();
                if (adXml != null && adXml.isShowPlayIconOnCover()) {
                    View viewFindViewById = photosContent.findViewById(R.id.nhu);
                    if (viewFindViewById != null) {
                        try {
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(0);
                            Collections.reverse(arrayList);
                            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "checkShowStatusIcon", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/ui/PhotosContent;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "checkShowStatusIcon", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/ui/PhotosContent;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) photosContent.f(0).getLayoutParams();
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
                            int i17 = ((layoutParams.width / 2) - (layoutParams2.width / 2)) + layoutParams.leftMargin;
                            int i18 = ((layoutParams.height / 2) - (layoutParams2.height / 2)) + layoutParams.topMargin;
                            if (i17 != layoutParams2.leftMargin || i18 != layoutParams2.topMargin) {
                                layoutParams2.leftMargin = i17;
                                layoutParams2.topMargin = i18;
                                viewFindViewById.setLayoutParams(layoutParams2);
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            view = viewFindViewById;
                            if (view != null) {
                                ArrayList arrayList2 = new ArrayList();
                                ThreadLocal threadLocal2 = je0.c.f279565a;
                                arrayList2.add(8);
                                Collections.reverse(arrayList2);
                                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "checkShowStatusIcon", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/ui/PhotosContent;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "checkShowStatusIcon", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/ui/PhotosContent;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            }
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "checkShowStatusIcon exp=" + th.toString(), null);
                            SnsMethodCalculate.markEndTimeMs("checkShowStatusIcon", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        }
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                view = null;
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkShowStatusIcon", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final boolean k7(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("checkSnsInfoInvalidShow", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (snsInfo != null) {
            SnsMethodCalculate.markEndTimeMs("checkSnsInfoInvalidShow", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "checkSnsInfoInvalidShow: info null, snsId:%s, localSnsId=%s, forbidAccess=%b", this.E, this.F, Boolean.valueOf(this.E1));
        if (!this.E1) {
            finish();
        }
        SnsMethodCalculate.markEndTimeMs("checkSnsInfoInvalidShow", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int keyboardState() {
        SnsMethodCalculate.markStartTimeMs("keyboardState", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        uy3.b bVar = this.G1;
        if (bVar == null || !bVar.b()) {
            int iKeyboardState = super.keyboardState();
            SnsMethodCalculate.markEndTimeMs("keyboardState", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return iKeyboardState;
        }
        uy3.b bVar2 = this.G1;
        bVar2.getClass();
        SnsMethodCalculate.markStartTimeMs("getDelegateKeyBoardState", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
        int i16 = bVar2.f376911g;
        SnsMethodCalculate.markEndTimeMs("getDelegateKeyBoardState", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
        SnsMethodCalculate.markEndTimeMs("keyboardState", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return i16;
    }

    public final void l7(SnsInfo snsInfo, TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("checkSnsThumbNeedFallbackAvif", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (snsInfo == null || !snsInfo.isAd() || timeLineObject == null) {
            SnsMethodCalculate.markEndTimeMs("checkSnsThumbNeedFallbackAvif", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return;
        }
        r50 r50Var = timeLineObject.ContentObj;
        if (r50Var != null && !bv3.b0.b(r50Var.f408750h)) {
            Iterator it = timeLineObject.ContentObj.f408750h.iterator();
            while (it.hasNext()) {
                or3.a.g((q84) it.next());
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkSnsThumbNeedFallbackAvif", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final void m7(View view) {
        SnsMethodCalculate.markStartTimeMs("closeCommentView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        view.clearAnimation();
        view.startAnimation(this.f157151v);
        this.f157151v.setAnimationListener(new Animation.AnimationListener(this) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.64

            /* renamed from: a */
            public final /* synthetic */ View f157305a;

            public AnonymousClass64(SnsCommentDetailUI this, View view2) {
                view = view2;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$64");
                View view2 = view;
                if (view2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$64", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$64", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$64");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$64");
                SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$64");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$64");
                SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$64");
            }
        });
        SnsMethodCalculate.markEndTimeMs("closeCommentView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public SnsInfo n7(boolean z16) {
        SnsInfo snsInfoG1;
        SnsMethodCalculate.markStartTimeMs("fixId", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.F)) {
            snsInfoG1 = com.tencent.mm.plugin.sns.model.l4.ic().g1(this.E);
            if (k7(snsInfoG1)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "fixId: info null, localSnsId empty, snsId:%s, try finish", this.E);
                SnsMethodCalculate.markEndTimeMs("fixId", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                return null;
            }
            String localid = snsInfoG1.getLocalid();
            this.F = localid;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "fixId: update localSnsId=%s", localid);
        } else {
            snsInfoG1 = com.tencent.mm.plugin.sns.storage.g1.b(this.F);
            if (snsInfoG1 == null) {
                if (z16) {
                    co.a.makeText(this, R.string.jcs, 0).show();
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "fixId: info null, localSnsId:%s, try finish", this.F);
                finish();
                SnsMethodCalculate.markEndTimeMs("fixId", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                return null;
            }
            String snsId = snsInfoG1.getSnsId();
            this.E = snsId;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "fixId: update snsId=%s", snsId);
        }
        SnsMethodCalculate.markEndTimeMs("fixId", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return snsInfoG1;
    }

    public final ADInfo o7(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return null;
        }
        if (s7() == 2) {
            ADInfo atAdInfo = snsInfo.getAtAdInfo();
            SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return atAdInfo;
        }
        ADInfo adInfo = snsInfo.getAdInfo();
        SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return adInfo;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        com.tencent.mm.plugin.sns.ui.listener.c cVar;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "onAcvityResult requestCode:" + i16, null);
        if (i16 == 15) {
            com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f157158x0;
            if (iVar != null && (cVar = iVar.f159803k) != null) {
                cVar.q(i16, i17, intent);
            }
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return;
        }
        if (i16 == 16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "REQUEST_CODE_FOR_FULLSCREEN", null);
            FullScreenHelperEvent fullScreenHelperEvent = new FullScreenHelperEvent();
            fullScreenHelperEvent.f51699g.getClass();
            fullScreenHelperEvent.e();
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return;
        }
        if (i16 != 2333) {
            if (i16 == 26) {
                this.f157165z.G(i17, intent);
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                return;
            }
            if (i17 != -1) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                return;
            }
            if (i16 == 1 && i17 == -1) {
                Cursor cursorManagedQuery = managedQuery(intent.getData(), null, null, null, null);
                if (cursorManagedQuery.moveToFirst()) {
                    Intent intent2 = new Intent("android.intent.action.EDIT", Uri.parse("content://com.android.contacts/contacts/" + cursorManagedQuery.getString(cursorManagedQuery.getColumnIndexOrThrow("_id"))));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent2);
                    Collections.reverse(arrayList);
                    ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList.get(0));
                    ie0.a.f(this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            }
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return;
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra("Select_Contact");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                String[] strArrSplit = stringExtra.split(",");
                if (strArrSplit.length > 0) {
                    this.f157165z.L();
                    p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                    String str = strArrSplit[0];
                    ((o53.a) u0Var).getClass();
                    String strC = nt0.x1.c(str);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
                        this.f157165z.o();
                        this.f157165z.setText("@" + strC + " ");
                        this.f157165z.setCommentAtPrefix("@" + strC + " ");
                        this.f157165z.setCommentInfo(new mv5());
                        this.f157165z.getCommentInfo().f405204d = strArrSplit[0];
                        this.f157165z.setCommentFlag(8);
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        qw qwVar;
        View view;
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        super.onConfigurationChanged(configuration);
        SnsInfo snsInfoA = com.tencent.mm.plugin.sns.storage.g1.a(this.E);
        SnsObject snsObjectF = com.tencent.mm.plugin.sns.model.s5.f(snsInfoA);
        N7(snsObjectF.LikeUserList, snsObjectF.CommentUserList.isEmpty());
        SnsDetailLuckyHeader snsDetailLuckyHeader = this.f157130o;
        if (snsDetailLuckyHeader != null) {
            snsDetailLuckyHeader.b(snsInfoA, this.f157158x0);
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        Point point = new Point();
        point.x = displayMetrics.widthPixels;
        point.y = displayMetrics.heightPixels;
        com.tencent.mm.plugin.sns.model.l4.Md(point);
        if (this.f157141r2 != null) {
            int iRa = com.tencent.mm.plugin.sns.model.l4.Ra();
            this.W = iRa;
            this.f157141r2.setParentImageViewWidth(iRa);
        }
        ry3.v vVar = this.Z;
        if (vVar != null) {
            vVar.e(configuration);
        }
        if (snsInfoA != null && snsInfoA.isAd() && (qwVar = this.f157164y2) != null) {
            SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
            if (qwVar.A == null || (view = qwVar.f160408l) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineAdView", "onConfigurationChanged, snsInfo or view is null", null);
                SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
            } else if (view.getContext() == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineAdView", "onConfigurationChanged, context is null", null);
                SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
            } else if (qwVar.f160420x == 0) {
                SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineAdView", "onConfigurationChanged, snsId is " + pw3.x0.y0(qwVar.A), null);
                com.tencent.mm.plugin.sns.ad.widget.adpag.c cVar = qwVar.M;
                if (cVar != null) {
                    SnsMethodCalculate.markStartTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdGeneralPAGLogic");
                    com.tencent.mm.plugin.sns.ad.widget.adpag.y yVar = cVar.f153566b;
                    if (yVar != null) {
                        SnsMethodCalculate.markStartTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                        yVar.c(new com.tencent.mm.plugin.sns.ad.widget.adpag.i(yVar, view));
                        SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                    }
                    SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdGeneralPAGLogic");
                }
                dv3.v vVar2 = qwVar.N;
                if (vVar2 != null) {
                    SnsMethodCalculate.markStartTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic");
                    dv3.t tVar = vVar2.f216531b;
                    if (tVar != null) {
                        SnsMethodCalculate.markStartTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                        tVar.c(new dv3.a(tVar, view));
                        SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                    }
                    SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic");
                }
                SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Exception {
        int intExtra;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        com.tencent.mm.ui.oj.r0(this);
        qo4.l1.f(this);
        super.onCreate(bundle);
        SnsMethodCalculate.markStartTimeMs("checkUseNew", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_USE_NEW_GALLERY_FOOTER_INT_SYNC, 0);
        if (iR == 0) {
            iR = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_enhance_like_gallery, 2);
        }
        if (iR == 1) {
            this.f157112e = false;
        } else {
            this.f157112e = true;
        }
        SnsMethodCalculate.markEndTimeMs("checkUseNew", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        ((q14.f) bv4.n0.c(q14.f.class)).getClass();
        s14.b bVar = s14.b.f351444b;
        this.f157163y1 = bVar.f(q14.g.TimeLine_Comment);
        ((q14.f) bv4.n0.c(q14.f.class)).getClass();
        this.f157166z1 = bVar.f(q14.g.TimeLine_Like);
        com.tencent.mm.ui.t0.a(this, true);
        setNavigationbarColor(getContext().getResources().getColor(R.color.BW_97));
        com.tencent.mm.plugin.sns.model.d6 d6VarJc = com.tencent.mm.plugin.sns.model.l4.Jc();
        d6VarJc.getClass();
        SnsMethodCalculate.markStartTimeMs("startServer", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        d6VarJc.w(5, "@__weixintimtline", this);
        SnsMethodCalculate.markEndTimeMs("startServer", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        vu3.f.m(2);
        this.f157159x1 = com.tencent.mm.ui.lk.a(this, 14);
        this.V = com.tencent.mm.ui.oj.h(this).y;
        this.f157114f = System.currentTimeMillis();
        this.T = new o55.r(this);
        this.E1 = getIntent().getBooleanExtra("INTENT_COMMENT_forbid_access", false);
        this.C1 = getIntent().getBooleanExtra("intent_content_enable_show_access_view", false);
        SnsMethodCalculate.markStartTimeMs("isMustShowInvisibleLayoutIfForbidAccess", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_must_show_invisible_layout_if_forbid_access, false));
        SnsMethodCalculate.markEndTimeMs("isMustShowInvisibleLayoutIfForbidAccess", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        this.D1 = boolValueOf.booleanValue();
        this.O1 = getIntent().getBooleanExtra("INTENT_STAR_LIST", false);
        this.P1 = getIntent().getStringExtra("INTENT_ALBUM_COMMENT_SESSION_ID");
        this.f157152v1 = getIntent().getIntExtra("INTENT_COMMENT_TYPE", 0);
        boolean booleanExtra = getIntent().getBooleanExtra("INTENT_NEED_RPT_FEED", false);
        this.f157155w1 = booleanExtra;
        if (booleanExtra) {
            if (this.P1 == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsCommentDetailUI", "albumSessionId is null", null);
                this.P1 = "";
            }
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.K(this.O1 ? 2 : 1, this.P1);
        }
        SnsMethodCalculate.markStartTimeMs("registerReporterData", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        qo3.g gVar = new qo3.g(1);
        ((y80.e) eVar).getClass();
        vo3.a aVar = (vo3.a) d05.z.f207384a.a(this).a(vo3.a.class);
        if (aVar != null) {
            aVar.F3(gVar);
        }
        SnsMethodCalculate.markEndTimeMs("registerReporterData", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
        String stringExtra = getIntent().getStringExtra("INTENT_SNSID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.E = stringExtra;
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            this.E = com.tencent.mm.plugin.sns.storage.r2.j("sns_table_", getIntent().getLongExtra("INTENT_SNSID", 0L));
        }
        String stringExtra2 = getIntent().getStringExtra("INTENT_SNS_LOCAL_ID");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.F = stringExtra2;
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2) && (intExtra = getIntent().getIntExtra("INTENT_SNS_LOCAL_ID", -1)) != -1) {
            this.F = com.tencent.mm.plugin.sns.storage.r2.j("sns_table_", intExtra);
        }
        n7(true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "onCreate: from intent, snsId=%s, localSnsId=%s", this.E, this.F);
        SnsMethodCalculate.markStartTimeMs("setEntranceType", "com.tencent.mm.plugin.sns.report.SnsStarActionReporter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarActionReporter", "setEntranceType >> 1", null);
        gx3.x0.f256934b = 1;
        SnsMethodCalculate.markEndTimeMs("setEntranceType", "com.tencent.mm.plugin.sns.report.SnsStarActionReporter");
        this.G = getIntent().getIntExtra("INTENT_ERROR_OPTIME", -1);
        kq1.a aVar2 = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.SnsCommentDetailUI);
        aVar2.Rd(this, getClass().getSimpleName());
        aVar2.sd(this, qq1.a.Moments);
        lp1.f fVar = lp1.g.f299044a;
        lp1.b[] bVarArr = lp1.b.f299031d;
        fVar.p("MomentsTogetherTailActionFeed", this.E, "Scene", fl.d.feed);
        String str = this.E;
        fVar.p("MomentsTogetherTailActionFeed", str, "PublishId", Long.valueOf(com.tencent.mm.plugin.sns.storage.r2.n(str)));
        int iS7 = s7();
        com.tencent.mm.plugin.sns.model.k5 k5Var = this.M1;
        this.f157158x0 = new com.tencent.mm.plugin.sns.ui.listener.i(iS7, this, k5Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.17
            public AnonymousClass17(int iS72, Activity this, com.tencent.mm.plugin.sns.model.k4 k5Var2) {
                super(iS72, this, k5Var2);
            }

            @Override // com.tencent.mm.plugin.sns.ui.listener.i
            public void A(View view) {
                zx3.p pVar;
                SnsMethodCalculate.markStartTimeMs("onCommentClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                SnsInfo snsInfoN7 = snsCommentDetailUI.n7(true);
                if (snsInfoN7 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "In SnsCommentDetailUI, do onCommentClick but snsInfo is null", null);
                    SnsMethodCalculate.markEndTimeMs("onCommentClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                    return;
                }
                if (SnsCommentDetailUI.M6(snsCommentDetailUI) == null || SnsCommentDetailUI.S6(snsCommentDetailUI) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "In SnsCommentDetailUI, do onCommentClick but commentFooter or commentContainer is null", null);
                    SnsMethodCalculate.markEndTimeMs("onCommentClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                    return;
                }
                try {
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "In SnsCommentDetailUI, do onCommentClick and exp is " + th6.toString(), null);
                }
                if (!uw3.k.c(snsInfoN7.getLocalid())) {
                    ww3.d.a(snsCommentDetailUI.getContext(), snsCommentDetailUI.f157141r2.g(0));
                    SnsMethodCalculate.markEndTimeMs("onCommentClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                    return;
                }
                SnsCommentDetailUI.M6(snsCommentDetailUI).setCommentInfo(null);
                SnsCommentDetailUI.M6(snsCommentDetailUI).setCommentFlag(0);
                SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                String strP7 = snsCommentDetailUI.p7(snsInfoN7);
                SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                if (snsInfoN7.isFireworkCheerAd()) {
                    zx3.c cVar = snsInfoN7.getAdXml().adSocialInfo;
                    if (cVar != null && (pVar = cVar.f447926m) != null && !com.tencent.mm.sdk.platformtools.x8.K0(pVar.b())) {
                        strP7 = cVar.f447926m.b();
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimelineClickListener", "firework ad comment click: reset comment " + strP7, null);
                }
                SnsCommentDetailUI.M6(snsCommentDetailUI).setCommentHint(strP7);
                SnsCommentDetailUI.M6(snsCommentDetailUI).setCommentInfo(new mv5());
                SnsCommentDetailUI.M6(snsCommentDetailUI).setToSendTextColor(true);
                SnsCommentDetailUI.M6(snsCommentDetailUI).N(true);
                if (!snsInfoN7.isAd() || (snsInfoN7.getTimeLine().ContentObj.f408751i & 8) == 0) {
                    SnsCommentDetailUI.M6(snsCommentDetailUI).K(false);
                } else {
                    SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    boolean zX7 = snsCommentDetailUI.x7(snsInfoN7);
                    SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    if (zX7) {
                        SnsCommentDetailUI.M6(snsCommentDetailUI).K(true);
                    } else {
                        SnsCommentDetailUI.M6(snsCommentDetailUI).K(false);
                    }
                }
                View viewS6 = SnsCommentDetailUI.S6(snsCommentDetailUI);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewS6, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$17", "onCommentClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewS6.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewS6, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$17", "onCommentClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                SnsCommentDetailUI.T6(snsCommentDetailUI);
                SnsMethodCalculate.markEndTimeMs("onCommentClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            }

            @Override // com.tencent.mm.plugin.sns.ui.listener.i
            public void B(View view) {
                SnsMethodCalculate.markStartTimeMs("onLikeClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                SnsInfo snsInfoN7 = snsCommentDetailUI.n7(true);
                if (snsInfoN7 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "In SnsCommentDetailUI, do onLikeClick but snsInfo is null", null);
                    SnsMethodCalculate.markEndTimeMs("onLikeClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                    return;
                }
                try {
                    if (this.f159800h != null && snsInfoN7.getLikeFlag() == 0) {
                        this.f159800h.c(snsInfoN7.field_snsId);
                    }
                    if (view instanceof LinearLayout) {
                        SnsCommentDetailUI.Q6(snsCommentDetailUI, (LinearLayout) view);
                    }
                    if (iv3.f4.e()) {
                        pw3.l0.m0();
                    }
                    com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X().f57541s = 3L;
                    if (SnsCommentDetailUI.R6(snsCommentDetailUI) != null && snsInfoN7.isSocialAttitudeAd()) {
                        SnsCommentDetailUI.R6(snsCommentDetailUI).j();
                    }
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "In SnsCommentDetailUI, do onLikeClick and exp is " + th6.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("onLikeClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            }

            @Override // com.tencent.mm.plugin.sns.ui.listener.i
            public void C() {
                SnsMethodCalculate.markStartTimeMs("onNotifyData", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                SnsMethodCalculate.markEndTimeMs("onNotifyData", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            }

            @Override // com.tencent.mm.plugin.sns.ui.listener.i
            public void D(View view) {
                SnsMethodCalculate.markStartTimeMs("onOpenIMTagClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                SnsCommentDetailUI.U6(SnsCommentDetailUI.this).e();
                SnsMethodCalculate.markEndTimeMs("onOpenIMTagClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            }

            @Override // com.tencent.mm.plugin.sns.ui.listener.i
            public void E(View view) {
                SnsMethodCalculate.markStartTimeMs("onOpenIMUnlikeClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                int i16 = SnsCommentDetailUI.C2;
                SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                m7 m7Var = snsCommentDetailUI.f157124l1;
                SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                m7Var.c();
                snsCommentDetailUI.finish();
                SnsMethodCalculate.markEndTimeMs("onOpenIMUnlikeClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            }

            @Override // com.tencent.mm.plugin.sns.ui.listener.i
            public void F(Object obj) {
                SnsMethodCalculate.markStartTimeMs("onPhotoClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                int i16 = SnsCommentDetailUI.C2;
                SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                snsCommentDetailUI.J7();
                SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                mh mhVar = snsCommentDetailUI.C;
                SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                View view = (View) obj;
                mhVar.d(view, 2, snsCommentDetailUI.s7());
                if (view.getTag() instanceof qh) {
                    qh qhVar = (qh) view.getTag();
                    String str2 = qhVar.f160373a;
                    int i17 = qhVar.f160374b;
                    SnsInfo snsInfoB = com.tencent.mm.plugin.sns.storage.g1.b(str2);
                    SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    boolean z16 = snsCommentDetailUI.O1;
                    SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    if (z16) {
                        gx3.y0 y0Var = gx3.y0.f256936a;
                        SnsMethodCalculate.markStartTimeMs("browseDetailMedia", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
                        if (snsInfoB != null) {
                            String str22 = pw3.x0.s0(snsInfoB.field_snsId) + '_' + i17;
                            ArrayList arrayList = gx3.y0.f256943h;
                            if (!arrayList.contains(str22)) {
                                arrayList.add(str22);
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("browseDetailMedia", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
                    } else {
                        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.b(snsInfoB, i17);
                    }
                    com.tencent.mm.plugin.sns.statistics.l0.f155111l0.t(snsInfoB, i17);
                }
                SnsMethodCalculate.markEndTimeMs("onPhotoClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            }

            @Override // com.tencent.mm.plugin.sns.ui.listener.i
            public void G(View view) {
                SnsMethodCalculate.markStartTimeMs("onUnLickClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                SnsCommentDetailUI.U6(SnsCommentDetailUI.this).f();
                SnsMethodCalculate.markEndTimeMs("onUnLickClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            }

            @Override // com.tencent.mm.plugin.sns.ui.listener.i
            public void H(View view) {
                SnsMethodCalculate.markStartTimeMs("onUnLikeFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                Intent intent = new Intent();
                intent.putExtra("result_finish", true);
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                snsCommentDetailUI.setResult(-1, intent);
                try {
                    if (view.getTag() != null) {
                        pw3.i iVar = (pw3.i) view.getTag();
                        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(iVar.f331487c);
                        if (snsInfoJ1 == null || !snsInfoJ1.isAd()) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "reportAdFeedBackDel: info is null or not ad", null);
                        } else {
                            int iS72 = snsCommentDetailUI.s7();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimelineClickListener", "source = " + iS72, null);
                            pw3.b0.b(2, iVar.f331488d, snsInfoJ1.getAdInfo(iS72), snsInfoJ1.getAdXml());
                        }
                    }
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "reportAdFeedBackDel: " + th6.toString(), null);
                }
                if (view.getTag() != null && this.f159800h != null) {
                    pw3.i iVar2 = (pw3.i) view.getTag();
                    this.f159800h.q(iVar2.f331486b, iVar2.f331487c, iVar2.f331488d, 2);
                }
                snsCommentDetailUI.finish();
                SnsMethodCalculate.markEndTimeMs("onUnLikeFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            }

            @Override // com.tencent.mm.plugin.sns.ui.listener.i
            public void I(View view) {
                SnsMethodCalculate.markStartTimeMs("onUnLikeFinishError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                Intent intent = new Intent();
                intent.putExtra("result_finish", true);
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                snsCommentDetailUI.setResult(-1, intent);
                snsCommentDetailUI.finish();
                SnsMethodCalculate.markEndTimeMs("onUnLikeFinishError", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            }

            @Override // com.tencent.mm.plugin.sns.ui.listener.i
            public void J(View view) throws Resources.NotFoundException {
                SnsMethodCalculate.markStartTimeMs("onUnLikeHelperClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                SnsCommentDetailUI.U6(snsCommentDetailUI).b(view);
                SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                m7 m7Var = snsCommentDetailUI.f157124l1;
                SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                m7Var.c();
                SnsMethodCalculate.markEndTimeMs("onUnLikeHelperClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$17");
            }
        };
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.o8a);
        this.f157162y0 = new j(this, this.f157158x0, frameLayout, null, new ex3.b(this, this.f157158x0, frameLayout, null));
        this.f157124l1 = new m7(this, this.f157158x0, frameLayout, (View) null);
        new iy(this, this.f157158x0, frameLayout, null);
        com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f157158x0;
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("addListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.f159803k.b();
        iVar.V.alive();
        iVar.W.alive();
        SnsMethodCalculate.markEndTimeMs("addListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        this.f157143s1 = getIntent().getBooleanExtra("intent_show_collapse_info", false);
        this.f157146t1 = getIntent().getStringExtra("intent_content_collapse_hint");
        this.U = new rw(this, new yx(this) { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.18
            public AnonymousClass18(SnsCommentDetailUI this) {
            }
        }, s7(), k5Var2);
        SnsMethodCalculate.markStartTimeMs("checkFromSearch", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("INTENT_SNS_TIMELINEOBJECT");
        if (byteArrayExtra == null) {
            SnsMethodCalculate.markEndTimeMs("checkFromSearch", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        } else {
            TimeLineObject timeLineObject = new TimeLineObject();
            try {
                timeLineObject.parseFrom(byteArrayExtra);
                if (com.tencent.mm.plugin.sns.model.l4.ic().e1(new BigInteger(timeLineObject.Id).longValue()) == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "info is null, can insert to sns info", null);
                    SnsInfo snsInfo = new SnsInfo();
                    snsInfo.field_snsId = new BigInteger(timeLineObject.Id).longValue();
                    try {
                        snsInfo.field_content = timeLineObject.toByteArray();
                    } catch (Exception unused) {
                    }
                    snsInfo.field_createTime = timeLineObject.CreateTime;
                    snsInfo.field_userName = timeLineObject.UserName;
                    snsInfo.field_type = timeLineObject.ContentObj.f408747e;
                    snsInfo.setExtFlag();
                    SnsObject snsObject = new SnsObject();
                    snsObject.ObjectDesc = new nh5();
                    try {
                        snsInfo.field_attrBuf = snsObject.toByteArray();
                    } catch (IOException unused2) {
                    }
                    com.tencent.mm.plugin.sns.model.l4.ic().insert(snsInfo);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.SnsComment", "insert sns obj use time %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "info is not null, can not insert to sns info", null);
                }
                SnsMethodCalculate.markEndTimeMs("checkFromSearch", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            } catch (IOException unused3) {
                SnsMethodCalculate.markEndTimeMs("checkFromSearch", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            }
        }
        SnsInfo snsInfoN7 = n7(true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "onCreate()  snsId : " + this.E + " localSnsId: " + this.F, null);
        if (snsInfoN7 != null) {
            Object[] objArr = new Object[1];
            String userName = snsInfoN7.getUserName();
            objArr[0] = userName != null ? userName : "";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "commentdetail %s", objArr);
        }
        this.K1 = false;
        if (com.tencent.mm.plugin.sns.storage.r2.h(this.E)) {
            if (!com.tencent.mm.plugin.sns.storage.r2.g(this.E)) {
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.k2(com.tencent.mm.plugin.sns.storage.r2.n(this.E), 0, o7(snsInfoN7).adInfoSyncBuffer));
            } else if (snsInfoN7 == null || !com.tencent.mm.storage.d3.u4(snsInfoN7.getUserName())) {
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.p2(com.tencent.mm.plugin.sns.storage.r2.n(this.E)));
            }
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.a(210, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(218, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(213, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.pay.i1.CTRL_INDEX, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(683, this);
        this.H = com.tencent.mm.plugin.sns.model.l4.Ta();
        this.C = new mh(this);
        this.D = new sk(getContext());
        this.P = new q1(this, s7(), k5Var2);
        if (snsInfoN7 != null) {
            this.Y = pp.q(snsInfoN7, false);
            if (this.O1) {
                gx3.y0 y0Var = gx3.y0.f256936a;
                SnsMethodCalculate.markStartTimeMs("detailPageStart", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
                gx3.y0.f256948m = System.currentTimeMillis();
                SnsMethodCalculate.markEndTimeMs("detailPageStart", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
                SnsMethodCalculate.markStartTimeMs("browseDetailFeed", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
                String strS0 = pw3.x0.s0(snsInfoN7.field_snsId);
                ArrayList arrayList = gx3.y0.f256942g;
                if (!arrayList.contains(strS0)) {
                    arrayList.add(strS0);
                }
                SnsMethodCalculate.markEndTimeMs("browseDetailFeed", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
            } else {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("detailPageStart", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                l0Var.D = System.currentTimeMillis();
                SnsMethodCalculate.markEndTimeMs("detailPageStart", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                SnsMethodCalculate.markStartTimeMs("browsedetailFeed", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                String strS02 = pw3.x0.s0(snsInfoN7.field_snsId);
                ArrayList arrayList2 = (ArrayList) l0Var.f155146x;
                if (!arrayList2.contains(strS02)) {
                    arrayList2.add(strS02);
                }
                SnsMethodCalculate.markEndTimeMs("browsedetailFeed", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            }
            com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            l0Var2.getClass();
            SnsMethodCalculate.markStartTimeMs("feedDetailPageStart", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            l0Var2.K = System.currentTimeMillis();
            SnsMethodCalculate.markEndTimeMs("feedDetailPageStart", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        }
        if (snsInfoN7 != null && snsInfoN7.isAd()) {
            if (this.f157152v1 == 16) {
                this.f157133p0 = new mt3.a1(this, 2);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 17);
            } else {
                this.f157133p0 = new mt3.a1(this, 1);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 16);
            }
            this.f157133p0.z(this.V, getSupportActionBar().j(), this);
            pp.q(snsInfoN7, false);
            this.f157158x0.U(this.f157133p0);
            j jVar = this.f157162y0;
            mt3.a1 a1Var = this.f157133p0;
            jVar.getClass();
            SnsMethodCalculate.markStartTimeMs("setSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
            jVar.f159539d = a1Var;
            SnsMethodCalculate.markEndTimeMs("setSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
        }
        pq3.g3.f329942a.l();
        initView();
        if (snsInfoN7 != null && snsInfoN7.isAd()) {
            this.f157133p0.p(0, snsInfoN7.getLocalid(), snsInfoN7.isExposures(), this.f157116g, snsInfoN7.field_snsId, com.tencent.mm.plugin.sns.model.s5.f(snsInfoN7), this.Y, 2);
        }
        View view = this.f157116g;
        if (view != null && snsInfoN7 != null) {
            com.tencent.mm.plugin.sight.decode.model.a aVar3 = (com.tencent.mm.plugin.sight.decode.model.a) view.findViewById(R.id.h88);
            mt3.s1.c(snsInfoN7, true, (snsInfoN7.getTimeLine().ContentObj != null && snsInfoN7.getTimeLine().ContentObj.f408747e == 15 && (aVar3 instanceof SightPlayImageView)) ? ((SightPlayImageView) aVar3).M.h() : false, s7());
        }
        ListView listView = this.f157136q;
        if (listView == null) {
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return;
        }
        listView.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.19
            public AnonymousClass19() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$19");
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(view2);
                arrayList3.add(motionEvent);
                Object[] array = arrayList3.toArray();
                arrayList3.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$19", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
                SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                if (SnsCommentDetailUI.U6(snsCommentDetailUI) != null) {
                    SnsCommentDetailUI.U6(snsCommentDetailUI).e();
                }
                ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI$19", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$19");
                return false;
            }
        });
        com.tencent.mm.plugin.sns.model.s5.f(snsInfoN7);
        this.A1 = new v1(this, this.N1);
        if (snsInfoN7 != null && com.tencent.mm.sdk.platformtools.x8.D0(this.I, snsInfoN7.getUserName())) {
            addIconOptionMenu(0, R.raw.icons_outlined_more, new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.20

                /* renamed from: d */
                public final /* synthetic */ SnsInfo f157213d;

                public AnonymousClass20(SnsInfo snsInfoN72) {
                    snsInfo = snsInfoN72;
                }

                @Override // android.view.MenuItem.OnMenuItemClickListener
                public boolean onMenuItemClick(MenuItem menuItem) {
                    SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                    SnsInfo snsInfo2 = snsInfo;
                    SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$20");
                    try {
                        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(snsInfo2.getLocalid());
                        int i16 = SnsCommentDetailUI.C2;
                        SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        v1 v1Var = snsCommentDetailUI.A1;
                        SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        SnsMethodCalculate.markStartTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        String str2 = snsCommentDetailUI.I;
                        SnsMethodCalculate.markEndTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                        v1Var.a(com.tencent.mm.sdk.platformtools.x8.D0(str2, snsInfo2.getUserName()), snsInfoJ1);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsCommentDetailUI", e16, "", new Object[0]);
                    }
                    SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$20");
                    return true;
                }
            });
        }
        this.V1.alive();
        this.W1.alive();
        this.X1.alive();
        this.Z1.alive();
        this.f157121i2.alive();
        this.f157125l2.alive();
        this.f157108a2.alive();
        this.f157122j2.alive();
        this.f157123k2.alive();
        this.Y1.alive();
        this.f157109b2.alive();
        qo4.l1.c(this);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws IllegalAccessException, InstantiationException {
        SnsRabbiot2023ExposeStruct snsRabbiot2023ExposeStruct;
        String strD;
        ay1.c cVarG;
        String str;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        com.tencent.mm.plugin.sns.model.l4.Jc().c(this, 5);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(210, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(218, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(213, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(683, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.pay.i1.CTRL_INDEX, this);
        com.tencent.mm.plugin.sns.model.l4.Na().O(this);
        SnsMethodCalculate.markStartTimeMs("releaseClickable", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        q1 q1Var = this.P;
        if (q1Var != null) {
            SnsMethodCalculate.markStartTimeMs("releaseCallBack", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
            q1Var.f160310a = null;
            SnsMethodCalculate.markEndTimeMs("releaseCallBack", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
        }
        SnsMethodCalculate.markEndTimeMs("releaseClickable", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        p5.a();
        SnsCommentFooter snsCommentFooter = this.f157165z;
        if (snsCommentFooter != null) {
            snsCommentFooter.w();
        }
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.model.AdModelManager$Companion");
        mt3.i.f306687d.b();
        mt3.t.f306821d.b();
        mt3.x.f306855d.b();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.model.AdModelManager$Companion");
        cr3.k.f205599h.d();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f157114f;
        lp1.f fVar = lp1.g.f299044a;
        lp1.b[] bVarArr = lp1.b.f299031d;
        fVar.m("MomentsTogetherHistoryBrowsing", "withFriendDetailAction", ah0.v.t(com.tencent.mm.plugin.sns.storage.r2.n(this.E)), String.format("%d#%d#%d#%d#%d", 1, Integer.valueOf(this.I1 ? 1 : 0), Integer.valueOf(this.J1 ? 1 : 0), 0, Long.valueOf(jCurrentTimeMillis)), jp1.u.f281701i);
        fVar.j("MomentsTogetherHistoryBrowsing", "withFriendDetailTime", Long.valueOf(System.currentTimeMillis() - this.f157114f), jp1.u.f281697e);
        SnsInfo snsInfoN7 = n7(false);
        kx3.c cVar = kx3.c.f294494a;
        cVar.a(snsInfoN7, 2, false);
        SnsMethodCalculate.markStartTimeMs("doReport", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
        if (snsInfoN7 != null && (snsRabbiot2023ExposeStruct = (SnsRabbiot2023ExposeStruct) kx3.c.f294495b.remove(cVar.c(snsInfoN7, 2))) != null) {
            if (((nz.r) bv4.n0.c(nz.r.class)) == null || (cVarG = ay1.c.g()) == null || (strD = cVarG.d()) == null) {
                strD = "";
            }
            snsRabbiot2023ExposeStruct.f57779f = snsRabbiot2023ExposeStruct.b("sessionID", strD, true);
            snsRabbiot2023ExposeStruct.k();
        }
        SnsMethodCalculate.markEndTimeMs("doReport", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
        if (snsInfoN7 != null && snsInfoN7.isAd()) {
            mt3.a1 a1Var = this.f157133p0;
            if (a1Var != null) {
                a1Var.q(0, snsInfoN7.getLocalid(), snsInfoN7.field_snsId, 2);
            }
            ADInfo aDInfoO7 = o7(snsInfoN7);
            String str2 = aDInfoO7 != null ? aDInfoO7.uxInfo : "";
            if (snsInfoN7.isRecExpAd()) {
                mt3.i1 i1VarLc = com.tencent.mm.plugin.sns.model.l4.lc();
                long j16 = snsInfoN7.field_snsId;
                i1VarLc.o(14652, mt3.p0.a(j16, pw3.x0.t0(j16), str2, Long.valueOf(this.f157114f), Long.valueOf(System.currentTimeMillis())));
            } else {
                mt3.i1 i1VarLc2 = com.tencent.mm.plugin.sns.model.l4.lc();
                long j17 = snsInfoN7.field_snsId;
                i1VarLc2.o(12012, mt3.p0.a(j17, pw3.x0.t0(j17), str2, Long.valueOf(this.f157114f), Long.valueOf(System.currentTimeMillis())));
            }
            tv0.w.c(TMAssistantDownloadSDKErrorCode.DownloadSDKErrorCode_CLIENT_PROTOCOL_EXCEPTION);
            pw3.x0.t0(snsInfoN7.field_snsId);
            System.currentTimeMillis();
            ry3.v vVar = this.Z;
            if (vVar != null) {
                vVar.i();
            }
        }
        com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f157158x0;
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("removeListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        iVar.f159803k.r();
        iVar.V.dead();
        iVar.W.dead();
        SnsMethodCalculate.markEndTimeMs("removeListener", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener");
        this.V1.dead();
        this.W1.dead();
        this.X1.dead();
        this.Z1.dead();
        this.f157121i2.dead();
        this.f157125l2.dead();
        this.f157108a2.dead();
        this.f157122j2.dead();
        this.f157123k2.dead();
        this.Y1.dead();
        this.f157109b2.dead();
        super.onDestroy();
        if (this.f157127m2 != null) {
            com.tencent.mm.plugin.sns.model.l4.Zb().w(this.f157127m2);
            this.f157127m2 = null;
        }
        if (this.O1) {
            gx3.y0 y0Var = gx3.y0.f256936a;
            SnsMethodCalculate.markStartTimeMs("detailPageStop", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
            if (gx3.y0.f256948m != 0) {
                gx3.y0.f256949n += System.currentTimeMillis() - gx3.y0.f256948m;
                gx3.y0.f256948m = 0L;
            }
            SnsMethodCalculate.markEndTimeMs("detailPageStop", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        } else {
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            l0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("detailPageStop", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            if (l0Var.D != 0) {
                l0Var.E += System.currentTimeMillis() - l0Var.D;
                l0Var.D = 0L;
            }
            SnsMethodCalculate.markEndTimeMs("detailPageStop", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        }
        com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var2.getClass();
        SnsMethodCalculate.markStartTimeMs("feedDetailPageStop", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (l0Var2.K != 0) {
            l0Var2.L += System.currentTimeMillis() - l0Var2.K;
            l0Var2.K = 0L;
            str = "com.tencent.mm.plugin.sns.statistics.SnsReportHelper";
        } else {
            str = "com.tencent.mm.plugin.sns.statistics.SnsReportHelper";
        }
        SnsMethodCalculate.markEndTimeMs("feedDetailPageStop", str);
        if (this.f157155w1 && snsInfoN7 != null && snsInfoN7.getTimeLine() != null && snsInfoN7.getTimeLine().ContentObj != null) {
            SnsAlbumFeedBehaviourStruct snsAlbumFeedBehaviourStructX = l0Var2.X();
            snsAlbumFeedBehaviourStructX.f57527e = l0Var2.B().f57851e;
            snsAlbumFeedBehaviourStructX.f57526d = snsAlbumFeedBehaviourStructX.b("ToUsername", l0Var2.B().f57850d, true);
            snsAlbumFeedBehaviourStructX.f57528f = snsAlbumFeedBehaviourStructX.b("FeedId", pw3.x0.s0(snsInfoN7.field_snsId), true);
            snsAlbumFeedBehaviourStructX.f57529g = snsInfoN7.getTimeLine().ContentObj.f408747e;
            l0Var2.j();
        }
        fVar.c("MomentsTogetherTailActionFeed", MomentsTogetherTailActionStruct.class.getCanonicalName(), true);
        pq3.p pVar = this.N1;
        pVar.getClass();
        SnsMethodCalculate.markStartTimeMs("destroy", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        kotlinx.coroutines.q2 q2Var = pVar.f330035d;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.y0.e(pVar.f330034c, null, 1, null);
        SnsMethodCalculate.markEndTimeMs("destroy", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        ((v80.u1) ((w80.z1) bv4.n0.c(w80.z1.class))).getClass();
        gc5.r0.f237424h.e();
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        StringBuilder sb6 = new StringBuilder("reset >> ");
        SnsInfo snsInfo = az3.c.f10472b;
        sb6.append(snsInfo != null ? snsInfo.getLocalid() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveSnsSecurityPassFooterHelper", sb6.toString(), null);
        az3.c.f10472b = null;
        az3.c.f10473c = null;
        az3.c.f10474d = false;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        com.tencent.mm.plugin.sns.ui.widget.e3 e3Var = com.tencent.mm.plugin.sns.ui.widget.e3.f161263a;
        SnsMethodCalculate.markStartTimeMs("reportCommentDetailSession", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
        String strSa = pw3.x0.f331600d;
        StringBuilder sb7 = new StringBuilder("reportCommentDetailSession >> ");
        sb7.append(com.tencent.mm.plugin.sns.ui.widget.e3.f161266d);
        sb7.append(", ");
        HashMap map = com.tencent.mm.plugin.sns.ui.widget.e3.f161264b;
        sb7.append(map.size());
        sb7.append(", ");
        sb7.append(strSa);
        vc5.g.c("MicroMsg.SnsSessionCmtReportManager", sb7.toString());
        kotlin.jvm.internal.o.d(strSa);
        if ((strSa.length() > 0) == false) {
            strSa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).sa();
            kotlin.jvm.internal.o.f(strSa, "requestSessionId(...)");
        }
        e3Var.d(3, strSa, map);
        map.clear();
        SnsMethodCalculate.markEndTimeMs("reportCommentDetailSession", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) throws Exception {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (y7()) {
            M7();
        }
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onKeyboardStateChanged() {
        /*
            r7 = this;
            java.lang.String r0 = "onKeyboardStateChanged"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            int r2 = r7.keyboardState()
            r3 = 2
            r4 = 0
            java.lang.String r5 = "MicroMsg.SnsCommentDetailUI"
            if (r2 != r3) goto L1c
            java.lang.String r2 = "keybaordhide! "
            com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r4)
            r2 = 0
            r7.B = r2
            goto L63
        L1c:
            int r2 = r7.keyboardState()
            r3 = 1
            if (r2 != r3) goto L63
            java.lang.String r2 = "keybaordShow"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r4)
            r7.J7()
            java.lang.String r2 = "checkScrollWhenKeyboardUp"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            java.lang.String r6 = "checkScrollWhenKeyboardUp: "
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r4)
            com.tencent.mm.plugin.sns.ui.SnsCommentFooter r4 = r7.f157165z
            if (r4 == 0) goto L54
            java.lang.String r4 = "enableUseAdjustNothingConfig"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.model.config.SnsCommentFooterConfig"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
            boolean r6 = xw3.e.f427988a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            if (r6 == 0) goto L54
            java.lang.Runnable r4 = r7.f157111d2
            com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$9 r4 = (com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.AnonymousClass9) r4
            r4.run()
            com.tencent.mm.plugin.sns.ui.SnsCommentFooter r4 = r7.f157165z
            r4.f157353r1 = r3
            goto L59
        L54:
            com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$ScrollUp r3 = r7.f157110c2
            r3.run()
        L59:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            com.tencent.mm.plugin.sns.ui.j r2 = r7.f157162y0
            if (r2 == 0) goto L63
            r2.e()
        L63:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.onKeyboardStateChanged():void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        com.tencent.mm.plugin.sns.model.l4.Zb().w(this);
        super.onPause();
        pp2.b8 b8Var = (pp2.b8) bv4.n0.c(pp2.b8.class);
        if (b8Var != null) {
            ((com.tencent.mm.plugin.finder.service.l3) b8Var).Fa();
        }
        uy3.b bVar = this.G1;
        if (bVar != null) {
            bVar.a();
        }
        SnsCommentFooter snsCommentFooter = this.f157165z;
        if (snsCommentFooter != null) {
            snsCommentFooter.q();
            this.f157165z.p(false);
            SnsCommentFooter snsCommentFooter2 = this.f157165z;
            snsCommentFooter2.getClass();
            SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            if (snsCommentFooter2.f157350q != null) {
                snsCommentFooter2.O();
            }
            snsCommentFooter2.f157341h.onPause();
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        }
        new UIStatusChangedEvent().f52246g.f213363a = 1;
        mt3.a1 a1Var = this.f157133p0;
        if (a1Var != null) {
            a1Var.r();
        }
        ry3.v vVar = this.Z;
        if (vVar != null) {
            vVar.g();
        }
        this.U1 = true;
        com.tencent.mm.plugin.sns.ui.widget.u1.f161409a.h();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        AdClickActionInfo adClickActionInfo;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        com.tencent.mm.plugin.sns.model.l4.Zb().c(this);
        UIStatusChangedEvent uIStatusChangedEvent = new UIStatusChangedEvent();
        jz jzVar = uIStatusChangedEvent.f52246g;
        jzVar.f213364b = 0;
        jzVar.f213365c = 1;
        jzVar.f213366d = 0;
        jzVar.f213363a = 0;
        uIStatusChangedEvent.e();
        mt3.a1 a1Var = this.f157133p0;
        if (a1Var != null) {
            a1Var.t();
        }
        ry3.v vVar = this.Z;
        if (vVar != null) {
            vVar.j();
        }
        SnsInfo snsInfoN7 = n7(false);
        if (this.f157164y2 != null) {
            if (snsInfoN7 == null || !snsInfoN7.isAd()) {
                this.f157164y2.p(8);
            } else {
                ADXml adXml = snsInfoN7.getAdXml();
                if (adXml != null && (adClickActionInfo = adXml.adActionLinkClickInfo) != null && adXml.adCheckDownloadAppInfo != null && adClickActionInfo.a()) {
                    this.f157164y2.b(snsInfoN7, adXml, o7(snsInfoN7), 0);
                    this.f157164y2.p(0);
                }
                if (this.U1 && snsInfoN7.isValidAdHeadStateInfo()) {
                    uv3.c.a((TextView) this.f157116g.findViewById(R.id.kbq), uv3.c.b(snsInfoN7), is4.a.b(this, 24), is4.a.b(this, 20), is4.a.b(this, 4), true);
                }
            }
        }
        this.U1 = false;
        B7(snsInfoN7);
        super.onResume();
        uy3.b bVar = this.G1;
        if (bVar != null) {
            bVar.c();
        }
        pp2.b8 b8Var = (pp2.b8) bv4.n0.c(pp2.b8.class);
        if (b8Var != null && ((com.tencent.mm.plugin.finder.service.l3) b8Var).da(this)) {
            SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("refreshSnsSecurityErrorView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (this.S1) {
            SnsInfo snsInfoN72 = n7(false);
            if (snsInfoN72.isSecurityPassDieItem() && this.T1.getVisibility() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "refreshSnsSecurityErrorView to hide errorTipsTopParentView and show pass tipsView", null);
                View view = this.T1;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "refreshSnsSecurityErrorView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsCommentDetailUI", "refreshSnsSecurityErrorView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                az3.c.f10471a.c(getContext(), new SnsCommentDetailUI$$f(this, O7(snsInfoN72)));
            }
        }
        SnsMethodCalculate.markEndTimeMs("refreshSnsSecurityErrorView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsCommentFooter snsCommentFooter = this.f157165z;
        if (snsCommentFooter != null) {
            snsCommentFooter.x();
        }
        com.tencent.mm.plugin.sns.ui.widget.e3.f161263a.f(this.R ? 3 : 2);
        com.tencent.mm.plugin.sns.ui.widget.u1.f161409a.c();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0254  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r19, int r20, java.lang.String r21, com.tencent.mm.modelbase.n1 r22) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 746
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        pp2.b8 b8Var = (pp2.b8) bv4.n0.c(pp2.b8.class);
        if (b8Var != null) {
            ((com.tencent.mm.plugin.finder.service.l3) b8Var).Ia();
        }
        super.onStart();
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        super.onWindowFocusChanged(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "hasFocus = " + z16, null);
        uy3.b bVar = this.G1;
        if (bVar != null && z16) {
            bVar.c();
        }
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("checkShowBlessBubble", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            if (this.f157119h2 || !kx3.g.f294502d.z() || !getIntent().getBooleanExtra("intent_show_bless_bubble", false)) {
                SnsMethodCalculate.markEndTimeMs("checkShowBlessBubble", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            } else if (this.f157116g == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "show bless bubble fail,null header", null);
                SnsMethodCalculate.markEndTimeMs("checkShowBlessBubble", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            } else {
                this.f157119h2 = true;
                p55.j bounceView = getBounceView();
                if (bounceView != 0) {
                    ((NestedBounceView) bounceView).f(new p55.i() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.21

                        /* renamed from: d */
                        public final /* synthetic */ p55.j f157215d;

                        public AnonymousClass21(p55.j bounceView2) {
                            jVar = bounceView2;
                        }

                        @Override // p55.i
                        public void e(int i16) {
                            SnsMethodCalculate.markStartTimeMs("onBounceOffsetChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$21");
                            SnsMethodCalculate.markEndTimeMs("onBounceOffsetChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$21");
                        }

                        @Override // p55.i
                        public void v(int i16) {
                            SnsMethodCalculate.markStartTimeMs("onBounceStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$21");
                            ((NestedBounceView) jVar).mBounceOffsetChangedListeners.remove(this);
                            ((SnsAvatarImageView) SnsCommentDetailUI.W6(SnsCommentDetailUI.this).findViewById(R.id.od)).r();
                            SnsMethodCalculate.markEndTimeMs("onBounceStart", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$21");
                        }
                    });
                }
                getWindow().getDecorView().post(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.22

                    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22$1 */
                    class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
                        public AnonymousClass1() {
                        }

                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public void onGlobalLayout() {
                            SnsMethodCalculate.markStartTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22$1");
                            AnonymousClass22 anonymousClass22 = AnonymousClass22.this;
                            SnsCommentDetailUI.W6(SnsCommentDetailUI.this).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            SnsCommentDetailUI.X6(SnsCommentDetailUI.this);
                            SnsMethodCalculate.markEndTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22$1");
                        }
                    }

                    public AnonymousClass22() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22");
                        SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                        if (SnsCommentDetailUI.W6(snsCommentDetailUI).getHeight() > 0) {
                            SnsCommentDetailUI.X6(snsCommentDetailUI);
                        } else {
                            SnsCommentDetailUI.W6(snsCommentDetailUI).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.22.1
                                public AnonymousClass1() {
                                }

                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public void onGlobalLayout() {
                                    SnsMethodCalculate.markStartTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22$1");
                                    AnonymousClass22 anonymousClass22 = AnonymousClass22.this;
                                    SnsCommentDetailUI.W6(SnsCommentDetailUI.this).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                                    SnsCommentDetailUI.X6(SnsCommentDetailUI.this);
                                    SnsMethodCalculate.markEndTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22$1");
                                }
                            });
                        }
                        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$22");
                    }
                });
                SnsMethodCalculate.markEndTimeMs("checkShowBlessBubble", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final String p7(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getCommentHint", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        String string = getString(R.string.jgp);
        SnsMethodCalculate.markEndTimeMs("getCommentHint", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return string;
    }

    public final int q7() {
        View childAt;
        SnsMethodCalculate.markStartTimeMs("getCommentViewHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        ListView listView = this.f157136q;
        if (listView == null || listView.getChildCount() <= 1 || (childAt = this.f157136q.getChildAt(0)) == null) {
            SnsMethodCalculate.markEndTimeMs("getCommentViewHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return 0;
        }
        int height = childAt.getHeight();
        SnsMethodCalculate.markEndTimeMs("getCommentViewHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return height;
    }

    public final int r7(PhotosContent photosContent) {
        ViewGroup.LayoutParams layoutParams;
        SnsMethodCalculate.markStartTimeMs("getPhotoWidth", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (photosContent != null) {
            try {
                View viewF = photosContent.f(0);
                if (viewF != null && (layoutParams = viewF.getLayoutParams()) != null) {
                    int i16 = layoutParams.width;
                    SnsMethodCalculate.markEndTimeMs("getPhotoWidth", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    return i16;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "getPhotoWidth, exp=" + e16, null);
                pw3.p.c("getPhotoWidth, photoAdItem", e16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("getPhotoWidth", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return 0;
    }

    public int s7() {
        SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (this.f157152v1 == 16) {
            SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return 2;
        }
        SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return 1;
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        SnsMethodCalculate.markStartTimeMs("superImportUIComponents", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        super.superImportUIComponents(hashSet);
        hashSet.add(qq3.b.class);
        SnsMethodCalculate.markEndTimeMs("superImportUIComponents", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final LinearLayout t7(int i16) {
        SnsMethodCalculate.markStartTimeMs("getUrlInker", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        LinearLayout linearLayout = this.f157131o2;
        if (linearLayout != null && i16 == this.f157135p2) {
            this.f157129n2 = true;
            SnsMethodCalculate.markEndTimeMs("getUrlInker", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return linearLayout;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "getUrlInker: inflate viewId:%d", Integer.valueOf(i16));
        LinearLayout linearLayout2 = (LinearLayout) com.tencent.mm.ui.ad.b(this).inflate(i16, (ViewGroup) null);
        this.f157131o2 = linearLayout2;
        this.f157135p2 = i16;
        SnsMethodCalculate.markEndTimeMs("getUrlInker", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return linearLayout2;
    }

    public final ArrayList u7(List list) throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("handleExportPic", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strL = com.tencent.mm.plugin.sns.model.i1.l((q84) it.next());
            if (com.tencent.mm.sdk.platformtools.y1.g(strL)) {
                String strC = kk3.h.f290933a.c("other", strL.split("/")[r4.length - 1]);
                ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).Ca(strL, strC, 2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "wxam:%s to jpg:%s", strC, strC);
                strL = strC;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "[handleExportPic] path = " + strL, null);
            arrayList.add(strL);
        }
        SnsMethodCalculate.markEndTimeMs("handleExportPic", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return arrayList;
    }

    public final void v7() {
        SnsMethodCalculate.markStartTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        PhotosContent photosContent = this.f157141r2;
        if (photosContent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "initCommonShakeLogic, photoLL==null", null);
            SnsMethodCalculate.markEndTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return;
        }
        View view = this.f157116g;
        if (photosContent == null || view == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "initCommonShakeLogic, params err", null);
        } else {
            this.A2 = new CommonShakeLogic(this, photosContent, view, 1, new xv3.e() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.67
                public AnonymousClass67() {
                }

                @Override // xv3.e
                public void a() {
                    SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$67");
                    int i16 = SnsCommentDetailUI.C2;
                    SnsMethodCalculate.markStartTimeMs("access$7500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsCommentDetailUI snsCommentDetailUI = SnsCommentDetailUI.this;
                    snsCommentDetailUI.getClass();
                    SnsMethodCalculate.markStartTimeMs("doOnShake", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    int i17 = 0;
                    while (true) {
                        try {
                            if (i17 >= sk.f160586d[2]) {
                                break;
                            }
                            MaskImageView imageView = ((MaskImageWithLivePhotoTagView) snsCommentDetailUI.f157141r2.findViewById(sk.f160590h[i17])).getImageView();
                            if (imageView != null) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentDetailUI", "doOnShake, succ", null);
                                imageView.performClick();
                                break;
                            }
                            i17++;
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentDetailUI", "doOnShake, exp=" + e16, null);
                            pw3.p.c("doOnShake, photoAdItem", e16);
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsCommentDetailUI", "doOnShake, failed", null);
                    SnsMethodCalculate.markEndTimeMs("doOnShake", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsMethodCalculate.markEndTimeMs("access$7500", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                    SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$67");
                }
            });
        }
        SnsMethodCalculate.markEndTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    @Override // cw3.i0
    public void w2(String str, boolean z16, int i16, cw3.z zVar) {
        SnsMethodCalculate.markStartTimeMs("onFpSetSize", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("onFpSetSize", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final void w7(SnsInfo snsInfo) {
        com.tencent.mm.plugin.sns.model.r6 r6VarF;
        SnsMethodCalculate.markStartTimeMs("initPostDescTranslateResultView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        SnsTranslateResultView snsTranslateResultView = (SnsTranslateResultView) this.f157116g.findViewById(R.id.nc8);
        this.f157134p1 = snsTranslateResultView;
        snsTranslateResultView.setResultTextSize(((TextView) this.f157116g.findViewById(R.id.cut)).getTextSize());
        this.f157134p1.getResultTextView().setBackgroundResource(R.drawable.b1h);
        this.f157134p1.getResultTextView().setTag(new fm(this.E, snsInfo.getLocalid(), false, true, 2));
        o55.r rVar = this.T;
        TextView resultTextView = this.f157134p1.getResultTextView();
        com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f157158x0;
        rVar.j(resultTextView, iVar.f159806n, iVar.f159803k);
        if (com.tencent.mm.plugin.sns.model.s6.h(this.E, 4) && (r6VarF = com.tencent.mm.plugin.sns.model.s6.f(this.E)) != null && r6VarF.f154889d) {
            this.f157134p1.setVisibility(0);
            this.f157134p1.d(null, 1, r6VarF.f154887b, r6VarF.f154888c, false);
        } else {
            this.f157134p1.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("initPostDescTranslateResultView", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }

    public final boolean x7(SnsInfo snsInfo) {
        wq4.i3 remindInfoGroup;
        SnsMethodCalculate.markStartTimeMs("isAtInfoValid", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        if (snsInfo == null || snsInfo.getAdSnsInfo() == null || (remindInfoGroup = snsInfo.getAdSnsInfo().getRemindInfoGroup()) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsCommentDetailUI", "isAtInfoValid called obj is null!", null);
            SnsMethodCalculate.markEndTimeMs("isAtInfoValid", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return false;
        }
        if (s7() == 2) {
            boolean zA7 = A7(remindInfoGroup.f401304e);
            SnsMethodCalculate.markEndTimeMs("isAtInfoValid", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            return zA7;
        }
        boolean z16 = A7(remindInfoGroup.f401303d) || A7(remindInfoGroup.f401304e);
        SnsMethodCalculate.markEndTimeMs("isAtInfoValid", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return z16;
    }

    public final boolean y7() {
        SnsMethodCalculate.markStartTimeMs("isBizCardStyle", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        boolean z16 = false;
        SnsInfo snsInfoN7 = n7(false);
        if (fz3.d.f234378a.a() && this.Y == 1 && snsInfoN7.getTimeLine().ContentObj.f408753n != null && snsInfoN7.getTimeLine().ContentObj.f408753n.f408056d == 8 && snsInfoN7.getTimeLine().ContentObj.f408753n.f408067r > 0 && snsInfoN7.getTimeLine().ContentObj.f408750h.size() > 1) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isBizCardStyle", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return z16;
    }

    public boolean z7(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("isDisplaySummary", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        boolean z16 = (com.tencent.mm.plugin.sns.model.d6.k() & 1) <= 0;
        SnsMethodCalculate.markEndTimeMs("isDisplaySummary", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        return z16;
    }
}
