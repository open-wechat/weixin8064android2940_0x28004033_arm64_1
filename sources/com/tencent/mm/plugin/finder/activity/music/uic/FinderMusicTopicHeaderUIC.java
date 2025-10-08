package com.tencent.mm.plugin.finder.activity.music.uic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import b22.q;
import b32.d;
import b32.g1;
import b32.s1;
import bv4.m;
import bv4.n0;
import cl2.k;
import cl2.z;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderMusicFollowPatPostEvent;
import com.tencent.mm.autogen.events.FinderTopicEvent;
import com.tencent.mm.autogen.events.MusicCheckErrorEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.storage.h70;
import com.tencent.mm.plugin.finder.view.ae;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.vfs.w6;
import dl.ik;
import dl.mc;
import dl.nd;
import dl2.t;
import dl2.w;
import f74.k8;
import fk2.p5;
import h22.c;
import i22.a0;
import i22.c0;
import i22.d0;
import i22.e0;
import i22.g;
import i22.i0;
import i22.r;
import i22.s;
import i22.x;
import i22.y;
import j42.f0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import js0.m0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o9.i;
import oe2.o1;
import oe2.p1;
import oe2.p4;
import oe2.z3;
import oh5.h;
import oh5.n;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.b1;
import ph5.c1;
import ph5.g0;
import pp2.f5;
import pp2.la;
import s65.a1;
import sf2.d3;
import up4.a;
import vj.i9;
import wq4.al2;
import wq4.bb2;
import wq4.jb2;
import wq4.mj;
import wq4.q04;
import wq4.sn2;
import wq4.v72;
import wq4.vr2;
import x74.l;
import y64.b;
import y64.v;
import zj0.h0;

/* loaded from: classes2.dex */
public final class FinderMusicTopicHeaderUIC extends q {

    /* renamed from: w */
    public static final g f96050w = new g(null);

    /* renamed from: g */
    public i f96051g;

    /* renamed from: h */
    public boolean f96052h;

    /* renamed from: i */
    public final boolean f96053i;

    /* renamed from: m */
    public long f96054m;

    /* renamed from: n */
    public AppBarLayout f96055n;

    /* renamed from: o */
    public final oh5.g f96056o;

    /* renamed from: p */
    public boolean f96057p;

    /* renamed from: q */
    public final FinderMusicTopicHeaderUIC$musicPlayEventListener$1 f96058q;

    /* renamed from: r */
    public final c0 f96059r;

    /* renamed from: s */
    public final IListener f96060s;

    /* renamed from: t */
    public final FinderMusicTopicHeaderUIC$finderTopicInfoListener$1 f96061t;

    /* renamed from: u */
    public ae f96062u;

