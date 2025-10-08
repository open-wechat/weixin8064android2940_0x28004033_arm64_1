package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.view.audio.FinderLiveAudioWaveRootView;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import wq4.iz3;
import wq4.ji1;

/* loaded from: classes3.dex */
public final class hh0 extends i {
    public static long A;
    public static long B;

    /* renamed from: y */
    public static long f106878y;

    /* renamed from: z */
    public static long f106879z;

    /* renamed from: p */
    public final aj0.c f106880p;

    /* renamed from: q */
    public final ImageView f106881q;

    /* renamed from: r */
    public final TextView f106882r;

    /* renamed from: s */
    public final FinderLiveAudioWaveRootView f106883s;

    /* renamed from: t */
    public boolean f106884t;

    /* renamed from: u */
    public final String f106885u;

    /* renamed from: v */
    public int f106886v;

    /* renamed from: w */
    public long f106887w;

    /* renamed from: x */
    public boolean f106888x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106880p = statusMonitor;
        View viewFindViewById = root.findViewById(R.id.enq);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f106881q = (ImageView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.fkz);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f106882r = (TextView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.enw);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f106883s = (FinderLiveAudioWaveRootView) viewFindViewById3;
        this.f106885u = "SWITCH_ONLY_AUDIO_MODE_ACTION";
    }

    public static final void s1(hh0 hh0Var, iz3 iz3Var) throws IOException {
        String str;
        String string;
        hh0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorOnlyAudioModePlugin", "[showLiveRoomImg] info = " + ah0.b0.g(iz3Var), null);
        int integer = iz3Var.getInteger(2);
        str = "";
        if (integer == 0) {
            String string2 = iz3Var.getString(0);
            hh0Var.w1(string2 != null ? string2 : "");
            return;
        }
        if (integer != 1) {
            super.K0(0);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorOnlyAudioModePlugin", "[showLiveRoomImg] unknown img type", null);
            return;
        }
        wq4.kc0 kc0Var = (wq4.kc0) iz3Var.getCustom(1);
        if (kc0Var != null && (string = kc0Var.getString(1)) != null) {
            str = string;
        }
        hh0Var.w1(str);
        if (hh0Var.f106884t) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorOnlyAudioModePlugin", "plugin has unmount, dont new player", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // aj0.a
    public void J0() {
        x1(((zd2.v0) P0(zd2.v0.class)).d5());
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
    }

    @Override // aj0.a
    public void L0() {
        t1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 155) {
            if (((zd2.v0) P0(zd2.v0.class)).d5()) {
                u1(false);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorOnlyAudioModePlugin", "link mic close onlyAudioMode", null);
                return;
            }
            return;
        }
        if (iOrdinal == 185) {
            boolean z16 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_ONLY_AUDIO_MODE_SWITCH", false) : false;
            u1(z16);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorOnlyAudioModePlugin", "FINDER_LIVE_VISITOR_ONLY_AUDIO_MODE_SWITCH isVisitorOnlyAudioMode:" + z16, null);
            return;
        }
        if (iOrdinal == 186 && this.f106888x) {
            if (this.f3734d.getVisibility() == 0) {
                super.K0(4);
            }
            R0().hideLoadingLayer(true);
            this.f106888x = false;
        }
    }

    @Override // aj0.a
    public void N0() {
        v1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        com.tencent.mm.modelbase.s1 s1Var;
        com.tencent.mm.network.s sVar;
        super.O0();
        this.f106884t = true;
        this.f106886v = 0;
        this.f106887w = 0L;
        this.f106888x = false;
        v1();
        rg0.y yVarN = rg0.j1.n();
        if (yVarN == null || (s1Var = yVarN.f345592b) == null || (sVar = s1Var.f66669d) == null) {
            return;
        }
        sVar.removeMMNetCommonCallback(ii0.i.f270161d);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void l1(Bundle bundle, Object obj) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (kotlin.jvm.internal.o.b(string != null ? string : "", this.f106885u) && (obj instanceof Boolean)) {
            u1(((Boolean) obj).booleanValue());
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void t1() {
        if (!((zd2.v0) P0(zd2.v0.class)).d5()) {
            super.K0(4);
        } else {
            A = nt0.kc.c();
            z1();
        }
    }

    public final void u1(boolean z16) {
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObjectDesc objectDesc2;
        ji1 liveDesc;
        StringBuilder sb6 = new StringBuilder("checkAudioMode isVisitorOnlyAudioMode:");
        sb6.append(z16);
        sb6.append(" business(LiveCommonSlice::class.java).audioModeHolderBm:");
        sb6.append(((zd2.v0) P0(zd2.v0.class)).A4);
        sb6.append(" liveDesc.cover:");
        FinderObject finderObject = ((zd2.v0) P0(zd2.v0.class)).f444180m;
        sb6.append((finderObject == null || (objectDesc2 = finderObject.getObjectDesc()) == null || (liveDesc = objectDesc2.getLiveDesc()) == null) ? null : liveDesc.getString(0));
        sb6.append(" media.url:");
        FinderObject finderObject2 = ((zd2.v0) P0(zd2.v0.class)).f444180m;
        sb6.append((finderObject2 == null || (objectDesc = finderObject2.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null) ? null : finderMedia.getUrl());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorOnlyAudioModePlugin", sb6.toString(), null);
        if (z16 == ((zd2.v0) P0(zd2.v0.class)).d5()) {
            return;
        }
        if (v0()) {
            n1(this.f106885u, Boolean.valueOf(z16));
            return;
        }
        ViewGroup viewGroup = this.f3734d;
        if (z16) {
            boolean z17 = ((zd2.v0) P0(zd2.v0.class)).L4 != 0;
            boolean zS = com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (z17 || !zS) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorOnlyAudioModePlugin", "anchor pause live:" + z17 + ",networkEnable:" + zS + '!', null);
                tw4.u7.b(viewGroup.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egu));
                return;
            }
            qb2.dd ddVarV0 = V0();
            if (kotlin.jvm.internal.o.b(ddVarV0 != null ? Boolean.valueOf(((qb2.e4) ddVarV0).s(z16, false)) : null, Boolean.TRUE)) {
                M0(aj0.b.V2, null);
            } else {
                tw4.u7.b(viewGroup.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egu));
            }
        } else {
            this.f106888x = true;
            qb2.dd ddVarV02 = V0();
            if (kotlin.jvm.internal.o.b(ddVarV02 != null ? Boolean.valueOf(((qb2.e4) ddVarV02).s(z16, false)) : null, Boolean.TRUE)) {
                M0(aj0.b.V2, null);
            } else {
                tw4.u7.b(viewGroup.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egu));
            }
        }
        if (z16) {
            z1();
        } else {
            R0().showProgressWithBlurBg(((zd2.v0) P0(zd2.v0.class)).f444185n);
        }
        xb0 xb0Var = (xb0) W0(xb0.class);
        if (xb0Var != null) {
            xb0Var.s1();
        }
        x1(z16);
    }

    public final void v1() {
        if (!((zd2.v0) P0(zd2.v0.class)).d5() || A == 0) {
            return;
        }
        long jC = nt0.kc.c() - A;
        B += jC;
        A = 0L;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorOnlyAudioModePlugin", "in room add Time, inRoom: " + jC + " total: " + B, null);
    }

    public final void w1(String str) throws IOException {
        if (wk5.i0.w(str, "http", false)) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            gj0.c cVarA = p1Var.e().a(new oe2.s0(str));
            bh0 bh0Var = new bh0(this);
            cVarA.getClass();
            cVarA.f247285d = bh0Var;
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
        this.f106881q.setImageDrawable(new BitmapDrawable(viewGroup.getContext().getResources(), bitmapL));
        ((zd2.v0) P0(zd2.v0.class)).A4 = bitmapL;
        super.K0(0);
    }

    public final void x1(boolean z16) {
        FinderLiveAudioWaveRootView finderLiveAudioWaveRootView = this.f106883s;
        if (z16) {
            finderLiveAudioWaveRootView.leftWave.setWaveStart(true, false);
            finderLiveAudioWaveRootView.rightWave.setWaveStart(true, true);
        } else {
            finderLiveAudioWaveRootView.leftWave.setWaveStart(false, false);
            finderLiveAudioWaveRootView.rightWave.setWaveStart(false, true);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        com.tencent.mm.modelbase.s1 s1Var;
        com.tencent.mm.network.s sVar;
        super.y0();
        this.f106886v = 0;
        this.f106887w = 0L;
        this.f106884t = false;
        TextView titleTxt = this.f106883s.getTitleTxt();
        ViewGroup viewGroup = this.f3734d;
        titleTxt.setText(viewGroup.getContext().getResources().getString(R.string.e2c));
        TextView textView = this.f106882r;
        com.tencent.mm.ui.sj.a(textView);
        viewGroup.setOnClickListener(new ch0(this));
        t1();
        textView.setOnClickListener(new dh0(this));
        rg0.y yVarN = rg0.j1.n();
        if (yVarN == null || (s1Var = yVarN.f345592b) == null || (sVar = s1Var.f66669d) == null) {
            return;
        }
        sVar.addMMNetCommonCallback(ii0.i.f270161d);
    }

    public final void y1() {
        if (!((zd2.v0) P0(zd2.v0.class)).F4 || ((zd2.v0) P0(zd2.v0.class)).d5()) {
            return;
        }
        ((zd2.v0) P0(zd2.v0.class)).F4 = false;
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(this.f3734d.getContext());
        w2Var.f(R.layout.awi);
        View view = w2Var.f125216f;
        TextView textView = (TextView) view.findViewById(R.id.i4m);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        view.findViewById(R.id.bz2).setOnClickListener(new eh0(w2Var));
        TextView textView2 = (TextView) view.findViewById(R.id.i4l);
        kotlin.jvm.internal.o.d(textView2);
        com.tencent.mm.ui.sj.a(textView2);
        textView2.setOnClickListener(new fh0(this, w2Var));
        TextView textView3 = (TextView) view.findViewById(R.id.i4n);
        kotlin.jvm.internal.o.d(textView3);
        com.tencent.mm.ui.sj.a(textView3);
        textView3.setOnClickListener(new gh0(this, w2Var));
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.R1;
        lf0.g gVar = new lf0.g();
        gVar.h("type", "3");
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        yc2.p0.Ma(p0Var, q3Var, wk5.i0.r(string, ",", ";", false), 0L, null, null, null, null, null, 252, null);
        w2Var.i();
    }

    public final void z1() {
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObjectDesc objectDesc2;
        ji1 liveDesc;
        FinderObject finderObject2 = ((zd2.v0) P0(zd2.v0.class)).f444180m;
        String string = (finderObject2 == null || (objectDesc2 = finderObject2.getObjectDesc()) == null || (liveDesc = objectDesc2.getLiveDesc()) == null) ? null : liveDesc.getString(0);
        if ((string == null || string.length() == 0) && ((finderObject = ((zd2.v0) P0(zd2.v0.class)).f444180m) == null || (objectDesc = finderObject.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null || (string = finderMedia.getUrl()) == null)) {
            string = "";
        }
        String str = string;
        String str2 = U0().f422690d.f64545m;
        kotlin.jvm.internal.o.d(str2);
        String str3 = str2.length() > 0 ? str2 : null;
        if (str3 == null) {
            str3 = ((zd2.v0) P0(zd2.v0.class)).f444185n;
        }
        b32.s1 s1VarB = ((zd2.v0) P0(zd2.v0.class)).O4 ? b32.h.f11556a.b(((zd2.v0) P0(zd2.v0.class)).f444185n) : b32.h.f11556a.b(str3);
        ah0.v.V(new zg0(((zd2.v0) P0(zd2.v0.class)).k4(), this, str, s1VarB != null ? s1VarB.I0() : "", ""));
        x1(true);
    }
}
