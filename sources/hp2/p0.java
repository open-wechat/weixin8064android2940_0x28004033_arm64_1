package hp2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.ui.FinderPreviewCoverUI;
import com.tencent.mm.plugin.finder.ui.FinderSelectCoverUI;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.vfs.w6;
import f12.o2;
import fk2.k2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import sf2.a5;
import wq4.bd5;
import wq4.c40;
import wq4.d40;
import wq4.gr4;
import wq4.h24;
import wq4.o04;
import wq4.q04;
import wq4.q51;
import wq4.t95;
import wq4.u72;
import wq4.wa6;

/* loaded from: classes2.dex */
public class p0 extends e {
    public final ArrayList A;
    public c40 B;
    public String C;
    public String D;
    public String E;
    public String F;
    public int G;
    public boolean H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public Rect f264228J;
    public int K;
    public bd5 L;
    public final LinkedList M;
    public long N;
    public final m P;
    public a5 Q;
    public h24 R;
    public String S;

    /* renamed from: p, reason: collision with root package name */
    public final String f264229p;

    /* renamed from: q, reason: collision with root package name */
    public View f264230q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f264231r;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f264232s;

    /* renamed from: t, reason: collision with root package name */
    public View f264233t;

    /* renamed from: u, reason: collision with root package name */
    public View f264234u;

    /* renamed from: v, reason: collision with root package name */
    public View f264235v;

    /* renamed from: w, reason: collision with root package name */
    public View f264236w;

    /* renamed from: x, reason: collision with root package name */
    public View f264237x;

