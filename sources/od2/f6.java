package od2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveHonorView;
import com.tencent.mm.plugin.finder.live.widget.dk;
import com.tencent.mm.plugin.finder.live.widget.xj;
import com.tencent.mm.plugin.finder.live.widget.yw;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import wq4.dz1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class f6 extends androidx.recyclerview.widget.c2 {
    public long A;
    public String B;
    public final ArrayList C;
    public di5.l D;
    public int E;
    public j5 F;
    public final View G;
    public final int H;
    public ViewGroup I;

    /* renamed from: J */
    public final int[] f318134J;
    public int K;
    public int L;
    public final ArrayList M;
    public ArrayList N;
    public dk P;
    public List Q;
    public final int R;
    public final int S;
    public int T;
    public int U;
    public Integer V;
    public String W;
    public final di5.l X;
    public final Rect Y;

    /* renamed from: d */
    public final md2.n4 f318135d;

    /* renamed from: e */
    public final Context f318136e;

    /* renamed from: f */
    public final Resources f318137f;

    /* renamed from: g */
    public final View f318138g;

    /* renamed from: h */
    public final LiveBottomSheetPanel f318139h;

    /* renamed from: i */
    public final zd2.v0 f318140i;

    /* renamed from: m */
    public final zd2.b5 f318141m;

    /* renamed from: n */
    public final com.tencent.mm.plugin.finder.live.plugin.i f318142n;

    /* renamed from: o */
    public final String f318143o;

    /* renamed from: p */
    public final int f318144p;

    /* renamed from: q */
    public final int f318145q;

    /* renamed from: r */
    public final int f318146r;

    /* renamed from: s */
    public final int f318147s;

    /* renamed from: t */
    public final int f318148t;

    /* renamed from: u */
    public final int f318149u;

    /* renamed from: v */
    public final int f318150v;

    /* renamed from: w */
    public final int f318151w;

    /* renamed from: x */
    public final int f318152x;

    /* renamed from: y */
    public boolean f318153y;

    /* renamed from: z */
    public int f318154z;

    public f6(md2.n4 uiMode, Context context, Resources resources, RecyclerView recyclerView, View stickViewContainer, LiveBottomSheetPanel contentGroup, zd2.v0 liveCommonSlice, zd2.b5 liveOnlineMemberSlice, com.tencent.mm.plugin.finder.live.plugin.i plugin) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(resources, "resources");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(stickViewContainer, "stickViewContainer");
        kotlin.jvm.internal.o.g(contentGroup, "contentGroup");
        kotlin.jvm.internal.o.g(liveCommonSlice, "liveCommonSlice");
        kotlin.jvm.internal.o.g(liveOnlineMemberSlice, "liveOnlineMemberSlice");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f318135d = uiMode;
        this.f318136e = context;
        this.f318137f = resources;
        this.f318138g = stickViewContainer;
        this.f318139h = contentGroup;
        this.f318140i = liveCommonSlice;
        this.f318141m = liveOnlineMemberSlice;
        this.f318142n = plugin;
        this.f318143o = "FinderLiveMemberLinearAdapter";
        int i16 = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x;
        this.f318144p = 1;
        this.f318145q = 1;
        this.f318146r = 2;
        this.f318147s = 3;
        this.f318148t = 4;
        this.f318149u = 5;
        this.f318150v = 6;
        this.f318151w = 7;
        this.f318152x = 9;
        this.f318153y = true;
        this.B = "";
        this.C = new ArrayList();
        this.E = Integer.MAX_VALUE;
        View viewFindViewById = stickViewContainer.findViewById(R.id.f9e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.G = viewFindViewById;
        this.f318134J = new int[2];
        this.M = new ArrayList();
        if (!A()) {
            int iC = nk.b(recyclerView.getContext()).y - nk.c(recyclerView.getContext());
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            this.H = iC - (layoutParams != null ? layoutParams.height : 0);
            viewFindViewById.setBackgroundColor(resources.getColor(R.color.f));
            recyclerView.f(new c5(this));
            ((AppBarLayout) contentGroup.findViewById(R.id.f9b)).a(new d5(this));
        }
        this.R = (int) (i16 * 0.25f);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.ch);
        this.S = dimensionPixelOffset;
        this.T = dimensionPixelOffset;
        this.U = dimensionPixelOffset;
        this.X = new y5(this);
        this.Y = new Rect();
    }

    public static final void v(f6 f6Var, f5 f5Var) {
        FinderContact finderContact;
        f6Var.getClass();
        th1 th1Var = f5Var.f318127a;
        String username = null;
        f6Var.V = th1Var != null ? Integer.valueOf(th1Var.getInteger(7)) : null;
        th1 th1Var2 = f5Var.f318127a;
        if (th1Var2 != null && (finderContact = (FinderContact) th1Var2.getCustom(0)) != null) {
            username = finderContact.getUsername();
        }
        f6Var.W = username;
        new yw(f6Var.f318136e, true, f6Var.X).u();
    }

    public final boolean A() {
        return md2.k4.f304092a.A1() || this.f318140i.Q;
    }

    public final void C(j5 j5Var, int i16, th1 th1Var, boolean z16) {
        String str;
        FinderContact finderContact;
        FinderContact finderContact2;
        long j16 = th1Var != null ? th1Var.getLong(15) : 0L;
        int i17 = this.f318154z + this.f318144p;
        ArrayList arrayList = this.M;
        int size = i17 + arrayList.size() + 0;
        zd2.p0 p0Var = zd2.v0.f444116j6;
        String str2 = this.f318143o;
        if (z16) {
            StringBuilder sb6 = new StringBuilder("myself position:");
            sb6.append(i16);
            sb6.append('(');
            sb6.append(size);
            sb6.append("),rewardAmount:");
            sb6.append(j16);
            sb6.append(",badgeInfo:");
            sb6.append(p0Var.a(th1Var != null ? th1Var.getList(11) : null));
            com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
            str = "setRankTv ";
        } else {
            md2.k4 k4Var = md2.k4.f304092a;
            StringBuilder sb7 = new StringBuilder("setRankTv ");
            str = "setRankTv ";
            sb7.append((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getNickname());
            sb7.append(",position:");
            sb7.append(i16);
            sb7.append('(');
            sb7.append(size);
            sb7.append("),rewardAmount:");
            sb7.append(j16);
            sb7.append(",badgeInfo:");
            sb7.append(p0Var.a(th1Var != null ? th1Var.getList(11) : null));
            k4Var.M2(str2, sb7.toString());
        }
        j5Var.itemView.setTag(R.id.e6m, Long.valueOf(j16));
        Resources resources = this.f318137f;
        TextView textView = j5Var.f318291d;
        if (j16 <= 0 || i16 >= size) {
            j5Var.itemView.setTag(R.id.e6l, "");
            textView.setTextColor(resources.getColor(R.color.FG_0));
            textView.setText("-");
            return;
        }
        int size2 = (i16 - arrayList.size()) - 0;
        textView.setText(String.valueOf(size2));
        j5Var.itemView.setTag(R.id.e6l, String.valueOf(size2));
        textView.setTextColor(resources.getColor(R.color.FG_0));
        textView.setTextSize(1, 15.0f);
        if (z16) {
            return;
        }
        StringBuilder sb8 = new StringBuilder(str);
        sb8.append((th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact2.getNickname());
        sb8.append(",position:");
        sb8.append(i16);
        sb8.append('(');
        sb8.append(size);
        sb8.append("),rewardAmount:");
        sb8.append(j16);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb8.toString(), null);
    }

    public final void F(j5 j5Var, int i16, th1 th1Var, boolean z16) throws Resources.NotFoundException {
        md2.k4 k4Var = md2.k4.f304092a;
        if (!k4Var.u(this.f318140i.f443727d)) {
            j5Var.f318301q.setVisibility(8);
            return;
        }
        String strT = k4Var.T(th1Var != null ? th1Var.getLong(15) : 0L, 4);
        j5Var.f318301q.setVisibility(0);
        j5Var.f318301q.setText(strT);
    }

    /* JADX WARN: Removed duplicated region for block: B:226:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x03d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G(od2.j5 r37, int r38, od2.f5 r39, java.lang.Boolean r40) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: od2.f6.G(od2.j5, int, od2.f5, java.lang.Boolean):void");
    }

    public final void H(f5 f5Var, ViewGroup view) throws JSONException {
        FinderContact finderContact;
        if (!this.f318141m.A3() || rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_MEMBER_PANEL_SWITCH_ROLE_GUIDE_SHOWN_BOOLEAN_SYNC, false)) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        th1 th1Var = f5Var.f318127a;
        String username = (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getUsername();
        th1 th1Var2 = f5Var.f318127a;
        p0Var.Ke(7, (24 & 2) != 0 ? null : username, (24 & 4) != 0 ? null : th1Var2 != null ? Integer.valueOf(th1Var2.getInteger(7)) : null, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
        Context context = this.f318136e;
        dk dkVar = new dk(context);
        String string = context.getString(R.string.m82);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        TextView textView = dkVar.f111596b;
        textView.setText(string);
        kotlin.jvm.internal.o.g(view, "view");
        dkVar.f111598d = view;
        Context context2 = textView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        textView.setHeight(com.tencent.mm.plugin.appbrand.ui.t5.a(context2, 48));
        dkVar.f111604j = xj.f113635d;
        dkVar.f111603i = context.getColor(R.color.ab0);
        dkVar.f111602h = Color.parseColor("#4C4C4C");
        dkVar.f111605k = 45;
        dkVar.b();
        this.P = dkVar;
        dkVar.a(view, new int[2]);
        ViewGroup viewGroup = this.I;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        ViewGroup viewGroup2 = this.I;
        if (viewGroup2 != null) {
            dk dkVar2 = this.P;
            viewGroup2.addView(dkVar2 != null ? dkVar2.getContentView() : null, -2, -2);
        }
        ViewGroup viewGroup3 = this.I;
        if (viewGroup3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewGroup3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter", "showSwitchRoleGuide", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter$FinderLiveContactInfo;Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewGroup3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewGroup3, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter", "showSwitchRoleGuide", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter$FinderLiveContactInfo;Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.I == null) {
            return;
        }
        e6 e6Var = new e6(this);
        LiveBottomSheetPanel liveBottomSheetPanel = this.f318139h;
        liveBottomSheetPanel.post(e6Var);
        liveBottomSheetPanel.setOnTouchListener(new a6(this, f5Var));
    }

    public final void I(ArrayList rewardOnlineMember, List onlineMembers, th1 th1Var, List offlineMembers, int i16, int i17, long j16, String svrHeatStr, boolean z16) throws JSONException, Resources.NotFoundException {
        boolean z17;
        ArrayList arrayList;
        boolean z18;
        boolean z19;
        boolean z26;
        String str;
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(rewardOnlineMember, "rewardOnlineMember");
        kotlin.jvm.internal.o.g(onlineMembers, "onlineMembers");
        kotlin.jvm.internal.o.g(offlineMembers, "offlineMembers");
        kotlin.jvm.internal.o.g(svrHeatStr, "svrHeatStr");
        this.f318154z = onlineMembers.size();
        this.A = j16;
        this.B = svrHeatStr;
        String str2 = this.f318143o;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "heatlimit totalHeatValue:" + j16 + ", svrHeatStr:" + svrHeatStr, null);
        this.f318153y = z16;
        ArrayList arrayList2 = this.C;
        arrayList2.clear();
        this.E = Integer.MAX_VALUE;
        x();
        this.N = rewardOnlineMember;
        ArrayList arrayList3 = this.M;
        arrayList2.removeAll(arrayList3);
        arrayList3.clear();
        int i18 = 0;
        if (!rewardOnlineMember.isEmpty()) {
            arrayList3.add(new f5(null, this.f318150v, 0, 0, false, null, 0, null, 240, null));
            int size = rewardOnlineMember.size();
            if (size > 3) {
                size = 3;
            }
            int i19 = 0;
            while (i19 < size) {
                Object obj = rewardOnlineMember.get(i19);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                dz1 dz1Var = (dz1) obj;
                arrayList3.add(new f5((th1) dz1Var.getCustom(i18), this.f318149u, 0, 0, false, dz1Var.getList(1), 0, null, 208, null));
                i19++;
                i18 = 0;
            }
            if (rewardOnlineMember.size() > 3) {
                arrayList3.add(new f5(null, this.f318151w, 0, 0, false, null, 0, null, 240, null));
            }
        }
        arrayList2.addAll(arrayList3);
        if (!onlineMembers.isEmpty()) {
            arrayList2.add(new f5(null, this.f318146r, this.f318154z, 0, false, null, 0, null, 240, null));
            ArrayList arrayList4 = new ArrayList();
            int i26 = 0;
            boolean z27 = false;
            for (Object obj2 : onlineMembers) {
                int i27 = i26 + 1;
                if (i26 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                th1 th1Var2 = (th1) obj2;
                f5 f5Var = new f5(th1Var2, 0, 0, 0, false, null, 0, null, 240, null);
                md2.k4 k4Var = md2.k4.f304092a;
                FinderContact finderContact2 = (FinderContact) th1Var2.getCustom(0);
                if (!md2.k4.R1(k4Var, finderContact2 != null ? finderContact2.getUsername() : null, (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getUsername(), false, 4, null)) {
                    FinderContact finderContact3 = (FinderContact) th1Var2.getCustom(0);
                    if (k4Var.d2(finderContact3 != null ? finderContact3.getUsername() : null)) {
                    }
                    arrayList4.add(f5Var);
                    i26 = i27;
                }
                this.E = i26 + this.f318144p;
                com.tencent.mm.sdk.platformtools.m2.j(str2, "Found self item " + this.E, null);
                f5Var.f318130d = true;
                z27 = true;
                arrayList4.add(f5Var);
                i26 = i27;
            }
            arrayList2.addAll(arrayList4);
            if (!z16 || A()) {
                z18 = false;
                z17 = true;
                z26 = z27;
                arrayList = arrayList2;
            } else {
                if (z27 || th1Var == null) {
                    z18 = false;
                    str = "get(...)";
                    z17 = true;
                    z26 = z27;
                    arrayList = arrayList2;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "Add self item", null);
                    this.E = arrayList2.size();
                    str = "get(...)";
                    z18 = false;
                    z17 = true;
                    z26 = z27;
                    arrayList = arrayList2;
                    arrayList.add(new f5(th1Var, 0, 0, 0, true, null, 0, null, 224, null));
                }
                int i28 = this.E;
                if (i28 >= 0 && i28 < arrayList.size()) {
                    int i29 = this.E;
                    Object obj3 = arrayList.get(i29);
                    kotlin.jvm.internal.o.f(obj3, str);
                    f5 f5Var2 = (f5) obj3;
                    View view = this.G;
                    this.F = new j5(this, view);
                    view.setTag(Boolean.TRUE);
                    j5 j5Var = this.F;
                    if (j5Var != null) {
                        this.I = j5Var.f318292e;
                        ViewGroup viewGroup = j5Var.f318293f;
                        kotlin.jvm.internal.o.f(viewGroup, "<get-avatarLayout>(...)");
                        H(f5Var2, viewGroup);
                        boolean z28 = f5Var2.f318130d;
                        th1 th1Var3 = f5Var2.f318127a;
                        C(j5Var, i29, th1Var3, z28);
                        F(j5Var, i29, th1Var3, f5Var2.f318130d);
                        G(j5Var, i29, f5Var2, Boolean.FALSE);
                    }
                    view.setOnClickListener(new w5(this, f5Var2));
                }
            }
            z19 = z26;
        } else {
            z17 = true;
            arrayList = arrayList2;
            z18 = false;
            z19 = false;
        }
        if (A()) {
            int i36 = this.f318154z;
            if (i16 > i36) {
                arrayList.add(new f5(null, this.f318148t, i36, 0, false, null, 0, null, 240, null));
            }
        } else if (this.K == 0) {
            int size2 = arrayList.size();
            int i37 = this.L;
            if (size2 >= i37) {
                arrayList.add(new f5(null, this.f318148t, i37, 0, false, null, 0, null, 240, null));
            }
        }
        y();
        StringBuilder sb6 = new StringBuilder("updateMemberList enableGift:");
        sb6.append(z16);
        sb6.append(",onlineList size:");
        sb6.append(this.f318154z);
        sb6.append(",continueFlag\uff1a");
        sb6.append(this.K);
        sb6.append(",maxMemberCount:");
        sb6.append(this.L);
        sb6.append(",selfContact is empty:");
        sb6.append(th1Var == null ? z17 : z18);
        sb6.append(",self amount heat:");
        sb6.append(th1Var != null ? Integer.valueOf(th1Var.getInteger(3)) : null);
        sb6.append(", live_heat_value:");
        sb6.append(th1Var != null ? Long.valueOf(th1Var.getLong(15)) : null);
        sb6.append(", haveSelfItem:");
        sb6.append(z19);
        sb6.append(",selfItemPosition:");
        sb6.append(this.E);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.C.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((f5) this.C.get(i16)).f318128b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0061  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r20, int r21) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1113
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: od2.f6.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        boolean z16 = true;
        if (i16 == 0 || i16 == this.f318145q) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.at7, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new j5(this, viewInflate);
        }
        if (i16 != this.f318146r && i16 != this.f318147s) {
            z16 = false;
        }
        if (z16) {
            View viewInflate2 = View.inflate(parent.getContext(), R.layout.at5, null);
            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
            return new i5(this, viewInflate2);
        }
        if (i16 == this.f318148t) {
            View viewInflate3 = View.inflate(parent.getContext(), R.layout.at4, null);
            kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
            return new h5(this, viewInflate3);
        }
        if (i16 == this.f318149u) {
            View viewInflate4 = ad.b(parent.getContext()).inflate(R.layout.at9, parent, false);
            kotlin.jvm.internal.o.f(viewInflate4, "inflate(...)");
            return new u5(this, viewInflate4);
        }
        if (i16 == this.f318150v) {
            View viewInflate5 = ad.b(parent.getContext()).inflate(R.layout.at_, parent, false);
            kotlin.jvm.internal.o.f(viewInflate5, "inflate(...)");
            return new q5(this, viewInflate5);
        }
        if (i16 == this.f318151w) {
            View viewInflate6 = ad.b(parent.getContext()).inflate(R.layout.at8, parent, false);
            kotlin.jvm.internal.o.f(viewInflate6, "inflate(...)");
            return new p5(this, viewInflate6);
        }
        if (i16 == this.f318152x) {
            return new g5(this, new FinderLiveHonorView(this.f318136e, null, 0, this.f318135d, 6, null));
        }
        View viewInflate7 = LayoutInflater.from(parent.getContext()).inflate(R.layout.at7, parent, false);
        kotlin.jvm.internal.o.f(viewInflate7, "inflate(...)");
        return new j5(this, viewInflate7);
    }

    public final void w() {
        ViewGroup viewGroup = this.I;
        if (viewGroup != null) {
            boolean z16 = false;
            if (viewGroup != null && viewGroup.getChildCount() == 0) {
                z16 = true;
            }
            if (z16) {
                return;
            }
            ViewGroup viewGroup2 = this.I;
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            this.I = null;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_MEMBER_PANEL_SWITCH_ROLE_GUIDE_SHOWN_BOOLEAN_SYNC, Boolean.TRUE);
            this.f318139h.setInterceptTouchRect(null);
        }
    }

    public final void x() {
        View view = this.f318138g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter", "hideStickContainer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter", "hideStickContainer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.G.setTag(Boolean.FALSE);
    }

    public final void y() {
        List list = this.Q;
        if (list != null) {
            ArrayList arrayList = this.C;
            ph5.h0.A(arrayList, new x5(this));
            arrayList.add(0, new f5(null, this.f318152x, 0, 0, false, null, 0, new LinkedList(list), 112, null));
        }
    }
}
