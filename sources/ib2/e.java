package ib2;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.view.PotholingImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import d05.u;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oe2.m1;
import oe2.n0;
import oe2.o1;
import oe2.p1;
import oe2.p3;
import oe2.r4;
import oe2.s0;
import oe2.w;
import oh5.f0;
import oh5.n;
import pp2.f5;
import rd5.t0;
import v72.c0;
import v72.g1;
import xd2.p;

/* loaded from: classes3.dex */
public class e extends RelativeLayout implements l92.e {

    /* renamed from: d */
    public final int f269165d;

    /* renamed from: e */
    public final String f269166e;

    /* renamed from: f */
    public final int f269167f;

    /* renamed from: g */
    public f f269168g;

    /* renamed from: h */
    public final c0 f269169h;

    /* renamed from: i */
    public p f269170i;

    /* renamed from: m */
    public boolean f269171m;

    /* renamed from: n */
    public int f269172n;

    /* renamed from: o */
    public ArrayList f269173o;

    /* renamed from: p */
    public be2.a f269174p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, int i16, String coverUrl, int i17) {
        super(context);
        o.g(context, "context");
        o.g(coverUrl, "coverUrl");
        this.f269165d = i16;
        this.f269166e = coverUrl;
        this.f269167f = i17;
        View viewInflate = ad.b(context).inflate(R.layout.auk, (ViewGroup) this, false);
        int i18 = R.id.eop;
        View viewA = q5.b.a(viewInflate, R.id.eop);
        if (viewA != null) {
            g1 g1VarA = g1.a(viewA);
            RoundCornerConstraintLayout roundCornerConstraintLayout = (RoundCornerConstraintLayout) viewInflate;
            int i19 = R.id.gxq;
            Guideline guideline = (Guideline) q5.b.a(viewInflate, R.id.gxq);
            if (guideline != null) {
                i19 = R.id.jis;
                PotholingImageView potholingImageView = (PotholingImageView) q5.b.a(viewInflate, R.id.jis);
                if (potholingImageView != null) {
                    i19 = R.id.jix;
                    ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.jix);
                    if (imageView != null) {
                        i19 = R.id.jj9;
                        ImageView imageView2 = (ImageView) q5.b.a(viewInflate, R.id.jj9);
                        if (imageView2 != null) {
                            i19 = R.id.kw2;
                            ImageView imageView3 = (ImageView) q5.b.a(viewInflate, R.id.kw2);
                            if (imageView3 != null) {
                                i19 = R.id.kw3;
                                TextView textView = (TextView) q5.b.a(viewInflate, R.id.kw3);
                                if (textView != null) {
                                    this.f269169h = new c0(roundCornerConstraintLayout, g1VarA, roundCornerConstraintLayout, guideline, potholingImageView, imageView, imageView2, imageView3, textView);
                                    this.f269174p = be2.a.f14702f;
                                    addView(roundCornerConstraintLayout);
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            i18 = i19;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i18)));
    }

    private final int getRadius() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(ib2.g r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.o.g(r8, r0)
            be2.a r0 = r8.f269179b
            r7.f269174p = r0
            ib2.f r1 = r8.f269183f
            r7.f269168g = r1
            be2.a r1 = be2.a.f14704h
            r2 = 0
            r3 = 0
            r4 = 1
            l92.a r5 = r8.f269178a
            if (r0 != r1) goto L30
            if (r5 == 0) goto L23
            l92.h r0 = r5.f296807b
            if (r0 == 0) goto L23
            int r0 = r0.f296837g
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L24
        L23:
            r0 = r2
        L24:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            boolean r0 = kotlin.jvm.internal.o.b(r0, r6)
            if (r0 == 0) goto L30
            r0 = r4
            goto L31
        L30:
            r0 = r3
        L31:
            r7.f269171m = r0
            int r0 = r8.f269181d
            r7.f269172n = r0
            java.util.ArrayList r0 = r8.f269182e
            r7.f269173o = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r6 = "start bindData isAudioMode: "
            r0.<init>(r6)
            boolean r8 = r8.f269180c
            r0.append(r8)
            java.lang.String r6 = " isNormalFocusMode: "
            r0.append(r6)
            boolean r6 = r7.f269171m
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            r7.e(r0)
            if (r5 == 0) goto L5c
            xd2.p r2 = r5.f296806a
        L5c:
            r7.f269170i = r2
            be2.a r0 = r7.f269174p
            if (r0 == r1) goto L64
            r0 = r4
            goto L65
        L64:
            r0 = r3
        L65:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            v72.c0 r2 = r7.f269169h
            if (r0 != 0) goto L81
            android.widget.ImageView r0 = r2.f379662e
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            kotlin.jvm.internal.o.e(r0, r1)
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r0 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r0
            boolean r5 = r7.f269171m
            if (r5 == 0) goto L7d
            r5 = 1048576000(0x3e800000, float:0.25)
            goto L7f
        L7d:
            r5 = 1056964608(0x3f000000, float:0.5)
        L7f:
            r0.N = r5
        L81:
            r7.setCorner(r3)
            int r0 = r7.f269165d
            if (r0 == r4) goto La7
            r5 = 2
            if (r0 == r5) goto L96
            r5 = 3
            if (r0 == r5) goto L92
            r5 = 4
            if (r0 == r5) goto L92
            goto Laa
        L92:
            r7.c(r8)
            goto Laa
        L96:
            xd2.p r8 = r7.f269170i
            if (r8 == 0) goto Laa
            android.widget.ImageView r8 = r2.f379662e
            r5 = 8
            r8.setVisibility(r5)
            android.widget.ImageView r8 = r2.f379663f
            r8.setVisibility(r5)
            goto Laa
        La7:
            r7.d()
        Laa:
            androidx.constraintlayout.widget.Guideline r8 = r2.f379660c
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            kotlin.jvm.internal.o.e(r8, r1)
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r8 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r8
            boolean r1 = r7.f269171m
            if (r1 == 0) goto Lbd
            if (r0 != r4) goto Lbd
            int r3 = r7.f269172n
        Lbd:
            r8.f6556b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ib2.e.a(ib2.g):void");
    }

    public final void b(boolean z16) {
        f0 f0Var;
        c0 c0Var = this.f269169h;
        if (!z16) {
            c0Var.f379661d.p();
            return;
        }
        ArrayList arrayList = this.f269173o;
        if (arrayList != null) {
            c0Var.f379661d.r(getRadius(), arrayList);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            c0Var.f379661d.p();
        }
    }

    public void c(boolean z16) {
        this.f269169h.f379662e.setVisibility(8);
        this.f269169h.f379663f.setVisibility(8);
        m2.j("MicCommonFocusWidget", "fillAnchorContent: " + z16 + " coverUrl: " + this.f269166e + " drawable: " + this.f269169h.f379661d.getDrawable() + " micType: " + this.f269165d, null);
        if (!z16) {
            f fVar = this.f269168g;
            if (fVar != null && fVar.f269177c >= fVar.f269175a) {
                fVar.f269176b.invoke();
            }
            this.f269169h.f379661d.setVisibility(4);
            return;
        }
        this.f269169h.f379661d.setVisibility(0);
        if (this.f269169h.f379661d.getDrawable() == null || this.f269169h.f379661d.getVisibility() == 8) {
            m2.j("MicCommonFocusWidget", "fillAnchorContent load anchorBitmap", null);
            String str = this.f269166e;
            if (str == null || str.length() == 0) {
                return;
            }
            m1 m1Var = new m1((ij0.e) ((n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue());
            String str2 = this.f269166e;
            if (str2 == null) {
                str2 = "";
            }
            gj0.c cVarA = m1Var.a(new s0(str2));
            c cVar = new c(this, z16);
            cVarA.getClass();
            cVarA.f247285d = cVar;
            cVarA.f();
        }
    }

    public void d() throws Throwable {
        p pVar = this.f269170i;
        if (pVar != null) {
            boolean z16 = true;
            if (this.f269174p != be2.a.f14704h) {
                this.f269169h.f379662e.setVisibility(8);
                ImageView micNormalHead = this.f269169h.f379663f;
                o.f(micNormalHead, "micNormalHead");
                g(pVar, micNormalHead);
            } else {
                this.f269169h.f379663f.setVisibility(8);
                ImageView micFocusHead = this.f269169h.f379662e;
                o.f(micFocusHead, "micFocusHead");
                g(pVar, micFocusHead);
            }
            PotholingImageView micBg = this.f269169h.f379661d;
            o.f(micBg, "micBg");
            String str = pVar.f422720b;
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (z16) {
                ((t0) t0.f344539d).g(new zi0.d(ao.b.decodeResource(getContext().getResources(), R.raw.default_avatar, null), new d(micBg), 20.0f, getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_4)));
            } else {
                p1 p1Var = p1.f319052a;
                p1Var.c().c(new n0(pVar.f422720b, f40.f119622f), micBg, p1Var.h(o1.f319029h));
            }
            b(this.f269171m);
        }
    }

    public final void e(String str) {
        StringBuilder sb6 = new StringBuilder("LiveMicMiniFocusWidget_");
        sb6.append(this.f269165d);
        sb6.append('_');
        p pVar = this.f269170i;
        sb6.append(pVar != null ? pVar.f422719a : null);
        m2.j(sb6.toString(), str, null);
    }

    public final void f(boolean z16) {
        int i16 = this.f269165d;
        if (i16 == 3 || i16 == 4) {
            e("onAnchorAudioChange: " + z16);
            c(z16);
        }
    }

    public final void g(p userData, ImageView imgView) {
        o.g(userData, "userData");
        o.g(imgView, "imgView");
        imgView.setVisibility(0);
        boolean zL3 = d3.L3(userData.f422721c);
        p1 p1Var = p1.f319052a;
        if (zL3) {
            p1Var.a().c(new w(userData.f422720b, null, 2, null), imgView, p1Var.h(o1.f319029h));
        } else {
            p1Var.l().c(new w(userData.f422720b, null, 2, null), imgView, p1Var.h(o1.f319033o));
        }
    }

    public /* bridge */ /* synthetic */ o92.a getBattleResultWidgetCallback() {
        return null;
    }

    public final p getBindLinkMicUser() {
        return this.f269170i;
    }

    public final String getBindSdkUserId() {
        String str;
        p pVar = this.f269170i;
        return (pVar == null || (str = pVar.f422719a) == null) ? "" : str;
    }

    public final String getCoverUrl() {
        return this.f269166e;
    }

    public final int getMicType() {
        return this.f269165d;
    }

    public final be2.a getMicWidgetMode() {
        return this.f269174p;
    }

    public final ArrayList<RectF> getPotholingRectList() {
        return this.f269173o;
    }

    public final int getRightOffestSize() {
        return this.f269172n;
    }

    public final int getScene() {
        return this.f269167f;
    }

    public final c0 getViewBinding() {
        return this.f269169h;
    }

    public final void setBindLinkMicUser(p pVar) {
        this.f269170i = pVar;
    }

    public final void setCorner(int i16) {
        this.f269169h.f379658a.setRadius(i16);
    }

    public final void setMicWidgetMode(be2.a aVar) {
        o.g(aVar, "<set-?>");
        this.f269174p = aVar;
    }

    public final void setNormalFocusMode(boolean z16) {
        this.f269171m = z16;
    }

    public final void setPotholingRectList(ArrayList<RectF> arrayList) {
        this.f269173o = arrayList;
    }

    public final void setRightOffestSize(int i16) {
        this.f269172n = i16;
    }
}
