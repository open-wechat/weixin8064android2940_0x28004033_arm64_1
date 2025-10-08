package com.tencent.mm.plugin.mv.ui.shake;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.autogen.mmdata.rpt.ShakeActionReport2Struct;
import com.tencent.mm.plugin.mv.ui.WeCheckBox;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import da3.b1;
import da3.e1;
import da3.h1;
import da3.r1;
import f74.a5;
import f74.j4;
import f74.k8;
import gf5.d10;
import gf5.fz;
import gf5.kb0;
import gf5.vc0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import pa0.k3;
import rd5.t0;
import vj.i9;
import vj.u8;
import vj.w8;
import x50.g0;
import y50.h0;
import y50.l0;
import y50.m0;

@tw4.a(32)
/* loaded from: classes9.dex */
public class MusicMainUINew extends MMActivity {
    public static final /* synthetic */ int I = 0;
    public final i9 A;
    public de5.c B;
    public final HashMap C;
    public final a5 D;
    public boolean E;
    public final p F;
    public WeCheckBox G;
    public final IListener H;

    /* renamed from: e */
    public d74.c f142086e;

    /* renamed from: f */
    public CdnImageView f142087f;

    /* renamed from: g */
    public a0 f142088g;

    /* renamed from: h */
    public Float f142089h;

    /* renamed from: m */
    public String f142091m;

    /* renamed from: n */
    public iv0.r f142092n;

    /* renamed from: o */
    public kb0 f142093o;

    /* renamed from: p */
    public FrameLayout f142094p;

    /* renamed from: r */
    public List f142096r;

    /* renamed from: v */
    public boolean f142100v;

    /* renamed from: w */
    public boolean f142101w;

    /* renamed from: y */
    public int f142103y;

    /* renamed from: z */
    public final l0 f142104z;

    /* renamed from: i */
    public boolean f142090i = false;

    /* renamed from: q */
    public final List f142095q = new ArrayList();

    /* renamed from: s */
    public boolean f142097s = false;

    /* renamed from: t */
    public boolean f142098t = false;

    /* renamed from: u */
    public boolean f142099u = false;

    /* renamed from: x */
    public boolean f142102x = false;

    /* renamed from: com.tencent.mm.plugin.mv.ui.shake.MusicMainUINew$14 */
    public class AnonymousClass14 extends IListener<MusicPlayerEvent> {
        public AnonymousClass14(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1155728636;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WeCheckBox weCheckBox;
            d74.c cVar;
            int i16 = ((MusicPlayerEvent) iEvent).f51857g.f213155a;
            MusicMainUINew musicMainUINew = MusicMainUINew.this;
            if (i16 != 0) {
                if (i16 == 1) {
                    d74.c cVar2 = musicMainUINew.f142086e;
                    if (cVar2 != null) {
                        ((MultiMediaEffectVideoLayout) cVar2).c();
                    }
                } else if (i16 != 2) {
                    if (i16 == 3 && (cVar = musicMainUINew.f142086e) != null) {
                        ((MultiMediaEffectVideoLayout) cVar).a();
                    }
                } else if (musicMainUINew.f142098t && (weCheckBox = musicMainUINew.G) != null) {
                    weCheckBox.setChecked(false);
                    musicMainUINew.G = null;
                }
            } else if (!musicMainUINew.f142098t && musicMainUINew.f142089h.floatValue() != -1.0f && !musicMainUINew.f142090i) {
                musicMainUINew.f142090i = true;
                k8 k8Var = (k8) musicMainUINew.A;
                int iFa = k8Var.fa();
                int iIntValue = musicMainUINew.f142089h.intValue();
                m2.j("MusicMainUINew", "seekToMusicWhenPlay with seekPostion %d, duration %s", Integer.valueOf(iIntValue), Integer.valueOf(iFa));
                if (iIntValue > 0 && iIntValue < iFa - 3000) {
                    k8Var.Qb(iIntValue);
                }
            }
            return false;
        }
    }

