package com.tencent.mm.plugin.vlog.ui.timelineeditor.scene;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.LyricsInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.vlog.model.x;
import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropViewGroup;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.xeffect.effect.EffectManager;
import dc4.b0;
import dc4.d1;
import dc4.f0;
import dc4.j0;
import dc4.l0;
import dc4.q;
import dc4.q0;
import dc4.u;
import gc4.b;
import gc4.e;
import gc4.g;
import gc4.h;
import gc4.l;
import ii3.h1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import js0.m7;
import ki3.m;
import kj3.a;
import kj3.a0;
import kj3.t;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l65.j;
import l65.w;
import lq1.v;
import mj3.c;
import mj3.d;
import ph5.d0;
import qb4.k;
import tb4.q4;
import ub4.r;
import uh3.y;
import wq4.b40;
import wq4.fd;
import wq4.i34;
import wq4.t95;
import xh3.n;
import yy0.j1;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/timelineeditor/scene/TimelineEditorPlatformVideoPluginLayout;", "Lcom/tencent/mm/plugin/vlog/ui/timelineeditor/scene/TimelineEditorBaseVideoPluginLayout;", "Ldc4/q;", "Lmj3/d;", "getCurrentTrackTimeRange", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class TimelineEditorPlatformVideoPluginLayout extends TimelineEditorBaseVideoPluginLayout implements q {

    /* renamed from: z */
    public static final /* synthetic */ int f166029z = 0;

    /* renamed from: x */
    public final HashMap f166030x;

    /* renamed from: y */
    public volatile long f166031y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineEditorPlatformVideoPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f166030x = new HashMap();
    }

    private final d getCurrentTrackTimeRange() {
        j currentTrack = getCurrentTrack();
        if (currentTrack == null) {
            return null;
        }
        d dVar = new d(0L, false, 3, null);
        dVar.d(currentTrack.f296189d, currentTrack.f296190e);
        HashMap map = this.f166030x;
        String str = currentTrack.f296186a;
        if (map.get(str) == null) {
            map.put(str, new ArrayList());
        }
        ArrayList arrayList = (ArrayList) map.get(str);
        if (arrayList == null) {
            return dVar;
        }
        arrayList.add(dVar);
        return dVar;
    }

    @Override // com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout
    public void A() {
        super.A();
        TimeEditorItemContainer timeEditorItemContainer = (TimeEditorItemContainer) findViewById(R.id.oyw);
        o.d(timeEditorItemContainer);
        new yb4.j(timeEditorItemContainer, this);
        l0 l0Var = (l0) j(l0.class);
        if (l0Var != null) {
            l0Var.z(timeEditorItemContainer);
        }
        u uVar = (u) j(u.class);
        if (uVar != null) {
            uVar.f210091n.add(this);
        }
        View viewFindViewById = findViewById(R.id.d90);
        o.f(viewFindViewById, "findViewById(...)");
        f0 f0Var = new f0((EditorPanelHolder) viewFindViewById, this);
        l0 l0Var2 = (l0) j(l0.class);
        if (l0Var2 != null) {
            l0Var2.z(f0Var);
        }
        View viewFindViewById2 = findViewById(R.id.o89);
        o.f(viewFindViewById2, "findViewById(...)");
        new q0(viewFindViewById2, this);
        Context context = getContext();
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Intent intent = ((Activity) context).getIntent();
        o.f(intent, "getIntent(...)");
        l lVar = new l(this, intent);
        lVar.z(new b(this));
        lVar.z(new e(this));
        lVar.z(new h(this));
        lVar.z(new g(this));
        lVar.z(new gc4.j(this));
    }

    @Override // com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout
    public void B(y navigator, RecordConfigProvider configProvider) {
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        setOnClickListener(new hc4.g(this));
        super.B(navigator, configProvider);
        q0 q0Var = (q0) j(q0.class);
        if (q0Var != null) {
            q0Var.f210070m = navigator;
            q0Var.f210068h = configProvider;
        }
        j0 j0Var = (j0) j(j0.class);
        if (j0Var != null) {
            Rect rect = new Rect();
            j0Var.f210026m.round(rect);
            yb4.j jVar = (yb4.j) j(yb4.j.class);
            if (jVar != null) {
                TimeEditorItemContainer timeEditorItemContainer = jVar.f433642f;
                timeEditorItemContainer.getClass();
                timeEditorItemContainer.f165897n = configProvider;
            }
            yb4.j jVar2 = (yb4.j) j(yb4.j.class);
            if (jVar2 != null) {
                jVar2.f433642f.x(rect);
            }
            j0Var.f210026m.round(n.f423883d);
        }
    }

    @Override // com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout
    public String C() {
        return "MicroMsg.TimelineEditorPlatformVideoPluginLayout";
    }

    @Override // com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout, ui3.z
    public void l(ui3.y status, Bundle bundle) {
        yb4.j jVar;
        a aVar;
        boolean z16;
        w wVar;
        q0 q0Var;
        RectF rectF;
        RectF rectF2;
        r rVar;
        EmojiInfo emojiInfo;
        w wVar2;
        f0 f0Var;
        a aVar2;
        a aVar3;
        w wVar3;
        l0 l0Var;
        a aVar4;
        l0 l0Var2;
        l0 l0Var3;
        o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 40) {
            if (iOrdinal == 42) {
                H();
                TimelineEditorBaseVideoPluginLayout.F(this, null, 1, null);
                yb4.j jVar2 = (yb4.j) j(yb4.j.class);
                if (jVar2 != null && (aVar = jVar2.f433643g) != null) {
                    jVar2.Q(aVar);
                }
            } else if (iOrdinal == 55) {
                if (bundle != null) {
                    boolean z17 = bundle.getBoolean("EDIT_SELECT_MUSIC_LYRICS_BOOLEAN");
                    LyricsInfo lyricsInfo = (LyricsInfo) bundle.getParcelable("EDIT_SELECT_MUSIC_LYRICS_LIST");
                    ArrayList arrayList = new ArrayList();
                    if (lyricsInfo != null) {
                        Iterator it = lyricsInfo.f146515d.iterator();
                        while (it.hasNext()) {
                            byte[] bArr = (byte[]) it.next();
                            i34 i34Var = new i34();
                            if (bArr != null) {
                                try {
                                    i34Var.parseFrom(bArr);
                                } catch (Exception e16) {
                                    m2.m("safeParser", "", e16);
                                }
                            }
                            arrayList.add(i34Var);
                        }
                    }
                    if (z17) {
                        k kVar = (k) j(k.class);
                        t tVar = new t(arrayList, (kVar != null ? kVar.f335321r : null) != null ? r7.f146505q : 0L);
                        yb4.j jVar3 = (yb4.j) j(yb4.j.class);
                        if (jVar3 != null) {
                            jVar3.f433642f.o(jk3.j.f280650g);
                        }
                        yb4.j jVar4 = (yb4.j) j(yb4.j.class);
                        if (jVar4 != null) {
                            yb4.j.A(jVar4, tVar, null, null, 0L, 12, null);
                        }
                    } else {
                        yb4.j jVar5 = (yb4.j) j(yb4.j.class);
                        if (jVar5 != null) {
                            jVar5.f433642f.o(jk3.j.f280650g);
                        }
                    }
                }
            } else if (iOrdinal == 64) {
                m7 m7Var = (m7) ((zj0.l0) n0.c(zj0.l0.class));
                m7Var.lb(1);
                m7Var.hb(30038);
                Map mapDa = m7Var.da();
                mapDa.put("view_id", "mc_complete");
                ((kq1.a) ((v) n0.c(v.class))).Qb("mc_complete", null, mapDa, 6, false);
                D();
                l0 l0Var4 = (l0) j(l0.class);
                if (l0Var4 != null) {
                    l0Var4.f210032f.stop();
                }
                d1 d1Var = (d1) j(d1.class);
                if (d1Var != null) {
                    d1.A(d1Var, null, 1, null);
                }
                yb4.j jVar6 = (yb4.j) j(yb4.j.class);
                if (jVar6 != null) {
                    TimeEditorItemContainer timeEditorItemContainer = jVar6.f433642f;
                    Rect rect = new Rect(0, 0, timeEditorItemContainer.getWidth(), timeEditorItemContainer.getHeight());
                    q0 q0Var2 = (q0) j(q0.class);
                    if (q0Var2 != null) {
                        float[] fArrI = jVar6.I();
                        ArrayList<a> editItems = jVar6.E();
                        o.g(editItems, "editItems");
                        t95 t95Var = new t95();
                        b40 b40Var = q0Var2.f210071n;
                        b40Var.f395296d = t95Var;
                        x.g(rect, t95Var);
                        b40Var.f395299g = new t95();
                        Rect rect2 = new Rect((int) fArrI[0], (int) fArrI[1], (int) fArrI[2], (int) fArrI[3]);
                        t95 validRect = b40Var.f395299g;
                        o.f(validRect, "validRect");
                        x.g(rect2, validRect);
                        LinkedList linkedList = b40Var.f395297e;
                        ArrayList arrayList2 = new ArrayList(d0.q(editItems, 10));
                        for (a aVar5 : editItems) {
                            fd fdVar = new fd();
                            fdVar.f398978d = aVar5.f290585a.f290632d;
                            fdVar.f398979e = j1.a(aVar5.toProtoBuf().toByteArray());
                            arrayList2.add(fdVar);
                        }
                        linkedList.addAll(arrayList2);
                        fn0.b bVar = q0Var2.f210069i;
                        b40Var.f395298f = bVar != null ? bVar.f231925c : false;
                    }
                    Rect rect3 = new Rect(0, 0, timeEditorItemContainer.getWidth(), timeEditorItemContainer.getHeight());
                    Rect rect4 = new Rect();
                    j0 j0Var = (j0) j(j0.class);
                    if (j0Var != null && (rectF2 = j0Var.f210026m) != null) {
                        rectF2.round(rect4);
                    }
                    Rect rect5 = new Rect();
                    j0 j0Var2 = (j0) j(j0.class);
                    if (j0Var2 != null && (rectF = j0Var2.f210027n) != null) {
                        rectF.round(rect5);
                    }
                    m2.j("MicroMsg.BasePluginLayout", "cropRect:" + rect5, null);
                    q4 q4Var = (q4) j(q4.class);
                    if (q4Var != null) {
                        q4Var.getClass();
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    k kVar2 = (k) j(k.class);
                    AudioCacheInfo audioCacheInfo = kVar2 != null ? kVar2.f335321r : null;
                    if (audioCacheInfo != null) {
                        h1.f270361b.c(audioCacheInfo, new hc4.j(this, audioCacheInfo, rect3, rect4, rect5, z16));
                    } else {
                        u uVar = (u) j(u.class);
                        if (uVar != null && (wVar = uVar.f210088h) != null && (q0Var = (q0) j(q0.class)) != null) {
                            q0Var.z(wVar, getEditId(), rect3, rect4, rect5, z16, new hc4.k(this));
                        }
                    }
                }
            } else if (iOrdinal == 67) {
                if (bundle != null) {
                    int i16 = bundle.getInt("PARAM_DELETE_VIEW_TYPE_INT");
                    jk3.j jVar7 = jk3.j.f280647d;
                    if (i16 == 4) {
                        k kVar3 = (k) j(k.class);
                        if (kVar3 != null) {
                            kVar3.C();
                        }
                    } else if (i16 == 6) {
                        r rVar2 = (r) j(r.class);
                        if (rVar2 != null) {
                            rVar2.B(0);
                        }
                    } else if (i16 == 7 && (rVar = (r) j(r.class)) != null) {
                        rVar.B(1);
                    }
                }
                TimelineEditorBaseVideoPluginLayout.F(this, null, 1, null);
            } else if (iOrdinal != 109) {
                if (iOrdinal == 105) {
                    z();
                    f0 f0Var2 = (f0) j(f0.class);
                    if (f0Var2 != null) {
                        f0Var2.z().setEnableLengthEdit(true);
                    }
                    yb4.j jVar8 = (yb4.j) j(yb4.j.class);
                    if (jVar8 != null && (aVar3 = jVar8.f433643g) != null) {
                        f0 f0Var3 = (f0) j(f0.class);
                        if (f0Var3 != null) {
                            f0Var3.f210013t = aVar3;
                        }
                        l0 l0Var5 = (l0) j(l0.class);
                        if (l0Var5 != null) {
                            d dVar = aVar3.f290587c;
                            l0Var5.B(dVar.c(), dVar.b());
                        }
                    }
                    u uVar2 = (u) j(u.class);
                    if (uVar2 != null && (wVar2 = uVar2.f210088h) != null && (f0Var = (f0) j(f0.class)) != null && (aVar2 = f0Var.f210013t) != null) {
                        boolean z18 = f0Var.f210007n;
                        EditorPanelHolder editorPanelHolder = f0Var.f210002f;
                        if (!z18) {
                            f0Var.f210007n = true;
                            editorPanelHolder.setCloseTouchOutside(true);
                            TimeCropViewGroup timeCropViewGroupZ = f0Var.z();
                            b0 b0Var = f0Var.f210014u;
                            timeCropViewGroupZ.setCallback(b0Var);
                            f0Var.z().setRealTimeCallback(b0Var);
                            editorPanelHolder.setOnVisibleChangeCallback(new dc4.w(f0Var));
                            ((ImageView) ((oh5.n) f0Var.f210005i).getValue()).setOnClickListener(new dc4.x(f0Var));
                            ((ImageView) ((oh5.n) f0Var.f210006m).getValue()).setOnClickListener(new dc4.y(f0Var));
                        }
                        long j16 = 1000;
                        long startUs = wVar2.i().getStartUs() / j16;
                        f0Var.f210008o = wVar2.i().getEndUs() / j16;
                        d dVar2 = aVar2.f290587c;
                        long jB = dVar2.b();
                        long j17 = f0Var.f210008o;
                        if (jB > j17) {
                            c cVar = dVar2.f305626b;
                            cVar.c(cVar.f305622c + (j17 - cVar.a()));
                        }
                        f0Var.f210009p = dVar2.c();
                        long jB2 = dVar2.b();
                        f0Var.f210010q = jB2;
                        f0Var.f210011r = f0Var.f210009p;
                        f0Var.f210012s = jB2;
                        d dVar3 = new d(0L, false, 3, null);
                        dVar3.d(f0Var.f210011r, f0Var.f210012s);
                        aVar2.f290586b = dVar3;
                        m2.j("MicroMsg.VLogTimeEditPlugin", "time range:" + dVar2, null);
                        TimeCropViewGroup timeCropViewGroupZ2 = f0Var.z();
                        com.tencent.mm.plugin.vlog.model.h1 h1VarA = fc4.a.a(wVar2);
                        a aVar6 = f0Var.f210013t;
                        o.d(aVar6);
                        long jC = aVar6.f290587c.c();
                        a aVar7 = f0Var.f210013t;
                        o.d(aVar7);
                        timeCropViewGroupZ2.b(h1VarA, jC, aVar7.f290587c.b());
                        editorPanelHolder.setShow(true);
                    }
                    TimelineEditorBaseVideoPluginLayout.F(this, null, 1, null);
                } else if (iOrdinal != 106) {
                    switch (iOrdinal) {
                        case 113:
                            if (bundle != null) {
                                kj3.e eVar = bundle.getInt("PARAM_1_INT") == 0 ? kj3.e.f290628m : kj3.e.f290629n;
                                byte[] byteArray = bundle.getByteArray("PARAM_1_BYTEARRAY");
                                o.d(byteArray);
                                kj3.d dVar4 = new kj3.d(eVar, byteArray);
                                yb4.j jVar9 = (yb4.j) j(yb4.j.class);
                                if (jVar9 != null) {
                                    yb4.j.B(jVar9, dVar4, getCurrentTrackTimeRange(), null, 0L, 12, null);
                                    break;
                                }
                            }
                            break;
                        case 114:
                            if (bundle != null && bundle.getByteArray("PARAM_1_BYTEARRAY") != null) {
                                r rVar3 = (r) j(r.class);
                                if (rVar3 != null) {
                                    rVar3.f371975y++;
                                }
                                D();
                                int i17 = bundle.getInt("PARAM_EDIT_TEXT_COLOR", 0);
                                int i18 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT", 0);
                                String string = bundle.getString("PARAM_EDIT_TEXT_FONT");
                                m mVar = (m) j(m.class);
                                if (mVar != null) {
                                    byte[] byteArray2 = bundle.getByteArray("PARAM_1_BYTEARRAY");
                                    o.d(byteArray2);
                                    mVar.B(byteArray2, i17, i18, string);
                                    break;
                                }
                            }
                            break;
                        case 115:
                            if (bundle != null && bundle.getByteArray("PARAM_1_BYTEARRAY") != null) {
                                D();
                                z();
                                r rVar4 = (r) j(r.class);
                                if (rVar4 != null) {
                                    byte[] byteArray3 = bundle.getByteArray("PARAM_1_BYTEARRAY");
                                    o.d(byteArray3);
                                    rVar4.H(byteArray3);
                                    break;
                                }
                            }
                            break;
                        case 116:
                            if (bundle != null) {
                                if (bundle.getByteArray("PARAM_1_BYTEARRAY") != null) {
                                    int i19 = bundle.getInt("PARAM_EDIT_TEXT_COLOR", 0);
                                    int i26 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT", 0);
                                    String string2 = bundle.getString("PARAM_EDIT_TEXT_FONT");
                                    r rVar5 = (r) j(r.class);
                                    if (rVar5 != null) {
                                        byte[] byteArray4 = bundle.getByteArray("PARAM_1_BYTEARRAY");
                                        o.d(byteArray4);
                                        rVar5.J(byteArray4, i19, i26, string2);
                                    }
                                }
                                if (bundle.getLong("PARAM_1_LONG", -1L) >= 0) {
                                    E(Long.valueOf(bundle.getLong("PARAM_1_LONG")));
                                    break;
                                }
                            }
                            break;
                        case 117:
                            if (bundle != null) {
                                int i27 = bundle.getInt("PARAM_1_INT");
                                yb4.j jVar10 = (yb4.j) j(yb4.j.class);
                                if (jVar10 != null) {
                                    jVar10.f433642f.n(i27 == 1 ? kj3.e.f290629n : kj3.e.f290628m);
                                    break;
                                }
                            }
                            break;
                        case 118:
                            TimelineEditorBaseVideoPluginLayout.F(this, null, 1, null);
                            yb4.j jVar11 = (yb4.j) j(yb4.j.class);
                            if (jVar11 != null) {
                                jVar11.f433642f.r();
                                break;
                            }
                            break;
                        default:
                            switch (iOrdinal) {
                                case 134:
                                    yb4.j jVar12 = (yb4.j) j(yb4.j.class);
                                    if (jVar12 != null && (aVar4 = jVar12.f433643g) != null) {
                                        D();
                                        wb4.j jVar13 = (wb4.j) j(wb4.j.class);
                                        if (jVar13 != null) {
                                            jVar13.B(aVar4);
                                            break;
                                        }
                                    }
                                    break;
                                case 135:
                                    if (bundle != null) {
                                        bundle.getLong("PARAM_1_LONG");
                                        yb4.j jVar14 = (yb4.j) j(yb4.j.class);
                                        a aVar8 = jVar14 != null ? jVar14.f433643g : null;
                                        kj3.y yVar = aVar8 instanceof kj3.y ? (kj3.y) aVar8 : null;
                                        if (yVar != null) {
                                            EffectManager effectManager = kb4.g.f288277f;
                                            o.d(effectManager);
                                            ra5.y yVarL = effectManager.l(yVar.f290693h);
                                            if (yVarL != null) {
                                                d dVar5 = yVar.f290587c;
                                                yVarL.b(dVar5.c(), dVar5.b());
                                            }
                                        }
                                        yb4.j jVar15 = (yb4.j) j(yb4.j.class);
                                        if (jVar15 != null) {
                                            jVar15.P();
                                        }
                                        yb4.j jVar16 = (yb4.j) j(yb4.j.class);
                                        if (jVar16 != null) {
                                            jVar16.N(false);
                                        }
                                        u uVar3 = (u) j(u.class);
                                        if (uVar3 != null) {
                                            yb4.j jVar17 = (yb4.j) j(yb4.j.class);
                                            w wVarD = uVar3.D(jVar17 != null ? jVar17.f433642f.getAllTTSData() : null);
                                            if (wVarD != null && (l0Var2 = (l0) j(l0.class)) != null) {
                                                l0.C(l0Var2, wVarD, false, false, 0L, 14, null);
                                            }
                                        }
                                        TimelineEditorBaseVideoPluginLayout.F(this, null, 1, null);
                                        break;
                                    }
                                    break;
                                case 136:
                                    yb4.j jVar18 = (yb4.j) j(yb4.j.class);
                                    if (jVar18 != null) {
                                        jVar18.N(false);
                                    }
                                    TimelineEditorBaseVideoPluginLayout.F(this, null, 1, null);
                                    break;
                                case 137:
                                    yb4.j jVar19 = (yb4.j) j(yb4.j.class);
                                    if (jVar19 != null) {
                                        jVar19.P();
                                    }
                                    yb4.j jVar20 = (yb4.j) j(yb4.j.class);
                                    if (jVar20 != null) {
                                        jVar20.N(false);
                                    }
                                    u uVar4 = (u) j(u.class);
                                    if (uVar4 != null) {
                                        yb4.j jVar21 = (yb4.j) j(yb4.j.class);
                                        w wVarD2 = uVar4.D(jVar21 != null ? jVar21.f433642f.getAllTTSData() : null);
                                        if (wVarD2 != null && (l0Var3 = (l0) j(l0.class)) != null) {
                                            l0.C(l0Var3, wVarD2, false, false, 0L, 14, null);
                                        }
                                    }
                                    TimelineEditorBaseVideoPluginLayout.F(this, null, 1, null);
                                    break;
                                default:
                                    super.l(status, bundle);
                                    break;
                            }
                    }
                } else {
                    H();
                    yb4.j jVar22 = (yb4.j) j(yb4.j.class);
                    a aVar9 = jVar22 != null ? jVar22.f433643g : null;
                    kj3.y yVar2 = aVar9 instanceof kj3.y ? (kj3.y) aVar9 : null;
                    if (yVar2 != null) {
                        EffectManager effectManager2 = kb4.g.f288277f;
                        o.d(effectManager2);
                        ra5.y yVarL2 = effectManager2.l(yVar2.f290693h);
                        if (yVarL2 != null) {
                            d dVar6 = yVar2.f290587c;
                            yVarL2.b(dVar6.c(), dVar6.b());
                        }
                    }
                    yb4.j jVar23 = (yb4.j) j(yb4.j.class);
                    if (jVar23 != null) {
                        jVar23.N(false);
                    }
                    u uVar5 = (u) j(u.class);
                    if (uVar5 != null && (wVar3 = uVar5.f210088h) != null && (l0Var = (l0) j(l0.class)) != null) {
                        l0Var.B(0L, wVar3.k());
                    }
                    TimelineEditorBaseVideoPluginLayout.F(this, null, 1, null);
                }
            } else if (bundle != null && (emojiInfo = (EmojiInfo) bundle.getParcelable("PARAM_EDIT_EMOJI_INFO")) != null) {
                d currentTrackTimeRange = getCurrentTrackTimeRange();
                yb4.j jVar24 = (yb4.j) j(yb4.j.class);
                if (jVar24 != null) {
                    yb4.j.B(jVar24, new kj3.j(emojiInfo, null, null, 6, null), currentTrackTimeRange, null, 0L, 12, null);
                }
            }
        } else if (bundle != null && (jVar = (yb4.j) j(yb4.j.class)) != null) {
            CharSequence charSequence = bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT");
            int i28 = bundle.getInt("PARAM_EDIT_TEXT_COLOR");
            int i29 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT");
            String string3 = bundle.getString("PARAM_EDIT_TEXT_FONT");
            o.d(string3);
            yb4.j.B(jVar, new a0(charSequence, i28, i29, string3, 0, null, 48, null), getCurrentTrackTimeRange(), null, 0L, 12, null);
            TimelineEditorBaseVideoPluginLayout.F(this, null, 1, null);
        }
        l lVar = (l) j(l.class);
        if (lVar != null) {
            lVar.l(status, bundle);
        }
    }

    @Override // com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public boolean onBackPress() {
        super.onBackPress();
        l lVar = (l) j(l.class);
        if (lVar == null) {
            return true;
        }
        Iterator it = lVar.f237279g.entrySet().iterator();
        while (it.hasNext()) {
            ((gc4.k) ((Map.Entry) it.next()).getValue()).d();
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onPause() {
        m2.j("MicroMsg.BasePluginLayout", "onPause", null);
        super.onPause();
        if (this.f166031y != 0) {
            zj0.l0 l0Var = (zj0.l0) n0.c(zj0.l0.class);
            v vVar = (v) n0.c(v.class);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f166031y;
            Map mapDa = ((m7) l0Var).da();
            mapDa.put("out_time", Long.valueOf(jCurrentTimeMillis));
            mapDa.put("stay_time", Long.valueOf(jCurrentTimeMillis2));
            mapDa.put("page_name", "TimelineEditorPlatformVideoUI");
            mapDa.put("page_id", "30038");
            mapDa.put("view_id", "30038");
            ((kq1.a) vVar).Qb("page_out", null, mapDa, 6, false);
            this.f166031y = 0L;
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onResume() {
        m2.j("MicroMsg.BasePluginLayout", "onResume", null);
        super.onResume();
        zj0.l0 l0Var = (zj0.l0) n0.c(zj0.l0.class);
        v vVar = (v) n0.c(v.class);
        this.f166031y = System.currentTimeMillis();
        Map mapDa = ((m7) l0Var).da();
        mapDa.put("in_time", Long.valueOf(this.f166031y));
        mapDa.put("page_name", "TimelineEditorPlatformVideoUI");
        mapDa.put("page_id", "30038");
        mapDa.put("view_id", "30038");
        ((kq1.a) vVar).Qb("page_in", null, mapDa, 6, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x015f  */
    @Override // com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(fn0.b r12) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 619
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorPlatformVideoPluginLayout.q(fn0.b):void");
    }
}
