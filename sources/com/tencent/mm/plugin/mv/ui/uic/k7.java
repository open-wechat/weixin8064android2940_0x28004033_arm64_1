package com.tencent.mm.plugin.mv.ui.uic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.f72;
import wq4.h72;
import wq4.i72;
import wq4.j72;
import wq4.k72;
import wq4.lh4;
import wq4.vh4;

/* loaded from: classes9.dex */
public final class k7 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f142440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xa3.u f142441e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f142442f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n0 f142443g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f142444h;

    public k7(q7 q7Var, xa3.u uVar, int i16, n0 n0Var, c75.s0 s0Var) {
        this.f142440d = q7Var;
        this.f142441e = uVar;
        this.f142442f = i16;
        this.f142443g = n0Var;
        this.f142444h = s0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        f72 mvInfo;
        LinkedList list;
        int i17;
        FinderObjectDesc objectDesc2;
        String string;
        StringBuilder sb6;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        q7 q7Var = this.f142440d;
        q7Var.f142574e = true;
        g8 g8Var = q7Var.f142573d;
        if (g8Var != null) {
            g8Var.a(System.currentTimeMillis(), 4, "2", 10, null);
        }
        int itemId = menuItem.getItemId();
        int i18 = 3;
        int i19 = 2;
        xa3.u musicMv = this.f142441e;
        switch (itemId) {
            case 201:
                kotlin.jvm.internal.o.g(musicMv, "musicMv");
                Intent intent = new Intent();
                Activity context = q7Var.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(n0.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                n0 n0Var = (n0) c1VarA;
                lh4 lh4Var = new lh4();
                FinderObject finderObject2 = new FinderObject();
                Long l16 = musicMv.f421966c;
                finderObject2.setId(l16 != null ? l16.longValue() : 0L);
                finderObject2.setObjectNonceId(musicMv.f421967d);
                FinderObjectDesc finderObjectDesc = new FinderObjectDesc();
                f72 f72Var = new f72();
                f72Var.set(1, n0Var.f142495i);
                h72 h72Var = new h72();
                h72Var.set(0, Float.valueOf(0.0f));
                h72Var.set(1, Float.valueOf(0.0f));
                f72Var.set(2, h72Var);
                int i26 = musicMv.f421979p;
                if (i26 == 1) {
                    f72Var.set(0, musicMv.f421970g);
                } else if (i26 == 4 && (finderObject = musicMv.f421983t) != null && (objectDesc = finderObject.getObjectDesc()) != null && (mvInfo = objectDesc.getMvInfo()) != null && (list = mvInfo.getList(0)) != null) {
                    f72Var.set(0, list);
                }
                f72Var.set(6, 1);
                finderObjectDesc.setMvInfo(f72Var);
                finderObject2.setObjectDesc(finderObjectDesc);
                lh4Var.set(0, finderObject2);
                int i27 = musicMv.f421979p;
                if (i27 == 1) {
                    lh4Var.set(1, musicMv.f421978o);
                    i17 = 4;
                } else {
                    i17 = 4;
                    if (i27 == 4) {
                        lh4Var.set(1, musicMv.f421984u);
                    }
                }
                lh4Var.set(6, Integer.valueOf(n0Var.f142504u));
                FinderObject finderObject3 = (FinderObject) lh4Var.getCustom(0);
                lh4Var.set(5, (finderObject3 == null || (objectDesc2 = finderObject3.getObjectDesc()) == null) ? null : objectDesc2.getMvInfo());
                lh4Var.set(2, q7Var.C3(musicMv));
                intent.putExtra("key_track_data", lh4Var.toByteArray());
                intent.putExtra("key_mv_music_duration", n0Var.f142495i.getInteger(14));
                if (this.f142442f != 3) {
                    i17 = 3;
                }
                intent.putExtra("key_mv_enter_maker_ui_from_scene", i17);
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).hg(q7Var.getActivity(), intent);
                vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(q7Var.getContext(), 7, vh4.class);
                if (vh4Var == null) {
                    return;
                }
                vh4Var.f412528h = 1;
                return;
            case 202:
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(q7Var.getContext());
                r1Var.g(q7Var.getContext().getString(R.string.h3x));
                r1Var.m(R.string.f46338t0);
                r1Var.k(q7Var.getContext().getResources().getColor(R.color.f36314a31));
                r1Var.j(q7Var.getContext().getString(R.string.f46319sg));
                r1Var.f198587a.f198396b.V = q7Var.getContext().getResources().getColor(R.color.a0c);
                r1Var.b(new j7(q7Var, musicMv));
                r1Var.o();
                return;
            case 203:
                Long l17 = musicMv.f421966c;
                if (l17 != null) {
                    long jLongValue = l17.longValue();
                    y50.r0 r0Var = (y50.r0) bv4.n0.c(y50.r0.class);
                    Activity context2 = q7Var.getContext();
                    String strT = ah0.v.t(jLongValue);
                    ((x50.o0) r0Var).getClass();
                    int i28 = da3.j2.f209474a;
                    String str = String.format("https://" + w9.a(R.string.fys) + "/security/readtemplate?t=weixin_report/w_type&scene=%d&content_ID=%s", 69, strT);
                    Intent intent2 = new Intent();
                    intent2.putExtra("rawUrl", str);
                    oq4.l.j(context2, "webview", ".ui.tools.WebViewUI", intent2, null);
                    return;
                }
                return;
            case 204:
                this.f142443g.f142503t = true;
                Integer numValueOf = Integer.valueOf(R.id.gbk);
                Set setY0 = ph5.z.y0(new Integer[]{Integer.valueOf(R.id.ndq), Integer.valueOf(R.id.bzk), numValueOf, Integer.valueOf(R.id.gcd)});
                AppCompatActivity activity = q7Var.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                d05.z zVar2 = d05.z.f207384a;
                boolean z16 = ((n0) zVar2.a(activity).a(n0.class)).f142503t;
                c75.s0 s0Var = this.f142444h;
                m8 m8Var = q7Var.f142577h;
                if (z16) {
                    m8Var.a(s0Var.itemView);
                    m8Var.b(setY0);
                    m8Var.f142488b.clear();
                } else {
                    ph5.q1.f(setY0, numValueOf);
                    m8Var.a(s0Var.itemView);
                    m8Var.c(setY0);
                    m8Var.f142488b.clear();
                }
                AppCompatActivity activity2 = q7Var.getActivity();
                kotlin.jvm.internal.o.g(activity2, "activity");
                if (((n0) zVar2.a(activity2).a(n0.class)).f142503t) {
                    View viewFindViewById = s0Var.itemView.findViewById(R.id.im7);
                    if (viewFindViewById != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View viewFindViewById2 = s0Var.itemView.findViewById(R.id.f42087im3);
                    if (viewFindViewById2 == null) {
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                int i29 = musicMv.f421979p;
                if (i29 == 1) {
                    View viewFindViewById3 = s0Var.itemView.findViewById(R.id.im7);
                    if (viewFindViewById3 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View viewFindViewById4 = s0Var.itemView.findViewById(R.id.f42087im3);
                    if (viewFindViewById4 == null) {
                        return;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                if (i29 == 2) {
                    View viewFindViewById5 = s0Var.itemView.findViewById(R.id.im7);
                    if (viewFindViewById5 != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ThreadLocal threadLocal5 = je0.c.f279565a;
                        arrayList5.add(0);
                        Collections.reverse(arrayList5);
                        ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View viewFindViewById6 = s0Var.itemView.findViewById(R.id.f42087im3);
                    if (viewFindViewById6 == null) {
                        return;
                    }
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal6 = je0.c.f279565a;
                    arrayList6.add(8);
                    Collections.reverse(arrayList6);
                    ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                if (i29 != 3) {
                    if (i29 != 4) {
                        return;
                    }
                    View viewFindViewById7 = s0Var.itemView.findViewById(R.id.im7);
                    if (viewFindViewById7 != null) {
                        ArrayList arrayList7 = new ArrayList();
                        ThreadLocal threadLocal7 = je0.c.f279565a;
                        arrayList7.add(8);
                        Collections.reverse(arrayList7);
                        ie0.a.d(viewFindViewById7, arrayList7.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                        ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View viewFindViewById8 = s0Var.itemView.findViewById(R.id.f42087im3);
                    if (viewFindViewById8 == null) {
                        return;
                    }
                    ArrayList arrayList8 = new ArrayList();
                    ThreadLocal threadLocal8 = je0.c.f279565a;
                    arrayList8.add(8);
                    Collections.reverse(arrayList8);
                    ie0.a.d(viewFindViewById8, arrayList8.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById8.setVisibility(((Integer) arrayList8.get(0)).intValue());
                    ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                View viewFindViewById9 = s0Var.itemView.findViewById(R.id.im7);
                if (viewFindViewById9 != null) {
                    ArrayList arrayList9 = new ArrayList();
                    ThreadLocal threadLocal9 = je0.c.f279565a;
                    arrayList9.add(0);
                    Collections.reverse(arrayList9);
                    ie0.a.d(viewFindViewById9, arrayList9.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById9.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(viewFindViewById9, "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById10 = s0Var.itemView.findViewById(R.id.f42087im3);
                if (viewFindViewById10 != null) {
                    ArrayList arrayList10 = new ArrayList();
                    ThreadLocal threadLocal10 = je0.c.f279565a;
                    arrayList10.add(0);
                    Collections.reverse(arrayList10);
                    ie0.a.d(viewFindViewById10, arrayList10.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById10.setVisibility(((Integer) arrayList10.get(0)).intValue());
                    ie0.a.f(viewFindViewById10, "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC", "initLocalPostStats", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMv;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById11 = s0Var.itemView.findViewById(R.id.f42087im3);
                if (viewFindViewById11 != null) {
                    viewFindViewById11.setOnClickListener(new p7(musicMv));
                    return;
                }
                return;
            case 205:
                Activity context3 = q7Var.getContext();
                kotlin.jvm.internal.o.g(context3, "context");
                d05.z zVar3 = d05.z.f207384a;
                if (!(context3 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                t0 t0Var = (t0) zVar3.a((AppCompatActivity) context3).a(t0.class);
                t0Var.getClass();
                kotlin.jvm.internal.o.g(musicMv, "musicMv");
                int i36 = com.tencent.mm.sdk.platformtools.z.f182623h;
                if ((i36 == 788529167 || i36 == 788529166) || vs4.c.a()) {
                    AppCompatActivity activity3 = t0Var.getActivity();
                    kotlin.jvm.internal.o.g(activity3, "activity");
                    i72 i72Var = ((n0) zVar3.a(activity3).a(n0.class)).f142495i;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("songId", i72Var.getString(5));
                    jSONObject.put("songName", i72Var.getString(0));
                    jSONObject.put("singer", i72Var.getString(1));
                    jSONObject.put("albumName", i72Var.getString(7));
                    jSONObject.put("albumUrl", i72Var.getString(8));
                    jSONObject.put("musicWebUrl", i72Var.getString(4));
                    jSONObject.put("musicDataUrl", i72Var.getString(2));
                    jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_GENRE, i72Var.getString(9));
                    jSONObject.put("publicTime", i72Var.getString(10));
                    jSONObject.put("musicAppId", i72Var.getString(3));
                    jSONObject.put("publicTimeS", i72Var.getLong(11));
                    jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, i72Var.getString(12));
                    jSONObject.put("identification", i72Var.getString(13));
                    j72 j72Var = (j72) i72Var.getCustom(17);
                    if (j72Var == null || (string = j72Var.getString(0)) == null) {
                        string = "";
                    }
                    jSONObject.put("operationUrl", string);
                    com.tencent.mm.plugin.music.player.base.l lVarA = ca3.t.g().a();
                    jSONObject.put("duration", lVarA != null ? Integer.valueOf(lVarA.getDuration()) : null);
                    jSONObject.put("musicDuration", i72Var.getInteger(14));
                    com.tencent.mm.plugin.music.player.base.l lVarA2 = ca3.t.g().a();
                    jSONObject.put("currentPosition", lVarA2 != null ? Integer.valueOf(lVarA2.a()) : null);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(gl.d4.COL_LOCALID, musicMv.f421964a);
                    jSONObject2.put("localCoverPath", musicMv.f421965b);
                    jSONObject2.put("mvObjectId", musicMv.f421966c);
                    Long l18 = musicMv.f421966c;
                    jSONObject2.put("unsignedMvObjectId", ah0.v.t(l18 != null ? l18.longValue() : 0L));
                    jSONObject2.put("mvObjectNonceId", musicMv.f421967d);
                    jSONObject2.put("mvMakerNickName", musicMv.f421969f);
                    FinderContact finderContact = musicMv.f421973j;
                    jSONObject2.put("mvMakerUsername", finderContact != null ? finderContact.getUsername() : null);
                    jSONObject2.put("coverUrl", musicMv.f421968e);
                    jSONObject2.put("likeCount", musicMv.f421974k);
                    jSONObject2.put("forwardCount", musicMv.f421975l);
                    jSONObject2.put("commentCount", musicMv.f421976m);
                    jSONObject2.put("mvPostStatus", musicMv.f421979p);
                    jSONObject2.put("isDelete", musicMv.f421981r);
                    h72 h72Var2 = musicMv.f421972i;
                    jSONObject2.put("originality", h72Var2 != null ? Float.valueOf(h72Var2.getFloat(0)) : null);
                    h72 h72Var3 = musicMv.f421972i;
                    jSONObject2.put("completion", h72Var3 != null ? Float.valueOf(h72Var3.getFloat(1)) : null);
                    JSONArray jSONArray = new JSONArray();
                    int i37 = 0;
                    for (Object obj : musicMv.f421970g) {
                        int i38 = i37 + 1;
                        if (i37 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        k72 k72Var = (k72) obj;
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(oa.b.INDEX, i37);
                        jSONObject3.put("refObjectId", k72Var.getLong(i19));
                        jSONObject3.put("unsignedRefObjectId", ah0.v.t(k72Var.getLong(i19)));
                        jSONObject3.put("refNonceId", k72Var.getString(i18));
                        jSONObject3.put("timeOffsetInMvMs", k72Var.getLong(0));
                        jSONObject3.put("timeLengthInMvMs", k72Var.getInteger(1));
                        jSONObject3.put("timeOffsetInClipMs", k72Var.getLong(4));
                        jSONObject3.put("isFirstUpload", k72Var.getInteger(6));
                        jSONArray.put(jSONObject3);
                        jSONObject2 = jSONObject2;
                        i37 = i38;
                        i18 = 3;
                        i19 = 2;
                    }
                    JSONObject jSONObject4 = jSONObject2;
                    JSONArray jSONArray2 = new JSONArray();
                    int i39 = 0;
                    for (Object obj2 : musicMv.f421978o) {
                        int i46 = i39 + 1;
                        if (i39 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        FinderObject finderObject4 = (FinderObject) obj2;
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put(oa.b.INDEX, i39);
                        JSONObject jSONObject6 = jSONObject4;
                        jSONObject5.put(gl.d4.COL_ID, finderObject4.getId());
                        jSONObject5.put("unsignedId", ah0.v.t(finderObject4.getId()));
                        jSONObject5.put("objectNonceId", finderObject4.getObjectNonceId());
                        FinderContact contact = finderObject4.getContact();
                        jSONObject5.put(gl.d4.COL_USERNAME, contact != null ? contact.getUsername() : null);
                        FinderContact contact2 = finderObject4.getContact();
                        jSONObject5.put("nickname", contact2 != null ? contact2.getNickname() : null);
                        if (finderObject4.getId() != 0) {
                            sb6 = new StringBuilder("video_");
                            sb6.append(finderObject4.getId());
                        } else {
                            sb6 = new StringBuilder("video_");
                            sb6.append(finderObject4.getObjectNonceId());
                        }
                        String mediaId = sb6.toString();
                        jSONObject5.put("mediaId", mediaId);
                        kotlin.jvm.internal.o.g(mediaId, "mediaId");
                        String strO = new com.tencent.mm.vfs.r6(da3.i1.f209471a.c(mediaId)).o();
                        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                        jSONObject5.put("videoPath", strO);
                        FinderObjectDesc objectDesc3 = finderObject4.getObjectDesc();
                        if (objectDesc3 != null && (media = objectDesc3.getMedia()) != null && (finderMedia = (FinderMedia) ph5.n0.X(media)) != null) {
                            jSONObject5.put("video_url", finderMedia.getUrl() + finderMedia.getUrl_token());
                            jSONObject5.put("decodeKey", finderMedia.getDecodeKey());
                            jSONObject5.put("fileSize", finderMedia.getFileSize());
                            jSONObject5.put("width", Float.valueOf(finderMedia.getWidth()));
                            jSONObject5.put("height", Float.valueOf(finderMedia.getHeight()));
                            jSONObject5.put("videoDuration", finderMedia.getVideoDuration());
                            jSONObject5.put("mediaType", finderMedia.getMediaType());
                            jSONObject5.put(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, finderMedia.getBitrate());
                            jSONObject5.put("coverUrl", finderMedia.getCoverUrl());
                        }
                        jSONArray2.put(jSONObject5);
                        i39 = i46;
                        jSONObject4 = jSONObject6;
                    }
                    JSONObject jSONObject7 = jSONObject4;
                    Map mapJ = ph5.c1.j(new oh5.l(5286, "NetSceneMusicMvCheckPermission"), new oh5.l(3710, "NetSceneMusicMvFinderLike"), new oh5.l(5904, "NetSceneMusicMvGetBeatTrack"), new oh5.l(6860, "NetSceneMusicMvGetRecommendList"), new oh5.l(3966, "NetSceneMusicMvGetFinderFavFeed"), new oh5.l(3763, "NetSceneMusicMvGetFinderFeedDetail"), new oh5.l(3965, "NetSceneMusicMvGetFinderLikeFeed"), new oh5.l(5292, "NetSceneMusicMvGetSongStatus"), new oh5.l(6820, "NetSceneMusicMvHeartbeat"), new oh5.l(6893, "NetSceneMusicMvJoin"), new oh5.l(6672, "NetSceneMusicMvPostLiveMsg"));
                    JSONObject jSONObject8 = new JSONObject();
                    for (Map.Entry entry : za3.a.f443116h.entrySet()) {
                        String strValueOf = (String) mapJ.get(entry.getKey());
                        if (strValueOf == null) {
                            strValueOf = String.valueOf(((Number) entry.getKey()).intValue());
                        }
                        jSONObject8.put(strValueOf, ((za3.b) entry.getValue()).toString());
                    }
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) t0Var.getActivity(), 0, false);
                    i1Var.f198461i = new o0(t0Var);
                    i1Var.f198463m = new p0(t0Var);
                    i1Var.f198469q = new q0(jSONObject, t0Var, jSONObject7, jSONArray, jSONArray2, jSONObject8);
                    i1Var.f198475t = new r0(t0Var, jSONObject, jSONObject7, jSONArray, jSONArray2, jSONObject8);
                    i1Var.f198453d = s0.f142597d;
                    i1Var.u();
                    String str2 = t0Var.f142635d;
                    com.tencent.mm.sdk.platformtools.m2.e(str2, "MV START####################################################START", null);
                    com.tencent.mm.sdk.platformtools.m2.e(str2, "songInfoText: " + jSONObject, null);
                    com.tencent.mm.sdk.platformtools.m2.e(str2, "mvHeadInfoText: " + jSONObject7, null);
                    com.tencent.mm.sdk.platformtools.m2.e(str2, "mvTrackInfoText: " + jSONArray, null);
                    com.tencent.mm.sdk.platformtools.m2.e(str2, "mvRefObjInfoText: " + jSONArray2, null);
                    com.tencent.mm.sdk.platformtools.m2.e(str2, "cgiInfo: " + jSONArray2, null);
                    com.tencent.mm.sdk.platformtools.m2.e(str2, "MV END  ####################################################  END", null);
                }
                return;
            default:
                return;
        }
    }
}
