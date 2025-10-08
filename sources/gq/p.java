package gq;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.q6;
import com.tencent.mm.feature.emoji.v3;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.pb;
import com.tencent.mm.ui.widget.dialog.r1;
import vj.b7;
import vj.c7;
import wq4.zv4;

/* loaded from: classes10.dex */
public class p implements k0 {

    /* renamed from: a */
    public int f255244a;

    /* renamed from: b */
    public final iq.j f255245b;

    /* renamed from: c */
    public final iq.c f255246c;

    /* renamed from: d */
    public i8 f255247d;

    /* renamed from: e */
    public com.tencent.mm.pluginsdk.ui.k0 f255248e;

    /* renamed from: f */
    public String f255249f;

    /* renamed from: g */
    public di5.a f255250g;

    /* renamed from: h */
    public int f255251h;

    public p(int i16, iq.j jVar, iq.c cVar) {
        this.f255244a = i16;
        this.f255245b = jVar;
        this.f255246c = cVar;
    }

    public static final void c(p pVar, Context context, IEmojiInfo iEmojiInfo) {
        pVar.getClass();
        b7 b7VarO1 = iEmojiInfo.o1();
        iEmojiInfo.u0(b7.STATUS_UPLOADING);
        EmojiInfo emojiInfo = (EmojiInfo) iEmojiInfo;
        ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).m(emojiInfo);
        emojiInfo.u0(b7VarO1);
        ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().b(emojiInfo.getMd5());
    }

    @Override // gq.j0
    public void a(View view, Context context, int i16, dq.u0 u0Var) {
        IEmojiInfo iEmojiInfoC;
        String localClassName;
        String string;
        di5.a aVar;
        Context context2 = context;
        kotlin.jvm.internal.o.g(context2, "context");
        m2.j("MicroMsg.EmojiPanelClickListener", "onClick: " + i16 + ", " + u0Var, null);
        if (u0Var == null) {
        }
        iq.j jVar = this.f255245b;
        if (jVar != null) {
            jVar.f271895c = this.f255244a;
        }
        iq.c cVar = this.f255246c;
        if (cVar != null) {
            cVar.f271876c = this.f255244a;
        }
        boolean z16 = false;
        int i17 = u0Var.f215402a;
        if (i17 == 0) {
            IEmojiInfo iEmojiInfo = ((dq.g) u0Var).f215331b;
            if (ru1.m.l(iEmojiInfo)) {
                iEmojiInfoC = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().c((EmojiInfo) iEmojiInfo);
                kotlin.jvm.internal.o.f(iEmojiInfoC, "getRandomEmoji(...)");
            } else {
                iEmojiInfoC = iEmojiInfo;
            }
            if (jVar != null) {
                String md52 = iEmojiInfo.getMd5();
                String groupId = iEmojiInfo.getGroupId();
                String strJ1 = iEmojiInfo.j1();
                String strQ = iEmojiInfo.Q();
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16029, md52, groupId, strJ1, strQ, Integer.valueOf(jVar.f271895c), Long.valueOf(jCurrentTimeMillis - jVar.f271893a), Integer.valueOf(jVar.f271894b), Integer.valueOf(jVar.f271896d), Integer.valueOf(jVar.f271897e), 0, Integer.valueOf(i16), Integer.valueOf(jVar.f271898f), 0, 0, Integer.valueOf(jVar.f271899g), jVar.f271900h, Long.valueOf(jCurrentTimeMillis), Long.valueOf(jVar.f271893a), Integer.valueOf(jVar.f271903k), jVar.f271901i, Integer.valueOf(jVar.f271902j));
                jVar.f271894b++;
            }
            i8 i8Var = this.f255247d;
            if (i8Var != null) {
                i8Var.b((EmojiInfo) iEmojiInfoC);
                return;
            }
            return;
        }
        if (i17 == 1) {
            dq.a1 a1Var = (dq.a1) u0Var;
            ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().f(a1Var.f215309b.f17319a);
            String strD = com.tencent.mm.smiley.d1.b().d(a1Var.f215309b.f17319a);
            kotlin.jvm.internal.o.f(strD, "getText(...)");
            boolean z17 = a1Var.f215310c;
            iq.a.f271869a = z17;
            if (cVar != null) {
                String strR = wk5.i0.r(strD, ",", " ", false);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13470, strR, Integer.valueOf(cVar.f271876c), Integer.valueOf(z17 ? 1 : 0), 0, 0, Integer.valueOf(a1Var.f215311d), Integer.valueOf(cVar.f271878e ? 1 : 0), Integer.valueOf(cVar.f271877d), Integer.valueOf(cVar.f271875b), Long.valueOf(jCurrentTimeMillis2 - cVar.f271874a), Long.valueOf(jCurrentTimeMillis2), Long.valueOf(cVar.f271874a), Integer.valueOf(cVar.f271879f), cVar.f271880g);
                cVar.f271875b++;
            }
            com.tencent.mm.pluginsdk.ui.k0 k0Var = this.f255248e;
            if (k0Var != null) {
                k0Var.a(strD);
                return;
            }
            return;
        }
        int i18 = 2;
        if (i17 == 2) {
            if (((ea0.e) ((fa0.e) bv4.n0.c(fa0.e.class))).isTeenMode()) {
                ((ea0.e) ((fa0.e) bv4.n0.c(fa0.e.class))).getClass();
                ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context2);
                return;
            }
            iq.d.f271881a.a(2);
            dq.i0 i0Var = (dq.i0) u0Var;
            zv4 zv4Var = i0Var.f215362c;
            if (zv4Var != null) {
                Activity activityA = mt4.a.a(context);
                vj.v vVar = new vj.v();
                vVar.f383014f = x8.q1(Integer.valueOf(zv4Var.f416409d));
                String str = zv4Var.f416410e;
                if (str == null) {
                    str = "";
                }
                vVar.f383017i = str;
                String str2 = zv4Var.f416411f;
                if (str2 == null) {
                    str2 = "";
                }
                vVar.f383018j = str2;
                String str3 = zv4Var.f416412g;
                if (str3 == null) {
                    str3 = "";
                }
                vVar.f383019k = str3;
                String str4 = zv4Var.f416414i;
                if (str4 == null) {
                    str4 = "";
                }
                vVar.f383021m = str4;
                String str5 = zv4Var.f416415m;
                vVar.f383020l = str5 != null ? str5 : "";
                vVar.f383022n = i0Var.f215364e;
                vVar.f383033y = true;
                if (activityA != null && (localClassName = activityA.getLocalClassName()) != null && wk5.n0.y(localClassName, "AppBrandUI", false)) {
                    z16 = true;
                }
                if (z16) {
                    vVar.f383028t = true;
                }
                vVar.f383171b = true;
                boolean z18 = i0Var.f215363d;
                vVar.f383170a = z18 ? 66 : 65;
                vVar.f383034z = z18 ? 1 : 0;
                q6 q6Var = (q6) bv4.n0.c(q6.class);
                if (q6Var == null) {
                    m2.e("MicroMsg.EmojiPanelClickListener", "emoticon page service not found", null);
                    return;
                }
                if (activityA != null) {
                    context2 = activityA;
                }
                ((v3) q6Var).aa(context2, vVar);
                return;
            }
            return;
        }
        if (i17 == 3) {
            int i19 = ((dq.z) u0Var).f215416b;
            if (i19 == 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11594, 1);
                Intent intent = new Intent();
                if (context2 instanceof pb) {
                    context2 = ((pb) context2).getBaseContext();
                }
                oq4.l.j(context2, "emoji", ".ui.EmojiCustomUI", intent, null);
                return;
            }
            if (i19 == 1 && ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().p()) {
                int i26 = this.f255251h;
                int i27 = ChatFooterPanel.f179466e;
                if (i26 == 1) {
                    i18 = 3;
                } else if (i26 == 2) {
                    i18 = 4;
                } else if (i26 == 3) {
                    i18 = 5;
                }
                su1.i.b(context2, i18, this.f255249f);
                return;
            }
            return;
        }
        if (i17 != 6) {
            if (i17 != 7) {
                if (i17 == 10 && (aVar = this.f255250g) != null) {
                    aVar.invoke();
                    return;
                }
                return;
            }
            if (((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().p()) {
                int i28 = this.f255251h;
                int i29 = ChatFooterPanel.f179466e;
                if (i28 == 1) {
                    i18 = 3;
                } else if (i28 == 2) {
                    i18 = 4;
                } else if (i28 == 3) {
                    i18 = 5;
                }
                su1.i.b(context2, i18, this.f255249f);
                return;
            }
            return;
        }
        IEmojiInfo iEmojiInfo2 = ((dq.g) u0Var).f215331b;
        m2.j("MicroMsg.EmojiPanelClickListener", "penn send capture emoji click emoji: %s status: %d.", iEmojiInfo2.getMd5(), Integer.valueOf(iEmojiInfo2.o0()));
        b7 b7VarO1 = iEmojiInfo2.o1();
        int i36 = b7VarO1 == null ? -1 : h.f255203a[b7VarO1.ordinal()];
        if (i36 == 1) {
            i8 i8Var2 = this.f255247d;
            if (i8Var2 != null) {
                i8Var2.b(iEmojiInfo2);
            }
            iEmojiInfo2.getMd5();
            return;
        }
        if (i36 == 2 || i36 == 3) {
            tw4.e1.S(context2, context2.getString(R.string.bv2));
            return;
        }
        if (i36 == 4) {
            r1 r1Var = new r1(context2);
            r1Var.g(context2.getString(R.string.bux));
            r1Var.m(R.string.c0h);
            r1Var.k(context.getResources().getColor(R.color.a31));
            r1Var.b(new i(iEmojiInfo2));
            r1Var.o();
            return;
        }
        if (i36 != 5) {
            return;
        }
        c7 c7VarZ1 = iEmojiInfo2.z1();
        c7VarZ1.ordinal();
        switch (c7VarZ1.ordinal()) {
            case 1:
            case 2:
            case 3:
            case 4:
                r1 r1Var2 = new r1(context2);
                r1Var2.g(context2.getString(R.string.bv1));
                r1Var2.m(R.string.buz);
                r1Var2.b(new j(this, context2, iEmojiInfo2));
                r1Var2.o();
                break;
            case 5:
                bq.v vVar2 = bq.v.f17352a;
                vVar2.a(false);
                if (!vVar2.c().getBoolean("capture_full", false)) {
                    r1 r1Var3 = new r1(context2);
                    r1Var3.g(context2.getString(R.string.bv1));
                    r1Var3.m(R.string.buz);
                    r1Var3.b(new l(this, context2, iEmojiInfo2));
                    r1Var3.o();
                    break;
                } else {
                    r1 r1Var4 = new r1(context2);
                    r1Var4.g(context2.getString(R.string.c0g));
                    r1Var4.n(context2.getString(R.string.byz));
                    r1Var4.b(new k(context2));
                    r1Var4.o();
                    break;
                }
            case 6:
                r1 r1Var5 = new r1(context2);
                r1Var5.g(context2.getString(R.string.bv1));
                r1Var5.m(R.string.buz);
                r1Var5.b(new m(this, context2, iEmojiInfo2));
                r1Var5.o();
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                if (c7.ERR_LOCAL_FILE == iEmojiInfo2.z1()) {
                    string = context2.getString(R.string.bux);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                } else if (c7.ERR_OVER_SIZE == iEmojiInfo2.z1()) {
                    string = context2.getString(R.string.bvl);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                } else if (c7.ERR_SPAM == iEmojiInfo2.z1()) {
                    string = context2.getString(R.string.bv0);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                } else {
                    string = context2.getString(R.string.buy);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                }
                r1 r1Var6 = new r1(context2);
                r1Var6.g(string);
                r1Var6.m(R.string.c0h);
                r1Var6.k(context.getResources().getColor(R.color.a31));
                r1Var6.b(new n(iEmojiInfo2));
                r1Var6.o();
                break;
            default:
                r1 r1Var7 = new r1(context2);
                r1Var7.g(context2.getString(R.string.bv1));
                r1Var7.m(R.string.buz);
                r1Var7.b(new o(this, context2, iEmojiInfo2));
                r1Var7.o();
                break;
        }
    }

    @Override // gq.j0
    public void b(View view, Context context, int i16, dq.u0 u0Var) {
        kotlin.jvm.internal.o.g(context, "context");
    }

    public /* synthetic */ p(int i16, iq.j jVar, iq.c cVar, int i17, kotlin.jvm.internal.i iVar) {
        this(i16, (i17 & 2) != 0 ? null : jVar, (i17 & 4) != 0 ? null : cVar);
    }
}
