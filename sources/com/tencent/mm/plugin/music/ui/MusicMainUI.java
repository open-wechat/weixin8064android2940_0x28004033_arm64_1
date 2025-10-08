package com.tencent.mm.plugin.music.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.app.o7;
import com.tencent.mm.app.p7;
import com.tencent.mm.autogen.events.FetchAppBrandInfoForMusicEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.autogen.mmdata.rpt.ShakeActionReport2Struct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMusicObject;
import com.tencent.mm.plugin.appbrand.widget.music.MusicSeekBar;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z5;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;
import da3.j2;
import da3.r1;
import dl.la;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.Future;
import rd5.t0;
import rg0.j1;
import tw4.e1;
import vr.v1;
import xp4.h1;

@tw4.a(32)
/* loaded from: classes9.dex */
public class MusicMainUI extends MMActivity implements ViewPager.OnPageChangeListener, u0 {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f141884J = 0;
    public long B;

    /* renamed from: e, reason: collision with root package name */
    public CheckBox f141885e;

    /* renamed from: f, reason: collision with root package name */
    public ImageButton f141886f;

    /* renamed from: g, reason: collision with root package name */
    public ImageButton f141887g;

    /* renamed from: h, reason: collision with root package name */
    public MusicSeekBar f141888h;

    /* renamed from: i, reason: collision with root package name */
    public MusicViewPager f141889i;

    /* renamed from: m, reason: collision with root package name */
    public wp4.d f141890m;

    /* renamed from: n, reason: collision with root package name */
    public w f141891n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayout f141892o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f141893p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f141894q;

    /* renamed from: r, reason: collision with root package name */
    public int f141895r;

    /* renamed from: s, reason: collision with root package name */
    public int f141896s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f141897t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f141898u;

    /* renamed from: v, reason: collision with root package name */
    public long f141899v = 0;

    /* renamed from: w, reason: collision with root package name */
    public long f141900w = 0;

    /* renamed from: x, reason: collision with root package name */
    public boolean f141901x = false;

    /* renamed from: y, reason: collision with root package name */
    public String f141902y = "";

    /* renamed from: z, reason: collision with root package name */
    public final String f141903z = "";
    public boolean A = false;
    public int C = 0;
    public final IListener D = new AnonymousClass4(com.tencent.mm.app.b0.f50648d);
    public Future E = null;
    public final q3 F = new q3(Looper.getMainLooper());
    public int G = -1;
    public final com.tencent.mm.plugin.music.player.base.k H = new m0(this);
    public final q3 I = new x(this, Looper.getMainLooper());

    /* renamed from: com.tencent.mm.plugin.music.ui.MusicMainUI$4, reason: invalid class name */
    public class AnonymousClass4 extends IListener<MusicPlayerEvent> {
        public AnonymousClass4(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1155728636;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            MusicPlayerEvent musicPlayerEvent = (MusicPlayerEvent) iEvent;
            int i16 = musicPlayerEvent.f51857g.f213155a;
            if (i16 != 13) {
                if (i16 != 14) {
                    MusicMainUI musicMainUI = MusicMainUI.this;
                    switch (i16) {
                        case 0:
                        case 1:
                            musicMainUI.f141885e.setChecked(false);
                            x3.h(new c0(this, musicPlayerEvent));
                            break;
                        case 2:
                        case 3:
                        case 4:
                            musicMainUI.f141885e.setChecked(true);
                            break;
                        case 5:
                            z5.b(musicMainUI.getContext(), R.string.j2u);
                            x3.h(new e0(this));
                            break;
                        case 6:
                            x3.h(new f0(this, musicPlayerEvent));
                            break;
                        case 7:
                            if (((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).f21337c != 2) {
                                musicMainUI.f141885e.setChecked(true);
                                break;
                            } else {
                                x3.h(new d0(this));
                                break;
                            }
                        case 8:
                            musicMainUI.f141888h.a(false);
                            break;
                    }
                } else if (((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).f21337c == 2) {
                    x3.h(new h0(this));
                }
            } else if (((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).f21337c == 2) {
                x3.h(new g0(this));
            }
            return false;
        }
    }

    public final void K6(int i16, iv0.r rVar, boolean z16) {
        ShakeActionReport2Struct shakeActionReport2Struct = new ShakeActionReport2Struct();
        shakeActionReport2Struct.f57390d = i16;
        shakeActionReport2Struct.f57391e = System.currentTimeMillis();
        shakeActionReport2Struct.f57396j = shakeActionReport2Struct.b("SessionID", getIntent().getStringExtra("session_id"), true);
        int i17 = j2.f209474a;
        shakeActionReport2Struct.f57404r = !x8.K0(rVar.f272615o) || !x8.K0(rVar.f272616p) || !x8.K0(rVar.f272614n) ? 1L : 3L;
        shakeActionReport2Struct.f57401o = shakeActionReport2Struct.b("ToSongDataurl", rVar.f272614n, true);
        shakeActionReport2Struct.f57398l = shakeActionReport2Struct.b("ToSongName", rVar.f272610g, true);
        shakeActionReport2Struct.f57393g = shakeActionReport2Struct.b("ToSongOrTv", rVar.f272608e, true);
        shakeActionReport2Struct.f57399m = shakeActionReport2Struct.b("ToSongSinger", rVar.f272611h, true);
        shakeActionReport2Struct.f57400n = shakeActionReport2Struct.b("ToSongWeburl", rVar.f272616p, true);
        shakeActionReport2Struct.f57402p = z16 ? 1L : 2L;
        shakeActionReport2Struct.k();
    }

    public final void L6(View view) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin + oj.p(getContext()), layoutParams.rightMargin, layoutParams.bottomMargin);
        view.setLayoutParams(layoutParams);
    }