    public MusicMainUINew() {
        ((g0) ((m0) n0.c(m0.class))).getClass();
        this.f142104z = new r1();
        this.A = (i9) n0.c(i9.class);
        this.C = new HashMap();
        this.D = new o(this);
        this.E = false;
        this.F = new p();
        this.G = null;
        this.H = new IListener<MusicPlayerEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.mv.ui.shake.MusicMainUINew.14
            public AnonymousClass14(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WeCheckBox weCheckBox;
                d74.c cVar;
                int i16 = ((MusicPlayerEvent) iEvent).f51857g.f213155a;
                MusicMainUINew musicMainUINew = MusicMainUINew.this;
                if (i16 != 0) {
                    if (i16 == 1) {
                        d74.c cVar2 = musicMainUINew.f142086e;
                        if (cVar2 != null) {
                            ((MultiMediaEffectVideoLayout) cVar2).c();
                        }
                    } else if (i16 != 2) {
                        if (i16 == 3 && (cVar = musicMainUINew.f142086e) != null) {
                            ((MultiMediaEffectVideoLayout) cVar).a();
                        }
                    } else if (musicMainUINew.f142098t && (weCheckBox = musicMainUINew.G) != null) {
                        weCheckBox.setChecked(false);
                        musicMainUINew.G = null;
                    }
                } else if (!musicMainUINew.f142098t && musicMainUINew.f142089h.floatValue() != -1.0f && !musicMainUINew.f142090i) {
                    musicMainUINew.f142090i = true;
                    k8 k8Var = (k8) musicMainUINew.A;
                    int iFa = k8Var.fa();
                    int iIntValue = musicMainUINew.f142089h.intValue();
                    m2.j("MusicMainUINew", "seekToMusicWhenPlay with seekPostion %d, duration %s", Integer.valueOf(iIntValue), Integer.valueOf(iFa));
                    if (iIntValue > 0 && iIntValue < iFa - 3000) {
                        k8Var.Qb(iIntValue);
                    }
                }
                return false;
            }
        };
    }

    public final void K6(String str, ViewGroup viewGroup, int i16) {
        a0 a0Var = new a0(getContext(), viewGroup, (int) (is4.a.k(getContext()) * 0.7d * 0.4d), i16);
        this.f142088g = a0Var;
        m2.j("MicroMsg.Mv.MusicMvLyric", "onCreate", null);
        if (a0Var.f142110d == 0) {
            a0Var.b().setLayoutManager(new MusicShakeLyricLayoutManager(a0Var.f142107a, 0, false, 6, null));
        } else {
            a0Var.b().setLayoutManager(new MusicBlackLyricLayoutManager(a0Var.f142107a, 0, false, 6, null));
            a0Var.b().getRecycledViewPool().e(0, 0);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) a0Var.b().getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = a0Var.f142109c;
        }
        bv4.m mVarC = n0.c(w8.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        z listener = a0Var.f142116j;
        kotlin.jvm.internal.o.g(listener, "listener");
        ((k3) ((w8) mVarC)).f326007e.add(listener);
        a0 a0Var2 = this.f142088g;
        a0Var2.getClass();
        if (str != null) {
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str != null) {
                ArrayList arrayList = a0Var2.f142112f;
                arrayList.clear();
                h1 h1VarF = h1.f(str, "", "", true, "", false, false);
                if (h1VarF.e() <= 1) {
                    h1VarF = null;
                }
                a0Var2.f142113g = h1VarF;
                if (h1VarF != null) {
                    int iE = h1VarF.e();
                    for (int i17 = 0; i17 < iE; i17++) {
                        String str2 = h1VarF.d(i17).f209457b;
                        if (str2 == null) {
                            str2 = "";
                        }
                        arrayList.add(str2);
                    }
                }
                if (((t) a0Var2.b().getAdapter()) == null) {
                    RecyclerView recyclerViewB = a0Var2.b();
                    t tVar = new t(a0Var2.f142115i, a0Var2.f142110d);
                    ArrayList arrayList2 = tVar.f142149f;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    tVar.notifyDataSetChanged();
                    recyclerViewB.setAdapter(tVar);
                }
                m2.j("MicroMsg.Mv.MusicMvLyric", "setSongInfo, lyric.length:" + str.length() + ", lyricLine.size:" + arrayList.size() + ", lyricRv-Visisble:" + a0Var2.b().getVisibility() + ", lyricRv.alpha:" + a0Var2.b().getAlpha(), null);
            }
        }
    }

    public final void L6(iv0.r rVar, boolean z16) {
        ((j4) ((u8) n0.c(u8.class))).fa(z16);
        ((j4) ((u8) n0.c(u8.class))).ga(z16);
        i9 i9Var = (i9) n0.c(i9.class);
        kb0 kb0Var = new kb0();
        fz fzVar = new fz();
        String str = rVar.f272608e;
        if (str != null) {
            kb0Var.g(str);
        }
        fzVar.A(1);
        String str2 = rVar.f272611h;
        if (str2 != null) {
            fzVar.r(str2);
        }
        String str3 = rVar.f272610g;
        if (str3 != null) {
            fzVar.z(str3);
        }
        String str4 = rVar.f272613m;
        if (str4 != null) {
            fzVar.s(str4);
        }
        fzVar.w(true);
        d10 d10Var = new d10();
        String str5 = rVar.f272610g;
        if (str5 != null) {
            d10Var.D(str5);
        }
        String str6 = rVar.f272611h;
        if (str6 != null) {
            d10Var.C(str6);
        }
        String str7 = rVar.f272616p;
        if (str7 != null) {
            d10Var.B(str7);
        }
        String str8 = rVar.f272614n;
        if (str8 != null) {
            d10Var.z(str8);
        }
        String str9 = rVar.f272620t;
        if (str9 != null) {
            d10Var.y(str9);
        }
        String str10 = rVar.f272613m;
        if (str10 != null) {
            d10Var.t(str10);
        }
        String str11 = rVar.f272612i;
        if (str11 != null) {
            d10Var.s(str11);
        }
        String str12 = rVar.f272617q;
        if (str12 != null) {
            d10Var.x(str12);
        }
        fzVar.y(d10Var);
        kb0Var.j(fzVar);
        x74.e eVar = new x74.e();
        vc0 vc0Var = vc0.TingScene_UnDefined;
        eVar.f421297c = 2004;
        eVar.f421298d = false;
        ((k8) i9Var).ob(kb0Var.b(), kb0Var, eVar);
        this.f142093o = kb0Var;
        this.f142092n = rVar;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.i, R.anim.j);
        ((k3) ((w8) n0.c(w8.class))).da(this.D);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c4k;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.E && !this.f142098t) {
            setResult(-1);
        }
        this.H.dead();
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        TextView textView;
        TextView textView2;
        a0 a0Var;
        requestWindowFeature(1);
        super.onCreate(bundle);
        ViewGroup viewGroup = null;
        m2.j("MusicMainUINew", "onCreate", null);
        this.H.alive();
        overridePendingTransition(R.anim.i, R.anim.j);
        getWindow().setFlags(67109888, 67109888);
        hideTitleView();
        this.f142089h = Float.valueOf(getIntent().getFloatExtra("key_offset", -1.0f));
        this.f142092n = (iv0.r) getIntent().getSerializableExtra("key_music_wrapper");
        this.f142100v = getIntent().getIntExtra("key_pure", 0) == 1;
        this.f142097s = getIntent().getBooleanExtra("key_copyright", false);
        this.f142101w = getIntent().getIntExtra("key_byuser", 0) == 1;
        this.f142099u = getIntent().getBooleanExtra("key_history", false);
        this.f142096r = (List) getIntent().getSerializableExtra("key_recommend_list");
        this.f142103y = getIntent().getIntExtra("key_duration", 0);
        this.f142102x = getIntent().getBooleanExtra("key_hasPre", false);
        if (this.f142092n == null) {
            finish();
        }
        iv0.r rVar = this.f142092n;
        this.f142091m = rVar != null ? rVar.f272617q : "";
        this.F.f142143b = rVar;
        String stringExtra = getIntent().getStringExtra("report_sessionid");
        String stringExtra2 = getIntent().getStringExtra("shake_sessionid");
        int intExtra = getIntent().getIntExtra("key_copyright_report", 0);
        d0 d0Var = d0.f142125a;
        iv0.r rVar2 = this.f142092n;
        Integer numValueOf = Integer.valueOf(intExtra);
        Boolean boolValueOf = Boolean.valueOf(this.f142099u);
        ShakeActionReport2Struct shakeActionReport2Struct = d0.f142126b;
        shakeActionReport2Struct.f57396j = shakeActionReport2Struct.b("SessionID", stringExtra, true);
        shakeActionReport2Struct.f57397k = shakeActionReport2Struct.b("SharkSessionID", stringExtra2, true);
        shakeActionReport2Struct.f57398l = shakeActionReport2Struct.b("ToSongName", rVar2 != null ? rVar2.f272610g : null, true);
        shakeActionReport2Struct.f57399m = shakeActionReport2Struct.b("ToSongSinger", rVar2 != null ? rVar2.f272611h : null, true);
        shakeActionReport2Struct.f57401o = shakeActionReport2Struct.b("ToSongDataurl", rVar2 != null ? rVar2.Q : null, true);
        shakeActionReport2Struct.f57400n = shakeActionReport2Struct.b("ToSongWeburl", rVar2 != null ? rVar2.Q : null, true);
        shakeActionReport2Struct.f57404r = numValueOf != null ? numValueOf.intValue() : 0L;
        shakeActionReport2Struct.f57405s = kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE) ? 1L : 2L;
        shakeActionReport2Struct.f57393g = shakeActionReport2Struct.b("ToSongOrTv", rVar2 != null ? rVar2.f272608e : null, true);
        shakeActionReport2Struct.f57395i = 2;
        d0Var.a(250);
        ((k3) ((w8) n0.c(w8.class))).aa(this.D);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.j8h);
        this.f142094p = frameLayout;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
        layoutParams.height = (int) (is4.a.k(getContext()) * 0.7d);
        layoutParams.width = (int) (is4.a.k(getContext()) * 0.42d);
        this.f142094p.setLayoutParams(layoutParams);
        this.f142094p.setClipToOutline(true);
        this.f142094p.setOutlineProvider(new b0(is4.a.b(getContext(), 25)));
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ko_);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        layoutParams2.width = (int) (is4.a.k(getContext()) * 0.42d);
        linearLayout.setLayoutParams(layoutParams2);
        findViewById(R.id.bys).setOnClickListener(new f(this));
        CdnImageView cdnImageView = (CdnImageView) findViewById(R.id.aam);
        cdnImageView.setVisibility(0);
        cdnImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ((r1) this.f142104z).b(this.f142092n, cdnImageView, getContext(), true, true);
        if (this.f142097s) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.c5g, (ViewGroup) null);
            RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.oxq);
            d74.c cVar = (d74.c) viewInflate.findViewById(R.id.ozb);
            this.f142086e = cVar;
            cVar.setMute(true);
            CdnImageView cdnImageView2 = (CdnImageView) viewInflate.findViewById(R.id.gym);
            cdnImageView2.setVisibility(0);
            cdnImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
            ((r1) this.f142104z).b(this.f142092n, cdnImageView2, getContext(), true, false);
            cdnImageView2.setClipToOutline(true);
            cdnImageView2.setOutlineProvider(new b0(is4.a.b(getContext(), 5)));
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.gz_);
            iv0.r rVar3 = this.f142092n;
            textView3.setText(rVar3 != null ? rVar3.f272610g : "");
            TextView textView4 = (TextView) viewInflate.findViewById(R.id.gza);
            iv0.r rVar4 = this.f142092n;
            textView4.setText(rVar4 != null ? rVar4.f272611h : "");
            CdnImageView cdnImageView3 = (CdnImageView) viewInflate.findViewById(R.id.ckj);
            this.f142087f = cdnImageView3;
            cdnImageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
            int iK = (int) (is4.a.k(getContext()) * 0.42d);
            ((g0) ((m0) n0.c(m0.class))).getClass();
            r1 r1Var = new r1();
            r1Var.f209514c = new i(this, iK, (int) (is4.a.k(getContext()) * 0.7d));
            r1Var.b(this.f142092n, this.f142087f, getContext(), true, false);
            this.f142087f.setVisibility(0);
            K6(this.f142091m, relativeLayout, 0);
            viewInflate.findViewById(R.id.h7j).setOnClickListener(new j(this));
            viewInflate.findViewById(R.id.h6a).setOnClickListener(new k(this));
            viewInflate.findViewById(R.id.gsk).setOnClickListener(new l(this));
            this.f142094p.addView(viewInflate);
            this.f142094p.post(new m(this));
        } else {
            View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.c4c, (ViewGroup) null);
            LinearLayout linearLayout2 = (LinearLayout) viewInflate2.findViewById(R.id.oxq);
            CdnImageView cdnImageView4 = (CdnImageView) viewInflate2.findViewById(R.id.ckj);
            cdnImageView4.setVisibility(0);
            cdnImageView4.setScaleType(ImageView.ScaleType.CENTER_CROP);
            ((r1) this.f142104z).b(this.f142092n, cdnImageView4, getContext(), true, false);
            String str = this.f142091m;
            if (str == null) {
                TextView textView5 = (TextView) viewInflate2.findViewById(R.id.nen);
                textView5.setVisibility(0);
                if (this.f142100v) {
                    textView5.setText("\u7eaf\u97f3\u4e50\u65e0\u6b4c\u8bcd");
                } else {
                    textView5.setText("\u6682\u65e0\u6b4c\u8bcd");
                }
            } else {
                K6(str, linearLayout2, 1);
            }
            if (!this.f142099u && (a0Var = this.f142088g) != null) {
                ah0.v.V(new x(a0Var, this.f142089h.intValue()));
            }
            if (!this.f142101w && !this.f142099u) {
                this.B = ((t0) t0.f344539d).d(new n(this), 0L, 100L);
            }
            this.f142094p.addView(viewInflate2);
            int i16 = R.id.ndn;
            TextView textView6 = (TextView) viewInflate2.findViewById(R.id.ndn);
            oj.p0(textView6.getPaint());
            oj.p0(((TextView) viewInflate2.findViewById(R.id.c7a)).getPaint());
            int i17 = R.id.myd;
            TextView textView7 = (TextView) viewInflate2.findViewById(R.id.myd);
            iv0.r rVar5 = this.f142092n;
            if (rVar5 != null) {
                textView6.setText(rVar5.f272610g);
                textView7.setText(this.f142092n.f272611h);
            }
            List list = this.f142096r;
            if (list != null && list.size() > 0) {
                LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.lny);
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) linearLayout3.getLayoutParams();
                layoutParams3.width = (int) (is4.a.k(getContext()) * 0.42d);
                linearLayout3.setLayoutParams(layoutParams3);
                linearLayout3.setVisibility(0);
                int i18 = 0;
                for (iv0.r rVar6 : this.f142096r) {
                    i18++;
                    View viewInflate3 = LayoutInflater.from(getContext()).inflate(R.layout.c5e, viewGroup);
                    CdnImageView cdnImageView5 = (CdnImageView) viewInflate3.findViewById(R.id.cl4);
                    ImageView imageView = (ImageView) viewInflate3.findViewById(R.id.dfa);
                    TextView textView8 = (TextView) viewInflate3.findViewById(i16);
                    TextView textView9 = (TextView) viewInflate3.findViewById(i17);
                    WeCheckBox weCheckBox = (WeCheckBox) viewInflate3.findViewById(R.id.kwj);
                    this.C.put(rVar6.f272608e, weCheckBox);
                    if (rVar6.f272613m.isEmpty()) {
                        imageView.setVisibility(0);
                        imageView.setClipToOutline(true);
                        imageView.setOutlineProvider(new b0(is4.a.b(getContext(), 5)));
                        textView = textView9;
                        textView2 = textView8;
                    } else {
                        cdnImageView5.setVisibility(0);
                        textView = textView9;
                        textView2 = textView8;
                        ((r1) this.f142104z).b(rVar6, cdnImageView5, getContext(), true, false);
                        cdnImageView5.setClipToOutline(true);
                        cdnImageView5.setOutlineProvider(new b0(is4.a.b(getContext(), 5)));
                    }
                    textView2.setText(rVar6.f272610g);
                    textView.setText(rVar6.f272611h);
                    viewInflate3.setOnClickListener(new b(this, rVar6, i18));
                    weCheckBox.setOnCheckedChangeListener(new c(this, rVar6));
                    linearLayout3.addView(viewInflate3);
                    i16 = R.id.ndn;
                    viewGroup = null;
                    i17 = R.id.myd;
                }
            }
        }
        ((x50.c0) ((h0) n0.c(h0.class))).getClass();
        b1 b1Var = b1.f209429a;
        e1 e1Var = b1.f209430b;
        e1Var.f209447v = true;
        e1Var.f209449x = true;
        if (this.f142099u) {
            p pVar = this.F;
            getContext();
            pVar.getClass();
        }
        this.f142093o = ((k8) ((i9) n0.c(i9.class))).Hb();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        setBounceEnabled(false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        iv0.r rVar;
        super.onDestroy();
        m2.j("MusicMainUINew", "onDestroy gotoPlayer: %s, recommend: %s, pre: %s", Boolean.valueOf(this.E), Boolean.valueOf(this.f142098t), Boolean.valueOf(this.f142102x));
        this.F.getClass();
        d74.c cVar = this.f142086e;
        if (cVar != null) {
            ((MultiMediaEffectVideoLayout) cVar).b();
        }
        if (!this.E && !this.f142102x && (rVar = this.f142092n) != null) {
            String str = rVar.f272608e;
            k8 k8Var = (k8) this.A;
            if (k8Var.hb(str)) {
                if (!this.f142098t) {
                    k8Var.lb();
                }
                ((j4) ((u8) n0.c(u8.class))).fa(true);
                ((j4) ((u8) n0.c(u8.class))).ga(true);
            }
        }
        a0 a0Var = this.f142088g;
        if (a0Var != null) {
            m2.j("MicroMsg.Mv.MusicMvLyric", "onDestroy", null);
            a0Var.f142112f.clear();
            a0Var.f142113g = null;
            bv4.m mVarC = n0.c(w8.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            z listener = a0Var.f142116j;
            kotlin.jvm.internal.o.g(listener, "listener");
            ((k3) ((w8) mVarC)).f326007e.remove(listener);
        }
        this.H.dead();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        a0 a0Var = this.f142088g;
        if (a0Var != null) {
            m2.j("MicroMsg.Mv.MusicMvLyric", "onPause", null);
            bv4.m mVarC = n0.c(w8.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            z listener = a0Var.f142116j;
            kotlin.jvm.internal.o.g(listener, "listener");
            ((k3) ((w8) mVarC)).f326007e.remove(listener);
        }
        m2.j("MusicMainUINew", "onPause", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        a0 a0Var;
        super.onResume();
        if (!this.f142098t) {
            ((j4) ((u8) n0.c(u8.class))).fa(false);
            ((j4) ((u8) n0.c(u8.class))).ga(false);
        }
        if (!this.f142097s && (a0Var = this.f142088g) != null) {
            m2.j("MicroMsg.Mv.MusicMvLyric", "onPause", null);
            bv4.m mVarC = n0.c(w8.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            z listener = a0Var.f142116j;
            kotlin.jvm.internal.o.g(listener, "listener");
            ((k3) ((w8) mVarC)).f326007e.remove(listener);
        }
        m2.j("MusicMainUINew", "onResume", null);
    }
}
