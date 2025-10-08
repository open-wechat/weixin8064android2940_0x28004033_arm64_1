package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Collections;
import wq4.q04;

/* loaded from: classes9.dex */
public final class dk extends s {

    /* renamed from: p, reason: collision with root package name */
    public final FrameLayout f124054p;

    /* renamed from: q, reason: collision with root package name */
    public final String f124055q;

    /* renamed from: r, reason: collision with root package name */
    public FeedData f124056r;

    /* renamed from: s, reason: collision with root package name */
    public final ImageView f124057s;

    /* renamed from: t, reason: collision with root package name */
    public MMTPEffectVideoLayout f124058t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f124059u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f124060v;

    /* renamed from: w, reason: collision with root package name */
    public ho4.j0 f124061w;

    /* JADX WARN: Illegal instructions before constructor call */
    public dk(String str, FrameLayout parent, e64.j0 jumpInfo, e64.t pullDownParam, FinderObject finderObject) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        kotlin.jvm.internal.o.g(pullDownParam, "pullDownParam");
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        super(context, finderObject, pullDownParam);
        this.f124054p = parent;
        this.f124055q = getTag();
        this.f124056r = FeedData.Companion.b(FinderItem.Companion.a(finderObject, finderObject.getObjectType()));
        ImageView imageView = new ImageView(parent.getContext());
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f124057s = imageView;
        this.f124058t = p();
        com.tencent.mm.ui.ad.b(parent.getContext()).inflate(R.layout.b_6, (ViewGroup) parent, true);
        ViewGroup viewGroup = (ViewGroup) parent.findViewById(R.id.ci6);
        viewGroup.addView(this.f124058t);
        viewGroup.addView(imageView);
        viewGroup.addView(com.tencent.mm.ui.ad.b(parent.getContext()).inflate(R.layout.b_5, (ViewGroup) parent, false));
        m(n());
    }

    @Override // y45.r
    public long c() {
        if (this.f124970n != null) {
            return r0.f124778b;
        }
        return 1L;
    }

    @Override // y45.r
    public boolean e() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.view.s, y45.r
    public void f() {
        super.f();
        m(n());
        y64.b player = this.f124058t.getPlayer();
        if (player != null) {
            ((y64.v) player).f432468k = false;
        }
        StringBuilder sb6 = new StringBuilder("[onPostClose] player[");
        y64.b player2 = this.f124058t.getPlayer();
        sb6.append(player2 != null ? Integer.valueOf(player2.hashCode()) : null);
        sb6.append("] isPlaying=");
        y64.b player3 = this.f124058t.getPlayer();
        sb6.append(player3 != null ? Boolean.valueOf(((y64.v) player3).s()) : null);
        sb6.append(" isPreviewVideo:");
        e64.t tVar = this.f124966g;
        sb6.append(tVar.f219340f);
        com.tencent.mm.sdk.platformtools.m2.j(this.f124055q, sb6.toString(), null);
        if (tVar.f219340f) {
            u(true);
        } else {
            q();
        }
    }

    @Override // y45.r
    public void g() {
        this.f429916d = true;
        com.tencent.mm.sdk.platformtools.m2.j(this.f124055q, "[onPostOpen] isFeedValid=" + n(), null);
        m(n());
        l();
        r();
    }

    @Override // v55.i0
    public String getTag() {
        return "Finder.TextStatusVideoView@" + hashCode();
    }

    @Override // y45.r
    public void h() {
        StringBuilder sb6 = new StringBuilder("[onPreClose] player[");
        y64.b player = this.f124058t.getPlayer();
        sb6.append(player != null ? Integer.valueOf(player.hashCode()) : null);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(this.f124055q, sb6.toString(), null);
        this.f124060v = false;
    }

    @Override // y45.r
    public void i() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f124055q, "[onPreOpen]", null);
        this.f124970n = new p(0);
        this.f124060v = true;
    }

    @Override // y45.r
    public void j(float f16) {
    }

    @Override // com.tencent.mm.plugin.finder.view.s
    public void m(boolean z16) {
        String str = "[checkShowValidLayout] isFeedValid=" + z16 + " isViewOpen=" + this.f124060v;
        String str2 = this.f124055q;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        FrameLayout frameLayout = this.f124054p;
        if (z16) {
            View viewFindViewById = frameLayout.findViewById(R.id.heg);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderTextStatusVideoView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderTextStatusVideoView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            t(this.f124058t);
            return;
        }
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_TEXT_STATUS_FEED_INVALID_WORDING_STRING, "");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        String str3 = (String) objM;
        if (!(str3.length() == 0)) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "[checkShowValidLayout] wording=".concat(str3), null);
            TextView textView = (TextView) frameLayout.findViewById(R.id.hei);
            if (textView != null) {
                textView.setText(str3);
            }
        }
        View viewFindViewById2 = frameLayout.findViewById(R.id.heg);
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderTextStatusVideoView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderTextStatusVideoView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f124060v) {
            View viewFindViewById3 = frameLayout.findViewById(R.id.heh);
            if (viewFindViewById3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderTextStatusVideoView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/view/FinderTextStatusVideoView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById4 = frameLayout.findViewById(R.id.h0d);
            if (viewFindViewById4 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/FinderTextStatusVideoView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/view/FinderTextStatusVideoView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View viewFindViewById5 = frameLayout.findViewById(R.id.h0d);
            if (viewFindViewById5 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/view/FinderTextStatusVideoView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/view/FinderTextStatusVideoView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById6 = frameLayout.findViewById(R.id.heh);
            if (viewFindViewById6 != null) {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/view/FinderTextStatusVideoView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/view/FinderTextStatusVideoView", "checkShowValidLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        q();
    }

    @Override // com.tencent.mm.plugin.finder.view.s
    public void o(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        super.o(finderObject);
        StringBuilder sb6 = new StringBuilder("[resetFinderObject] feedId=");
        sb6.append(ah0.v.t(finderObject.getId()));
        sb6.append(" player");
        y64.b player = this.f124058t.getPlayer();
        sb6.append(player != null ? Integer.valueOf(player.hashCode()) : null);
        com.tencent.mm.sdk.platformtools.m2.s(this.f124055q, sb6.toString(), null);
        this.f124056r = FeedData.Companion.b(FinderItem.Companion.a(finderObject, finderObject.getObjectType()));
        y64.b player2 = this.f124058t.getPlayer();
        if (player2 != null) {
            player2.stop();
        }
        y64.b player3 = this.f124058t.getPlayer();
        if (player3 != null) {
            player3.recycle();
        }
        this.f124058t.g();
        FrameLayout frameLayout = this.f124054p;
        ((ViewGroup) frameLayout.findViewById(R.id.ci6)).removeView(this.f124058t);
        this.f124058t = p();
        u(!this.f124060v || gp.b.y() || gp.b.F(this.f124058t.getContext(), false));
        ((ViewGroup) frameLayout.findViewById(R.id.ci6)).addView(this.f124058t, 0);
    }

    @Override // y45.r, d05.g
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j(getTag(), "onDestroy", null);
        this.f124968i = false;
        this.f124969m.dead();
        StringBuilder sb6 = new StringBuilder("[onDestroy] player:");
        y64.b player = this.f124058t.getPlayer();
        sb6.append(player != null ? Integer.valueOf(player.hashCode()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f124055q, sb6.toString(), null);
        s();
        y64.b player2 = this.f124058t.getPlayer();
        if (player2 != null) {
            player2.stop();
        }
        y64.b player3 = this.f124058t.getPlayer();
        if (player3 != null) {
            player3.recycle();
        }
        this.f124058t.g();
    }

    @Override // y45.r, d05.g
    public void onPause() {
        StringBuilder sb6 = new StringBuilder("[onPause] player[");
        y64.b player = this.f124058t.getPlayer();
        sb6.append(player != null ? Integer.valueOf(player.hashCode()) : null);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(this.f124055q, sb6.toString(), null);
        y64.b player2 = this.f124058t.getPlayer();
        if (player2 != null) {
            ((y64.v) player2).f432468k = false;
        }
        if (this.f124966g.f219340f) {
            q();
        }
    }

    @Override // y45.r, d05.g
    public void onResume() {
        StringBuilder sb6 = new StringBuilder("[onResume] player[");
        y64.b player = this.f124058t.getPlayer();
        sb6.append(player != null ? Integer.valueOf(player.hashCode()) : null);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(this.f124055q, sb6.toString(), null);
        y64.b player2 = this.f124058t.getPlayer();
        if (player2 != null) {
            ((y64.v) player2).f432468k = true;
        }
        if (this.f124966g.f219340f) {
            r();
        }
    }

    public final MMTPEffectVideoLayout p() {
        String str;
        boolean z16;
        r64.a aVar;
        boolean zIsForeground = AppUIForegroundOwner.INSTANCE.isForeground();
        boolean z17 = this.f124966g.f219344m;
        boolean z18 = zIsForeground && z17;
        String str2 = "createVideoLayout: start, isAppUIForeground=" + zIsForeground + ", contextResumeCalled=" + z17;
        String str3 = this.f124055q;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        Context context = this.f124054p.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        MMTPEffectVideoLayout mMTPEffectVideoLayout = new MMTPEffectVideoLayout(context, false);
        mMTPEffectVideoLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        mMTPEffectVideoLayout.f();
        q04 q04Var = (q04) ph5.n0.X(this.f124056r.getMediaList());
        if (q04Var != null) {
            oe2.p4 p4VarC = ej2.h.f221756a.c(this.f124056r.getId(), q04Var, false);
            String str4 = p4VarC.m() + "_textStatus";
            String str5 = p4VarC.getPath() + "_textStatus";
            String url = p4VarC.getUrl();
            String strI = p4VarC.i();
            String strH = p4VarC.h();
            long integer = q04Var.getInteger(3);
            String strG = p4VarC.g();
            z16 = z18;
            str = str3;
            oe2.l1 l1Var = new oe2.l1(q04Var, f40.f119622f, null, null, 12, null);
            String path = l1Var.getPath();
            String strM = l1Var.M();
            String strL = l1Var.l();
            r64.a aVar2 = new r64.a(str4, str5, url, (int) q04Var.getFloat(4), (int) q04Var.getFloat(5));
            aVar2.f342868d = strH;
            aVar2.f342867c = strI;
            aVar2.f342871g = integer;
            aVar2.f342866b = strG;
            aVar2.f342874j = path;
            aVar2.f342872h = strM;
            aVar2.f342873i = strL;
            aVar = aVar2;
        } else {
            str = str3;
            z16 = z18;
            aVar = new r64.a("", "", "", 0, 0);
        }
        mMTPEffectVideoLayout.setMediaInfo(aVar);
        mMTPEffectVideoLayout.getEffectManager().d();
        mMTPEffectVideoLayout.setKeepScreenOn(true);
        y64.b player = mMTPEffectVideoLayout.getPlayer();
        if (player != null) {
            ((y64.v) player).f432468k = z16;
        }
        y64.b player2 = mMTPEffectVideoLayout.getPlayer();
        if (player2 != null) {
            ((y64.v) player2).A(true);
        }
        this.f124058t = mMTPEffectVideoLayout;
        u(true);
        q04 q04Var2 = (q04) ph5.n0.X(this.f124056r.getMediaList());
        oe2.d1 d1Var = q04Var2 != null ? new oe2.d1(q04Var2, f40.f119622f, null, 4, null) : null;
        if (d1Var != null) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            gj0.c cVarB = p1Var.e().b(d1Var, p1Var.h(oe2.o1.f319025d));
            zj zjVar = new zj(this);
            cVarB.getClass();
            cVarB.f247285d = zjVar;
            cVarB.a();
        }
        this.f124057s.setVisibility(0);
        mMTPEffectVideoLayout.setOnFirstFrameAvailable(new ak(this, mMTPEffectVideoLayout));
        y64.b player3 = mMTPEffectVideoLayout.getPlayer();
        if (player3 != null) {
            y64.b.b(player3, new bk(this), 0L, 2, null);
        }
        this.f124059u = false;
        t(mMTPEffectVideoLayout);
        l();
        StringBuilder sb6 = new StringBuilder("createVideoLayout: videoLayout[");
        sb6.append(this.f124058t.hashCode());
        sb6.append("], player[");
        y64.b player4 = this.f124058t.getPlayer();
        sb6.append(player4 != null ? Integer.valueOf(player4.hashCode()) : null);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        return mMTPEffectVideoLayout;
    }

    public final void q() {
        StringBuilder sb6 = new StringBuilder("pauseVideo: player[");
        y64.b player = this.f124058t.getPlayer();
        sb6.append(player != null ? Integer.valueOf(player.hashCode()) : null);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(this.f124055q, sb6.toString(), null);
        y64.b player2 = this.f124058t.getPlayer();
        if (player2 != null) {
            y64.b.h(player2, false, false, 3, null);
        }
        s();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r() {
        /*
            r3 = this;
            boolean r0 = r3.n()
            if (r0 == 0) goto L68
            boolean r0 = r3.f124060v
            r1 = 1
            if (r0 == 0) goto L1e
            boolean r0 = gp.b.y()
            if (r0 != 0) goto L1e
            com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout r0 = r3.f124058t
            android.content.Context r0 = r0.getContext()
            r2 = 0
            boolean r0 = gp.b.F(r0, r2)
            if (r0 == 0) goto L1f
        L1e:
            r2 = r1
        L1f:
            r3.u(r2)
            com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout r0 = r3.f124058t
            y64.b r0 = r0.getPlayer()
            if (r0 != 0) goto L2b
            goto L2f
        L2b:
            y64.v r0 = (y64.v) r0
            r0.f432468k = r1
        L2f:
            com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout r0 = r3.f124058t
            y64.b r0 = r0.getPlayer()
            if (r0 == 0) goto L3c
            y64.v r0 = (y64.v) r0
            r0.O()
        L3c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "playVideo startToPlay player["
            r0.<init>(r1)
            com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout r1 = r3.f124058t
            y64.b r1 = r1.getPlayer()
            r2 = 0
            if (r1 == 0) goto L56
            int r1 = r1.hashCode()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L57
        L56:
            r1 = r2
        L57:
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r3.f124055q
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.dk.r():void");
    }

    public final void s() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f124055q, "releaseAudioSession: ", null);
        ho4.j0 j0Var = this.f124061w;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        this.f124061w = null;
    }

    public final void t(MMTPEffectVideoLayout mMTPEffectVideoLayout) {
        y64.b player;
        kotlin.jvm.internal.o.g(mMTPEffectVideoLayout, "<this>");
        e64.t tVar = this.f124966g;
        int i16 = tVar.f219339e;
        boolean z16 = ((i16 != 1 && i16 != 2) || tVar.f219340f || this.f124060v) ? false : true;
        if (z16) {
            if (!this.f124059u && (player = mMTPEffectVideoLayout.getPlayer()) != null) {
                y64.b.e(player, null, 1, null);
            }
            this.f124059u = true;
        } else {
            y64.b player2 = mMTPEffectVideoLayout.getPlayer();
            if (player2 != null) {
                ((y64.v) player2).O();
            }
        }
        StringBuilder sb6 = new StringBuilder("tryInitVideo ");
        y64.b player3 = mMTPEffectVideoLayout.getPlayer();
        sb6.append(player3 != null ? Integer.valueOf(player3.hashCode()) : null);
        sb6.append(' ');
        sb6.append(z16);
        sb6.append(' ');
        sb6.append(this.f124059u);
        com.tencent.mm.sdk.platformtools.m2.j(this.f124055q, sb6.toString(), null);
    }

    public final void u(boolean z16) {
        boolean z17 = false;
        if (z16) {
            s();
        } else {
            ho4.j0 j0VarIg = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.v.f263813c, new ck(this));
            this.f124061w = j0VarIg;
            if (j0VarIg != null && ((io4.e) j0VarIg).f271784c) {
                z17 = true;
            }
        }
        y64.b player = this.f124058t.getPlayer();
        if (player != null) {
            ((y64.v) player).C(true ^ z17);
        }
    }
}
