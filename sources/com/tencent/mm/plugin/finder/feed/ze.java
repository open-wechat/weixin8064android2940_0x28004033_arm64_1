package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.renderscript.RSInvalidStateException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MapExpandKt;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastPageInStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastPageOutStruct;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.ConcertTicketTextView;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RCConstraintLayout;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.az6;
import wq4.g40;
import wq4.h40;
import wq4.l32;
import wq4.la4;

/* loaded from: classes9.dex */
public final class ze extends UIComponent {

    /* renamed from: u1, reason: collision with root package name */
    public static final float f105389u1 = js4.e.f();
    public ConcertTicketTextView A;
    public ImageView B;
    public ImageView C;
    public ImageView D;
    public ImageView E;
    public ConstraintLayout F;
    public TextView G;
    public ScrollView H;
    public RoundCornerRelativeLayout I;

    /* renamed from: J, reason: collision with root package name */
    public ImageView f105390J;
    public ImageView K;
    public TextView L;
    public WeImageView M;
    public View N;
    public String P;
    public int Q;
    public int R;
    public LinkedList S;
    public h40 T;
    public g40 U;
    public String V;
    public int W;
    public long X;
    public boolean Y;
    public String Z;

    /* renamed from: d, reason: collision with root package name */
    public final String f105391d;

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f105392e;

    /* renamed from: f, reason: collision with root package name */
    public ConcertTicketTextView f105393f;

    /* renamed from: g, reason: collision with root package name */
    public View f105394g;

    /* renamed from: h, reason: collision with root package name */
    public View f105395h;

    /* renamed from: i, reason: collision with root package name */
    public RCConstraintLayout f105396i;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f105397l1;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f105398m;

    /* renamed from: n, reason: collision with root package name */
    public ConcertTicketTextView f105399n;

    /* renamed from: o, reason: collision with root package name */
    public ConcertTicketTextView f105400o;

    /* renamed from: p, reason: collision with root package name */
    public ConcertTicketTextView f105401p;

    /* renamed from: p0, reason: collision with root package name */
    public String f105402p0;

    /* renamed from: p1, reason: collision with root package name */
    public String f105403p1;

    /* renamed from: q, reason: collision with root package name */
    public ConcertTicketTextView f105404q;

    /* renamed from: q1, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f105405q1;

    /* renamed from: r, reason: collision with root package name */
    public View f105406r;

    /* renamed from: r1, reason: collision with root package name */
    public final tw4.t4 f105407r1;

    /* renamed from: s, reason: collision with root package name */
    public ConcertTicketTextView f105408s;

    /* renamed from: s1, reason: collision with root package name */
    public final int f105409s1;

    /* renamed from: t, reason: collision with root package name */
    public ConcertTicketTextView f105410t;

    /* renamed from: t1, reason: collision with root package name */
    public final int f105411t1;

    /* renamed from: u, reason: collision with root package name */
    public ConcertTicketTextView f105412u;

    /* renamed from: v, reason: collision with root package name */
    public ConcertTicketTextView f105413v;

    /* renamed from: w, reason: collision with root package name */
    public ConcertTicketTextView f105414w;

    /* renamed from: x, reason: collision with root package name */
    public ImageView f105415x;

    /* renamed from: x0, reason: collision with root package name */
    public qp2.f f105416x0;

    /* renamed from: y, reason: collision with root package name */
    public FrameLayout f105417y;

    /* renamed from: y0, reason: collision with root package name */
    public final LinkedList f105418y0;

