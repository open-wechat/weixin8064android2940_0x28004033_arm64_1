package com.tencent.mm.plugin.mv.ui.view;

import android.animation.ValueAnimator;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.vfs.w6;
import gl.b8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import wq4.h05;
import wq4.i05;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0003\u000e\u000f\u0010B\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\t\u0010\r\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView;", "Landroid/widget/RelativeLayout;", "Lq35/m;", "Lcom/tencent/mm/plugin/mv/ui/view/j;", "Lft2/l1;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/mv/ui/view/b0", "com/tencent/mm/plugin/mv/ui/view/c0", "com/tencent/mm/plugin/mv/ui/view/d0", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MusicMVCardChooseView extends RelativeLayout implements q35.m, j, ft2.l1 {

    /* renamed from: u1 */
    public static int f142803u1 = 0;

    /* renamed from: v1 */
    public static int f142804v1 = 2000;
    public int A;
    public MMActivity B;
    public boolean C;
    public boolean D;
    public final t0 E;
    public final ta3.a F;
    public b0 G;
    public final ArrayList H;
    public b8 I;

    /* renamed from: J */
    public final z0 f142805J;
    public final String K;
    public final g0 L;
    public final h0 M;
    public final cb3.k N;
    public boolean P;
    public int Q;
    public int R;
    public int S;
    public ft2.o1 T;
    public boolean U;
    public final int V;
    public int W;

    /* renamed from: d */
    public TabLayout f142806d;

    /* renamed from: e */
    public RecyclerView f142807e;

    /* renamed from: f */
    public cb3.t f142808f;

    /* renamed from: g */
    public WeImageView f142809g;

    /* renamed from: h */
    public RelativeLayout f142810h;

    /* renamed from: i */
    public RelativeLayout f142811i;

    /* renamed from: l1 */
    public int f142812l1;

    /* renamed from: m */
    public WeImageView f142813m;

    /* renamed from: n */
    public LinearLayout f142814n;

    /* renamed from: o */
    public FTSSearchNoActionBarView f142815o;

    /* renamed from: p */
    public MusicMvTabSearchFragment f142816p;

    /* renamed from: p0 */
    public ProgressDialog f142817p0;

    /* renamed from: p1 */
    public int f142818p1;

    /* renamed from: q */
    public TextView f142819q;

    /* renamed from: q1 */
    public int f142820q1;

    /* renamed from: r */
    public LinearLayout f142821r;

    /* renamed from: r1 */
    public boolean f142822r1;

    /* renamed from: s */
    public LinearLayout f142823s;

    /* renamed from: s1 */
    public kotlinx.coroutines.q2 f142824s1;

    /* renamed from: t */
    public LinearLayout f142825t;

    /* renamed from: t1 */
    public final di5.a f142826t1;

    /* renamed from: u */
    public LinearLayout f142827u;

    /* renamed from: v */
    public LinearLayout f142828v;

    /* renamed from: w */
    public MusicMvTabMachineFragment f142829w;

    /* renamed from: x */
    public MusicMvTabMyPostFragment f142830x;

    /* renamed from: x0 */
    public volatile long f142831x0;

    /* renamed from: y */
    public MusicMvTabMyFavFragment f142832y;

    /* renamed from: y0 */
    public volatile c0 f142833y0;

    /* renamed from: z */
    public MusicMvTabMyLikeFragment f142834z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicMVCardChooseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public static final void a(MusicMVCardChooseView musicMVCardChooseView, int i16) {
        MusicMvTabMyLikeFragment musicMvTabMyLikeFragment;
        MusicMvTabMachineFragment musicMvTabMachineFragment = musicMVCardChooseView.f142829w;
        if (musicMvTabMachineFragment != null) {
            musicMvTabMachineFragment.setVisibility(8);
        }
        MusicMvTabMyPostFragment musicMvTabMyPostFragment = musicMVCardChooseView.f142830x;
        if (musicMvTabMyPostFragment != null) {
            musicMvTabMyPostFragment.setVisibility(8);
        }
        MusicMvTabMyFavFragment musicMvTabMyFavFragment = musicMVCardChooseView.f142832y;
        if (musicMvTabMyFavFragment != null) {
            musicMvTabMyFavFragment.setVisibility(8);
        }
        MusicMvTabMyLikeFragment musicMvTabMyLikeFragment2 = musicMVCardChooseView.f142834z;
        if (musicMvTabMyLikeFragment2 != null) {
            musicMvTabMyLikeFragment2.setVisibility(8);
        }
        if (i16 == 0) {
            MusicMvTabMachineFragment musicMvTabMachineFragment2 = musicMVCardChooseView.f142829w;
            if (musicMvTabMachineFragment2 == null) {
                return;
            }
            musicMvTabMachineFragment2.setVisibility(0);
            return;
        }
        if (i16 == 1) {
            MusicMvTabMyPostFragment musicMvTabMyPostFragment2 = musicMVCardChooseView.f142830x;
            if (musicMvTabMyPostFragment2 == null) {
                return;
            }
            musicMvTabMyPostFragment2.setVisibility(0);
            return;
        }
        if (i16 != 2) {
            if (i16 == 3 && (musicMvTabMyLikeFragment = musicMVCardChooseView.f142834z) != null) {
                musicMvTabMyLikeFragment.setVisibility(0);
                return;
            }
            return;
        }
        MusicMvTabMyFavFragment musicMvTabMyFavFragment2 = musicMVCardChooseView.f142832y;
        if (musicMvTabMyFavFragment2 == null) {
            return;
        }
        musicMvTabMyFavFragment2.setVisibility(0);
    }

    public static final void b(MusicMVCardChooseView musicMVCardChooseView, int i16) {
        ta3.a aVar = musicMVCardChooseView.F;
        TextView textView = aVar.f362848d;
        if (textView != null) {
            textView.setTextColor(musicMVCardChooseView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
        }
        TextView textView2 = aVar.f362850f;
        if (textView2 != null) {
            textView2.setTextColor(musicMVCardChooseView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
        }
        TextView textView3 = aVar.f362847c;
        if (textView3 != null) {
            textView3.setTextColor(musicMVCardChooseView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
        }
        TextView textView4 = aVar.f362849e;
        if (textView4 != null) {
            textView4.setTextColor(musicMVCardChooseView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
        }
        if (i16 == 0) {
            TextView textView5 = aVar.f362848d;
            if (textView5 != null) {
                textView5.setTextColor(musicMVCardChooseView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_9));
                return;
            }
            return;
        }
        if (i16 == 1) {
            if (textView2 != null) {
                textView2.setTextColor(musicMVCardChooseView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_9));
            }
        } else if (i16 == 2) {
            if (textView3 != null) {
                textView3.setTextColor(musicMVCardChooseView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_9));
            }
        } else if (i16 == 3 && textView4 != null) {
            textView4.setTextColor(musicMVCardChooseView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_9));
        }
    }

    public static /* synthetic */ void j(MusicMVCardChooseView musicMVCardChooseView, boolean z16, di5.l lVar, di5.a aVar, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            lVar = null;
        }
        if ((i16 & 4) != 0) {
            aVar = null;
        }
        musicMVCardChooseView.i(z16, lVar, aVar);
    }

    public static /* synthetic */ void r(MusicMVCardChooseView musicMVCardChooseView, int i16, int i17, boolean z16, di5.l lVar, di5.a aVar, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            z16 = true;
        }
        musicMVCardChooseView.q(i16, i17, z16, (i18 & 8) != 0 ? null : lVar, (i18 & 16) != 0 ? null : aVar);
    }

    @Override // q35.m
    public boolean G0() {
        String string;
        FTSEditTextView ftsEditText;
        FTSEditTextView ftsEditText2;
        String totalQuery;
        FTSSearchNoActionBarView fTSSearchNoActionBarView = this.f142815o;
        if (fTSSearchNoActionBarView == null || (ftsEditText2 = fTSSearchNoActionBarView.getFtsEditText()) == null || (totalQuery = ftsEditText2.getTotalQuery()) == null || (string = wk5.n0.q0(totalQuery).toString()) == null) {
            string = "";
        }
        if (x8.K0(string)) {
            return true;
        }
        MusicMvTabSearchFragment musicMvTabSearchFragment = this.f142816p;
        if (musicMvTabSearchFragment != null) {
            musicMvTabSearchFragment.setResultView(8);
        }
        TextView textView = this.f142819q;
        if (textView != null) {
            textView.setVisibility(8);
        }
        LinearLayout linearLayout = this.f142821r;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        MusicMvTabSearchFragment musicMvTabSearchFragment2 = this.f142816p;
        if (musicMvTabSearchFragment2 != null) {
            musicMvTabSearchFragment2.getRlLayout().setHasBottomMore(true);
            TextView loadingTv = musicMvTabSearchFragment2.getLoadingTv();
            if (loadingTv != null) {
                loadingTv.setVisibility(8);
            }
            View f200111x = musicMvTabSearchFragment2.getRlLayout().getF200111x();
            if (f200111x != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(f200111x, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/view/MusicMvTabSearchFragment", "initSearch", "(Lcom/tencent/mm/autogen/table/BaseMusic;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f200111x.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(f200111x, "com/tencent/mm/plugin/mv/ui/view/MusicMvTabSearchFragment", "initSearch", "(Lcom/tencent/mm/autogen/table/BaseMusic;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View f200111x2 = musicMvTabSearchFragment2.getRlLayout().getF200111x();
            TextView textView2 = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            musicMvTabSearchFragment2.f142921y = UUID.randomUUID().toString();
            musicMvTabSearchFragment2.f142920x = null;
            musicMvTabSearchFragment2.f142919w = 0;
            musicMvTabSearchFragment2.getDataList().clear();
            musicMvTabSearchFragment2.c(null, string);
        }
        FTSSearchNoActionBarView fTSSearchNoActionBarView2 = this.f142815o;
        if (fTSSearchNoActionBarView2 != null && (ftsEditText = fTSSearchNoActionBarView2.getFtsEditText()) != null) {
            ftsEditText.h();
        }
        return true;
    }

    @Override // q35.m
    public void R1(boolean z16) {
        if (z16) {
            n();
            if (h()) {
                o();
            } else {
                j(this, false, null, new s0(this), 2, null);
            }
        }
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    public final void c() {
        this.C = false;
        TabLayout tabLayout = this.f142806d;
        if (tabLayout != null) {
            tabLayout.t(is4.a.d(this.B, R.color.BW_100_Alpha_0_2), is4.a.d(this.B, R.color.BW_100_Alpha_0_5));
        }
        TabLayout tabLayout2 = this.f142806d;
        if (tabLayout2 != null) {
            tabLayout2.setSelectedTabIndicatorColor(is4.a.d(this.B, R.color.BW_100_Alpha_0_5));
        }
        WeImageView weImageView = this.f142813m;
        if (weImageView != null) {
            weImageView.r(-1, 0.5f);
        }
    }

    public final void d() {
        this.C = true;
        TabLayout tabLayout = this.f142806d;
        if (tabLayout != null) {
            tabLayout.t(is4.a.d(this.B, R.color.BW_100_Alpha_0_5), is4.a.d(this.B, R.color.BW_100_Alpha_0_9));
        }
        TabLayout tabLayout2 = this.f142806d;
        if (tabLayout2 != null) {
            tabLayout2.setSelectedTabIndicatorColor(is4.a.d(this.B, R.color.BW_100_Alpha_0_9));
        }
        WeImageView weImageView = this.f142813m;
        if (weImageView != null) {
            weImageView.r(-1, 1.0f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.C) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final i05 e(MusicMvTabFragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
        i05 i05Var = new i05();
        i05Var.f401222e = String.valueOf(fragment.getType());
        int i16 = 0;
        for (Object obj : fragment.getAllDataList()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            q3 q3Var = (q3) obj;
            LinkedList linkedList = i05Var.f401221d;
            h05 h05Var = new h05();
            FinderObject finderObject = q3Var.f143109d.f143134b;
            h05Var.f400444d = ah0.v.t(finderObject != null ? finderObject.getId() : 0L);
            h05Var.f400446f = q3Var.f143109d.f143134b;
            h05Var.f400445e = 3;
            linkedList.add(h05Var);
            i16 = i17;
        }
        return i05Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.j05 f(java.lang.String r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.view.MusicMVCardChooseView.f(java.lang.String, java.lang.String):wq4.j05");
    }

    public final void g(List list) {
        System.currentTimeMillis();
        list.size();
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
            if (!w6.k(galleryItem$MediaItem.f130043d)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Mv.MusicMVCardChooseView", "filter non exist media: %s.", galleryItem$MediaItem.f130043d);
                linkedList.add(galleryItem$MediaItem);
            }
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            list.remove((GalleryItem$MediaItem) it5.next());
        }
        System.currentTimeMillis();
    }

    public final boolean h() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((com.tencent.mm.plugin.mv.ui.uic.c3) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.mv.ui.uic.c3.class)).C3();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final void i(boolean z16, di5.l lVar, di5.a aVar) {
        FTSEditTextView ftsEditText;
        FTSEditTextView ftsEditText2;
        boolean z17 = this.f142822r1;
        if (!z17 && z16) {
            this.D = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMVCardChooseView", "onModeChanged, change2Min:true, hideSearchResultPanel", null);
            FTSSearchNoActionBarView fTSSearchNoActionBarView = this.f142815o;
            if (fTSSearchNoActionBarView != null && (ftsEditText2 = fTSSearchNoActionBarView.getFtsEditText()) != null) {
                ftsEditText2.d();
            }
            FTSSearchNoActionBarView fTSSearchNoActionBarView2 = this.f142815o;
            if (fTSSearchNoActionBarView2 != null && (ftsEditText = fTSSearchNoActionBarView2.getFtsEditText()) != null) {
                ftsEditText.h();
            }
            WeImageView weImageView = this.f142809g;
            if (weImageView != null) {
                weImageView.setVisibility(8);
            }
            TabLayout tabLayout = this.f142806d;
            if (tabLayout != null) {
                tabLayout.animate().translationX(0.0f).setDuration(300L).start();
            }
            q(this.f142818p1, this.f142812l1, true, lVar, new w0(aVar, this));
        } else if (!z17 || z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMVCardChooseView", "onModeChanged, else", null);
            if (aVar != null) {
                aVar.invoke();
            }
        } else {
            this.D = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMVCardChooseView", "onModeChanged, change2Min:false", null);
            int iB = (this.A / 2) - is4.a.b(getContext(), 40);
            WeImageView weImageView2 = this.f142809g;
            if (weImageView2 != null) {
                weImageView2.setVisibility(0);
            }
            TabLayout tabLayout2 = this.f142806d;
            if (tabLayout2 != null) {
                tabLayout2.animate().translationX((iB - (tabLayout2.getWidth() / 2)) * 1.0f).setDuration(300L).start();
            }
            q(this.f142812l1, this.f142818p1, true, lVar, new x0(aVar, this));
        }
        this.f142822r1 = z16;
    }

    public final void k() {
        ((on0.i) nn0.g.a(nn0.g.f312822d)).a(1.0d);
        y10.j0 j0Var = (y10.j0) bv4.n0.c(y10.j0.class);
        int i16 = this.V;
        ((at2.i) j0Var).getClass();
        at2.n nVar = at2.m.f9124a;
        nVar.getClass();
        nVar.f9125a = st2.l.f358917a.a(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMVCardChooseView", "start queryMediaInAlbums %s", this);
        ((ft2.q0) ((ft2.h1) bv4.n0.c(ft2.h1.class))).getClass();
        ft2.p0.j().b(this);
        this.f142831x0 = System.currentTimeMillis();
        ft2.h1 h1Var = (ft2.h1) bv4.n0.c(ft2.h1.class);
        long j16 = this.f142831x0;
        ((ft2.q0) h1Var).getClass();
        ft2.w1 w1VarJ = ft2.p0.j();
        w1VarJ.e("", w1VarJ.f233544g, j16);
        ft2.p1 p1Var = (ft2.p1) bv4.n0.c(ft2.p1.class);
        ((ft2.z1) ((ft2.p1) bv4.n0.c(ft2.p1.class))).getClass();
        ((ft2.z1) p1Var).aa(new ft2.r1());
        ft2.p1 p1Var2 = (ft2.p1) bv4.n0.c(ft2.p1.class);
        ((ft2.z1) ((ft2.p1) bv4.n0.c(ft2.p1.class))).getClass();
        ((ft2.z1) p1Var2).aa(new ft2.b2());
    }

    public final void l() {
        MMActivity mMActivity;
        int i16;
        String string;
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        MMActivity mMActivity2 = this.B;
        String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE"};
        String string2 = mMActivity2 != null ? mMActivity2.getString(R.string.hht) : null;
        if (Build.VERSION.SDK_INT < 33) {
            mMActivity = this.B;
            if (mMActivity != null) {
                i16 = R.string.h5a;
                string = mMActivity.getString(i16);
            }
            string = null;
        } else {
            mMActivity = this.B;
            if (mMActivity != null) {
                i16 = R.string.mui;
                string = mMActivity.getString(i16);
            }
            string = null;
        }
        boolean zGa = ((g70.f) jVar).ga(mMActivity2, strArr, 145, string2, string);
        this.U = zGa;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMVCardChooseView", "checkPermission checkMediaStorage[%b]", Boolean.valueOf(zGa));
        this.f142833y0 = c0.f142977d;
        Context context = getContext();
        Context context2 = getContext();
        this.f142817p0 = com.tencent.mm.ui.widget.dialog.r3.d(context, context2 != null ? context2.getString(R.string.zq) : null, false, 0, null);
        ft2.q0 q0Var = (ft2.q0) ((ft2.h1) bv4.n0.c(ft2.h1.class));
        int i17 = this.V;
        q0Var.getClass();
        ft2.p0.j().f233543f = i17;
        ft2.h1 h1Var = (ft2.h1) bv4.n0.c(ft2.h1.class);
        int i18 = this.W;
        ((ft2.q0) h1Var).getClass();
        ft2.p0.j().g(i18);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMVCardChooseView", "query source: " + i17 + ", queryType: " + this.W, null);
        if (this.U) {
            ((on0.i) nn0.g.a(nn0.g.f312822d)).a(1.0d);
            y10.j0 j0Var = (y10.j0) bv4.n0.c(y10.j0.class);
            int i19 = this.V;
            ((at2.i) j0Var).getClass();
            at2.n nVar = at2.m.f9124a;
            nVar.getClass();
            nVar.f9125a = st2.l.f358917a.a(i19);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMVCardChooseView", "start queryMediaInAlbums %s", this);
            ((ft2.q0) ((ft2.h1) bv4.n0.c(ft2.h1.class))).getClass();
            ft2.p0.j().b(this);
            this.f142831x0 = System.currentTimeMillis();
            ft2.h1 h1Var2 = (ft2.h1) bv4.n0.c(ft2.h1.class);
            long j16 = this.f142831x0;
            ((ft2.q0) h1Var2).getClass();
            ft2.w1 w1VarJ = ft2.p0.j();
            w1VarJ.e("", w1VarJ.f233544g, j16);
            RecyclerView recyclerView = this.f142807e;
            if (recyclerView != null) {
                recyclerView.postDelayed(new y0(this), 300L);
            }
            ft2.p1 p1Var = (ft2.p1) bv4.n0.c(ft2.p1.class);
            ((ft2.z1) ((ft2.p1) bv4.n0.c(ft2.p1.class))).getClass();
            ((ft2.z1) p1Var).aa(new ft2.r1());
            ft2.p1 p1Var2 = (ft2.p1) bv4.n0.c(ft2.p1.class);
            ((ft2.z1) ((ft2.p1) bv4.n0.c(ft2.p1.class))).getClass();
            ((ft2.z1) p1Var2).aa(new ft2.b2());
        }
    }

    public final void m() {
        RelativeLayout relativeLayout = this.f142810h;
        if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
            LinearLayout linearLayout = this.f142814n;
            if (linearLayout != null && linearLayout.getVisibility() == 8) {
                WeImageView weImageView = this.f142813m;
                if (weImageView == null) {
                    return;
                }
                weImageView.setVisibility(0);
                return;
            }
        }
        WeImageView weImageView2 = this.f142813m;
        if (weImageView2 == null) {
            return;
        }
        weImageView2.setVisibility(4);
    }

    public final void n() {
        FTSEditTextView ftsEditText;
        FTSSearchNoActionBarView fTSSearchNoActionBarView = this.f142815o;
        if (fTSSearchNoActionBarView != null && (ftsEditText = fTSSearchNoActionBarView.getFtsEditText()) != null) {
            ftsEditText.e();
        }
        MusicMvTabSearchFragment musicMvTabSearchFragment = this.f142816p;
        if (musicMvTabSearchFragment != null) {
            musicMvTabSearchFragment.dataList.clear();
            musicMvTabSearchFragment.getAdapter().notifyDataSetChanged();
        }
        LinearLayout linearLayout = this.f142814n;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        RelativeLayout relativeLayout = this.f142811i;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        m();
    }

    public final void o() {
        FTSEditTextView ftsEditText;
        FTSEditTextView ftsEditText2;
        FTSSearchNoActionBarView fTSSearchNoActionBarView = this.f142815o;
        if (fTSSearchNoActionBarView != null && (ftsEditText2 = fTSSearchNoActionBarView.getFtsEditText()) != null) {
            ftsEditText2.m();
        }
        FTSSearchNoActionBarView fTSSearchNoActionBarView2 = this.f142815o;
        if (fTSSearchNoActionBarView2 == null || (ftsEditText = fTSSearchNoActionBarView2.getFtsEditText()) == null) {
            return;
        }
        ftsEditText.r();
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        MusicMvTabSearchFragment musicMvTabSearchFragment = this.f142816p;
        if (musicMvTabSearchFragment != null) {
            musicMvTabSearchFragment.dataList.clear();
            musicMvTabSearchFragment.getAdapter().notifyDataSetChanged();
        }
    }

    public final void p(boolean z16, int i16) {
        if (z16) {
            f142804v1 = i16;
        } else {
            f142803u1 = i16;
        }
        cb3.t tVar = this.f142808f;
        if (tVar != null) {
            tVar.f21786f = i16;
            tVar.notifyDataSetChanged();
        }
        MusicMvTabMachineFragment musicMvTabMachineFragment = this.f142829w;
        if (musicMvTabMachineFragment != null) {
            musicMvTabMachineFragment.setVideoDuration(i16);
        }
        MusicMvTabMyPostFragment musicMvTabMyPostFragment = this.f142830x;
        if (musicMvTabMyPostFragment != null) {
            musicMvTabMyPostFragment.setVideoDuration(i16);
        }
        MusicMvTabMyFavFragment musicMvTabMyFavFragment = this.f142832y;
        if (musicMvTabMyFavFragment != null) {
            musicMvTabMyFavFragment.setVideoDuration(i16);
        }
        MusicMvTabMyLikeFragment musicMvTabMyLikeFragment = this.f142834z;
        if (musicMvTabMyLikeFragment != null) {
            musicMvTabMyLikeFragment.setVideoDuration(i16);
        }
        MusicMvTabSearchFragment musicMvTabSearchFragment = this.f142816p;
        if (musicMvTabSearchFragment != null) {
            musicMvTabSearchFragment.setVideoDuration(i16);
        }
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        String string;
        if (str == null || (string = wk5.n0.q0(str).toString()) == null) {
            string = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMVCardChooseView", string, null);
    }

    @Override // ft2.l1
    public void p5(LinkedList linkedList, long j16, boolean z16) {
        if (j16 != this.f142831x0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Mv.MusicMVCardChooseView", "%s %s, not my query, ignore.", Long.valueOf(j16), Long.valueOf(this.f142831x0));
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Mv.MusicMVCardChooseView", "If you saw too mush this log, maybe user had too many photos. This can be optimized.", null);
            return;
        }
        if (linkedList == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Mv.MusicMVCardChooseView", "onQueryMediaFinished, null == mediaItems", null);
            return;
        }
        cb3.t tVar = this.f142808f;
        if (tVar != null) {
            tVar.w();
        }
        linkedList.size();
        cb3.t tVar2 = this.f142808f;
        if (tVar2 != null) {
            if (z16 || tVar2.w() > linkedList.size()) {
                g(linkedList);
            } else {
                List listSubList = linkedList.subList(tVar2.w(), linkedList.size());
                kotlin.jvm.internal.o.f(listSubList, "subList(...)");
                g(listSubList);
            }
            b0 b0Var = this.G;
            if (b0Var != null) {
                ((rd5.t0) rd5.t0.f344539d).g(new bb3.r0((MusicMvMakerUI) b0Var, new LinkedList(linkedList)));
            }
            LinkedList linkedList2 = new LinkedList(linkedList);
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(this.f142808f == null);
            boolean z17 = x8.f182599a;
            objArr[1] = com.tencent.mm.sdk.platformtools.c4.b(true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMVCardChooseView", "[onQueryMediaFinished] adapter is null?:%s %s", objArr);
            if (this.f142808f != null) {
                d0 d0Var = new d0(this);
                d0Var.f142993d = new WeakReference(this.f142808f);
                d0Var.f142994e = new WeakReference(this.f142817p0);
                d0Var.f142995f = new WeakReference(this.f142807e);
                d0Var.f142996g = linkedList2;
                d0Var.f142997h = z16;
                if (c0.f142977d == this.f142833y0) {
                    this.f142833y0 = c0.f142978e;
                }
                ((ft2.q0) ((ft2.h1) bv4.n0.c(ft2.h1.class))).getClass();
                ft2.p0.m().c(d0Var);
            }
        }
    }

    public final void q(int i16, int i17, boolean z16, di5.l lVar, di5.a aVar) {
        View viewFindViewById = findViewById(R.id.cz9);
        if (viewFindViewById != null) {
            if (z16) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i16, i17);
                valueAnimatorOfInt.addUpdateListener(new d1(viewFindViewById, lVar, i16, i17));
                valueAnimatorOfInt.addListener(new e1(aVar));
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.start();
                return;
            }
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.height = i17;
            viewFindViewById.setLayoutParams(layoutParams);
            if (lVar != null) {
                lVar.invoke(Float.valueOf(1.0f));
            }
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMVCardChooseView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.C = true;
        this.E = new t0(this);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.c4n, (ViewGroup) this, false);
        addView(viewInflate);
        int i17 = R.id.os;
        RecyclerView recyclerView = (RecyclerView) q5.b.a(viewInflate, R.id.os);
        if (recyclerView != null) {
            i17 = R.id.bz2;
            WeImageView weImageView = (WeImageView) q5.b.a(viewInflate, R.id.bz2);
            if (weImageView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
                i17 = R.id.e_u;
                LinearLayout linearLayout = (LinearLayout) q5.b.a(viewInflate, R.id.e_u);
                if (linearLayout != null) {
                    i17 = R.id.ea3;
                    RelativeLayout relativeLayout2 = (RelativeLayout) q5.b.a(viewInflate, R.id.ea3);
                    if (relativeLayout2 != null) {
                        i17 = R.id.fs1;
                        RelativeLayout relativeLayout3 = (RelativeLayout) q5.b.a(viewInflate, R.id.fs1);
                        if (relativeLayout3 != null) {
                            i17 = R.id.gz3;
                            RelativeLayout relativeLayout4 = (RelativeLayout) q5.b.a(viewInflate, R.id.gz3);
                            if (relativeLayout4 != null) {
                                i17 = R.id.im7;
                                LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewInflate, R.id.im7);
                                if (linearLayout2 != null) {
                                    i17 = R.id.k36;
                                    LinearLayout linearLayout3 = (LinearLayout) q5.b.a(viewInflate, R.id.k36);
                                    if (linearLayout3 != null) {
                                        i17 = R.id.k30;
                                        TextView textView = (TextView) q5.b.a(viewInflate, R.id.k30);
                                        if (textView != null) {
                                            i17 = R.id.k3_;
                                            LinearLayout linearLayout4 = (LinearLayout) q5.b.a(viewInflate, R.id.k3_);
                                            if (linearLayout4 != null) {
                                                i17 = R.id.k31;
                                                TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.k31);
                                                if (textView2 != null) {
                                                    i17 = R.id.k3a;
                                                    LinearLayout linearLayout5 = (LinearLayout) q5.b.a(viewInflate, R.id.k3a);
                                                    if (linearLayout5 != null) {
                                                        i17 = R.id.k32;
                                                        TextView textView3 = (TextView) q5.b.a(viewInflate, R.id.k32);
                                                        if (textView3 != null) {
                                                            i17 = R.id.k3b;
                                                            LinearLayout linearLayout6 = (LinearLayout) q5.b.a(viewInflate, R.id.k3b);
                                                            if (linearLayout6 != null) {
                                                                i17 = R.id.k33;
                                                                TextView textView4 = (TextView) q5.b.a(viewInflate, R.id.k33);
                                                                if (textView4 != null) {
                                                                    i17 = R.id.kcj;
                                                                    TextView textView5 = (TextView) q5.b.a(viewInflate, R.id.kcj);
                                                                    if (textView5 != null) {
                                                                        i17 = R.id.koe;
                                                                        MusicMvTabMachineFragment musicMvTabMachineFragment = (MusicMvTabMachineFragment) q5.b.a(viewInflate, R.id.koe);
                                                                        if (musicMvTabMachineFragment != null) {
                                                                            i17 = R.id.kof;
                                                                            MusicMvTabMyFavFragment musicMvTabMyFavFragment = (MusicMvTabMyFavFragment) q5.b.a(viewInflate, R.id.kof);
                                                                            if (musicMvTabMyFavFragment != null) {
                                                                                i17 = R.id.kog;
                                                                                MusicMvTabMyLikeFragment musicMvTabMyLikeFragment = (MusicMvTabMyLikeFragment) q5.b.a(viewInflate, R.id.kog);
                                                                                if (musicMvTabMyLikeFragment != null) {
                                                                                    i17 = R.id.koh;
                                                                                    MusicMvTabMyPostFragment musicMvTabMyPostFragment = (MusicMvTabMyPostFragment) q5.b.a(viewInflate, R.id.koh);
                                                                                    if (musicMvTabMyPostFragment != null) {
                                                                                        i17 = R.id.koi;
                                                                                        MusicMvTabSearchFragment musicMvTabSearchFragment = (MusicMvTabSearchFragment) q5.b.a(viewInflate, R.id.koi);
                                                                                        if (musicMvTabSearchFragment != null) {
                                                                                            i17 = R.id.mdb;
                                                                                            WeImageView weImageView2 = (WeImageView) q5.b.a(viewInflate, R.id.mdb);
                                                                                            if (weImageView2 != null) {
                                                                                                i17 = R.id.mf7;
                                                                                                LinearLayout linearLayout7 = (LinearLayout) q5.b.a(viewInflate, R.id.mf7);
                                                                                                if (linearLayout7 != null) {
                                                                                                    i17 = R.id.mfo;
                                                                                                    FTSSearchNoActionBarView fTSSearchNoActionBarView = (FTSSearchNoActionBarView) q5.b.a(viewInflate, R.id.mfo);
                                                                                                    if (fTSSearchNoActionBarView != null) {
                                                                                                        i17 = R.id.od_;
                                                                                                        TabLayout tabLayout = (TabLayout) q5.b.a(viewInflate, R.id.od_);
                                                                                                        if (tabLayout != null) {
                                                                                                            this.F = new ta3.a(relativeLayout, recyclerView, weImageView, relativeLayout, linearLayout, relativeLayout2, relativeLayout3, relativeLayout4, linearLayout2, linearLayout3, textView, linearLayout4, textView2, linearLayout5, textView3, linearLayout6, textView4, textView5, musicMvTabMachineFragment, musicMvTabMyFavFragment, musicMvTabMyLikeFragment, musicMvTabMyPostFragment, musicMvTabSearchFragment, weImageView2, linearLayout7, fTSSearchNoActionBarView, tabLayout);
                                                                                                            this.H = ph5.c0.d(getContext().getString(R.string.h3s), getContext().getString(R.string.h3t));
                                                                                                            this.f142805J = new z0(this);
                                                                                                            this.K = "#*$";
                                                                                                            this.L = new g0(this);
                                                                                                            this.M = new h0(this);
                                                                                                            this.N = new r0(this);
                                                                                                            this.Q = -1;
                                                                                                            this.R = -1;
                                                                                                            this.T = ft2.o1.f233469d;
                                                                                                            this.V = 27;
                                                                                                            this.W = 3;
                                                                                                            this.f142831x0 = -1L;
                                                                                                            this.f142822r1 = true;
                                                                                                            this.f142826t1 = new c1(this);
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i17)));
    }
}