    public void M6(ia3.a aVar) {
        ImageButton imageButton;
        ia3.a aVarZ = ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).z();
        if (aVarZ == null) {
            return;
        }
        if (!(aVar == null ? false : aVarZ.field_musicId.equals(aVar.field_musicId)) || (imageButton = this.f141887g) == null || this.f141886f == null || this.f141885e == null || imageButton.getBackground() == null || this.f141886f.getBackground() == null || this.f141885e.getBackground() == null || this.f141888h == null) {
            return;
        }
        if (!aVar.y0()) {
            this.f141887g.getBackground().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
            this.f141886f.getBackground().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
            this.f141885e.getBackground().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
            this.f141888h.setColor(-1);
            this.f141893p.setTextColor(-1);
            this.f141894q.getDrawable().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
            return;
        }
        int i16 = aVar.field_songLyricColor;
        this.f141887g.getBackground().setColorFilter(i16, PorterDuff.Mode.MULTIPLY);
        this.f141886f.getBackground().setColorFilter(i16, PorterDuff.Mode.MULTIPLY);
        this.f141885e.getBackground().setColorFilter(i16, PorterDuff.Mode.MULTIPLY);
        this.f141888h.setColor(i16);
        this.f141893p.setTextColor(i16);
        this.f141894q.getDrawable().setColorFilter(i16, PorterDuff.Mode.MULTIPLY);
    }