    /* renamed from: z, reason: collision with root package name */
    public TextView f105419z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f105391d = "FinderLiveConcertTicketUIC";
        this.P = "";
        this.f105418y0 = new LinkedList();
        this.f105407r1 = new be(this);
        this.f105409s1 = 1;
        this.f105411t1 = 2;
    }

    public static final void B3(ze zeVar, boolean z16) {
        if (zeVar.f105405q1 == null) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) zeVar.getContext(), 0, true);
            zeVar.f105405q1 = i1Var;
            i1Var.O1 = false;
            i1Var.L1 = true;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = zeVar.f105405q1;
        if (i1Var2 != null) {
            i1Var2.U1 = false;
        }
        if (i1Var2 != null) {
            ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
            new com.tencent.mm.pluginsdk.forward.m().ga(zeVar.getActivity(), i1Var2, 2, null, new oe(z16, zeVar));
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var3 = zeVar.f105405q1;
        if (i1Var3 != null) {
            i1Var3.f198461i = new je(zeVar, z16);
        }
        if (i1Var3 != null) {
            i1Var3.f198469q = zeVar.f105407r1;
        }
        if (i1Var3 != null) {
            i1Var3.p(new rd(zeVar));
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var4 = zeVar.f105405q1;
        if (i1Var4 != null) {
            i1Var4.u();
        }
    }

    public static final Bitmap C3(ze zeVar, Bitmap bitmap, float f16) {
        Throwable th6;
        yw4.k kVar;
        StringBuilder sb6;
        zeVar.getClass();
        Bitmap bitmapN = com.tencent.mm.sdk.platformtools.x.N(bitmap, bitmap.getHeight() / 5, bitmap.getWidth() / 5, true, true);
        kotlin.jvm.internal.o.f(bitmapN, "extractThumbNail(...)");
        new Canvas(bitmapN).drawColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
        String str = zeVar.f105391d;
        try {
            if (f16 > 25.0f) {
                bitmapN = com.tencent.mm.sdk.platformtools.x.S(bitmapN, (int) f16);
                kVar = null;
            } else {
                kVar = new yw4.k(com.tencent.mm.sdk.platformtools.a3.f181960a);
                try {
                    kVar.b(bitmapN, f16);
                } catch (Throwable th7) {
                    th6 = th7;
                    try {
                        com.tencent.mm.sdk.platformtools.m2.e(str, "setBlurBitmap error:" + th6.getMessage(), null);
                        bitmapN = com.tencent.mm.sdk.platformtools.x.S(bitmapN, (int) f16);
                        if (kVar != null) {
                            try {
                                kVar.destroy();
                            } catch (RSInvalidStateException e16) {
                                e = e16;
                                sb6 = new StringBuilder("RSInvalidStateException ");
                                sb6.append(e.getMessage());
                                com.tencent.mm.sdk.platformtools.m2.s(str, sb6.toString(), null);
                                kotlin.jvm.internal.o.d(bitmapN);
                                return bitmapN;
                            }
                        }
                        kotlin.jvm.internal.o.d(bitmapN);
                        return bitmapN;
                    } catch (Throwable th8) {
                        if (kVar != null) {
                            try {
                                kVar.destroy();
                            } catch (RSInvalidStateException e17) {
                                com.tencent.mm.sdk.platformtools.m2.s(str, "RSInvalidStateException " + e17.getMessage(), null);
                            }
                        }
                        throw th8;
                    }
                }
            }
            if (kVar != null) {
                try {
                    kVar.destroy();
                } catch (RSInvalidStateException e18) {
                    e = e18;
                    sb6 = new StringBuilder("RSInvalidStateException ");
                    sb6.append(e.getMessage());
                    com.tencent.mm.sdk.platformtools.m2.s(str, sb6.toString(), null);
                    kotlin.jvm.internal.o.d(bitmapN);
                    return bitmapN;
                }
            }
        } catch (Throwable th9) {
            th6 = th9;
            kVar = null;
        }
        kotlin.jvm.internal.o.d(bitmapN);
        return bitmapN;
    }

    public static final void D3(ze zeVar) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = zeVar.f105405q1;
        if (i1Var != null) {
            i1Var.t();
        }
    }

    public static final void E3(ze zeVar, boolean z16) {
        String string;
        String string2;
        la4 la4Var;
        String string3;
        la4 la4Var2;
        la4 la4Var3;
        zeVar.getClass();
        Intent intent = new Intent();
        if (z16) {
            zeVar.S3();
            intent.putExtra("Retr_File_Name", zeVar.V);
            intent.putExtra("Retr_Compress_Type", 0);
            intent.putExtra("Retr_Msg_Type", 0);
        } else {
            String strL3 = zeVar.L3("1");
            com.tencent.mm.sdk.platformtools.m2.j(zeVar.f105391d, "#shareToFriends finally share url = ".concat(strL3), null);
            rn0.q qVar = new rn0.q();
            h40 h40Var = zeVar.T;
            String str = "";
            if (h40Var == null || (la4Var3 = (la4) h40Var.getCustom(25)) == null || (string = la4Var3.getString(0)) == null) {
                string = "";
            }
            qVar.f347423f = string;
            h40 h40Var2 = zeVar.T;
            if (h40Var2 == null || (la4Var2 = (la4) h40Var2.getCustom(25)) == null || (string2 = la4Var2.getString(1)) == null) {
                string2 = "";
            }
            qVar.f347427g = string2;
            qVar.f347431h = "view";
            qVar.f347435i = 5;
            qVar.f347439j = strL3;
            h40 h40Var3 = zeVar.T;
            if (h40Var3 != null && (la4Var = (la4) h40Var3.getCustom(25)) != null && (string3 = la4Var.getString(3)) != null) {
                str = string3;
            }
            qVar.f347499y = str;
            intent.putExtra("Retr_Msg_content", rn0.q.t(qVar, null, null));
            intent.putExtra("Retr_Msg_Type", 2);
        }
        Activity context = zeVar.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        oq4.l.x((MMFragmentActivity) context, ".ui.transmit.MsgRetransmitUI", intent, 1014, new te(zeVar, z16));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void F3(com.tencent.mm.plugin.finder.feed.ze r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ze.F3(com.tencent.mm.plugin.finder.feed.ze, boolean):void");
    }

    public static /* synthetic */ void P3(ze zeVar, String str, ImageView imageView, boolean z16, f40 f40Var, oe2.o1 o1Var, boolean z17, int i16, int i17, Object obj) {
        zeVar.O3(str, imageView, (i17 & 4) != 0 ? false : z16, (i17 & 8) != 0 ? f40.f119622f : f40Var, (i17 & 16) != 0 ? oe2.o1.f319036r : o1Var, (i17 & 32) != 0 ? false : z17, (i17 & 64) != 0 ? zeVar.f105411t1 : i16);
    }

    public final void G3() {
        RCConstraintLayout rCConstraintLayout = this.f105396i;
        if (rCConstraintLayout != null) {
            rCConstraintLayout.postDelayed(new qd(this), 50L);
        } else {
            kotlin.jvm.internal.o.o("concertTicketViewRoot");
            throw null;
        }
    }

    public final void I3() {
        LinkedList linkedList;
        LinkedList linkedList2 = this.S;
        if ((linkedList2 == null || linkedList2.isEmpty()) || (linkedList = this.S) == null) {
            return;
        }
        ConcertTicketTextView concertTicketTextView = this.f105410t;
        if (concertTicketTextView == null) {
            kotlin.jvm.internal.o.o("concertLyricsTv");
            throw null;
        }
        concertTicketTextView.setText(((az6) linkedList.get(this.Q)).getString(0));
        this.Q = (this.Q + 1) % linkedList.size();
    }

    public final int J3(int i16) {
        StringBuilder sb6 = new StringBuilder("doTpPx originDensity: ");
        float f16 = f105389u1;
        sb6.append(f16);
        com.tencent.mm.sdk.platformtools.m2.j(this.f105391d, sb6.toString(), null);
        return fi5.d.b(f16 * i16);
    }

    public final void K3() {
        qp2.f fVar = this.f105416x0;
        if (fVar != null) {
            fVar.b();
        }
        ConcertTicketTextView concertTicketTextView = this.f105401p;
        if (concertTicketTextView != null) {
            concertTicketTextView.setClickable(true);
        } else {
            kotlin.jvm.internal.o.o("changeImgBtn");
            throw null;
        }
    }

    public final String L3(String str) {
        la4 la4Var;
        h40 h40Var = this.T;
        String string = (h40Var == null || (la4Var = (la4) h40Var.getCustom(25)) == null) ? null : la4Var.getString(2);
        if (string == null || string.length() == 0) {
            return "";
        }
        String string2 = Uri.parse(string).buildUpon().appendQueryParameter(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str).toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return string2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M3(boolean r14) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ze.M3(boolean):void");
    }

    public final boolean N3() {
        la4 la4Var;
        String string;
        h40 h40Var = this.T;
        if (h40Var == null || (la4Var = (la4) h40Var.getCustom(25)) == null || (string = la4Var.getString(2)) == null) {
            return false;
        }
        return string.length() > 0;
    }

    public final void O3(String str, ImageView imageView, boolean z16, f40 f40Var, oe2.o1 o1Var, boolean z17, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f105391d, "loadConcertImage url: " + str + ", view: " + imageView.hashCode(), null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            gj0.c cVarB = p1Var.e().b(new oe2.z3(str, f40Var), p1Var.h(o1Var));
            zd zdVar = new zd(z16, z17, this, imageView, i16);
            cVarB.getClass();
            cVarB.f247285d = zdVar;
            cVarB.f();
            return;
        }
        if (i16 == 0) {
            imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.c0z));
            Q3();
            return;
        }
        if (i16 == this.f105409s1) {
            imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.bhm));
            Q3();
        } else if (i16 == this.f105411t1) {
            if (z16) {
                ah0.v.V(new ve(this));
            } else {
                imageView.setImageDrawable(null);
                Q3();
            }
        }
    }

    public final void Q3() {
        this.W++;
        com.tencent.mm.sdk.platformtools.m2.j(this.f105391d, "currentReadyCount: " + this.W, null);
        if (this.W == 5) {
            ah0.v.V(new pe(this));
        }
    }

    public final void R3(TextView textView, LinkedList linkedList, int i16) {
        kotlin.jvm.internal.o.g(textView, "textView");
        String str = linkedList != null ? (String) ph5.n0.X(linkedList) : null;
        if (!(str == null || str.length() == 0)) {
            String str2 = linkedList != null ? (String) ph5.n0.i0(linkedList) : null;
            if (!(str2 == null || str2.length() == 0)) {
                try {
                    StringBuilder sb6 = new StringBuilder("#");
                    sb6.append(linkedList != null ? (String) linkedList.getFirst() : null);
                    i16 = Color.parseColor(sb6.toString());
                } catch (Exception unused) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f105391d, "color parse false", null);
                }
            }
        }
        textView.setTextColor(i16);
    }

    public final void S3() {
        ConcertTicketTextView concertTicketTextView = this.f105399n;
        if (concertTicketTextView == null) {
            kotlin.jvm.internal.o.o("changeWordBtn");
            throw null;
        }
        concertTicketTextView.setVisibility(4);
        RCConstraintLayout rCConstraintLayout = this.f105396i;
        if (rCConstraintLayout == null) {
            kotlin.jvm.internal.o.o("concertTicketViewRoot");
            throw null;
        }
        rCConstraintLayout.setRadius(0.0f);
        com.tencent.mm.plugin.finder.assist.j9 j9Var = com.tencent.mm.plugin.finder.assist.j9.f96800a;
        h40 h40Var = this.T;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(com.tencent.mm.plugin.finder.assist.j9.f96805f);
        sb6.append("concert_");
        sb6.append(h40Var != null ? Long.valueOf(h40Var.getLong(8)) : null);
        sb6.append('_');
        sb6.append(nt0.kc.a());
        sb6.append(ResourcesUtils.JPG);
        this.V = sb6.toString();
        RCConstraintLayout rCConstraintLayout2 = this.f105396i;
        if (rCConstraintLayout2 == null) {
            kotlin.jvm.internal.o.o("concertTicketViewRoot");
            throw null;
        }
        com.tencent.mm.sdk.platformtools.x.z0(com.tencent.mm.sdk.platformtools.x.W(rCConstraintLayout2), 100, Bitmap.CompressFormat.JPEG, this.V, true);
        LinkedList linkedList = this.S;
        if ((linkedList != null ? linkedList.size() : 0) > 1) {
            ConcertTicketTextView concertTicketTextView2 = this.f105399n;
            if (concertTicketTextView2 == null) {
                kotlin.jvm.internal.o.o("changeWordBtn");
                throw null;
            }
            concertTicketTextView2.setVisibility(0);
        }
        RCConstraintLayout rCConstraintLayout3 = this.f105396i;
        if (rCConstraintLayout3 != null) {
            rCConstraintLayout3.setRadius(is4.a.b(getContext(), 20));
        } else {
            kotlin.jvm.internal.o.o("concertTicketViewRoot");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0224  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T3() {
        /*
            Method dump skipped, instructions count: 1569
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ze.T3():void");
    }

    public final void U3(View view, LinkedList linkedList) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        int color = getContext().getResources().getColor(R.color.BW_100_Alpha_0_5);
        String str = linkedList != null ? (String) ph5.n0.X(linkedList) : null;
        if (!(str == null || str.length() == 0)) {
            String str2 = linkedList != null ? (String) ph5.n0.i0(linkedList) : null;
            if (!(str2 == null || str2.length() == 0)) {
                try {
                    StringBuilder sb6 = new StringBuilder("#");
                    sb6.append(linkedList != null ? (String) linkedList.getFirst() : null);
                    color = Color.parseColor(sb6.toString());
                } catch (Exception unused) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f105391d, "color parse false", null);
                }
            }
        }
        view.setBackgroundColor(color);
    }

    public final void V3(String qrUrl, String concertBgUrl, String headerUrl, String viewBgUrl, String logoUrl, boolean z16) {
        kotlin.jvm.internal.o.g(qrUrl, "qrUrl");
        kotlin.jvm.internal.o.g(concertBgUrl, "concertBgUrl");
        kotlin.jvm.internal.o.g(headerUrl, "headerUrl");
        kotlin.jvm.internal.o.g(viewBgUrl, "viewBgUrl");
        kotlin.jvm.internal.o.g(logoUrl, "logoUrl");
        this.f105418y0.clear();
        ImageView imageView = this.B;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("concertVisitorShareImage");
            throw null;
        }
        f40 f40Var = f40.f119621e;
        oe2.o1 o1Var = oe2.o1.f319037s;
        P3(this, qrUrl, imageView, true, f40Var, o1Var, z16, 0, 64, null);
        ImageView imageView2 = this.C;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("concertUserHeadImg");
            throw null;
        }
        P3(this, headerUrl, imageView2, false, null, null, z16, this.f105409s1, 24, null);
        ImageView imageView3 = this.D;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("concertTicketPicBg");
            throw null;
        }
        P3(this, concertBgUrl, imageView3, true, f40Var, o1Var, z16, 0, 64, null);
        ImageView imageView4 = this.f105415x;
        if (imageView4 == null) {
            kotlin.jvm.internal.o.o("concertLogoIv");
            throw null;
        }
        O3(logoUrl, imageView4, false, f40Var, o1Var, z16, 0);
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new oe2.z3(viewBgUrl, f40Var), p1Var.h(o1Var));
        se seVar = new se(this, z16);
        cVarB.getClass();
        cVarB.f247285d = seVar;
        cVarB.f();
    }

    public final void W3(ViewGroup viewGroup, int i16) {
        int childCount = viewGroup.getChildCount();
        if (childCount < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            View childAt = viewGroup.getChildAt(i17);
            if (childAt instanceof ViewGroup) {
                W3((ViewGroup) childAt, i16);
            } else if (childAt instanceof TextView) {
                ((TextView) childAt).setTextColor(i16);
            }
            if (i17 == childCount) {
                return;
            } else {
                i17++;
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.apl;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        K3();
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        G3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws JSONException {
        String string;
        String stringExtra = getIntent().getStringExtra("concert_ticket_info_enter_scene");
        if (stringExtra == null) {
            stringExtra = "3";
        }
        this.P = stringExtra;
        if (stringExtra.length() == 0) {
            this.P = "3";
        }
        this.X = System.currentTimeMillis();
        this.Z = getIntent().getStringExtra("concert_ticket_info_context_id");
        this.f105402p0 = getIntent().getStringExtra("concert_ticket_info_comment_scene");
        getIntent().getStringExtra("concert_ticket_info_anchor_name");
        h40 h40Var = new h40();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("concert_ticket_info_data");
        String str = "";
        if (byteArrayExtra == null) {
            h40Var = null;
        } else {
            try {
                h40Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        this.T = h40Var;
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        String strC = this.Z;
        String enterScene = this.P;
        h40 h40Var2 = this.T;
        if (h40Var2 != null && (string = h40Var2.getString(0)) != null) {
            str = string;
        }
        p0Var.getClass();
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        FinderBroadcastPageInStruct finderBroadcastPageInStruct = new FinderBroadcastPageInStruct();
        if (strC == null || strC.length() == 0) {
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            strC = fx1.b.c();
        }
        finderBroadcastPageInStruct.q(strC);
        finderBroadcastPageInStruct.r("1003");
        String str2 = "311";
        if ("311".length() == 0) {
            ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
            str2 = ex1.a.f224471n;
        }
        finderBroadcastPageInStruct.p(str2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_sence", enterScene);
        jSONObject.put("activityid", str);
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        finderBroadcastPageInStruct.s(wk5.i0.r(string2, ",", ";", false));
        finderBroadcastPageInStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report22946, contextid = " + finderBroadcastPageInStruct.f53714i + ", page_id = " + finderBroadcastPageInStruct.f53710e + ", commentScene = " + finderBroadcastPageInStruct.f53719n, null);
        View viewFindViewById = findViewById(R.id.evq);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f105392e = (WeImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.evu);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f105393f = (ConcertTicketTextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.c9i);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f105394g = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.c9j);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = findViewById(R.id.c96);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f105399n = (ConcertTicketTextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.c9l);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f105400o = (ConcertTicketTextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.f40507c95);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f105401p = (ConcertTicketTextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.r2b);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f105404q = (ConcertTicketTextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.r2a);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f105406r = viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.r4y);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f105395h = viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.evx);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f105396i = (RCConstraintLayout) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.c9p);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.B = (ImageView) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.c9h);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.C = (ImageView) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.evt);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.E = (ImageView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.f40506c94);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.D = (ImageView) viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.c9a);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.f105398m = (LinearLayout) viewFindViewById16;
        View viewFindViewById17 = findViewById(R.id.evs);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        View viewFindViewById18 = findViewById(R.id.c97);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.f105408s = (ConcertTicketTextView) viewFindViewById18;
        View viewFindViewById19 = findViewById(R.id.c9g);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        this.f105412u = (ConcertTicketTextView) viewFindViewById19;
        View viewFindViewById20 = findViewById(R.id.c9e);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        this.f105410t = (ConcertTicketTextView) viewFindViewById20;
        View viewFindViewById21 = findViewById(R.id.c9b);
        kotlin.jvm.internal.o.f(viewFindViewById21, "findViewById(...)");
        this.f105414w = (ConcertTicketTextView) viewFindViewById21;
        View viewFindViewById22 = findViewById(R.id.c9c);
        kotlin.jvm.internal.o.f(viewFindViewById22, "findViewById(...)");
        this.f105415x = (ImageView) viewFindViewById22;
        View viewFindViewById23 = findViewById(R.id.c9f);
        kotlin.jvm.internal.o.f(viewFindViewById23, "findViewById(...)");
        this.f105417y = (FrameLayout) viewFindViewById23;
        View viewFindViewById24 = findViewById(R.id.c9o);
        kotlin.jvm.internal.o.f(viewFindViewById24, "findViewById(...)");
        this.f105413v = (ConcertTicketTextView) viewFindViewById24;
        View viewFindViewById25 = findViewById(R.id.c9q);
        kotlin.jvm.internal.o.f(viewFindViewById25, "findViewById(...)");
        this.A = (ConcertTicketTextView) viewFindViewById25;
        View viewFindViewById26 = findViewById(R.id.c9k);
        kotlin.jvm.internal.o.f(viewFindViewById26, "findViewById(...)");
        this.F = (ConstraintLayout) viewFindViewById26;
        View viewFindViewById27 = findViewById(R.id.c9n);
        kotlin.jvm.internal.o.f(viewFindViewById27, "findViewById(...)");
        this.G = (TextView) viewFindViewById27;
        View viewFindViewById28 = findViewById(R.id.c9_);
        kotlin.jvm.internal.o.f(viewFindViewById28, "findViewById(...)");
        View viewFindViewById29 = findViewById(R.id.f43547og3);
        kotlin.jvm.internal.o.f(viewFindViewById29, "findViewById(...)");
        this.f105419z = (TextView) viewFindViewById29;
        View viewFindViewById30 = findViewById(R.id.nsr);
        kotlin.jvm.internal.o.f(viewFindViewById30, "findViewById(...)");
        this.H = (ScrollView) viewFindViewById30;
        View viewFindViewById31 = findViewById(R.id.r3_);
        kotlin.jvm.internal.o.f(viewFindViewById31, "findViewById(...)");
        this.I = (RoundCornerRelativeLayout) viewFindViewById31;
        View viewFindViewById32 = findViewById(R.id.r38);
        kotlin.jvm.internal.o.f(viewFindViewById32, "findViewById(...)");
        this.f105390J = (ImageView) viewFindViewById32;
        View viewFindViewById33 = findViewById(R.id.r39);
        kotlin.jvm.internal.o.f(viewFindViewById33, "findViewById(...)");
        this.K = (ImageView) viewFindViewById33;
        View viewFindViewById34 = findViewById(R.id.r3a);
        TextView textView = (TextView) viewFindViewById34;
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        kotlin.jvm.internal.o.f(viewFindViewById34, "apply(...)");
        this.L = (TextView) viewFindViewById34;
        View viewFindViewById35 = findViewById(R.id.r37);
        kotlin.jvm.internal.o.f(viewFindViewById35, "findViewById(...)");
        this.M = (WeImageView) viewFindViewById35;
        View viewFindViewById36 = findViewById(R.id.f40423by4);
        kotlin.jvm.internal.o.f(viewFindViewById36, "findViewById(...)");
        this.N = viewFindViewById36;
        View view = this.f105395h;
        if (view == null) {
            kotlin.jvm.internal.o.o("ticketAndBottomJumpArea");
            throw null;
        }
        MapExpandKt.visitChild(view, td.f103214d);
        G3();
        View view2 = this.f105395h;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("ticketAndBottomJumpArea");
            throw null;
        }
        view2.post(new ud(this));
        RCConstraintLayout rCConstraintLayout = this.f105396i;
        if (rCConstraintLayout == null) {
            kotlin.jvm.internal.o.o("concertTicketViewRoot");
            throw null;
        }
        s65.a1.h(rCConstraintLayout, new vd(this));
        ConcertTicketTextView concertTicketTextView = this.f105404q;
        if (concertTicketTextView == null) {
            kotlin.jvm.internal.o.o("miniShareBtn");
            throw null;
        }
        s65.a1.h(concertTicketTextView, new wd(this));
        WeImageView weImageView = this.f105392e;
        if (weImageView == null) {
            kotlin.jvm.internal.o.o("closeBtn");
            throw null;
        }
        weImageView.setOnClickListener(new ce(this));
        ConcertTicketTextView concertTicketTextView2 = this.f105393f;
        if (concertTicketTextView2 == null) {
            kotlin.jvm.internal.o.o("shareBtn");
            throw null;
        }
        concertTicketTextView2.setOnClickListener(new de(this));
        md2.k4 k4Var = md2.k4.f304092a;
        ConcertTicketTextView concertTicketTextView3 = this.f105404q;
        if (concertTicketTextView3 == null) {
            kotlin.jvm.internal.o.o("miniShareBtn");
            throw null;
        }
        md2.k4.b3(k4Var, concertTicketTextView3, 0, 0, 6, null);
        ConcertTicketTextView concertTicketTextView4 = this.f105404q;
        if (concertTicketTextView4 == null) {
            kotlin.jvm.internal.o.o("miniShareBtn");
            throw null;
        }
        concertTicketTextView4.setOnClickListener(new ee(this));
        ConcertTicketTextView concertTicketTextView5 = this.f105399n;
        if (concertTicketTextView5 == null) {
            kotlin.jvm.internal.o.o("changeWordBtn");
            throw null;
        }
        concertTicketTextView5.setOnClickListener(new fe(this));
        ConcertTicketTextView concertTicketTextView6 = this.f105400o;
        if (concertTicketTextView6 == null) {
            kotlin.jvm.internal.o.o("saveImgBtn");
            throw null;
        }
        md2.k4.b3(k4Var, concertTicketTextView6, 0, 0, 6, null);
        ConcertTicketTextView concertTicketTextView7 = this.f105400o;
        if (concertTicketTextView7 == null) {
            kotlin.jvm.internal.o.o("saveImgBtn");
            throw null;
        }
        concertTicketTextView7.setOnClickListener(new ge(this));
        ConcertTicketTextView concertTicketTextView8 = this.f105401p;
        if (concertTicketTextView8 == null) {
            kotlin.jvm.internal.o.o("changeImgBtn");
            throw null;
        }
        md2.k4.b3(k4Var, concertTicketTextView8, 0, 0, 6, null);
        ConcertTicketTextView concertTicketTextView9 = this.f105401p;
        if (concertTicketTextView9 == null) {
            kotlin.jvm.internal.o.o("changeImgBtn");
            throw null;
        }
        concertTicketTextView9.setOnClickListener(new he(this));
        ScrollView scrollView = this.H;
        if (scrollView != null) {
            scrollView.setOnTouchListener(ie.f101132d);
        } else {
            kotlin.jvm.internal.o.o("sv");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() throws JSONException {
        String string;
        md.f101499a.a();
        if (!this.Y) {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            long j16 = this.X;
            String strC = this.Z;
            String enterScene = this.P;
            h40 h40Var = this.T;
            if (h40Var == null || (string = h40Var.getString(0)) == null) {
                string = "";
            }
            p0Var.getClass();
            kotlin.jvm.internal.o.g(enterScene, "enterScene");
            FinderBroadcastPageOutStruct finderBroadcastPageOutStruct = new FinderBroadcastPageOutStruct();
            if (strC == null || strC.length() == 0) {
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                strC = fx1.b.c();
            }
            finderBroadcastPageOutStruct.q(strC);
            finderBroadcastPageOutStruct.r("1003");
            finderBroadcastPageOutStruct.p("311");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("staytime", j16);
            jSONObject.put("enter_sence", enterScene);
            jSONObject.put("activityid", string);
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            finderBroadcastPageOutStruct.s(wk5.i0.r(string2, ",", ";", false));
            finderBroadcastPageOutStruct.k();
            com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report22947, contextid = " + finderBroadcastPageOutStruct.f53726i + ", page_id = " + finderBroadcastPageOutStruct.f53722e + ", commentScene = " + finderBroadcastPageOutStruct.f53730m + ", pg_udf_kv = " + finderBroadcastPageOutStruct.f53729l, null);
            this.Y = true;
        }
        this.f105418y0.clear();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        String str = this.f105391d;
        super.onPause();
        h40 h40Var = this.T;
        if (h40Var != null && h40Var.getBoolean(23)) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j(str, "choose resouceId: " + this.f105403p1, null);
                l32 l32Var = new l32();
                l32Var.set(1, g32.i4.f235504a.a(7996));
                h40 h40Var2 = this.T;
                l32Var.set(2, h40Var2 != null ? h40Var2.getString(0) : null);
                l32Var.set(3, this.f105403p1);
                l32Var.set(4, np2.c.e(getContext()));
                l32Var.d().j();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "#FinderLiveSwitchConcertTicketReq fail. " + e16, null);
            }
        }
    }
}
