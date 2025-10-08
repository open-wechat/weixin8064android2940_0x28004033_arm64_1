package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.view.audio.FinderLiveAudioWaveRootView;
import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import wq4.ji1;

/* loaded from: classes3.dex */
public final class ka extends i {

    /* renamed from: p, reason: collision with root package name */
    public final String f107145p;

    /* renamed from: q, reason: collision with root package name */
    public final ImageView f107146q;

    /* renamed from: r, reason: collision with root package name */
    public final FrameLayout f107147r;

    /* renamed from: s, reason: collision with root package name */
    public FinderLiveThumbPlayerProxy f107148s;

    /* renamed from: t, reason: collision with root package name */
    public final FinderLiveAudioWaveRootView f107149t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f107150u;

    /* renamed from: v, reason: collision with root package name */
    public int f107151v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107145p = "Finder.FinderLiveAudioModePreviewPlugin";
        View viewFindViewById = root.findViewById(R.id.enq);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f107146q = (ImageView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.env);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f107147r = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.enw);
        ((FinderLiveAudioWaveRootView) viewFindViewById3).setVisibility(8);
        kotlin.jvm.internal.o.f(viewFindViewById3, "apply(...)");
        this.f107149t = (FinderLiveAudioWaveRootView) viewFindViewById3;
        this.f107151v = -1;
    }

    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        s1(micUserMap.size() > 1);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObjectDesc objectDesc2;
        ji1 liveDesc;
        LinkedList linkedList;
        FinderObjectDesc objectDesc3;
        LinkedList<FinderMedia> media2;
        FinderMedia finderMedia2;
        FinderObjectDesc objectDesc4;
        ji1 liveDesc2;
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        if (ba.f106072a[status.ordinal()] == 1) {
            boolean z16 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", false) : false;
            boolean z17 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_IS_SHARE_MODE", false) : false;
            StringBuilder sb6 = new StringBuilder("checkAudioMode isAudioMode:");
            sb6.append(z16);
            sb6.append(" business(LiveCommonSlice::class.java).audioModeHolderBm:");
            sb6.append(((zd2.v0) P0(zd2.v0.class)).A4);
            sb6.append(" liveDesc.cover:");
            FinderObject finderObject2 = ((zd2.v0) P0(zd2.v0.class)).f444180m;
            sb6.append((finderObject2 == null || (objectDesc4 = finderObject2.getObjectDesc()) == null || (liveDesc2 = objectDesc4.getLiveDesc()) == null) ? null : liveDesc2.getString(0));
            sb6.append(" media.url:");
            FinderObject finderObject3 = ((zd2.v0) P0(zd2.v0.class)).f444180m;
            sb6.append((finderObject3 == null || (objectDesc3 = finderObject3.getObjectDesc()) == null || (media2 = objectDesc3.getMedia()) == null || (finderMedia2 = (FinderMedia) ph5.n0.X(media2)) == null) ? null : finderMedia2.getUrl());
            String string = sb6.toString();
            String str = this.f107145p;
            com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
            md2.k4 k4Var = md2.k4.f304092a;
            if (k4Var.B1()) {
                if (z16) {
                    String str2 = (String) ((kotlinx.coroutines.flow.g3) ((zd2.z0) P0(zd2.z0.class)).f444369p).getValue();
                    ((zd2.v0) P0(zd2.v0.class)).k4();
                    ah0.v.V(new ea(this, str2));
                } else {
                    super.K0(4);
                }
            } else if (z16) {
                FinderObject finderObject4 = ((zd2.v0) P0(zd2.v0.class)).f444180m;
                String string2 = (finderObject4 == null || (objectDesc2 = finderObject4.getObjectDesc()) == null || (liveDesc = objectDesc2.getLiveDesc()) == null) ? null : liveDesc.getString(0);
                if ((string2 == null || string2.length() == 0) && ((finderObject = ((zd2.v0) P0(zd2.v0.class)).f444180m) == null || (objectDesc = finderObject.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null || (string2 = finderMedia.getUrl()) == null)) {
                    string2 = "";
                }
                if (string2 == null || string2.length() == 0) {
                    String str3 = U0().f422690d.f64545m;
                    kotlin.jvm.internal.o.d(str3);
                    if (!(str3.length() > 0)) {
                        str3 = null;
                    }
                    if (str3 == null) {
                        str3 = ((zd2.v0) P0(zd2.v0.class)).f444185n;
                    }
                    b32.s1 s1VarB = ((zd2.v0) P0(zd2.v0.class)).O4 ? b32.h.f11556a.b(((zd2.v0) P0(zd2.v0.class)).f444185n) : b32.h.f11556a.b(str3);
                    string2 = s1VarB != null ? s1VarB.I0() : "";
                }
                ((zd2.v0) P0(zd2.v0.class)).k4();
                ah0.v.V(new ea(this, string2));
            } else {
                super.K0(4);
            }
            if (!z16) {
                x1();
            }
            l92.b bVar = ((zd2.p2) P0(zd2.p2.class)).f443988r;
            s1(((bVar == null || (linkedList = bVar.f296816i) == null) ? 0 : linkedList.size()) > 1);
            if (z17) {
                super.K0(4);
            }
            if (z16) {
                if (this.f107151v == -1) {
                    this.f107151v = com.tencent.mm.ui.nk.c(this.f3734d.getContext());
                }
                md2.k4.h(k4Var, this.f107145p, this.f3734d, !k4Var.B1(), false, this.f107151v, 8, null);
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "FINDER_LIVE_MODE_SWITCH isAudioMode:" + z16, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.f107150u = true;
        x1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(boolean z16) {
        FrameLayout frameLayout = this.f107147r;
        ImageView imageView = this.f107146q;
        String str = this.f107145p;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "checkIsNeedForbidMainAudioCover alpha 1", null);
            w1(imageView, true);
            w1(frameLayout, true);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, "checkIsNeedForbidMainAudioCover alpha 0", null);
            w1(imageView, false);
            w1(frameLayout, false);
            w1(this.f107149t, false);
        }
    }

    public final void t1(String str) {
        if (wk5.i0.w(str, "http", false)) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            gj0.c cVarA = p1Var.e().a(new oe2.s0(str));
            ga gaVar = new ga(this);
            cVarA.getClass();
            cVarA.f247285d = gaVar;
            cVarA.h(p1Var.h(oe2.o1.H));
            cVarA.f();
            return;
        }
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        InputStream inputStreamE = com.tencent.mm.vfs.w6.E(z7VarA, com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null));
        kotlin.jvm.internal.o.f(inputStreamE, "openRead(...)");
        ViewGroup viewGroup = this.f3734d;
        Bitmap bitmapL = com.tencent.mm.sdk.platformtools.x.L(inputStreamE, 0.0f, is4.a.B(viewGroup.getContext()), is4.a.k(viewGroup.getContext()), true);
        this.f107146q.setImageDrawable(new BitmapDrawable(viewGroup.getContext().getResources(), bitmapL));
        ((zd2.v0) P0(zd2.v0.class)).A4 = bitmapL;
    }

    public final void u1() {
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f107148s;
        if (finderLiveThumbPlayerProxy != null) {
            if (!finderLiveThumbPlayerProxy.isPlaying()) {
                finderLiveThumbPlayerProxy = null;
            }
            if (finderLiveThumbPlayerProxy != null) {
                finderLiveThumbPlayerProxy.pause();
            }
        }
    }

    public final void v1() {
        super.K0(8);
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f107148s;
        if (finderLiveThumbPlayerProxy != null) {
            md2.k4.f304092a.Q2(finderLiveThumbPlayerProxy);
        }
        this.f107146q.setImageDrawable(null);
    }

    public final void w1(View view, boolean z16) {
        float f16 = z16 ? 1.0f : 0.0f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAudioModePreviewPlugin", "setViewAlpha", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAudioModePreviewPlugin", "setViewAlpha", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public final void x1() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f107145p, "playerView stopAndReleasePlayerView " + this.f107148s, null);
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f107148s;
        if (finderLiveThumbPlayerProxy != null) {
            finderLiveThumbPlayerProxy.stop();
        }
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy2 = this.f107148s;
        if (finderLiveThumbPlayerProxy2 != null) {
            finderLiveThumbPlayerProxy2.c();
        }
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy3 = this.f107148s;
        if (finderLiveThumbPlayerProxy3 != null) {
            finderLiveThumbPlayerProxy3.b();
        }
        this.f107148s = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        this.f107150u = false;
        if (((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).ya(((dk2.j) P0(dk2.j.class)).C3())) {
            ((zd2.v0) P0(zd2.v0.class)).f444209r1.observe(this, new ha(this));
        }
        ld2.u.n(this, null, null, new ja(this, null), 3, null);
    }
}
