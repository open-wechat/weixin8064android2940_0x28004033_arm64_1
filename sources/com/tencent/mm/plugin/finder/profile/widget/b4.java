package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberAreaUI;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberPreviewUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pp2.ya;
import pp2.za;
import wq4.al2;
import wq4.nv1;
import wq4.sv1;
import wq4.xu4;

/* loaded from: classes3.dex */
public final class b4 implements za {
    public static final r2 I = new r2(null);
    public di5.a A;
    public String B;
    public int C;
    public String D;
    public String E;
    public boolean F;
    public di5.p G;
    public Integer H;

    /* renamed from: a */
    public final String f117628a;

    /* renamed from: b */
    public final Context f117629b;

    /* renamed from: c */
    public final boolean f117630c;

    /* renamed from: d */
    public final al2 f117631d;

    /* renamed from: e */
    public final int f117632e;

    /* renamed from: f */
    public final boolean f117633f;

    /* renamed from: g */
    public final boolean f117634g;

    /* renamed from: h */
    public final rj.l f117635h;

    /* renamed from: i */
    public final String f117636i;

    /* renamed from: j */
    public final String f117637j;

    /* renamed from: k */
    public com.tencent.mm.ui.widget.dialog.o3 f117638k;

    /* renamed from: l */
    public TextView f117639l;

    /* renamed from: m */
    public RecyclerView f117640m;

    /* renamed from: n */
    public final List f117641n;

    /* renamed from: o */
    public n3 f117642o;

    /* renamed from: p */
    public WxRefreshLayout f117643p;

    /* renamed from: q */
    public g32.w0 f117644q;

    /* renamed from: r */
    public sv1 f117645r;

    /* renamed from: s */
    public nv1 f117646s;

    /* renamed from: t */
    public boolean f117647t;

    /* renamed from: u */
    public boolean f117648u;

    /* renamed from: v */
    public com.tencent.mm.ui.widget.dialog.i1 f117649v;

    /* renamed from: w */
    public final u2 f117650w;

    /* renamed from: x */
    public ya f117651x;

    /* renamed from: y */
    public boolean f117652y;

    /* renamed from: z */
    public String f117653z;

    public b4(String anchorFinderUsername, Context context, boolean z16, al2 contextObj, int i16, boolean z17, boolean z18, rj.l userExtInfoCache, String commentScene, String fromQrcode) {
        kotlin.jvm.internal.o.g(anchorFinderUsername, "anchorFinderUsername");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(userExtInfoCache, "userExtInfoCache");
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        kotlin.jvm.internal.o.g(fromQrcode, "fromQrcode");
        this.f117628a = anchorFinderUsername;
        this.f117629b = context;
        this.f117630c = z16;
        this.f117631d = contextObj;
        this.f117632e = i16;
        this.f117633f = z17;
        this.f117634g = z18;
        this.f117635h = userExtInfoCache;
        this.f117636i = commentScene;
        this.f117637j = fromQrcode;
        this.f117641n = new ArrayList();
        this.f117650w = new u2(this);
        this.f117653z = "";
        this.B = "";
        this.D = "";
        this.E = "";
    }

    public static final void b(b4 b4Var) {
        String string;
        boolean z16;
        boolean z17 = !b4Var.f117633f;
        boolean z18 = b4Var.f117630c;
        if (!z18) {
            Iterator it = ((ArrayList) b4Var.f117641n).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                }
                v2 v2Var = (v2) it.next();
                String string2 = v2Var.f117910a.getString(8);
                if (string2 == null || string2.length() == 0) {
                    xu4 xu4Var = (xu4) v2Var.f117910a.getCustom(10);
                    if (!(xu4Var != null && xu4Var.getBoolean(0))) {
                        z16 = true;
                        break;
                    }
                }
            }
            if (!z16) {
                z17 = false;
            }
        }
        if (z18 && !b4Var.f117652y) {
            z17 = false;
        }
        if (!z17) {
            TextView textView = b4Var.f117639l;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView2 = b4Var.f117639l;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = b4Var.f117639l;
        if (textView3 != null) {
            if (b4Var.f117652y) {
                string = b4Var.f117653z;
            } else {
                sv1 sv1Var = b4Var.f117645r;
                boolean z19 = sv1Var != null && sv1Var.getInteger(2) == sv1Var.getInteger(3);
                Context context = b4Var.f117629b;
                if (z19) {
                    string = context.getString(R.string.eyl);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                } else {
                    string = context.getString(R.string.eyk);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                }
            }
            textView3.setText(string);
        }
    }

    public static void d(b4 b4Var, boolean z16, String str, String str2, int i16, int i17, Object obj) {
        String str3 = (i17 & 4) != 0 ? "" : str2;
        int i18 = (i17 & 8) != 0 ? 0 : i16;
        g32.w0 w0Var = b4Var.f117644q;
        if (w0Var != null) {
            w0Var.e();
        }
        Context context = b4Var.f117629b;
        int i19 = ((context instanceof FinderMemberAreaUI) || (context instanceof FinderMemberPreviewUI)) ? 1 : 0;
        com.tencent.mm.sdk.platformtools.m2.j("FinderMoreLiveNoticeListWidget", "#loadData fromHead=" + z16 + ", noticeType=" + i19 + ", lastNoticeStartTime=" + i18 + ", anchorFinderUsername=" + str3, null);
        g32.w0 w0Var2 = new g32.w0(null, null, str3, i18, null, null, null, null, z16 ? 1 : 0, Integer.valueOf(i19), null, com.tencent.mm.plugin.appbrand.jsapi.pay.g1.CTRL_INDEX, null);
        ma5.g gVarJ = w0Var2.j();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) context);
        gVarJ.K(new t3(z16, b4Var, str3, i19));
        b4Var.f117644q = w0Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:358:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x015d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(com.tencent.mm.plugin.finder.profile.widget.v2 r55, int r56, int r57) {
        /*
            Method dump skipped, instructions count: 1686
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.widget.b4.c(com.tencent.mm.plugin.finder.profile.widget.v2, int, int):void");
    }

    public final void e() {
        n3 n3Var = this.f117642o;
        if (n3Var != null) {
            n3Var.f117777g = this.f117647t;
        }
        if (n3Var != null) {
            n3Var.notifyDataSetChanged();
        }
    }

    public final void f(String noticeId) {
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        Iterator it = ((ArrayList) this.f117641n).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (kotlin.jvm.internal.o.b(((v2) it.next()).f117910a.getString(4), noticeId)) {
                it.remove();
                break;
            }
        }
        e();
    }

    public /* synthetic */ b4(String str, Context context, boolean z16, al2 al2Var, int i16, boolean z17, boolean z18, rj.l lVar, String str2, String str3, int i17, kotlin.jvm.internal.i iVar) {
        this(str, context, z16, al2Var, (i17 & 16) != 0 ? 101 : i16, z17, z18, lVar, str2, (i17 & 512) != 0 ? "" : str3);
    }
}
