package l73;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecordOperationEvent;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.fav.ui.q5;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import dl.hq;
import dl.iq;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import pa0.m4;
import r53.i3;
import rg0.j1;
import rt.z;
import v55.s0;
import vj.k9;
import wq4.s95;
import wq4.zk0;
import x90.x;

/* loaded from: classes7.dex */
public abstract class i {

    /* renamed from: a */
    public static final /* synthetic */ int f296399a = 0;

    static {
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.raw.app_brand_app_default_icon_for_tail;
        int iB = is4.a.b(a3.f181960a, 20);
        int iB2 = is4.a.b(a3.f181960a, 20);
        fVar.f417289j = iB;
        fVar.f417290k = iB2;
        fVar.f417299t = true;
        fVar.f417281b = true;
        fVar.f417280a = true;
        fVar.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x01c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(android.content.Context r7, l73.m r8, com.tencent.mm.ui.tools.l2 r9, com.tencent.mm.storage.i8 r10, rn0.q r11) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l73.i.a(android.content.Context, l73.m, com.tencent.mm.ui.tools.l2, com.tencent.mm.storage.i8, rn0.q):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x01dd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x01fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(android.content.Context r18, l73.m r19, com.tencent.mm.ui.tools.l2 r20, com.tencent.mm.storage.i8 r21) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 571
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l73.i.b(android.content.Context, l73.m, com.tencent.mm.ui.tools.l2, com.tencent.mm.storage.i8):boolean");
    }