    /* renamed from: y, reason: collision with root package name */
    public ArrayList f264238y;

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f264239z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(Context activity, String username) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(username, "username");
        this.f264229p = username;
        this.f264239z = new ArrayList();
        this.A = new ArrayList();
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.I = "";
        this.K = -1;
        this.M = new LinkedList();
        this.P = new m();
        this.S = "";
    }

    public static final com.tencent.mm.plugin.sight.base.b m(p0 p0Var, String str) {
        p0Var.getClass();
        com.tencent.mm.plugin.sight.base.b bVarE = j42.k.e(str);
        p0Var.M.add(Integer.valueOf(bVarE != null ? bVarE.f152631b : 0));
        p0Var.N += bVarE != null ? bVarE.f152630a : 0L;
        return bVarE;
    }

    @Override // hp2.n
    public q0 a() {
        FinderItem finderItemK = f().k();
        Context context = this.f264162d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(vi2.a5.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        vi2.a5 a5Var = (vi2.a5) c1VarA;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        int i16 = ((zl2.j0) zVar2.a((AppCompatActivity) context).a(zl2.j0.class)).f446094p;
        if (finderItemK != null && !x8.L0(f().m())) {
            return new q0(true, finderItemK.getMediaType(), null, this.S, i16, null, null, 96, null);
        }
        if (!a5Var.f382193p.isEmpty()) {
            o04 o04Var = new o04();
            o04Var.getList(0).addAll(a5Var.f382193p);
            o04Var.set(9, Boolean.TRUE);
            return new q0(true, 4, o04Var, "", i16, null, null, 96, null);
        }
        o04 o04Var2 = new o04();
        Bundle bundle = this.f264163e;
        o04Var2.set(2, bundle != null ? bundle.getString("ORIGIN_MUSIC_ID") : null);
        Bundle bundle2 = this.f264163e;
        o04Var2.set(3, bundle2 != null ? bundle2.getString("ORIGIN_MUSIC_PATH") : null);
        Bundle bundle3 = this.f264163e;
        int i17 = 4;
        o04Var2.set(4, bundle3 != null ? bundle3.getString("ORIGIN_BGM_URL") : null);
        Bundle bundle4 = this.f264163e;
        o04Var2.set(5, Boolean.valueOf(bundle4 != null ? bundle4.getBoolean("MEDIA_IS_MUTE", false) : false));
        Bundle bundle5 = this.f264163e;
        o04Var2.set(6, Boolean.valueOf(bundle5 != null ? bundle5.getBoolean("MUSIC_IS_MUTE", false) : false));
        Bundle bundle6 = this.f264163e;
        o04Var2.set(7, Integer.valueOf(bundle6 != null ? bundle6.getInt("SOUND_TRACK_TYPE", 0) : 0));
        Bundle bundle7 = this.f264163e;
        o04Var2.set(8, bundle7 != null ? bundle7.getString("MUSIC_FEED_ID") : null);
        o04Var2.set(1, this.f264164f);
        Bundle bundle8 = this.f264163e;
        o04Var2.set(10, bundle8 != null ? bundle8.getString("ORIGIN_FILE_PATH") : null);
        bd5 bd5Var = this.L;
        if (bd5Var != null) {
            bd5Var.f395469i = this.K;
        }
        m2.j("Finder.PostVideoWidget", "getUploadData: originMusicId=" + o04Var2.getString(2) + ", musicMute=" + o04Var2.getBoolean(6) + ", soundTrackType=" + o04Var2.getInteger(7), null);
        if (o() && o04Var2.getList(0).size() != 0) {
            int integer = ((q04) o04Var2.getList(0).get(0)).getInteger(2);
            if (j42.i0.r().contains(Integer.valueOf(integer))) {
                if (integer != 4 || o04Var2.getList(0).size() <= 1) {
                    LinkedList list = o04Var2.getList(0);
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((q04) it.next()).getInteger(2) != integer) {
                            }
                        }
                    }
                    i17 = integer;
                }
                i17 = 8;
                break;
            }
            i17 = integer;
        }
        List listE = e(false);
        if (!(true ^ listE.isEmpty())) {
            return new q0(false, finderItemK != null ? finderItemK.getMediaType() : 0, null, null, i16, null, null, 104, null);
        }
        o04Var2.getList(0).addAll(listE);
        return new q0(true, i17, o04Var2, this.S, i16, null, null, 96, null);
    }

    @Override // hp2.n
    public View b() {
        Context context = this.f264162d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        View viewInflate = ((Activity) context).getLayoutInflater().inflate(R.layout.b66, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f264230q = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.oy7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f264233t = viewFindViewById;
        View view = this.f264230q;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.o78);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f264231r = (ImageView) viewFindViewById2;
        View view2 = this.f264230q;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(R.id.f40140at3);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f264232s = (ImageView) viewFindViewById3;
        View view3 = this.f264230q;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        this.f264234u = view3.findViewById(R.id.gyw);
        View view4 = this.f264230q;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        this.f264235v = view4.findViewById(R.id.oxz);
        View view5 = this.f264230q;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById4 = view5.findViewById(R.id.miu);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f264236w = viewFindViewById4;
        View viewFindViewById5 = ((Activity) context).findViewById(R.id.f41418fw3);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f264237x = viewFindViewById5;
        View view6 = this.f264236w;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("selectCoverView");
            throw null;
        }
        View viewFindViewById6 = view6.findViewById(R.id.miu);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewFindViewById6, "choose_cover_button");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewFindViewById6, 40, 25496);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[4];
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(context);
        lVarArr[0] = new oh5.l("behaviour_session_id", jzVarF != null ? jzVarF.f126833p : null);
        jz jzVarF2 = fzVar.f(context);
        lVarArr[1] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
        jz jzVarF3 = fzVar.f(context);
        lVarArr[2] = new oh5.l("finder_tab_context_id", jzVarF3 != null ? jzVarF3.f126836q : null);
        jz jzVarF4 = fzVar.f(context);
        lVarArr[3] = new oh5.l("comment_scene", jzVarF4 != null ? Integer.valueOf(jzVarF4.f126830m) : null);
        ((kq1.a) vVar).Xd(viewFindViewById6, ph5.c1.j(lVarArr));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(viewFindViewById6, new i0(this));
        this.H = false;
        View view7 = this.f264230q;
        if (view7 != null) {
            return view7;
        }
        kotlin.jvm.internal.o.o("rootView");
        throw null;
    }

    @Override // hp2.e
    public boolean c() {
        c40 c40Var = this.B;
        if (c40Var != null) {
            kotlin.jvm.internal.o.d(c40Var);
            LinkedList<wa6> tracks = c40Var.f396126d;
            kotlin.jvm.internal.o.f(tracks, "tracks");
            for (wa6 wa6Var : tracks) {
                if (!w6.k(wa6Var.f413244d)) {
                    m2.j("Finder.PostVideoWidget", "[compositionInfo]video widget file:" + wa6Var.f413244d + " lost!", null);
                    return false;
                }
            }
            return true;
        }
        ArrayList<String> arrayList = this.f264238y;
        if (arrayList == null) {
            return true;
        }
        for (String str : arrayList) {
            if (!w6.k(str)) {
                m2.j("Finder.PostVideoWidget", "[videoFileList]video widget file:" + str + " lost!", null);
                return false;
            }
        }
        return true;
    }

    @Override // hp2.e
    public void d() {
        i();
        this.f264238y = null;
        this.f264239z.clear();
        this.A.clear();
        this.B = null;
        this.f264164f = null;
        this.E = "";
        this.D = "";
        this.G = 0;
        this.C = "";
        this.I = "";
        this.f264228J = null;
        View view = this.f264237x;
        if (view == null) {
            kotlin.jvm.internal.o.o("tipsView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget", "delMedia", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget", "delMedia", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.Q = null;
    }

    @Override // hp2.e
    public List e(boolean z16) {
        c40 c40Var;
        ArrayList arrayList;
        byte[] byteArray;
        LinkedList linkedList = new LinkedList();
        if (z16) {
            Bundle bundle = this.f264163e;
            if (bundle == null || (byteArray = bundle.getByteArray("video_composition")) == null) {
                c40Var = null;
            } else {
                com.tencent.mm.protobuf.f from = new c40().parseFrom(byteArray);
                kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.CompositionInfo");
                c40Var = (c40) from;
            }
        } else {
            c40Var = this.B;
        }
        if (c40Var != null) {
            q04 q04VarR = r(c40Var);
            n(q04VarR);
            linkedList.add(q04VarR);
        } else if (o() && (arrayList = this.f264238y) != null) {
            int i16 = 0;
            for (Object obj : arrayList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                q04 q04VarQ = q((String) obj, i16);
                n(q04VarQ);
                linkedList.add(q04VarQ);
                i16 = i17;
            }
        }
        return linkedList;
    }

    @Override // hp2.e
    public oh5.l g() {
        View view = this.f264233t;
        if (view == null) {
            kotlin.jvm.internal.o.o("container");
            throw null;
        }
        Integer numValueOf = Integer.valueOf(view.getWidth());
        View view2 = this.f264233t;
        if (view2 != null) {
            return new oh5.l(numValueOf, Integer.valueOf(view2.getHeight()));
        }
        kotlin.jvm.internal.o.o("container");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x02a2 A[Catch: IOException -> 0x02aa, TryCatch #0 {IOException -> 0x02aa, blocks: (B:58:0x0166, B:60:0x016f, B:63:0x01c9, B:64:0x01cd, B:66:0x01d3, B:67:0x01fd, B:69:0x0201, B:83:0x0237, B:85:0x023b, B:88:0x0243, B:93:0x0250, B:94:0x025d, B:96:0x026c, B:98:0x0278, B:104:0x0284, B:106:0x0288, B:107:0x028d, B:108:0x0290, B:109:0x0291, B:111:0x0295, B:112:0x029e, B:113:0x02a1, B:114:0x02a2, B:115:0x02a5, B:74:0x020d, B:76:0x0218, B:78:0x0222, B:80:0x0226, B:82:0x022a, B:116:0x02a6, B:117:0x02a9), top: B:249:0x0166 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x020d A[Catch: IOException -> 0x02aa, TryCatch #0 {IOException -> 0x02aa, blocks: (B:58:0x0166, B:60:0x016f, B:63:0x01c9, B:64:0x01cd, B:66:0x01d3, B:67:0x01fd, B:69:0x0201, B:83:0x0237, B:85:0x023b, B:88:0x0243, B:93:0x0250, B:94:0x025d, B:96:0x026c, B:98:0x0278, B:104:0x0284, B:106:0x0288, B:107:0x028d, B:108:0x0290, B:109:0x0291, B:111:0x0295, B:112:0x029e, B:113:0x02a1, B:114:0x02a2, B:115:0x02a5, B:74:0x020d, B:76:0x0218, B:78:0x0222, B:80:0x0226, B:82:0x022a, B:116:0x02a6, B:117:0x02a9), top: B:249:0x0166 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x023b A[Catch: IOException -> 0x02aa, TryCatch #0 {IOException -> 0x02aa, blocks: (B:58:0x0166, B:60:0x016f, B:63:0x01c9, B:64:0x01cd, B:66:0x01d3, B:67:0x01fd, B:69:0x0201, B:83:0x0237, B:85:0x023b, B:88:0x0243, B:93:0x0250, B:94:0x025d, B:96:0x026c, B:98:0x0278, B:104:0x0284, B:106:0x0288, B:107:0x028d, B:108:0x0290, B:109:0x0291, B:111:0x0295, B:112:0x029e, B:113:0x02a1, B:114:0x02a2, B:115:0x02a5, B:74:0x020d, B:76:0x0218, B:78:0x0222, B:80:0x0226, B:82:0x022a, B:116:0x02a6, B:117:0x02a9), top: B:249:0x0166 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0250 A[Catch: IOException -> 0x02aa, TryCatch #0 {IOException -> 0x02aa, blocks: (B:58:0x0166, B:60:0x016f, B:63:0x01c9, B:64:0x01cd, B:66:0x01d3, B:67:0x01fd, B:69:0x0201, B:83:0x0237, B:85:0x023b, B:88:0x0243, B:93:0x0250, B:94:0x025d, B:96:0x026c, B:98:0x0278, B:104:0x0284, B:106:0x0288, B:107:0x028d, B:108:0x0290, B:109:0x0291, B:111:0x0295, B:112:0x029e, B:113:0x02a1, B:114:0x02a2, B:115:0x02a5, B:74:0x020d, B:76:0x0218, B:78:0x0222, B:80:0x0226, B:82:0x022a, B:116:0x02a6, B:117:0x02a9), top: B:249:0x0166 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x026c A[Catch: IOException -> 0x02aa, TryCatch #0 {IOException -> 0x02aa, blocks: (B:58:0x0166, B:60:0x016f, B:63:0x01c9, B:64:0x01cd, B:66:0x01d3, B:67:0x01fd, B:69:0x0201, B:83:0x0237, B:85:0x023b, B:88:0x0243, B:93:0x0250, B:94:0x025d, B:96:0x026c, B:98:0x0278, B:104:0x0284, B:106:0x0288, B:107:0x028d, B:108:0x0290, B:109:0x0291, B:111:0x0295, B:112:0x029e, B:113:0x02a1, B:114:0x02a2, B:115:0x02a5, B:74:0x020d, B:76:0x0218, B:78:0x0222, B:80:0x0226, B:82:0x022a, B:116:0x02a6, B:117:0x02a9), top: B:249:0x0166 }] */
    @Override // hp2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k() {
        /*
            Method dump skipped, instructions count: 1446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hp2.p0.k():void");
    }

    @Override // hp2.e
    public void l(Bitmap thumb) throws Throwable {
        String string;
        boolean z16;
        String string2;
        View rootView;
        kotlin.jvm.internal.o.g(thumb, "thumb");
        int iG = f().g();
        this.f264165g = thumb.getWidth();
        this.f264166h = thumb.getHeight();
        m2.j("Finder.PostVideoWidget", "[showThumb] thumbWidth:" + this.f264165g + " thumbHeight:" + this.f264166h, null);
        oh5.o oVarN = im2.e0.f270956a.n(thumb.getWidth(), thumb.getHeight(), iG);
        ImageView imageView = this.f264231r;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("thumbIv");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Object obj = oVarN.f319916e;
        layoutParams.width = ((Number) obj).intValue();
        ImageView imageView2 = this.f264231r;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("thumbIv");
            throw null;
        }
        imageView2.getLayoutParams().height = ((Number) oVarN.f319917f).intValue();
        ImageView imageView3 = this.f264231r;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("thumbIv");
            throw null;
        }
        int i16 = imageView3.getLayoutParams().width;
        ImageView imageView4 = this.f264231r;
        if (imageView4 == null) {
            kotlin.jvm.internal.o.o("thumbIv");
            throw null;
        }
        int i17 = imageView4.getLayoutParams().height;
        View view = this.f264230q;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        ViewParent parent = view.getParent();
        LinearLayout linearLayout = parent instanceof LinearLayout ? (LinearLayout) parent : null;
        ViewGroup.LayoutParams layoutParams2 = linearLayout != null ? linearLayout.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams3 = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
        TextView textView = (linearLayout == null || (rootView = linearLayout.getRootView()) == null) ? null : (TextView) rootView.findViewById(R.id.l0t);
        if (layoutParams3 != null) {
            View view2 = this.f264230q;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            Resources resources = view2.getResources();
            layoutParams3.topMargin = resources != null ? (int) resources.getDimension(R.dimen.f36520d1) : 0;
        }
        if (textView != null) {
            textView.setTextColor(a3.f181960a.getResources().getColor(R.color.a0c));
        }
        if (linearLayout != null) {
            linearLayout.setLayoutParams(layoutParams3);
        }
        ImageView imageView5 = this.f264231r;
        if (imageView5 == null) {
            kotlin.jvm.internal.o.o("thumbIv");
            throw null;
        }
        imageView5.setScaleType(ImageView.ScaleType.values()[((Number) oVarN.f319915d).intValue()]);
        ImageView imageView6 = this.f264231r;
        if (imageView6 == null) {
            kotlin.jvm.internal.o.o("thumbIv");
            throw null;
        }
        imageView6.requestLayout();
        ImageView imageView7 = this.f264231r;
        if (imageView7 == null) {
            kotlin.jvm.internal.o.o("thumbIv");
            throw null;
        }
        imageView7.setImageBitmap(thumb);
        float fIntValue = ((Number) r9).intValue() / ((Number) obj).floatValue();
        boolean z17 = (((((float) thumb.getHeight()) / ((float) thumb.getWidth())) > 1.0f ? 1 : ((((float) thumb.getHeight()) / ((float) thumb.getWidth())) == 1.0f ? 0 : -1)) == 0) && (iG == 0 || iG == 1);
        if (fIntValue > 1.0f || z17) {
            View view3 = this.f264234u;
            if (view3 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget", "showThumb", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget", "showThumb", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view4 = this.f264235v;
            if (view4 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget", "showThumb", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget", "showThumb", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ImageView imageView8 = this.f264232s;
            if (imageView8 == null) {
                kotlin.jvm.internal.o.o("blurIv");
                throw null;
            }
            imageView8.setVisibility(8);
        } else {
            int iIntValue = ((Number) obj).intValue();
            int i18 = (int) (iIntValue * 1.3333334f);
            int i19 = (i18 - iIntValue) / 2;
            View view5 = this.f264234u;
            if (view5 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(4);
                Collections.reverse(arrayList3);
                ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget", "showThumb", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget", "showThumb", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view6 = this.f264235v;
            if (view6 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(4);
                Collections.reverse(arrayList4);
                ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget", "showThumb", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget", "showThumb", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view7 = this.f264234u;
            ViewGroup.LayoutParams layoutParams4 = view7 != null ? view7.getLayoutParams() : null;
            if (layoutParams4 != null) {
                layoutParams4.width = iIntValue;
            }
            View view8 = this.f264234u;
            ViewGroup.LayoutParams layoutParams5 = view8 != null ? view8.getLayoutParams() : null;
            if (layoutParams5 != null) {
                layoutParams5.height = i19;
            }
            View view9 = this.f264234u;
            if (view9 != null) {
                view9.requestLayout();
            }
            View view10 = this.f264235v;
            ViewGroup.LayoutParams layoutParams6 = view10 != null ? view10.getLayoutParams() : null;
            if (layoutParams6 != null) {
                layoutParams6.width = iIntValue;
            }
            View view11 = this.f264235v;
            ViewGroup.LayoutParams layoutParams7 = view11 != null ? view11.getLayoutParams() : null;
            if (layoutParams7 != null) {
                layoutParams7.height = i19;
            }
            View view12 = this.f264235v;
            if (view12 != null) {
                view12.requestLayout();
            }
            ImageView imageView9 = this.f264232s;
            if (imageView9 == null) {
                kotlin.jvm.internal.o.o("blurIv");
                throw null;
            }
            imageView9.setVisibility(0);
            ImageView imageView10 = this.f264232s;
            if (imageView10 == null) {
                kotlin.jvm.internal.o.o("blurIv");
                throw null;
            }
            imageView10.getLayoutParams().width = iIntValue;
            ImageView imageView11 = this.f264232s;
            if (imageView11 == null) {
                kotlin.jvm.internal.o.o("blurIv");
                throw null;
            }
            imageView11.getLayoutParams().height = i18;
            ImageView imageView12 = this.f264232s;
            if (imageView12 == null) {
                kotlin.jvm.internal.o.o("blurIv");
                throw null;
            }
            imageView12.requestLayout();
            Bitmap bitmapA = FinderPreviewCoverUI.P.a(thumb, iIntValue, i18);
            ImageView imageView13 = this.f264232s;
            if (imageView13 == null) {
                kotlin.jvm.internal.o.o("blurIv");
                throw null;
            }
            imageView13.setImageBitmap(bitmapA);
        }
        View view13 = this.f264236w;
        if (view13 == null) {
            kotlin.jvm.internal.o.o("selectCoverView");
            throw null;
        }
        view13.getLayoutParams().width = ((Number) obj).intValue();
        View view14 = this.f264236w;
        if (view14 == null) {
            kotlin.jvm.internal.o.o("selectCoverView");
            throw null;
        }
        view14.requestLayout();
        Context context = this.f264162d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((PostMainUIC) zVar.a((AppCompatActivity) context).a(PostMainUIC.class)).c4()) {
            return;
        }
        long jS = s();
        a20 a20Var = a20.f118939a;
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("FinderPostRecommendMinDuration", 5);
        m2.j("FinderConfig", "FinderPostRecommendMinDuration minDuration = " + iB, null);
        int i26 = iB * 1000;
        k12.b bVar = k12.b.f285577e;
        String str = this.f264229p;
        q12.b bVarT = k12.a.T(bVar, str, false, 2, null);
        String str2 = "";
        if (bVarT == null || (string = bVarT.D0().getString(26)) == null) {
            string = "";
        }
        m2.j("Finder.PostVideoWidget", "duration:" + jS + ", minDuration:" + i26 + " lenTooShortTips:" + string, null);
        if (jS > i26) {
            string = "";
        }
        if (string.length() == 0) {
            LinkedList linkedList = this.M;
            z16 = true;
            if (linkedList.size() == 1) {
                Integer num = (Integer) linkedList.getFirst();
                q12.b bVarT2 = k12.a.T(bVar, str, false, 2, null);
                if (bVarT2 == null || (string2 = bVarT2.D0().getString(25)) == null) {
                    string2 = "";
                }
                int iB2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("FinderPostLowBitRate", 2000);
                m2.j("FinderConfig", "FinderPostLowBitRate bitrate = " + iB2, null);
                int i27 = iB2 * 1000;
                m2.j("Finder.PostVideoWidget", "bitrate:" + num + " lowBitrateTips:" + string2 + ", minLowBitrate:" + i27, null);
                if (i27 > 0) {
                    kotlin.jvm.internal.o.d(num);
                    if (num.intValue() <= i27) {
                        if (string2.length() > 0) {
                            str2 = string2;
                        }
                    }
                }
            }
            string = str2;
        } else {
            z16 = true;
        }
        if (string.length() > 0 ? z16 : false) {
            View view15 = this.f264237x;
            if (view15 == null) {
                kotlin.jvm.internal.o.o("tipsView");
                throw null;
            }
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view15, arrayList5.toArray(), "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget", "showTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view15.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view15, "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget", "showTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view16 = this.f264237x;
            if (view16 == null) {
                kotlin.jvm.internal.o.o("tipsView");
                throw null;
            }
            TextView textView2 = (TextView) view16.findViewById(R.id.f41419fw4);
            if (textView2 == null) {
                return;
            }
            textView2.setText(string);
        }
    }

    public final void n(q04 q04Var) {
        u72 u72Var = new u72();
        u72Var.set(1, Float.valueOf(this.G));
        q04Var.set(22, u72Var);
        Bundle bundle = this.f264163e;
        q04Var.set(58, bundle != null ? bundle.getString("KEY_POST_VIDEO_TITLE") : null);
        q04Var.set(51, Integer.valueOf(f().g()));
        q04Var.set(62, f().n());
        q04Var.set(64, Integer.valueOf(f().f264200a.getIntExtra("VIDEO_SHARE_COVER_STYLE", 0)));
        q04Var.set(59, Long.valueOf(f().f264203d));
        q04Var.set(60, Boolean.valueOf(this.f264169n));
        q04Var.set(61, Boolean.valueOf(this.f264170o));
        m2.j("Finder.PostVideoWidget", "codec_info video_cover_score:" + this.G, null);
    }

    public final boolean o() {
        ArrayList arrayList = this.f264238y;
        if (arrayList == null || arrayList.isEmpty()) {
            m2.j("Finder.PostVideoWidget", "video list null", null);
            return false;
        }
        StringBuilder sb6 = new StringBuilder("video list ");
        ArrayList arrayList2 = this.f264238y;
        kotlin.jvm.internal.o.d(arrayList2);
        sb6.append(arrayList2.size());
        sb6.append(", thumb list ");
        ArrayList arrayList3 = this.f264239z;
        sb6.append(arrayList3.size());
        m2.j("Finder.PostVideoWidget", sb6.toString(), null);
        ArrayList arrayList4 = this.f264238y;
        kotlin.jvm.internal.o.d(arrayList4);
        return arrayList4.size() == arrayList3.size();
    }

    @Override // hp2.n
    public void onDestroy() {
        LinkedList<wa6> linkedList;
        c40 c40Var = this.B;
        if (c40Var == null || (linkedList = c40Var.f396126d) == null) {
            return;
        }
        for (wa6 wa6Var : linkedList) {
            jb0.v vVar = (jb0.v) bv4.n0.c(jb0.v.class);
            String path = wa6Var.f413244d;
            kotlin.jvm.internal.o.f(path, "path");
            ((o2) vVar).getClass();
            kk3.c0.f290910g.remove(path);
            m2.j("MicroMsg.MediaFileUtil", "removeIgnorePath: ".concat(path), null);
        }
    }

    public final void p(q04 q04Var) {
        String str;
        oh5.f0 f0Var;
        wa6 wa6Var;
        String str2;
        Context context = this.f264162d;
        if (q04Var != null) {
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((zl2.y) zVar.a((AppCompatActivity) context).a(zl2.y.class)).f446151d = q04Var.getString(0) + q04Var.getString(18);
        }
        c40 c40Var = this.B;
        if (c40Var != null) {
            LinkedList linkedList = c40Var.f396126d;
            if (linkedList == null || (wa6Var = (wa6) ph5.n0.X(linkedList)) == null || (str2 = wa6Var.f413244d) == null) {
                f0Var = null;
            } else {
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((zl2.y) zVar2.a((AppCompatActivity) context).a(zl2.y.class)).f446152e = str2;
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var != null) {
                return;
            }
        }
        ArrayList arrayList = this.f264238y;
        if (arrayList == null || (str = (String) ph5.n0.X(arrayList)) == null) {
            return;
        }
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar3 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((zl2.y) zVar3.a((AppCompatActivity) context).a(zl2.y.class)).f446152e = str;
    }

    public final q04 q(String str, int i16) {
        im2.e0 e0Var = im2.e0.f270956a;
        String str2 = (String) ph5.n0.Y(this.f264239z, i16);
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        ArrayList arrayList = this.A;
        return e0Var.f(str, str3, arrayList.size() > i16 ? (h24) arrayList.get(i16) : null, this.D, this.E, this.L);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.q04 r(wq4.c40 r14) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hp2.p0.r(wq4.c40):wq4.q04");
    }

    public final long s() {
        c40 c40Var = this.B;
        long j16 = (c40Var != null ? c40Var.f396128f : 0L) - (c40Var != null ? c40Var.f396127e : 0L);
        if (j16 < 0) {
            j16 = 0;
        }
        return j16 == 0 ? this.N : j16;
    }

    public final boolean t() {
        oh5.g gVar = c70.f119444a;
        return ((Number) ((o32.g) ((oh5.n) c70.f119468y).getValue()).p()).intValue() == 1;
    }

    public final void u(LinkedList linkedList) {
        int i16;
        int i17;
        int i18;
        int iHeight;
        gr4 gr4Var;
        int i19;
        boolean z16;
        o04 o04Var = new o04();
        o04Var.getList(0).addAll(linkedList);
        q04 q04Var = (q04) linkedList.getFirst();
        kotlin.jvm.internal.o.d(q04Var);
        boolean z17 = true;
        if (!j42.e0.b(q04Var)) {
            c40 c40Var = (c40) q04Var.getCustom(21);
            if (c40Var != null) {
                d40 d40Var = c40Var.f396131i;
                if (d40Var.A == null) {
                    t95 t95Var = d40Var.f397057g;
                    q51 q51Var = (q51) q04Var.getCustom(34);
                    if (q51Var != null && Math.abs(q51Var.getFloat(2) - q51Var.getFloat(0)) > 0.0f && Math.abs(q51Var.getFloat(1) - q51Var.getFloat(3)) > 0.0f) {
                        t95Var.f410597d.set(0, Integer.valueOf((int) q51Var.getFloat(0)));
                        t95Var.f410597d.set(1, Integer.valueOf((int) q51Var.getFloat(1)));
                        t95Var.f410597d.set(2, Integer.valueOf((int) q51Var.getFloat(2)));
                        t95Var.f410597d.set(3, Integer.valueOf((int) q51Var.getFloat(3)));
                    }
                    Object obj = t95Var.f410597d.get(0);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    int iIntValue = ((Number) obj).intValue();
                    Object obj2 = t95Var.f410597d.get(1);
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    int iIntValue2 = ((Number) obj2).intValue();
                    Object obj3 = t95Var.f410597d.get(2);
                    kotlin.jvm.internal.o.f(obj3, "get(...)");
                    int iIntValue3 = ((Number) obj3).intValue();
                    Object obj4 = t95Var.f410597d.get(3);
                    kotlin.jvm.internal.o.f(obj4, "get(...)");
                    Rect rect = new Rect(iIntValue, iIntValue2, iIntValue3, ((Number) obj4).intValue());
                    d40 d40Var2 = c40Var.f396131i;
                    i18 = d40Var2 != null ? d40Var2.f397059i : 0;
                    iHeight = (rect.height() * i18) / rect.width();
                    m2.j("Finder.PostVideoWidget", "3 videoWidth=" + i18 + " videoHeight=" + iHeight, null);
                } else {
                    Rect rect2 = new Rect();
                    jb0.v vVar = (jb0.v) bv4.n0.c(jb0.v.class);
                    t95 t95Var2 = c40Var.f396131i.A.f400228d;
                    ((o2) vVar).getClass();
                    com.tencent.mm.plugin.vlog.model.x.f(t95Var2, rect2);
                    m2.j("Finder.PostVideoWidget", "originRect: " + rect2, null);
                    d40 d40Var3 = c40Var.f396131i;
                    i18 = (d40Var3 == null || (gr4Var = d40Var3.A) == null) ? 0 : gr4Var.f400229e;
                    iHeight = (rect2.height() * i18) / rect2.width();
                    m2.j("Finder.PostVideoWidget", "4 videoWidth=" + i18 + " videoHeight=" + iHeight, null);
                }
                int i26 = iHeight;
                i17 = i18;
                i16 = i26;
            } else {
                i16 = 0;
                i17 = 0;
            }
        } else if (w6.k(q04Var.getString(0))) {
            jb0.v vVar2 = (jb0.v) bv4.n0.c(jb0.v.class);
            String string = q04Var.getString(0);
            ((o2) vVar2).getClass();
            com.tencent.mm.plugin.sight.base.b bVarC = st2.p.f358923a.c(string);
            i17 = bVarC.f152632c;
            i16 = bVarC.f152633d;
            m2.j("Finder.PostVideoWidget", "1 videoWidth=" + i17 + " videoHeight=" + i16 + " media.width=" + q04Var.getFloat(4) + " media.height=" + q04Var.getFloat(5), null);
        } else {
            i17 = (int) q04Var.getFloat(4);
            i16 = (int) q04Var.getFloat(5);
            m2.j("Finder.PostVideoWidget", "2 videoWidth=" + i17 + " videoHeight=" + i16 + " media.width=" + q04Var.getFloat(4) + " media.height=" + q04Var.getFloat(5), null);
        }
        if (i17 >= i16 && i17 != 0) {
            if (this.Q == null) {
                String stringExtra = f().f264200a.getStringExtra("VIDEO_SHARE_FULL_COVER_URL");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                if (stringExtra.length() == 0) {
                    stringExtra = this.F;
                }
                String str = stringExtra;
                String strN = f().n();
                if (strN.length() == 0) {
                    strN = this.F;
                }
                this.Q = new a5(str, strN, 0L, 1, null, f().f264200a.getByteArrayExtra("VIDEO_SHARE_COVER_INFO_WRAP"), f().f264200a.getIntExtra("VIDEO_SHARE_COVER_SOURCE", 0));
            }
            i19 = 1002;
            z16 = true;
        } else {
            i19 = 1001;
            z16 = false;
        }
        k2.f230402a.F("andr_Post_Page_Cover", null);
        Bundle bundle = this.f264163e;
        boolean z18 = bundle != null ? bundle.getBoolean("post_long_video", false) : false;
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context = this.f264162d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        Intent intent = new Intent();
        intent.putExtra("cover_style", f().g());
        intent.putExtra("cover_time_ms", f().h());
        intent.putExtra("cover_crop_model", f().e());
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        intent.putExtra("key_context_id", jzVar != null ? jzVar.f126832o : null);
        if (!this.H) {
            this.H = true;
            intent.putExtra("cover_word_info_wrap", f().j().toByteArray());
        }
        String strL = f().l();
        if (strL == null || strL.length() == 0) {
            strL = this.E;
        }
        intent.putExtra("key_full_cover_path", strL);
        String strI = f().i();
        if (strI != null && strI.length() != 0) {
            z17 = false;
        }
        if (z17) {
            strI = this.D;
        }
        intent.putExtra("key_cover_path", strI);
        intent.putExtra("key_cover_select_source", f().f());
        intent.putExtra("key_share_cover_item", this.Q);
        j0Var.getClass();
        ((w00.e) bv4.n0.c(w00.e.class)).getClass();
        Intent intentB = np2.c.b(activity, z16 ? FinderPreviewCoverUI.class : FinderSelectCoverUI.class, intent, false, false, 24, null);
        intentB.putExtra("media_list_", o04Var.toByteArray());
        intentB.putExtra("media_list_count", o04Var.getList(0).size());
        intentB.putExtra("isLongVideoPost", z18);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i19));
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterSelectCoverUI", "(Landroid/app/Activity;Landroid/content/Intent;Lcom/tencent/mm/protocal/protobuf/LocalFinderContent;IZZ)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public void v(Bitmap bitmap) {
        ah0.v.V(new c(bitmap, this));
        j();
    }
}