    public final void N6() {
        w wVar = this.f141891n;
        wVar.f142033i = 200000;
        wVar.notifyDataSetChanged();
        if (((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).y()) {
            this.f141889i.setCanSlide(true);
        } else {
            this.f141889i.setCanSlide(false);
        }
    }

    public final void O6(ia3.a aVar) {
        if (!j2.h(aVar) || this.f141898u) {
            this.f141885e.setVisibility(4);
            this.f141887g.setVisibility(4);
        } else {
            this.f141885e.setVisibility(0);
            this.f141887g.setVisibility(0);
        }
    }

    public final void P6() {
        int iA = ca3.t.g().a().a();
        int duration = ca3.t.g().a().getDuration();
        if (iA <= 0 || duration <= 0) {
            return;
        }
        this.f141888h.setProgress(iA);
        this.f141888h.setMaxProgress(duration);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c4j;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws IllegalAccessException, NoSuchMethodException, Resources.NotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapE0;
        if (-1 != i17 || 1 != i16) {
            super.onActivityResult(i16, i17, intent);
            return;
        }
        iv0.r rVarJ = ca3.t.g().j();
        int i18 = j2.f209474a;
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        WXMusicObject wXMusicObject = new WXMusicObject();
        wXMusicObject.musicUrl = rVarJ.f272616p;
        wXMusicObject.musicDataUrl = rVarJ.f272614n;
        String str = rVarJ.f272615o;
        wXMusicObject.musicLowBandUrl = str;
        wXMusicObject.musicLowBandDataUrl = str;
        wXMusicObject.songAlbumUrl = rVarJ.f272624x;
        wXMusicObject.songLyric = rVarJ.f272617q;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXMusicObject;
        wXMediaMessage.title = rVarJ.f272610g;
        wXMediaMessage.description = rVarJ.f272611h;
        String strF = j2.f(rVarJ);
        if (strF == null || !w6.k(strF)) {
            bitmapE0 = null;
        } else {
            int dimension = (int) getResources().getDimension(R.dimen.f36701i3);
            bitmapE0 = com.tencent.mm.sdk.platformtools.x.e0(strF, dimension, dimension, 0.0f);
        }
        if (bitmapE0 != null) {
            wXMediaMessage.thumbData = x8.a(bitmapE0, true);
        } else {
            wXMediaMessage.thumbData = x8.a(com.tencent.mm.sdk.platformtools.x.X(R.drawable.f38148c15), true);
        }
        String strD = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ia(j2.d(rVarJ)) ? j2.d(rVarJ) : "";
        p7 p7Var = ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d;
        if (p7Var != null) {
            String strE = j2.e(rVarJ);
            String string = getResources().getString(R.string.f46465wn);
            String str2 = wXMediaMessage.title;
            StringBuffer stringBuffer = new StringBuffer(string);
            stringBuffer.append(str2);
            String string2 = stringBuffer.toString();
            h1 h1Var = new h1(this);
            h1Var.l(stringExtra);
            h1Var.i(string2);
            h1Var.j(R.string.f46914bb3);
            h1Var.g(Boolean.TRUE);
            h1Var.a(new o7(p7Var, wXMediaMessage, strD, strE, stringExtra, this));
            h1Var.k();
            m2.j("MicroMsg.Music.MusicUtil", "succeed to share to friend:%s", stringExtra);
        }
    }

    public void onClickBack(View view) {
        m2.j("MicroMsg.Music.MusicMainUI", "onClickBack finish", null);
        finish();
    }

    public void onClickSend(View view) {
        iv0.r rVarJ = ca3.t.g().j();
        m2.j("MicroMsg.Music.MusicMainUI", "MusicType:%d, SongWebUrl ", Integer.valueOf(rVarJ.f272607d), rVarJ.f272616p);
        if (rVarJ.f272607d != 11) {
            if (TextUtils.isEmpty(rVarJ.f272616p)) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            String[] strArr = {getString(R.string.h4u), getString(R.string.h4v), getString(R.string.b1o), getString(R.string.c_8)};
            arrayList.add(0);
            arrayList.add(2);
            arrayList.add(3);
            arrayList.add(4);
            e1.g(this, "", strArr, "", new l0(this, rVarJ));
            return;
        }
        FetchAppBrandInfoForMusicEvent fetchAppBrandInfoForMusicEvent = new FetchAppBrandInfoForMusicEvent();
        fetchAppBrandInfoForMusicEvent.e();
        la laVar = fetchAppBrandInfoForMusicEvent.f51601g;
        String str = laVar.f213492a;
        String str2 = laVar.f213494c;
        String str3 = laVar.f213493b;
        int i16 = laVar.f213495d;
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        m2.j("MicroMsg.Music.MusicMainUI", "from app brand, appId:%s, brandName:%s, pkgType:%d, appUserName:%s", str, str2, Integer.valueOf(i16), str3);
        String string = getString(R.string.f48084fs1, str2);
        if (TextUtils.isEmpty(rVarJ.f272616p)) {
            new ArrayList().add(1);
            e1.g(this, "", new String[]{string}, "", new k0(this, str, str3, i16));
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        String[] strArr2 = {getString(R.string.h4u), getString(R.string.h4v), getString(R.string.b1o), string};
        arrayList2.add(0);
        arrayList2.add(2);
        arrayList2.add(3);
        arrayList2.add(4);
        e1.g(this, "", strArr2, "", new j0(this, rVarJ, str, str3, i16));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        int iQ;
        super.onCreate(bundle);
        getIntent().getStringExtra("session_id");
        hideTitleView();
        if (!(ca3.t.f21326g != null)) {
            finish();
            m2.e("MicroMsg.Music.MusicMainUI", "MusicPlayerManager is not init!", null);
            return;
        }
        this.f141895r = getIntent().getIntExtra("key_mode", 2);
        this.f141896s = getIntent().getIntExtra("key_scene", 0);
        this.f141898u = getIntent().getBooleanExtra("KGlobalShakeMusic", false);
        this.f141889i = (MusicViewPager) findViewById(R.id.p1t);
        w wVar = new w(this, this.f141896s, this.f141898u);
        this.f141891n = wVar;
        this.f141889i.setAdapter(wVar);
        this.f141889i.setOnPageChangeListener(this);
        this.f141889i.setSystemUiVisibility(4096);
        this.f141886f = (ImageButton) findViewById(R.id.aa8);
        this.f141887g = (ImageButton) findViewById(R.id.mlf);
        if (!this.A && oj.u(getContext(), false)) {
            L6(this.f141886f);
            L6(this.f141887g);
            this.A = true;
        }
        CheckBox checkBox = (CheckBox) findViewById(R.id.jzr);
        this.f141885e = checkBox;
        checkBox.setChecked(!ca3.t.g().a().i());
        this.f141890m = new wp4.d(this);
        this.f141885e.setOnClickListener(new z(this));
        this.D.alive();
        MusicSeekBar musicSeekBar = (MusicSeekBar) findViewById(R.id.jzw);
        this.f141888h = musicSeekBar;
        musicSeekBar.setOnSeekBarChange(new a0(this));
        this.f141892o = (LinearLayout) findViewById(R.id.f42410k00);
        this.f141893p = (TextView) findViewById(R.id.f41545gd4);
        this.f141894q = (ImageView) findViewById(R.id.f41544gd3);
        this.f141892o.setOnClickListener(new b0(this));
        this.f141892o.setVisibility(8);
        if (!this.f141890m.a()) {
            m2.s("MicroMsg.Music.MusicMainUI", "not support shake", null);
        }
        N6();
        int i16 = this.f141896s;
        ia3.a aVarZ = ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).z();
        if (aVarZ != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13041, Integer.valueOf(i16), aVarZ.field_musicId, aVarZ.field_songName, aVarZ.field_songAlbum, Integer.valueOf(aVarZ.field_songId), aVarZ.field_songSinger, aVarZ.field_appId);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(285L, 1L, 1L, false);
        ia3.a aVarZ2 = ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).z();
        if (aVarZ2 == null) {
            String stringExtra = getIntent().getStringExtra("db_music_id");
            if (!TextUtils.isEmpty(stringExtra)) {
                aVarZ2 = ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).A(stringExtra);
            }
        }
        if (aVarZ2 == null) {
            finish();
            return;
        }
        this.f141889i.setCurrentItem(((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).f21338d + 100000);
        if (this.f141896s == 4 && ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).f21337c == 2 && (iQ = j1.u().d().q(83, 0)) < 3) {
            co.a.makeText(this, R.string.fh6, 0).show();
            j1.u().d().w(83, Integer.valueOf(iQ + 1));
        }
        if (this.f141896s == 5) {
            ha3.c.c(0, aVarZ2);
        }
        O6(aVarZ2);
        if (this.f141895r == 1) {
            this.E = ((t0) t0.f344539d).d(new i0(this), 0L, 500L);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        wp4.d dVar = this.f141890m;
        if (dVar != null) {
            dVar.c();
        }
        w wVar = this.f141891n;
        if (wVar != null) {
            wVar.f142039r.removeCallbacksAndMessages(null);
            r1 r1Var = wVar.f142035n;
            r1Var.f209516e.removeCallbacksAndMessages(null);
            ((on0.f) r1Var.f209512a).clear();
        }
        MusicSeekBar musicSeekBar = this.f141888h;
        if (musicSeekBar != null) {
            musicSeekBar.a(false);
        }
        Future future = this.E;
        if (future != null) {
            future.cancel(false);
        }
        this.E = null;
        this.D.dead();
        ca3.t.g().f(this.H);
        if (!ca3.t.g().a().i()) {
            ca3.t.g().a().stopPlay();
        }
        ca3.z zVar = (ca3.z) ((ca3.i) ka3.b.c(ca3.i.class));
        if (((ca3.t) zVar.B()).a().i()) {
            return;
        }
        m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "really exit music", null);
        zVar.f21337c = 1;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        m2.j("MicroMsg.Music.MusicMainUI", "onPageSelected %d", Integer.valueOf(i16));
        if (((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).y()) {
            this.f141889i.setCanSlide(false);
        }
        q3 q3Var = this.F;
        q3Var.removeCallbacksAndMessages(null);
        q3Var.postDelayed(new n0(this, i16), 500L);
        if (this.G == -1) {
            this.G = i16;
        }
        if (this.G != i16) {
            this.G = i16;
            ha3.c.f260255a = true;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(285L, 3L, 1L, false);
            ha3.c.b(1, this.f141896s);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f141900w = System.currentTimeMillis();
        iv0.r rVarJ = ca3.t.g().j();
        ia3.a aVarZ = ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).z();
        if (rVarJ != null && aVarZ != null) {
            int i16 = !TextUtils.isEmpty(aVarZ.field_songLyric) ? 1 : 0;
            if (!TextUtils.isEmpty(rVarJ.f272606J)) {
                this.f141902y = rVarJ.f272606J;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[13];
            objArr[0] = "";
            objArr[1] = "";
            objArr[2] = Long.valueOf(this.f141899v);
            objArr[3] = Long.valueOf(this.f141900w);
            objArr[4] = aVarZ.field_songName;
            objArr[5] = 0;
            objArr[6] = null;
            objArr[7] = Integer.valueOf(i16);
            objArr[8] = Integer.valueOf(this.f141901x ? 1 : 0);
            objArr[9] = Integer.valueOf(rVarJ.f272607d);
            objArr[10] = this.f141902y;
            objArr[11] = this.f141903z;
            objArr[12] = Integer.valueOf(this.f141896s != 9 ? 0 : 1);
            g0Var.c(17629, objArr);
        }
        wp4.d dVar = this.f141890m;
        if (dVar != null) {
            dVar.c();
        }
        ca3.t.g().f(this.H);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() {
        /*
            r5 = this;
            super.onResume()
            long r0 = java.lang.System.currentTimeMillis()
            r5.f141899v = r0
            r0 = 0
            r5.f141901x = r0
            java.lang.Class<ca3.i> r1 = ca3.i.class
            ka3.a r2 = ka3.b.c(r1)
            ca3.i r2 = (ca3.i) r2
            ca3.z r2 = (ca3.z) r2
            ia3.a r2 = r2.z()
            r3 = 1
            if (r2 == 0) goto L2d
            int r2 = r2.field_musicType
            if (r2 == r3) goto L2b
            r4 = 4
            if (r2 == r4) goto L2b
            r4 = 6
            if (r2 == r4) goto L2b
            switch(r2) {
                case 8: goto L2b;
                case 9: goto L2b;
                case 10: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L2d
        L2b:
            r2 = r3
            goto L2e
        L2d:
            r2 = r0
        L2e:
            r4 = 0
            if (r2 == 0) goto L59
            boolean r1 = r5.f141898u
            if (r1 != 0) goto L6b
            wp4.d r1 = r5.f141890m
            if (r1 == 0) goto L50
            boolean r1 = r1.a()
            if (r1 == 0) goto L50
            wp4.d r1 = r5.f141890m
            wp4.c r2 = r1.f394260b
            if (r2 == 0) goto L46
            r0 = r3
        L46:
            if (r0 != 0) goto L50
            com.tencent.mm.plugin.music.ui.o0 r0 = new com.tencent.mm.plugin.music.ui.o0
            r0.<init>(r5, r4)
            r1.b(r0)
        L50:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r0 = android.os.SystemClock.elapsedRealtime()
            r5.B = r0
            goto L6b
        L59:
            java.lang.String r0 = "MicroMsg.Music.MusicMainUI"
            java.lang.String r2 = "no need to shake music"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r4)
            ka3.a r0 = ka3.b.c(r1)
            ca3.i r0 = (ca3.i) r0
            ca3.z r0 = (ca3.z) r0
            r0.f21337c = r3
        L6b:
            ca3.t r0 = ca3.t.g()
            com.tencent.mm.plugin.music.player.base.l r0 = r0.a()
            com.tencent.mm.plugin.music.player.base.k r1 = r5.H
            ja3.b r0 = (ja3.b) r0
            if (r1 != 0) goto L7d
            r0.getClass()
            goto L88
        L7d:
            java.util.LinkedList r0 = r0.f278928j
            boolean r2 = r0.contains(r1)
            if (r2 != 0) goto L88
            r0.add(r1)
        L88:
            r5.P6()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.music.ui.MusicMainUI.onResume():void");
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            getWindow().getDecorView().setSystemUiVisibility(1280);
            setActionbarColor(getContext().getResources().getColor(R.color.a9e));
            hideActionbarLine();
            if (this.A) {
                return;
            }
            ImageButton imageButton = this.f141886f;
            if (imageButton != null) {
                L6(imageButton);
            }
            ImageButton imageButton2 = this.f141887g;
            if (imageButton2 != null) {
                L6(imageButton2);
            }
            this.A = true;
        }
    }
}