    public static boolean c() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_msg_quote_fourth_stage_switch, 1) == 1;
    }

    public static String d(i8 i8Var, String str) {
        e2 e2VarG0;
        if (i8Var == null || i8Var.getMsgId() <= 0) {
            m2.e("MicroMsg.msgquote.MsgQuoteHelp", "msginfo empty", null);
            return str;
        }
        String strC = s0.c(i8Var);
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(strC, true);
        String strF0 = d3VarN != null ? d3VarN.F0() : "";
        if (x8.K0(strF0) && d3.E4(i8Var.V0()) && (e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(i8Var.V0())) != null) {
            String strI0 = e2VarG0.I0(strC);
            if (!x8.K0(strI0)) {
                strF0 = strI0;
            }
        }
        if (x8.K0(strF0) && d3VarN != null) {
            strF0 = d3VarN.S0();
        }
        if (x8.K0(strF0) && d3VarN != null) {
            strF0 = d3VarN.y0();
        }
        return x8.K0(strF0) ? str : strF0;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String e(com.tencent.mm.storage.i8 r5, boolean r6) {
        /*
            java.lang.String r0 = ""
            if (r5 != 0) goto L5
            return r0
        L5:
            java.lang.String r1 = v55.s0.c(r5)
            java.lang.Class<r53.i3> r2 = r53.i3.class
            wg0.a r2 = rg0.j1.s(r2)
            r53.i3 r2 = (r53.i3) r2
            com.tencent.mm.plugin.messenger.foundation.u1 r2 = (com.tencent.mm.plugin.messenger.foundation.u1) r2
            com.tencent.mm.storage.o3 r2 = r2.fa()
            r3 = 1
            com.tencent.mm.storage.d3 r2 = r2.n(r1, r3)
            if (r6 == 0) goto L2b
            if (r2 == 0) goto L2b
            java.lang.String r3 = r2.F0()
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L2b
            goto L2c
        L2b:
            r3 = r0
        L2c:
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r4 == 0) goto L5f
            java.lang.String r4 = r5.V0()
            boolean r4 = com.tencent.mm.storage.d3.E4(r4)
            if (r4 == 0) goto L5f
            java.lang.Class<ao1.f> r4 = ao1.f.class
            wg0.a r4 = rg0.j1.s(r4)
            ao1.f r4 = (ao1.f) r4
            zn1.a r4 = (zn1.a) r4
            com.tencent.mm.storage.f2 r4 = r4.a()
            java.lang.String r5 = r5.V0()
            com.tencent.mm.storage.e2 r5 = r4.G0(r5)
            if (r5 == 0) goto L5f
            java.lang.String r5 = r5.I0(r1)
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r4 != 0) goto L5f
            r3 = r5
        L5f:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r5 == 0) goto L7d
            if (r2 == 0) goto L7d
            java.lang.String r3 = r2.S0()
            if (r6 == 0) goto L7d
            if (r3 == 0) goto L79
            java.lang.String r5 = r3.trim()
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L7d
        L79:
            java.lang.String r3 = r2.y0()
        L7d:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r5 == 0) goto L84
            goto L85
        L84:
            r1 = r3
        L85:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: l73.i.e(com.tencent.mm.storage.i8, boolean):java.lang.String");
    }

    public static String f(rn0.q qVar) {
        String strTrim;
        String str;
        RecordOperationEvent recordOperationEvent = new RecordOperationEvent();
        hq hqVar = recordOperationEvent.f52012g;
        hqVar.f213060a = 0;
        hqVar.f213061b = qVar.f347428g0;
        recordOperationEvent.e();
        iq iqVar = recordOperationEvent.f52013h;
        s95 s95Var = iqVar.f213178a;
        strTrim = "";
        if (s95Var == null) {
            return "";
        }
        LinkedList linkedList = s95Var.f409735f;
        Iterator it = linkedList.iterator();
        boolean z16 = false;
        int i16 = 0;
        String strReplaceAll = null;
        while (it.hasNext()) {
            zk0 zk0Var = (zk0) it.next();
            if (!q5.e(zk0Var) || x8.K0(zk0Var.G1) || !zk0Var.G1.equals("WeNoteHtmlFile")) {
                int i17 = zk0Var.I;
                if (i17 != 1) {
                    if (i17 == 2) {
                        i16++;
                    }
                } else if (!z16) {
                    String str2 = zk0Var.f416081f;
                    if (!x8.K0(str2)) {
                        if (!x8.K0(str2.replaceAll("\n", "").trim())) {
                            strReplaceAll = zk0Var.f416081f.replaceAll("&lt;", "<").replaceAll("&gt;", ">");
                        }
                        z16 = true;
                    }
                }
            }
        }
        if (strReplaceAll != null) {
            String[] strArrSplit = strReplaceAll.split("\n", 2);
            ArrayList arrayList = new ArrayList();
            if (strArrSplit.length > 0) {
                for (String str3 : strArrSplit) {
                    if (str3.length() > 0) {
                        arrayList.add(str3);
                    }
                }
            }
            strTrim = ((arrayList.size() == 1 && linkedList.size() == 2) ? "" : i16 > 0 ? (String) arrayList.get(0) : (String) arrayList.get(0)).trim();
        }
        if (strTrim.isEmpty() && (str = iqVar.f213178a.f409734e) != null) {
            String[] strArrSplit2 = str.split("\n");
            if (strArrSplit2.length > 0) {
                strTrim = strArrSplit2[0];
                m2.j("MicroMsg.msgquote.MsgQuoteHelp", "get from event.result.recordInfo.desc", null);
            }
        }
        return strTrim != null ? strTrim.replaceAll("&lt;", "<").replaceAll("&gt;", ">") : strTrim;
    }

    public static l g(Context context, float f16, i8 i8Var, i8 i8Var2, MsgQuoteItem msgQuoteItem) throws Resources.NotFoundException {
        if (i8Var2 == null) {
            return new l(false, "", 0);
        }
        m73.b bVarO0 = ((j73.e) ((o50.e) n0.c(o50.e.class))).ga().O0(i8Var2.V0(), i8Var2.P0());
        if (i8Var2.getMsgId() == 0 && msgQuoteItem.f140681d == 0) {
            return new l(false, context.getString(R.string.gzj), 0);
        }
        if ((bVarO0 != null && bVarO0.field_status == 1) || i8Var2.V2()) {
            return new l(false, context.getString(R.string.h03), 0);
        }
        StringBuilder sb6 = new StringBuilder();
        x xVar = (x) n0.c(x.class);
        String str = msgQuoteItem.f140685h;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String strD = d(i8Var2, str);
        ((w90.e) xVar).getClass();
        sb6.append((CharSequence) a0.j(context, strD, f16));
        sb6.append("\uff1a");
        int length = sb6.length();
        String strJ = j(context, i8Var2.getType(), i8Var2.getType() == 34 ? i8Var2.j() : i8Var2.X1(), i8Var2.J0() == 1);
        if (bVarO0 == null) {
            m2.e("MicroMsg.msgquote.MsgQuoteHelp", "getShowSummary() msgQuote is null", null);
            if (x8.K0(sb6.toString())) {
                return new l(false, "", 0);
            }
        }
        if (x8.K0(strJ)) {
            Drawable drawableI = i(context, i8Var2);
            if (drawableI != null) {
                return new l(true, ((w90.e) ((x) n0.c(x.class))).da(context, sb6, drawableI, true), length);
            }
        } else {
            Drawable drawableI2 = i(context, i8Var2);
            if (drawableI2 != null) {
                x xVar2 = (x) n0.c(x.class);
                ((w90.e) ((x) n0.c(x.class))).getClass();
                SpannableString spannableStringJ = a0.j(context, strJ, f16);
                ((w90.e) xVar2).getClass();
                return new l(true, a0.b(context, sb6, spannableStringJ, drawableI2, true, true), length);
            }
            ((w90.e) ((x) n0.c(x.class))).getClass();
            sb6.append((CharSequence) a0.j(context, strJ, f16));
        }
        return new l(true, sb6, length);
    }

    public static Drawable h(Context context, int i16, qn4.c cVar) throws Resources.NotFoundException {
        if (cVar == null) {
            return null;
        }
        if (context == null) {
            context = a3.f181960a;
        }
        switch (i16) {
            case 34:
                Drawable drawableE = gk.e(context, R.raw.icons_outlined_quote_voice, context.getResources().getColor(R.color.BW_BG_5A));
                drawableE.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                return drawableE;
            case 42:
            case 66:
                Drawable drawableE2 = gk.e(context, R.raw.icons_outlined_me, context.getResources().getColor(R.color.BW_BG_5A));
                drawableE2.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                return drawableE2;
            case 48:
                Drawable drawableE3 = gk.e(context, R.raw.icons_outlined_quote_location, context.getResources().getColor(R.color.BW_BG_5A));
                drawableE3.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                return drawableE3;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 1048625:
            case 419430449:
            case 436207665:
            case 754974769:
            case 805306417:
            case 822083633:
            case 855638065:
            case 973078577:
            case 975175729:
            case 979370033:
            case 1040187441:
            case 1174405169:
            case 1241514033:
            case 1409286193:
            case 1426063409:
            case 1442840625:
                if (cVar.m() == null) {
                    return null;
                }
                bn4.b bVarM = cVar.m();
                int integer = bVarM.getInteger(bVarM.f437858d + 6);
                if (integer != 3) {
                    if (integer != 4 && integer != 5) {
                        if (integer == 6) {
                            Drawable drawableE4 = gk.e(context, R.raw.icons_outlined_document, context.getResources().getColor(R.color.BW_BG_5A));
                            drawableE4.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                            return drawableE4;
                        }
                        if (integer != 50) {
                            if (integer != 51) {
                                if (integer != 68) {
                                    if (integer != 69 && integer != 105) {
                                        if (integer != 106) {
                                            if (integer != 2000) {
                                                if (integer == 2001) {
                                                    bn4.b bVarM2 = cVar.m();
                                                    Drawable drawableE5 = "1001".equals(((hn4.b) bVarM2.getCustom(bVarM2.f17155e + 31)).p()) ? gk.e(context, R.raw.icons_outlined_accounts, context.getResources().getColor(R.color.BW_BG_5A)) : gk.e(context, R.raw.icons_outlined_envelopes, context.getResources().getColor(R.color.BW_BG_5A));
                                                    drawableE5.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                                                    return drawableE5;
                                                }
                                                switch (integer) {
                                                    case 24:
                                                        Drawable drawableE6 = gk.e(context, R.raw.icons_outlined_quote_pencil, context.getResources().getColor(R.color.BW_BG_5A));
                                                        drawableE6.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                                                        return drawableE6;
                                                    case 33:
                                                    case 36:
                                                    case 44:
                                                    case 48:
                                                        Drawable drawableE7 = gk.e(context, R.raw.icons_outlined_quote_mini_program, context.getResources().getColor(R.color.BW_BG_5A));
                                                        drawableE7.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                                                        return drawableE7;
                                                    case 60:
                                                        Drawable drawableE8 = gk.e(context, R.raw.icons_outlined_live, context.getResources().getColor(R.color.BW_BG_5A));
                                                        drawableE8.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                                                        return drawableE8;
                                                    case 63:
                                                    case 65:
                                                    case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                                                    case 129:
                                                        break;
                                                    case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                                                        break;
                                                    case 92:
                                                        bn4.b bVarM3 = cVar.m();
                                                        jn4.c cVar2 = (jn4.c) bVarM3.getCustom(bVarM3.f17155e + 47);
                                                        if (cVar2 == null) {
                                                            return null;
                                                        }
                                                        k9 k9Var = (k9) n0.c(k9.class);
                                                        int type = cVar2.getType();
                                                        ((m4) k9Var).getClass();
                                                        boolean zM = x74.l.m(type);
                                                        int i17 = R.raw.music_regular;
                                                        if (!zM && x74.l.g(type)) {
                                                            i17 = R.raw.icons_outlined_voice_new;
                                                        }
                                                        if (i17 == 0) {
                                                            return null;
                                                        }
                                                        Drawable drawableE9 = gk.e(context, i17, context.getResources().getColor(R.color.BW_BG_5A));
                                                        drawableE9.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                                                        return drawableE9;
                                                    case 101:
                                                        break;
                                                    case 113:
                                                        break;
                                                    case 120:
                                                        Drawable drawableE10 = gk.e(context, R.raw.icons_outlined_video, context.getResources().getColor(R.color.BW_BG_5A));
                                                        drawableE10.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                                                        return drawableE10;
                                                    case TXLiveConstants.PLAY_EVT_CHANGE_ROTATION /* 2011 */:
                                                        break;
                                                    default:
                                                        return null;
                                                }
                                            }
                                            Drawable drawableE11 = gk.e(context, R.raw.icons_outlined_accounts, context.getResources().getColor(R.color.BW_BG_5A));
                                            drawableE11.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                                            return drawableE11;
                                        }
                                    }
                                }
                                Drawable drawableE12 = gk.e(context, R.raw.icons_outlined_quote_link, context.getResources().getColor(R.color.BW_BG_5A));
                                drawableE12.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                                return drawableE12;
                            }
                            Drawable drawableE13 = gk.e(context, R.raw.icons_outlined_video, context.getResources().getColor(R.color.BW_BG_5A));
                            drawableE13.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                            return drawableE13;
                        }
                        Drawable drawableE14 = gk.e(context, R.raw.icons_outlined_me, context.getResources().getColor(R.color.BW_BG_5A));
                        drawableE14.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                        return drawableE14;
                    }
                    Drawable drawableE15 = gk.e(context, R.raw.icons_outlined_quote_link, context.getResources().getColor(R.color.BW_BG_5A));
                    drawableE15.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                    return drawableE15;
                }
                Drawable drawableE16 = gk.e(context, R.raw.icons_filled_music_new, context.getResources().getColor(R.color.BW_BG_5A));
                drawableE16.setBounds(0, 0, is4.a.a(context, 16.0f), is4.a.a(context, 16.0f));
                return drawableE16;
            default:
                return null;
        }
    }

    public static Drawable i(Context context, i8 i8Var) {
        if (i8Var == null) {
            return null;
        }
        if (context == null) {
            context = a3.f181960a;
        }
        String strX1 = i8Var.X1();
        if (x8.K0(strX1)) {
            return null;
        }
        qn4.c cVar = new qn4.c();
        cVar.fromXml(strX1);
        return h(context, i8Var.getType(), cVar);
    }

    public static String j(Context context, int i16, String str, boolean z16) throws Resources.NotFoundException {
        String strK = k(context, i16, str, z16);
        return !x8.K0(strK) ? strK.replace('\n', ' ') : strK;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x039f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String k(android.content.Context r16, int r17, java.lang.String r18, boolean r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1672
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l73.i.k(android.content.Context, int, java.lang.String, boolean):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:389:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x0718  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String l(android.content.Context r19, com.tencent.mm.plugin.msgquote.model.MsgQuoteItem r20, com.tencent.mm.storage.i8 r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 2134
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l73.i.l(android.content.Context, com.tencent.mm.plugin.msgquote.model.MsgQuoteItem, com.tencent.mm.storage.i8, boolean, boolean):java.lang.String");
    }

    public static boolean m(i8 i8Var) {
        d3 d3VarN;
        return (i8Var == null || (d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(i8Var.V0(), true)) == null || d3.F3(i8Var.V0()) || d3VarN.o2()) ? false : true;
    }

    public static boolean n(String str, Context context) {
        return (str == null || str.equals("") || str.equals(context.getResources().getString(R.string.gzt))) ? false : true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0049 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int o(com.tencent.mm.storage.i8 r8) {
        /*
            r0 = -1
            if (r8 != 0) goto L4
            return r0
        L4:
            int r1 = r8.getType()
            r2 = 12
            r3 = 3
            r4 = 2
            r5 = 4
            r6 = 6
            r7 = 1
            switch(r1) {
                case 3: goto L5b;
                case 13: goto L5b;
                case 23: goto L5b;
                case 33: goto L5b;
                case 39: goto L5b;
                case 42: goto L5a;
                case 43: goto L59;
                case 44: goto L59;
                case 47: goto L58;
                case 48: goto L57;
                case 49: goto L18;
                case 62: goto L59;
                case 66: goto L5a;
                case 1048625: goto L18;
                case 268435505: goto L5b;
                case 436207665: goto L18;
                case 754974769: goto L18;
                case 771751985: goto L5a;
                case 805306417: goto L18;
                case 822083633: goto L18;
                case 939524145: goto L5a;
                case 973078577: goto L18;
                case 974127153: goto L18;
                case 975175729: goto L18;
                case 1040187441: goto L17;
                case 1090519089: goto L18;
                case 1140850737: goto L18;
                case 1157627953: goto L5a;
                case 1174405169: goto L18;
                case 1224736817: goto L18;
                case 1241514033: goto L18;
                case 1409286193: goto L17;
                case 1426063409: goto L16;
                case 1442840625: goto L13;
                default: goto L12;
            }
        L12:
            goto L5c
        L13:
            r8 = 13
            return r8
        L16:
            return r2
        L17:
            return r6
        L18:
            java.lang.String r8 = r8.j()
            rn0.q r8 = rn0.q.u(r8)
            if (r8 == 0) goto L5c
            int r1 = r8.f347435i
            if (r1 == r3) goto L56
            if (r1 == r5) goto L55
            r3 = 9
            r4 = 5
            if (r1 == r4) goto L54
            if (r1 == r6) goto L52
            r5 = 92
            if (r1 == r5) goto L56
            r5 = 93
            if (r1 == r5) goto L51
            switch(r1) {
                case 8: goto L50;
                case 33: goto L4d;
                case 36: goto L4d;
                case 44: goto L4d;
                case 48: goto L4d;
                case 51: goto L4a;
                case 63: goto L4a;
                case 65: goto L4a;
                case 74: goto L52;
                case 76: goto L56;
                case 82: goto L4d;
                case 88: goto L4a;
                case 101: goto L49;
                case 106: goto L4a;
                case 113: goto L4a;
                case 120: goto L46;
                case 129: goto L4a;
                case 2001: goto L3b;
                default: goto L3a;
            }
        L3a:
            goto L5c
        L3b:
            java.lang.String r0 = "1001"
            java.lang.String r8 = r8.f347461o1
            boolean r8 = r0.equals(r8)
            if (r8 != 0) goto L49
            return r4
        L46:
            r8 = 14
            return r8
        L49:
            return r3
        L4a:
            r8 = 8
            return r8
        L4d:
            r8 = 10
            return r8
        L50:
            return r7
        L51:
            return r2
        L52:
            r8 = 7
            return r8
        L54:
            return r3
        L55:
            return r4
        L56:
            return r6
        L57:
            return r3
        L58:
            return r7
        L59:
            return r4
        L5a:
            return r5
        L5b:
            return r7
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l73.i.o(com.tencent.mm.storage.i8):int");
    }

    public static Bitmap p(Context context, Bitmap bitmap, int i16, int i17) throws Resources.NotFoundException {
        if (bitmap == null || bitmap.isRecycled()) {
            m2.e("MicroMsg.msgquote.MsgQuoteHelp", "scaleQuoteImage in bitmap is null", null);
            return null;
        }
        float f16 = i17 / i16;
        int iE = lk.e(context, R.dimen.d7);
        int iE2 = lk.e(context, R.dimen.db);
        if (f16 > 0.0f && f16 < 0.5d) {
            iE2 = (int) (iE / f16);
        } else if (f16 < 0.5d || f16 >= 1.0f) {
            if (f16 >= 1.0f && f16 < 2.0f) {
                iE = (int) (iE2 / f16);
            } else if (f16 >= 2.0f) {
                iE2 = (int) (iE * f16);
            } else {
                iE = 0;
                iE2 = 0;
            }
            int i18 = iE;
            iE = iE2;
            iE2 = i18;
        } else {
            iE = (int) (iE2 * f16);
        }
        if (iE <= 0 || iE2 <= 0) {
            return null;
        }
        return Bitmap.createScaledBitmap(bitmap, iE2, iE, true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:268:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean q(final android.content.Context r20, l73.m r21, com.tencent.mm.ui.tools.l2 r22, final com.tencent.mm.storage.i8 r23, final boolean r24) {
        /*
            Method dump skipped, instructions count: 1464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l73.i.q(android.content.Context, l73.m, com.tencent.mm.ui.tools.l2, com.tencent.mm.storage.i8, boolean):boolean");
    }

    public static void r(ImageView imageView) {
        imageView.setClipToOutline(true);
        imageView.setBackgroundResource(R.drawable.apz);
    }

    public static void s(ImageView imageView, String str) {
        if (x8.K0(str)) {
            imageView.setImageDrawable(a3.f181960a.getResources().getDrawable(R.drawable.bhm));
        } else {
            ((w) ((z) n0.c(z.class))).aa(imageView, str);
        }
    }

    public static void t(ImageView imageView, String str) {
        if (x8.K0(str)) {
            imageView.setImageDrawable(a3.f181960a.getResources().getDrawable(R.drawable.bgo));
        } else {
            ((w) ((z) n0.c(z.class))).ga(imageView, str);
        }
    }
}