    /* renamed from: v */
    public final oh5.g f96063v;

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$onCreate$1", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/FinderMusicFollowPatPostEvent;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC$onCreate$1 */
    public final class AnonymousClass1 extends IListener<FinderMusicFollowPatPostEvent> {
        public AnonymousClass1(AppCompatActivity appCompatActivity) {
            super(appCompatActivity);
            this.__eventId = -698928489;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws JSONException {
            Intent intent;
            FinderMusicFollowPatPostEvent event = (FinderMusicFollowPatPostEvent) iEvent;
            o.g(event, "event");
            mc mcVar = event.f51653g;
            Context activity = mcVar.f213584a;
            FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = FinderMusicTopicHeaderUIC.this;
            if (activity == null) {
                activity = finderMusicTopicHeaderUIC.getActivity();
            }
            Context context = mcVar.f213584a;
            Activity activity2 = context instanceof Activity ? (Activity) context : null;
            long longExtra = 0;
            if (activity2 != null && (intent = activity2.getIntent()) != null) {
                longExtra = intent.getLongExtra("key_source_feed_id", 0L);
            }
            finderMusicTopicHeaderUIC.R3("", activity, longExtra);
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC$musicPlayEventListener$1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC$finderTopicInfoListener$1] */
    public FinderMusicTopicHeaderUIC(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        ((ap.i) n0.c(ap.i.class)).getClass();
        a20 a20Var = a20.f118939a;
        this.f96053i = ((Boolean) ((o32.g) ((n) a20.f119057hd).getValue()).p()).booleanValue();
        this.f96056o = h.a(new i0(this));
        final b0 b0Var = b0.f50648d;
        this.f96058q = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC$musicPlayEventListener$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
                o.g(event, "event");
                ik ikVar = event.f51857g;
                Integer numValueOf = ikVar != null ? Integer.valueOf(ikVar.f213155a) : null;
                boolean z16 = true;
                if ((((((numValueOf != null && numValueOf.intValue() == 2) || (numValueOf != null && numValueOf.intValue() == 3)) || (numValueOf != null && numValueOf.intValue() == 7)) || (numValueOf != null && numValueOf.intValue() == 0)) || (numValueOf != null && numValueOf.intValue() == 1)) || (numValueOf != null && numValueOf.intValue() == 4)) {
                    Integer numValueOf2 = ikVar != null ? Integer.valueOf(ikVar.f213155a) : null;
                    FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = this.f96066d;
                    if (finderMusicTopicHeaderUIC.W3()) {
                        if ((numValueOf2 == null || numValueOf2.intValue() != 0) && (numValueOf2 == null || numValueOf2.intValue() != 1)) {
                            z16 = false;
                        }
                        if (z16) {
                            finderMusicTopicHeaderUIC.Y3();
                        }
                    }
                    finderMusicTopicHeaderUIC.f4();
                }
                return false;
            }
        };
        this.f96059r = new c0(this);
        this.f96060s = new IListener<MusicCheckErrorEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC$musicCheckErrorListener$1
            {
                this.__eventId = -1443570203;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MusicCheckErrorEvent event = (MusicCheckErrorEvent) iEvent;
                o.g(event, "event");
                m2.j("FinderMusicTopicHeaderUIC", "musicCheckErrorListener check error", null);
                if (event.f51856g.f213042a == 0) {
                    m2.e("FinderMusicTopicHeaderUIC", "musicCheckErrorListener, must has error.", null);
                    return false;
                }
                this.f96065d.getClass();
                l lVar = l.f421331a;
                return false;
            }
        };
        this.f96061t = new IListener<FinderTopicEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC$finderTopicInfoListener$1
            {
                this.__eventId = 1705444769;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
                FinderTopicEvent event = (FinderTopicEvent) iEvent;
                o.g(event, "event");
                nd ndVar = event.f51680g;
                if (ndVar != null && ndVar.f213661a == 15) {
                    this.f96064d.T3();
                }
                return true;
            }
        };
        this.f96063v = h.a(new d0(this, activity));
    }

    public static final void J3(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC) {
        String str;
        finderMusicTopicHeaderUIC.getClass();
        m2.j("FinderMusicTopicHeaderUIC", "playFeedVideoBgm", null);
        if (finderMusicTopicHeaderUIC.W3()) {
            finderMusicTopicHeaderUIC.Y3();
            return;
        }
        h70.f119756a.a("", finderMusicTopicHeaderUIC.S3());
        m mVarC = n0.c(ap.i.class);
        o.f(mVarC, "getService(...)");
        if (((Boolean) ((o32.g) ((n) a20.f119192qd).getValue()).p()).booleanValue()) {
            finderMusicTopicHeaderUIC.K3();
            return;
        }
        h22.g gVarN3 = finderMusicTopicHeaderUIC.N3();
        i22.b0 b0Var = new i22.b0(finderMusicTopicHeaderUIC);
        StringBuilder sb6 = new StringBuilder("playFeedVideoBgm isPlaying=");
        b bVar = gVarN3.f258449h;
        sb6.append(bVar != null ? Boolean.valueOf(((v) bVar).s()) : null);
        m2.j("FinderMusicTopicPostHandler", sb6.toString(), null);
        b bVar2 = gVarN3.f258449h;
        if (bVar2 != null) {
            v vVar = (v) bVar2;
            if (vVar.s()) {
                b.h(bVar2, false, false, 3, null);
                return;
            } else {
                vVar.O();
                return;
            }
        }
        FinderItem finderItemD = gVarN3.d();
        if (finderItemD != null) {
            if (!(finderItemD.getMediaType() == 4)) {
                finderItemD = null;
            }
            if (finderItemD != null) {
                q04 q04Var = finderItemD.getMediaList().get(0);
                o.f(q04Var, "get(...)");
                q04 q04Var2 = q04Var;
                long id6 = finderItemD.getId();
                String string = q04Var2.getString(9);
                if (string == null) {
                    string = "";
                }
                String field_fileFormat = "";
                for (d3 d3Var : w.f214876a.d(string)) {
                    if (d3Var.J0()) {
                        String strD0 = d3Var.D0();
                        if (a.b(strD0) && a.f(strD0) > 0) {
                            field_fileFormat = d3Var.field_fileFormat;
                            o.f(field_fileFormat, "field_fileFormat");
                            m2.j("FinderMusicTopicPostHandler", "[playFeedVideoBgm] mediaId:" + string + " fileFormat:" + field_fileFormat + ", already download", null);
                        }
                    }
                }
                if (field_fileFormat.length() == 0) {
                    ArrayList arrayList = new ArrayList();
                    LinkedList list = q04Var2.getList(15);
                    o.f(list, "getSpec(...)");
                    arrayList.addAll(list);
                    if (arrayList.size() > 1) {
                        g0.t(arrayList, new c());
                    }
                    v72 v72Var = (v72) ph5.n0.X(arrayList);
                    String string2 = v72Var != null ? v72Var.getString(0) : null;
                    field_fileFormat = string2 != null ? string2 : "";
                }
                if (field_fileFormat.length() == 0) {
                    f40 f40Var = f40.f119621e;
                    str = "xV10";
                } else {
                    str = field_fileFormat;
                }
                m2.j("FinderMusicTopicPostHandler", "[playFeedVideoBgm] feedId:" + ah0.v.t(id6) + " mediaId:" + string + " fileFormat:" + str, null);
                p4 p4Var = new p4(q04Var2, zi2.l.X.c(str), str, 0, 0, null, false, null, 248, null);
                r64.a aVar = new r64.a(p4Var.m(), p4Var.getPath(), "", 1, 1);
                aVar.f342869e = true;
                aVar.f342871g = z.b(finderItemD.getFeedObject());
                gVarN3.c(aVar);
                return;
            }
        }
        b0Var.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0244  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c4(com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC r24, int r25, java.util.Map r26, java.lang.Long r27, int r28, int r29, java.lang.Object r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 616
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC.c4(com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC, int, java.util.Map, java.lang.Long, int, int, java.lang.Object):void");
    }

    @Override // b22.q
    public void E3() {
        super.E3();
        this.f96055n = (AppBarLayout) findViewById(R.id.a24);
    }

    @Override // b22.q
    public void G3(f fVar) {
        jb2 jb2Var;
        vr2 vr2Var = (vr2) fVar;
        super.G3(vr2Var);
        if (vr2Var == null || (jb2Var = (jb2) vr2Var.getCustom(19)) == null) {
            return;
        }
        N3().f258442a = jb2Var;
        this.f96052h = jb2Var.getInteger(12) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:373:0x04ce  */
    @Override // b22.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I3() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC.I3():void");
    }

    public final void K3() {
        String strB;
        jb2 jb2Var;
        vr2 vr2Var = (vr2) this.f11289d;
        bb2 musicInfo = (vr2Var == null || (jb2Var = (jb2) vr2Var.getCustom(19)) == null) ? null : (bb2) jb2Var.getCustom(3);
        String string = musicInfo != null ? musicInfo.getString(5) : null;
        if (string == null || string.length() == 0) {
            Activity context = getContext();
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = getContext().getString(R.string.np9);
            b4Var.b(R.raw.exclamation_mark_circle_filled);
            b4Var.c();
            return;
        }
        h22.g gVarN3 = N3();
        gVarN3.getClass();
        o.g(musicInfo, "musicInfo");
        j9 j9Var = j9.f96800a;
        String string2 = musicInfo.getString(5);
        StringBuilder sb6 = new StringBuilder("finder_audio_bgm_");
        if (x8.K0("")) {
            if (string2 == null) {
                string2 = "";
            }
            char[] cArr = z2.f182641a;
            strB = z2.b(string2.getBytes());
        } else {
            strB = "";
        }
        sb6.append(strB);
        r64.a aVar = new r64.a(sb6.toString(), j9.f96806g + j9Var.l("bgm", "", musicInfo.getString(5)), musicInfo.getString(5), 0, 0);
        m2.j("FinderMusicTopicPostHandler", "generateMediaInfo for " + aVar.f342885u + ", mediaId:" + aVar.f342883s + ", path:" + aVar.f342884t + ", export path:" + w6.i(aVar.f342884t, false), null);
        gVarN3.c(aVar);
    }

    public final long L3() {
        return f0.b(getActivity());
    }

    public final String M3() {
        jb2 jb2Var;
        bb2 bb2Var;
        vr2 vr2Var = (vr2) this.f11289d;
        String string = (vr2Var == null || (jb2Var = (jb2) vr2Var.getCustom(19)) == null || (bb2Var = (bb2) jb2Var.getCustom(3)) == null) ? null : bb2Var.getString(0);
        return string == null ? "" : string;
    }

    public final h22.g N3() {
        return (h22.g) this.f96063v.getValue();
    }

    public final Map O3() {
        String string;
        jb2 jb2Var;
        bb2 bb2Var;
        String string2;
        jb2 jb2Var2;
        qh5.m mVar = new qh5.m();
        mVar.put("source_feedid", ah0.v.t(L3()));
        AppCompatActivity context = getActivity();
        o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        mVar.put("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
        vr2 vr2Var = (vr2) this.f11289d;
        String str = "";
        if (vr2Var == null || (jb2Var2 = (jb2) vr2Var.getCustom(19)) == null || (string = jb2Var2.getString(15)) == null) {
            string = "";
        }
        mVar.put("audioid", string);
        vr2 vr2Var2 = (vr2) this.f11289d;
        if (vr2Var2 != null && (jb2Var = (jb2) vr2Var2.getCustom(19)) != null && (bb2Var = (bb2) jb2Var.getCustom(3)) != null && (string2 = bb2Var.getString(12)) != null) {
            str = string2;
        }
        mVar.put("songid", str);
        return b1.b(mVar);
    }

    public final oh5.l P3() {
        Intent intent = getActivity().getIntent();
        long longExtra = intent != null ? intent.getLongExtra("key_feed_id", 0L) : 0L;
        AppCompatActivity activity = getActivity();
        o.g(activity, "activity");
        FinderItem finderItemH = k.f24702a.h(f0.b(activity));
        BaseFinderFeed baseFinderFeedP = finderItemH != null ? t.f214868a.p(finderItemH) : null;
        return baseFinderFeedP != null ? (longExtra == 0 || !j42.w.a(baseFinderFeedP)) ? (longExtra == 0 && j42.w.a(baseFinderFeedP)) ? new oh5.l(2, baseFinderFeedP) : new oh5.l(0, baseFinderFeedP) : new oh5.l(1, baseFinderFeedP) : new oh5.l(0, null);
    }

    public final y32.v Q3() {
        return (y32.v) this.f96056o.getValue();
    }

    public final void R3(String str, Context context, long j16) throws JSONException {
        b4(1);
        h22.g gVarN3 = N3();
        String string = Q3().f429351k.getText().toString();
        gVarN3.getClass();
        o.g(string, "<set-?>");
        gVarN3.f258447f = string;
        h22.g gVarN32 = N3();
        vr2 vr2Var = (vr2) this.f11289d;
        gVarN32.h(str, context, 34, j16, vr2Var != null ? vr2Var.getLong(1) : 0L);
        if (o.b(str, "HeaderPost") || o.b(str, "BottomBar")) {
            c4(this, 104, null, null, o.b(str, "HeaderPost") ? 1 : 2, 6, null);
        }
    }

    public final boolean S3() {
        jb2 jb2Var;
        vr2 vr2Var = (vr2) this.f11289d;
        return (vr2Var == null || (jb2Var = (jb2) vr2Var.getCustom(19)) == null || jb2Var.getInteger(13) != 0) ? false : true;
    }

    public final void T3() throws Resources.NotFoundException {
        Q3().f429342b.setReferencedIds(new int[]{R.id.k0_, R.id.k0b, R.id.k08});
        LinearLayout musicTopicHeaderPost = Q3().f429347g;
        o.f(musicTopicHeaderPost, "musicTopicHeaderPost");
        a1.h(musicTopicHeaderPost, new i22.v(this));
        int dimensionPixelOffset = 0;
        Q3().f429347g.setVisibility(0);
        Q3().f429347g.setOnClickListener(new i22.w(this));
        Q3().f429347g.setBackgroundResource(R.drawable.aa7);
        TextView textView = Q3().f429348h;
        o.d(textView);
        sj.b(textView);
        textView.setText(getActivity().getResources().getString(R.string.cxz));
        textView.setTextColor(textView.getResources().getColor(R.color.an));
        LinearLayout musicTopicHeaderPost2 = Q3().f429347g;
        o.f(musicTopicHeaderPost2, "musicTopicHeaderPost");
        a4(musicTopicHeaderPost2, "music_topic_page_post_button", null);
        Q3().f429346f.setOnClickListener(new r(this));
        TextView finderMusicTopicFav = Q3().f429344d;
        o.f(finderMusicTopicFav, "finderMusicTopicFav");
        sj.b(finderMusicTopicFav);
        kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
        aVar.pe(Q3().f429346f, "music_topic_page_like");
        ((kq1.a) aVar.ae(Q3().f429346f, 40, 25496)).da(Q3().f429346f, new s(this));
        oh5.l lVarP3 = P3();
        int iIntValue = ((Number) lVarP3.f319907d).intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                Q3().f429349i.setVisibility(0);
            }
            Q3().f429349i.setOnClickListener(new x(this, lVarP3));
            TextView musicTopicHeaderRingtoneText = Q3().f429350j;
            o.f(musicTopicHeaderRingtoneText, "musicTopicHeaderRingtoneText");
            sj.b(musicTopicHeaderRingtoneText);
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) lVarP3.f319908e;
            LinearLayout musicTopicHeaderRingtone = Q3().f429349i;
            o.f(musicTopicHeaderRingtone, "musicTopicHeaderRingtone");
            a4(musicTopicHeaderRingtone, "music_topic_page_set_ringtone", b1.d(new oh5.l("feed_id", ah0.v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L))));
        } else {
            Q3().f429349i.setVisibility(8);
        }
        g4();
        if (Q3().f429347g.getVisibility() == 0) {
            LinearLayout linearLayout = Q3().f429347g;
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                if (Q3().f429346f.getVisibility() == 8 && Q3().f429349i.getVisibility() == 8) {
                    dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.cs);
                }
                marginLayoutParams.setMarginEnd(dimensionPixelOffset);
                linearLayout.setLayoutParams(marginLayoutParams);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x005a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[LOOP:0: B:53:0x002a->B:77:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean U3(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.o.g(r6, r0)
            com.tencent.mm.protobuf.f r0 = r5.f11289d
            wq4.vr2 r0 = (wq4.vr2) r0
            r1 = 0
            if (r0 == 0) goto L5e
            r2 = 19
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r2)
            wq4.jb2 r0 = (wq4.jb2) r0
            if (r0 == 0) goto L5e
            r2 = 2
            java.util.LinkedList r0 = r0.getList(r2)
            if (r0 == 0) goto L5e
            boolean r2 = r0.isEmpty()
            r3 = 1
            if (r2 == 0) goto L26
        L24:
            r6 = r1
            goto L5b
        L26:
            java.util.Iterator r0 = r0.iterator()
        L2a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L24
            java.lang.Object r2 = r0.next()
            wq4.sn2 r2 = (wq4.sn2) r2
            int r4 = r6.length()
            if (r4 <= 0) goto L3e
            r4 = r3
            goto L3f
        L3e:
            r4 = r1
        L3f:
            if (r4 == 0) goto L57
            com.tencent.mm.protobuf.f r2 = r2.getCustom(r1)
            com.tencent.mm.protocal.protobuf.FinderContact r2 = (com.tencent.mm.protocal.protobuf.FinderContact) r2
            if (r2 == 0) goto L4e
            java.lang.String r2 = r2.getUsername()
            goto L4f
        L4e:
            r2 = 0
        L4f:
            boolean r2 = kotlin.jvm.internal.o.b(r2, r6)
            if (r2 == 0) goto L57
            r2 = r3
            goto L58
        L57:
            r2 = r1
        L58:
            if (r2 == 0) goto L2a
            r6 = r3
        L5b:
            if (r6 != r3) goto L5e
            r1 = r3
        L5e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC.U3(java.lang.String):boolean");
    }

    public final boolean V3() {
        String strM3 = M3();
        if (S3()) {
            return ((k8) ((i9) n0.c(i9.class))).hb(strM3);
        }
        iv0.r rVarB = iv0.m.b();
        if ((rVarB != null ? rVarB.f272608e : null) != null && rVarB.f272607d == 0 && iv0.m.c()) {
            try {
                if (x8.D0(rVarB.f272608e, strM3)) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final boolean W3() {
        b bVar = N3().f258449h;
        return bVar != null && ((v) bVar).s();
    }

    public final void X3(ImageView imageView, String str, String str2) {
        m2.j("FinderMusicTopicHeaderUIC", "[loadCover] source:" + str2 + " coverUrl:" + str, null);
        if (str.length() == 0) {
            ah0.v.V(new i22.i(imageView));
            return;
        }
        p1 p1Var = p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new z3(str, f40.f119622f), p1Var.h(o1.f319037s));
        y yVar = new y(str2, this, imageView);
        cVarB.getClass();
        cVarB.f247285d = yVar;
        cVarB.f247291j = new i22.z(str2, this, imageView);
        cVarB.f247290i = new a0(str2, this, imageView);
        cVarB.c(imageView);
    }

    public final void Y3() {
        b bVar = N3().f258449h;
        if (bVar != null) {
            b.h(bVar, false, false, 3, null);
        }
    }

    public final void a4(View view, String str, Map map) {
        String string;
        jb2 jb2Var;
        String string2;
        jb2 jb2Var2;
        bb2 bb2Var;
        jb2 jb2Var3;
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).pe(view, str);
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).ae(view, 40, 25496);
        oh5.l[] lVarArr = new oh5.l[6];
        lVarArr[0] = new oh5.l("feed_id", ah0.v.t(L3()));
        vr2 vr2Var = (vr2) this.f11289d;
        lVarArr[1] = new oh5.l("topicid", (vr2Var == null || (jb2Var3 = (jb2) vr2Var.getCustom(19)) == null) ? null : ah0.v.t(jb2Var3.getLong(0)));
        vr2 vr2Var2 = (vr2) this.f11289d;
        String str2 = "";
        if (vr2Var2 == null || (jb2Var2 = (jb2) vr2Var2.getCustom(19)) == null || (bb2Var = (bb2) jb2Var2.getCustom(3)) == null || (string = bb2Var.getString(12)) == null) {
            string = "";
        }
        lVarArr[2] = new oh5.l("songid", string);
        vr2 vr2Var3 = (vr2) this.f11289d;
        if (vr2Var3 != null && (jb2Var = (jb2) vr2Var3.getCustom(19)) != null && (string2 = jb2Var.getString(15)) != null) {
            str2 = string2;
        }
        lVarArr[3] = new oh5.l("audioId", str2);
        lVarArr[4] = new oh5.l("docid", M3());
        Intent intent = getContext().getIntent();
        lVarArr[5] = new oh5.l("source_position", Integer.valueOf(intent != null ? intent.getIntExtra("key_source_postion", 0) : 0));
        Map mapJ = c1.j(lVarArr);
        if (map != null) {
            mapJ = c1.l(mapJ, map);
        }
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Xd(view, mapJ);
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).da(view, new e0(this));
    }

    public final void b4(int i16) throws JSONException {
        String string;
        jb2 jb2Var;
        String string2;
        jb2 jb2Var2;
        bb2 bb2Var;
        p5 p5Var = p5.f230556a;
        Activity context = getContext();
        o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        JSONObject jSONObject = new JSONObject();
        vr2 vr2Var = (vr2) this.f11289d;
        String str = "";
        if (vr2Var == null || (jb2Var2 = (jb2) vr2Var.getCustom(19)) == null || (bb2Var = (bb2) jb2Var2.getCustom(3)) == null || (string = bb2Var.getString(12)) == null) {
            string = "";
        }
        jSONObject.put("songid", string);
        vr2 vr2Var2 = (vr2) this.f11289d;
        if (vr2Var2 != null && (jb2Var = (jb2) vr2Var2.getCustom(19)) != null && (string2 = jb2Var.getString(15)) != null) {
            str = string2;
        }
        jSONObject.put("audioId", str);
        p5.e(p5Var, al2VarJ3, "song_start_publish", i16, jSONObject, false, 16, null);
    }

    public final void d4(ImageView imageView, s1 s1Var) {
        FinderAuthInfo finderAuthInfoE;
        mj mjVarA;
        if (imageView != null) {
            if (s1Var == null || (mjVarA = d.a(s1Var, false)) == null || (finderAuthInfoE = d.e(mjVarA)) == null) {
                finderAuthInfoE = s1Var != null ? s1Var.field_authInfo : null;
            }
            ((f5) n0.c(f5.class)).getClass();
            la.a(g1.f11555a, imageView, finderAuthInfoE, 0, 4, null);
        }
    }

    public final void e4(bb2 bb2Var) {
        String string = bb2Var.getString(12);
        if (string == null || string.length() == 0) {
            return;
        }
        bb2Var.set(0, bb2Var.getString(12));
    }

    public final void f4() {
        Q3().f429354n.setImageResource((W3() || (!this.f96053i && V3())) ? R.raw.pause_filled : R.raw.play_filled);
    }

    public final void g4() {
        if (this.f96052h) {
            Q3().f429344d.setText(getContext().getResources().getString(R.string.li4));
        } else {
            Q3().f429344d.setText(getContext().getResources().getString(R.string.lk3));
        }
    }

    @Override // b22.q, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        alive();
        this.f96060s.alive();
        alive();
        new IListener<FinderMusicFollowPatPostEvent>(getActivity()) { // from class: com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC.onCreate.1
            public AnonymousClass1(AppCompatActivity appCompatActivity) {
                super(appCompatActivity);
                this.__eventId = -698928489;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                Intent intent;
                FinderMusicFollowPatPostEvent event = (FinderMusicFollowPatPostEvent) iEvent;
                o.g(event, "event");
                mc mcVar = event.f51653g;
                Context activity = mcVar.f213584a;
                FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = FinderMusicTopicHeaderUIC.this;
                if (activity == null) {
                    activity = finderMusicTopicHeaderUIC.getActivity();
                }
                Context context = mcVar.f213584a;
                Activity activity2 = context instanceof Activity ? (Activity) context : null;
                long longExtra = 0;
                if (activity2 != null && (intent = activity2.getIntent()) != null) {
                    longExtra = intent.getLongExtra("key_source_feed_id", 0L);
                }
                finderMusicTopicHeaderUIC.R3("", activity, longExtra);
                return true;
            }
        }.alive();
        ((m0) ((h0) n0.c(h0.class))).Pa();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        dead();
        this.f96060s.dead();
        dead();
        N3().k();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() throws JSONException {
        super.onPause();
        Y3();
        if (!S3()) {
            iv0.r rVarB = iv0.m.b();
            if ((rVarB != null ? rVarB.f272608e : null) != null && x8.D0(rVarB.f272608e, M3())) {
                iv0.m.j();
            }
        }
        if (this.f96054m > 0) {
            c4(this, 111, null, Long.valueOf(System.currentTimeMillis() - this.f96054m), 0, 8, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        this.f96054m = System.currentTimeMillis();
    }

    @Override // b22.q, b22.p
    public void p1() {
        Q3().f429353m.setTextColor(getResources().getColor(R.color.BW_100));
        Q3().f429351k.setTextColor(getResources().getColor(R.color.Link_170));
    }

    @Override // b22.q, b22.p
    public void setNormalStyle() {
        jb2 jb2Var;
        LinkedList list;
        Q3().f429353m.setTextColor(getResources().getColor(R.color.FG_0));
        vr2 vr2Var = (vr2) this.f11289d;
        boolean z16 = false;
        if (vr2Var != null && (jb2Var = (jb2) vr2Var.getCustom(19)) != null && (list = jb2Var.getList(2)) != null && list.size() > 0 && ((sn2) list.get(0)).getInteger(1) == 1) {
            z16 = true;
        }
        Q3().f429351k.setTextColor(getResources().getColor(z16 ? R.color.qk : R.color.BW_0_Alpha_0_5));
    }
}
