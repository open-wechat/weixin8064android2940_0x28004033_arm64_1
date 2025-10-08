package com.tencent.mm.ui.transmit;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import b45.a2;
import b45.f1;
import b45.g1;
import b45.h1;
import b45.o0;
import b45.q4;
import b45.r4;
import b45.s1;
import b45.t4;
import b45.v1;
import b45.w1;
import b45.z1;
import bv4.n0;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AppBrandOuterMenuClickReportEvent;
import com.tencent.mm.autogen.events.ReportForwardCdnEvent;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.autogen.events.UpdateForwardMsgIdEvent;
import com.tencent.mm.autogen.mmdata.rpt.AppMsgImageShareStruct;
import com.tencent.mm.autogen.mmdata.rpt.MultiMessageForwardStruct;
import com.tencent.mm.graphics.e;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.modelmulti.BizScreenshotMsgInfo;
import com.tencent.mm.modelmulti.SourceImgInfo;
import com.tencent.mm.modelmulti.WxaInfo;
import com.tencent.mm.modelscan.ScanCodeInfo;
import com.tencent.mm.network.v2;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXEmojiObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.report.h0;
import com.tencent.mm.plugin.appbrand.service.g4;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.model.app.d;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.n2;
import com.tencent.mm.pluginsdk.model.q2;
import com.tencent.mm.pluginsdk.model.t2;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.chatting.j3;
import com.tencent.mm.ui.chatting.s3;
import com.tencent.mm.ui.k1;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.snackbar.j;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import cs.c;
import cu1.h;
import di5.l;
import dl.mt;
import dl.uz;
import dl.w;
import ds.i0;
import dv0.o1;
import dv0.t0;
import dv0.t1;
import dv0.u1;
import dz0.a8;
import dz0.qa;
import dz0.v5;
import f12.a1;
import fk2.f3;
import gz.g;
import hu0.x1;
import ie0.a;
import if3.k;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.o;
import nt0.b2;
import nt0.n8;
import nt0.s9;
import nt0.u6;
import pp2.i;
import pp2.i9;
import pp2.j9;
import qt1.s;
import r53.m3;
import r53.v3;
import rg0.j1;
import rn0.d1;
import rn0.q;
import tv.y;
import tw4.e1;
import tw4.u7;
import uv.f0;
import vj0.b;
import wq4.um2;
import ww.w0;
import xv.z;

/* loaded from: classes7.dex */
public class MsgRetransmitUI extends MMBaseActivity {
    public static final /* synthetic */ int B1 = 0;
    public String D;
    public int F;
    public float G;
    public float H;
    public String I;

    /* renamed from: J */
    public String f197579J;
    public boolean K;
    public int P;
    public String R;
    public String S;
    public int T;

    /* renamed from: f */
    public int f197580f;

    /* renamed from: g */
    public long f197581g;

    /* renamed from: h */
    public String f197582h;

    /* renamed from: i */
    public List f197583i;

    /* renamed from: m */
    public String f197585m;

    /* renamed from: n */
    public ArrayList f197586n;

    /* renamed from: p */
    public int f197588p;

    /* renamed from: x0 */
    public String f197606x0;

    /* renamed from: o */
    public int f197587o = 0;

    /* renamed from: q */
    public String f197591q = null;

    /* renamed from: r */
    public String f197593r = null;

    /* renamed from: s */
    public boolean f197595s = true;

    /* renamed from: t */
    public boolean f197597t = false;

    /* renamed from: u */
    public ProgressDialog f197599u = null;

    /* renamed from: v */
    public ProgressDialog f197601v = null;

    /* renamed from: w */
    public int f197603w = 0;

    /* renamed from: x */
    public int f197605x = 0;

    /* renamed from: y */
    public int f197608y = 0;

    /* renamed from: z */
    public List f197611z = null;
    public boolean A = false;
    public boolean B = false;
    public boolean C = false;
    public int E = -1;
    public boolean L = true;
    public boolean M = true;
    public int N = 0;
    public long Q = 0;
    public boolean U = true;
    public boolean V = false;
    public int W = 0;
    public boolean X = false;
    public boolean Y = true;
    public boolean Z = false;

    /* renamed from: p0 */
    public boolean f197589p0 = false;

    /* renamed from: y0 */
    public final CountDownLatch f197609y0 = new CountDownLatch(1);

    /* renamed from: l1 */
    public boolean f197584l1 = false;

    /* renamed from: p1 */
    public WxaInfo f197590p1 = null;

    /* renamed from: q1 */
    public BizScreenshotMsgInfo f197592q1 = null;

    /* renamed from: r1 */
    public ScanCodeInfo f197594r1 = null;

    /* renamed from: s1 */
    public SourceImgInfo f197596s1 = null;

    /* renamed from: t1 */
    public boolean f197598t1 = false;

    /* renamed from: u1 */
    public String f197600u1 = "";

    /* renamed from: v1 */
    public final q3 f197602v1 = new q3(Looper.getMainLooper());

    /* renamed from: w1 */
    public boolean f197604w1 = false;

    /* renamed from: x1 */
    public boolean f197607x1 = false;

    /* renamed from: y1 */
    public String f197610y1 = "";

    /* renamed from: z1 */
    public String f197612z1 = "";
    public String A1 = "";

    public static void F6(o1 o1Var) {
        n1 n1Var;
        if (o1Var == null || (n1Var = o1Var.f216394a) == null || 522 != n1Var.getType()) {
            return;
        }
        n1 n1Var2 = o1Var.f216394a;
        if (n1Var2 instanceof t0) {
            G6(((t0) n1Var2).f216422g, Long.valueOf(((t0) n1Var2).f216421f));
        }
    }

    public static void G6(String str, Long l16) {
        UpdateForwardMsgIdEvent updateForwardMsgIdEvent = new UpdateForwardMsgIdEvent();
        long jLongValue = l16.longValue();
        uz uzVar = updateForwardMsgIdEvent.f52257g;
        uzVar.f214304a = jLongValue;
        uzVar.f214305b = 0;
        uzVar.f214306c = str;
        updateForwardMsgIdEvent.e();
    }

    public static void V6(i8 i8Var) {
        ReportForwardCdnEvent reportForwardCdnEvent = new ReportForwardCdnEvent();
        reportForwardCdnEvent.f52032g.f212436a = i8Var;
        reportForwardCdnEvent.e();
    }

    public final boolean H6() {
        if (n8.b().F()) {
            return true;
        }
        m2.e("MicroMsg.MsgRetransmitUI", "sdcard is not available, type = " + this.f197580f, null);
        u7.k(this, null);
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:539:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x022a A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:599:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x0819  */
    /* JADX WARN: Removed duplicated region for block: B:787:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:788:0x085f  */
    /* JADX WARN: Removed duplicated region for block: B:893:0x0caa  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x0cd4  */
    /* JADX WARN: Removed duplicated region for block: B:927:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I6(java.lang.String r61) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.transmit.MsgRetransmitUI.I6(java.lang.String):void");
    }

    public final void J6() {
        View viewInflate;
        int i16 = this.f197580f;
        if (i16 == 2 || i16 == 16) {
            String string = getIntent().getExtras().getString(ConstantsAPI.APP_PACKAGE);
            m mVar = new m();
            mVar.field_packageName = string;
            l5.ga().get(mVar, AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
            WXMediaMessage wXMediaMessage = new SendMessageToWX.Req(getIntent().getExtras()).message;
            t4 t4Var = new t4(new w1(this));
            byte[] bArr = wXMediaMessage.thumbData;
            Bitmap bitmapC = bArr == null ? null : x.C(bArr);
            switch (wXMediaMessage.mediaObject.type()) {
                case 1:
                    viewInflate = View.inflate(this, R.layout.in, null);
                    ((TextView) viewInflate.findViewById(R.id.odf)).setText(wXMediaMessage.title);
                    break;
                case 2:
                    viewInflate = View.inflate(this, R.layout.im, null);
                    ((ImageView) viewInflate.findViewById(R.id.o70)).setImageBitmap(bitmapC);
                    ((TextView) viewInflate.findViewById(R.id.odf)).setText(wXMediaMessage.title);
                    break;
                case 3:
                    viewInflate = View.inflate(this, R.layout.il, null);
                    ((ImageView) viewInflate.findViewById(R.id.o70)).setImageBitmap(bitmapC);
                    TextView textView = (TextView) viewInflate.findViewById(R.id.odf);
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.cut);
                    textView.setText(wXMediaMessage.title);
                    textView2.setText(wXMediaMessage.description);
                    break;
                case 4:
                    viewInflate = View.inflate(this, R.layout.il, null);
                    ((ImageView) viewInflate.findViewById(R.id.o70)).setImageBitmap(bitmapC);
                    TextView textView3 = (TextView) viewInflate.findViewById(R.id.odf);
                    TextView textView4 = (TextView) viewInflate.findViewById(R.id.cut);
                    textView3.setText(wXMediaMessage.title);
                    textView4.setText(wXMediaMessage.description);
                    break;
                case 5:
                    viewInflate = View.inflate(this, R.layout.il, null);
                    ((ImageView) viewInflate.findViewById(R.id.o70)).setImageBitmap(bitmapC);
                    TextView textView5 = (TextView) viewInflate.findViewById(R.id.odf);
                    TextView textView6 = (TextView) viewInflate.findViewById(R.id.cut);
                    textView5.setText(wXMediaMessage.title);
                    textView6.setText(wXMediaMessage.description);
                    break;
                case 6:
                    viewInflate = View.inflate(this, R.layout.il, null);
                    ((ImageView) viewInflate.findViewById(R.id.o70)).setImageBitmap(bitmapC);
                    TextView textView7 = (TextView) viewInflate.findViewById(R.id.odf);
                    TextView textView8 = (TextView) viewInflate.findViewById(R.id.cut);
                    textView7.setText(wXMediaMessage.title);
                    textView8.setText(wXMediaMessage.description);
                    break;
                case 7:
                    viewInflate = View.inflate(this, R.layout.il, null);
                    ((ImageView) viewInflate.findViewById(R.id.o70)).setImageBitmap(bitmapC);
                    TextView textView9 = (TextView) viewInflate.findViewById(R.id.odf);
                    TextView textView10 = (TextView) viewInflate.findViewById(R.id.cut);
                    textView9.setText(wXMediaMessage.title);
                    textView10.setText(wXMediaMessage.description);
                    break;
                default:
                    m2.e("MicroMsg.SendAppMessage", "unkown app message type, skipped, type=" + wXMediaMessage.mediaObject.type(), null);
                    return;
            }
            View view = viewInflate;
            ((TextView) view.findViewById(R.id.nec)).setText(((c) ((i0) n0.c(i0.class))).ya(this, mVar));
            t4Var.f12351a = e1.q(this, null, view, getString(R.string.ya), getString(R.string.sg), new q4(t4Var), new r4(t4Var));
        }
    }

    public final void K6() throws Throwable {
        String toUser = (String) this.f197583i.get(0);
        if (!H6()) {
            finish();
            return;
        }
        int i16 = this.f197580f;
        if (i16 != 0) {
            if (i16 != 1) {
                if (i16 == 5) {
                    Q6(toUser, true);
                    return;
                } else if (i16 != 11) {
                    m2.j("MicroMsg.MsgRetransmitUI", "doRetransmitOnSceneShareFromSystemGallery unknown msg type:%d", Integer.valueOf(i16));
                    return;
                }
            }
            if (v2.a(this)) {
                Y6(getIntent(), toUser);
                return;
            } else {
                e1.j(this, R.string.k77, R.string.yv, R.string.x1, R.string.sg, new z1(this, toUser), new a2(this));
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (x8.K0(this.f197582h)) {
            List list = this.f197611z;
            if (list != null) {
                arrayList.addAll(list);
            }
        } else {
            arrayList.add(this.f197582h);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z16 = (this.N <= 0 || !this.M) && this.f197608y != 0 && this.f197595s;
        int i17 = this.W;
        o.g(toUser, "toUser");
        ((rd5.t0) rd5.t0.f344539d).g(new b45.n0(arrayList, b.i0(j1.b().j() + "_ImgShareFromGallery"), r3.g(this, getString(R.string.o0x, 1, Integer.valueOf(arrayList.size())), true, 3, o0.f12229d), toUser, 6, this, z16, i17));
    }

    public final void L6(String str) {
        m2.j("MicroMsg.MsgRetransmitUI", "done isWaitedForRecreateCompressVideo = " + this.f197584l1, null);
        if (this.f197597t && !this.f197584l1) {
            j.b(getString(R.string.fw6), null, this, null, null);
        }
        Intent intent = new Intent();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.addAll(this.f197583i);
        intent.putStringArrayListExtra("SendMsgUsernames", arrayList);
        intent.putExtra("sendResult", 0);
        setResult(-1, intent);
        if (this.U && !this.f197584l1) {
            this.f197602v1.postDelayed(new h1(this), this.f197597t ? 2000L : 0L);
        }
        if (!this.f197595s || this.L) {
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) ChattingUI.class);
        intent2.addFlags(67108864);
        intent2.putExtra("Chat_User", str);
        intent2.putExtra("scene_from", this.W);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        a.d(this, arrayList2.toArray(), "com/tencent/mm/ui/transmit/MsgRetransmitUI", "done", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList2.get(0));
        a.f(this, "com/tencent/mm/ui/transmit/MsgRetransmitUI", "done", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final String M6(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < list.size(); i16++) {
            if (d3.E4((String) list.get(i16))) {
                arrayList.add("group");
            } else {
                arrayList.add("chat");
            }
        }
        return x8.c1(arrayList, ";");
    }

    public final void N6(q qVar, boolean z16) {
        um2 shareObj;
        if (!this.Y || qVar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f197583i);
        long j16 = z16 ? 1L : 2L;
        i iVar = (i) qVar.x(i.class);
        if (iVar == null || (shareObj = iVar.f329481b) == null) {
            return;
        }
        i9 i9Var = (i9) n0.c(i9.class);
        String receiver = x8.c1(arrayList, ";");
        long size = arrayList.size();
        ((a8) i9Var).getClass();
        o.g(shareObj, "shareObj");
        o.g(receiver, "receiver");
        ((f3) ((j9) n0.c(j9.class))).sd(shareObj, 7, j16, receiver, null, size);
    }

    public final boolean O6(byte[] bArr) {
        m2.j("MicroMsg.MsgRetransmitUI", "isImage called, data[0-4]:[%d,%d,%d,%d,%d]", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3]), Byte.valueOf(bArr[4]));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        e.b(bArr, 0, bArr.length, options);
        return options.outWidth >= 0 && options.outHeight >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean P6(final java.lang.String r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.transmit.MsgRetransmitUI.P6(java.lang.String):boolean");
    }

    public final boolean Q6(String str, boolean z16) throws Throwable {
        if (this.f197582h == null) {
            return false;
        }
        EmojiInfo emojiInfoN = ((h) ((g) ((s) n0.c(s.class))).aa()).N(this.f197582h);
        long jL = w6.l(emojiInfoN == null ? this.f197582h : emojiInfoN.X0());
        String strX0 = emojiInfoN == null ? this.f197582h : emojiInfoN.X0();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        x.F(strX0, options);
        boolean z17 = options.outHeight > ho.c.c() || options.outWidth > ho.c.c();
        if (jL > ho.c.a() || z17) {
            Object[] objArr = new Object[2];
            objArr[0] = emojiInfoN == null ? DownloadInfo.FILENAME : emojiInfoN.getMd5();
            objArr[1] = Integer.valueOf(this.f197588p);
            m2.j("MicroMsg.MsgRetransmitUI", "emoji is over size. md5:%s size:%d", objArr);
            this.U = false;
            this.f197597t = false;
            e1.x(this, getString(R.string.bvm), "", getString(R.string.fz1), new g1(this));
            if (this.F == 1) {
                g0.INSTANCE.c(13459, Long.valueOf(jL), 1, emojiInfoN.getMd5(), 1);
            }
            return true;
        }
        if (this.F == 1) {
            g0 g0Var = g0.INSTANCE;
            Object[] objArr2 = new Object[4];
            objArr2[0] = Long.valueOf(jL);
            objArr2[1] = 0;
            objArr2[2] = emojiInfoN == null ? "" : emojiInfoN.getMd5();
            objArr2[3] = 1;
            g0Var.c(13459, objArr2);
        }
        if (!z16) {
            if (emojiInfoN != null && jL > ho.c.e()) {
                j3.e(emojiInfoN, str, null);
                return true;
            }
            if (((h) ((g) ((s) n0.c(s.class))).aa()).X(this, str, this.f197582h, this.f197581g)) {
                return true;
            }
            m2.e("MicroMsg.MsgRetransmitUI", "Retransmit emoji failed.", null);
            return false;
        }
        if (emojiInfoN == null) {
            emojiInfoN = ((h) ((g) ((s) n0.c(s.class))).aa()).N(((h) ((g) ((s) n0.c(s.class))).aa()).J(getApplicationContext(), new WXMediaMessage(new WXEmojiObject(this.f197582h)), ""));
        }
        if (emojiInfoN != null) {
            g0.INSTANCE.c(13459, Long.valueOf(jL), 0, emojiInfoN.getMd5(), 2);
            WxaInfo wxaInfo = this.f197590p1;
            if (wxaInfo != null || this.f197598t1) {
                q qVar = new q();
                qVar.f347415d = "";
                qVar.G = "";
                qVar.f347471r = 1;
                rn0.a aVar = new rn0.a();
                if (wxaInfo != null) {
                    aVar.N = wxaInfo.c();
                }
                aVar.P = this.f197600u1;
                qVar.f(aVar);
                j3.e(emojiInfoN, str, qVar);
                if (this.W == 23) {
                    setResult(-1);
                }
            } else {
                j3.e(emojiInfoN, str, null);
            }
        }
        finish();
        return true;
    }

    public final boolean R6(String str) {
        if (x8.K0(this.f197585m)) {
            return false;
        }
        m2.j("MicroMsg.MsgRetransmitUI", "transfer finder collection to %s", str);
        q qVarU = q.u(this.f197585m);
        if (qVarU == null) {
            return false;
        }
        G6(str, (Long) ((w0) d1.a()).aa(qVarU, "", "", str, "", null, true).second);
        return true;
    }

    public final boolean S6(String str) {
        if (x8.K0(this.f197585m)) {
            return false;
        }
        m2.j("MicroMsg.MsgRetransmitUI", "transfer finder live theme to %s", str);
        q qVarU = q.u(this.f197585m);
        if (qVarU == null) {
            return false;
        }
        G6(str, (Long) com.tencent.mm.pluginsdk.model.app.t0.K(qVarU, "", "", str, "", null, null, "", "", new g73.a(this.f197581g, this.S)).second);
        return true;
    }

    public final void T6(String str, boolean z16, s3 s3Var, boolean z17) {
        if ((this.f197609y0.getCount() > 0) && this.f197601v == null) {
            this.f197584l1 = true;
            this.f197601v = e1.P(a3.f181960a, getString(R.string.yv), getString(R.string.zq), true, true, null);
        }
        ((rd5.t0) rd5.t0.f344539d).q(new v1(this, z16, str, s3Var, z17), "MultiSendMsg");
    }

    public final boolean U6(final String str, String str2) {
        nt0.w1.s();
        if (dv0.v1.a(str)) {
            t1 t1VarA = u1.a(str);
            t1VarA.h(str);
            t1VarA.e(str2);
            t1VarA.i(b2.A(str));
            u6 u6Var = new u6();
            u6Var.f314489d = getIntent().getStringExtra("msg_forward_sns_obj_id");
            u6Var.f314487b = this.f197581g;
            u6Var.f314488c = this.S;
            t1VarA.f(u6Var);
            boolean z16 = this.f197598t1;
            String str3 = this.f197600u1;
            t1VarA.f216442m = z16;
            t1VarA.f216443n = str3;
            t1VarA.c(new l() { // from class: b45.d1$$b
                @Override // di5.l
                public final Object invoke(Object obj) {
                    Long l16 = (Long) obj;
                    int i16 = MsgRetransmitUI.B1;
                    MsgRetransmitUI msgRetransmitUI = this.f12009d;
                    msgRetransmitUI.getClass();
                    long jLongValue = l16.longValue();
                    String str4 = str;
                    i8 i8VarCh = sn0.g0.ch(str4, jLongValue);
                    nt0.u6 u6Var2 = new nt0.u6();
                    u6Var2.f314487b = msgRetransmitUI.f197581g;
                    u6Var2.f314488c = msgRetransmitUI.S;
                    ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).ma(i8VarCh, u6Var2);
                    ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).aa();
                    MsgRetransmitUI.G6(str4, l16);
                    return null;
                }
            });
            return true;
        }
        t1 t1VarA2 = u1.a(str);
        t1VarA2.h(str);
        t1VarA2.e(str2);
        t1VarA2.i(b2.A(str));
        t1VarA2.f216435f = 0;
        t1VarA2.f216438i = 4;
        u6 u6Var2 = new u6();
        u6Var2.f314489d = getIntent().getStringExtra("msg_forward_sns_obj_id");
        u6Var2.f314487b = this.f197581g;
        u6Var2.f314488c = this.S;
        t1VarA2.f(u6Var2);
        boolean z17 = this.f197598t1;
        String str4 = this.f197600u1;
        t1VarA2.f216442m = z17;
        t1VarA2.f216443n = str4;
        o1 o1VarA = t1VarA2.a();
        i8 i8VarCh = sn0.g0.ch(str, o1VarA.f216395b);
        u6 u6Var3 = new u6();
        u6Var3.f314487b = this.f197581g;
        u6Var3.f314488c = this.S;
        ((y) ((f0) n0.c(f0.class))).ma(i8VarCh, u6Var3);
        ((y) ((f0) n0.c(f0.class))).aa();
        o1VarA.a();
        F6(o1VarA);
        return true;
    }

    public final void W6(String str, q qVar, byte[] bArr, i8 i8Var) {
        String str2;
        String str3;
        int i16;
        String str4;
        d dVarG = com.tencent.mm.pluginsdk.model.app.t0.g(qVar.f347459o);
        if (!x8.K0(qVar.f347503z)) {
            dVarG = com.tencent.mm.pluginsdk.model.app.t0.o(i8Var, qVar.f347459o);
        }
        d dVar = dVarG;
        if (dVar == null || (str4 = dVar.field_fileFullPath) == null || str4.equals("")) {
            str2 = "";
        } else {
            if (qVar.f347435i == 6) {
                ((k) ((q70.l) n0.c(q70.l.class))).Ka(i8Var.getMsgId(), i8Var.V0());
            }
            String strE = com.tencent.mm.pluginsdk.model.app.t0.e(com.tencent.mm.pluginsdk.model.app.t0.j(), qVar.f347423f, qVar.f347455n);
            int i17 = qy1.d.g().i("clicfg_attachment_retransmit_copy_link", 1, false, true);
            m2.j("MicroMsg.MsgRetransmitUI", "copyFile, status = " + dVar.field_status + ", linkExpt = " + i17, null);
            if (i17 != 0 && dVar.field_status == 199) {
                w6.d(dVar.field_fileFullPath, strE, true);
            } else {
                w6.c(dVar.field_fileFullPath, strE);
            }
            m2.j("MicroMsg.MsgRetransmitUI", "summerbig send old path[%s], title[%s] attachPath[%s]\uff0c finish[%b]", dVar.field_fileFullPath, qVar.f347423f, strE, Boolean.valueOf(dVar.y0()));
            str2 = strE;
        }
        q qVarI = q.i(qVar);
        qVarI.f347471r = 3;
        if (i8Var != null && qVar.f347435i == 6 && !x8.K0(qVar.f347503z)) {
            ((k) ((q70.l) n0.c(q70.l.class))).Ka(i8Var.getMsgId(), i8Var.V0());
            if (dVar != null && (!w6.k(dVar.field_fileFullPath) || w6.l(dVar.field_fileFullPath) != dVar.field_totalLen)) {
                dm.l lVar = new dm.l();
                lVar.f214947d = "task_MsgRetransmitUI_1";
                lVar.f214949f = new f1(this, dVar, str2, i8Var, qVarI, str, bArr);
                lVar.field_mediaId = x1.b("checkExist", System.currentTimeMillis(), i8Var.V0(), "" + i8Var.getMsgId());
                lVar.field_aesKey = qVarI.S;
                lVar.field_fileType = 19;
                lVar.field_authKey = qVarI.D;
                lVar.f214975z = qVarI.f347503z;
                lVar.field_fullpath = str2;
                if (((wv.l) ((z) n0.c(z.class))).aa(lVar)) {
                    return;
                }
                m2.e("MicroMsg.MsgRetransmitUI", "openim attach download failed before rescend", null);
                return;
            }
        }
        if (x8.K0(str2) && ((i16 = qVar.f347479t) != 0 || qVar.f347447l > 26214400)) {
            m2.j("MicroMsg.MsgRetransmitUI", "summerbig send attachPath is null islargefilemsg[%d], attachlen[%d]", Integer.valueOf(i16), Long.valueOf(qVar.f347447l));
            n8.e().g(new mp4.e(qVar, (String) null, str, new b45.e1(this, qVar, qVarI, str, bArr)));
            return;
        }
        str3 = "";
        Object obj = com.tencent.mm.pluginsdk.model.app.t0.K(qVarI, qVar.f347415d, qVar.G, str, str2, bArr, this.f197579J, "", s9.u(i8Var.G), new g73.a(this.f197581g, this.S)).second;
        if (obj != null) {
            G6(str, (Long) obj);
        }
        if (qVarI.f347435i == 36) {
            boolean zEndsWith = str.endsWith("chatroom");
            String str5 = qVarI.f347439j;
            if (str5 == null) {
                str5 = str3;
            }
            String strEncode = URLEncoder.encode(str5);
            String str6 = qVarI.f347423f;
            if (str6 == null) {
                str6 = str3;
            }
            String strEncode2 = URLEncoder.encode(str6);
            String str7 = qVarI.f347427g;
            if (str7 == null) {
                str7 = str3;
            }
            String strEncode3 = URLEncoder.encode(str7);
            String str8 = qVarI.f347426f2;
            g0.INSTANCE.c(14127, qVarI.f347415d, qVarI.f347430g2, URLEncoder.encode(str8 != null ? str8 : ""), strEncode2, strEncode3, "", strEncode, 0, 1, 1, Integer.valueOf(zEndsWith ? 1 : 0), str, 1, qVar.f347446k2, "");
        }
    }

    public final void X6(String str, List list) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap mapA = k1.a(str);
        if (list.size() > 0) {
            String str2 = (String) list.get(0);
            boolean zE4 = d3.E4(str2);
            if (list.size() != 1 || !zE4 || mapA == null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    SendMsgEvent sendMsgEvent = new SendMsgEvent();
                    mt mtVar = sendMsgEvent.f52094g;
                    mtVar.f213611a = str3;
                    mtVar.f213612b = str;
                    mtVar.f213613c = b2.A(str3);
                    mtVar.f213614d = 0;
                    sendMsgEvent.e();
                }
                return;
            }
            if (dv0.v1.a(str2)) {
                t1 t1VarA = u1.a(str2);
                t1VarA.e(str);
                t1VarA.i(b2.A(str2));
                t1VarA.f216435f = 1;
                t1VarA.f216437h = mapA;
                t1VarA.b();
                return;
            }
            t1 t1VarA2 = u1.a(str2);
            t1VarA2.h(str2);
            t1VarA2.e(str);
            t1VarA2.i(b2.A(str2));
            t1VarA2.f216435f = 1;
            t1VarA2.f216437h = mapA;
            t1VarA2.f216438i = 5;
            t1VarA2.a().a();
        }
    }

    public final void Y6(Intent intent, String str) {
        if (!this.A) {
            Z6(str);
            return;
        }
        this.f197611z.size();
        ArrayList parcelableArrayList = intent.getExtras().getParcelableArrayList("android.intent.extra.STREAM");
        if (parcelableArrayList == null || parcelableArrayList.size() <= 0) {
            finish();
            return;
        }
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            if (this.f197604w1) {
                return;
            } else {
                Z6(str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Z6(java.lang.String r12) {
        /*
            r11 = this;
            r0 = 0
            java.lang.String r1 = "MicroMsg.MsgRetransmitUI"
            java.lang.String r2 = "sendMultiVideo"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            android.content.Intent r0 = r11.getIntent()
            java.lang.String r2 = "KISFileFromCopyTmpPath"
            r3 = 0
            boolean r0 = r0.getBooleanExtra(r2, r3)
            if (r0 == 0) goto L5c
            java.lang.String r0 = r11.f197582h
            java.lang.String r2 = qd3.p.Ba()
            boolean r0 = r0.startsWith(r2)
            if (r0 != 0) goto L45
            java.lang.String r0 = r11.f197582h
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.io.File r3 = r3.getCacheDir()
            java.lang.String r3 = r3.getAbsolutePath()
            r2.append(r3)
            java.lang.String r3 = "/share_img_tmp_"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            boolean r0 = r0.startsWith(r2)
            if (r0 == 0) goto L5c
        L45:
            java.lang.String r0 = r11.f197582h
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "sendMultiVideo, fileName is from shareImgTmpPath:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            android.content.Intent r0 = r11.getIntent()
            java.lang.String r1 = "ImportVideoTempPath"
            java.lang.String r2 = r11.f197582h
            r0.putExtra(r1, r2)
        L5c:
            com.tencent.mm.pluginsdk.model.q2 r0 = new com.tencent.mm.pluginsdk.model.q2
            r5 = 0
            android.content.Intent r6 = r11.getIntent()
            r8 = 1
            b45.i1 r9 = new b45.i1
            r9.<init>(r11)
            r10 = 0
            r3 = r0
            r4 = r11
            r7 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            rd5.u0 r12 = rd5.t0.f344539d
            rd5.t0 r12 = (rd5.t0) r12
            r12.g(r0)
            r12 = 2131756318(0x7f10051e, float:1.914354E38)
            java.lang.String r2 = r11.getString(r12)
            r12 = 2131756357(0x7f100545, float:1.914362E38)
            java.lang.String r3 = r11.getString(r12)
            r4 = 1
            r5 = 1
            b45.j1 r6 = new b45.j1
            r6.<init>(r11, r0)
            r1 = r11
            com.tencent.mm.ui.widget.dialog.r3 r12 = tw4.e1.P(r1, r2, r3, r4, r5, r6)
            r11.f197599u = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.transmit.MsgRetransmitUI.Z6(java.lang.String):void");
    }

    public final void a7(String str, String str2) {
        m2.j("MicroMsg.MsgRetransmitUI", "transferVideo originFullPath = " + str + ", outputFullPath = " + str2, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        PInt pInt = new PInt();
        VideoTransPara videoTransParaA = q2.a(str, pInt, new n2(), null);
        m2.j("MicroMsg.MsgRetransmitUI", "transferVideo, checkRet = " + pInt.value, null);
        int i16 = pInt.value;
        if (i16 == 1) {
            w6.d(str, str2, true);
        } else if (i16 == 0) {
            t2.c(str, str2, videoTransParaA, false, null);
        }
        m2.j("MicroMsg.MsgRetransmitUI", "transferVideo done, duration = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        String stringExtra;
        String str;
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1) {
            ((y) ((f0) n0.c(f0.class))).aa();
        }
        String strEncode = "";
        if (intent != null) {
            stringExtra = intent.getStringExtra("custom_send_text");
            String stringExtra2 = intent.getStringExtra("Select_Conv_User");
            if (!x8.K0(stringExtra2)) {
                this.f197583i = x8.P1(stringExtra2.split(","));
            }
        } else {
            stringExtra = "";
        }
        if (this.V) {
            cp3.g gVarA = cp3.g.a();
            List list = this.f197583i;
            gVarA.getClass();
            String strC1 = x8.c1(list, ";");
            MultiMessageForwardStruct multiMessageForwardStruct = gVarA.f205236a;
            multiMessageForwardStruct.f56440j = multiMessageForwardStruct.b("ToUsername", strC1, true);
            cp3.g.a().f205236a.f56436f = x8.K0(stringExtra) ? 2L : 1L;
        }
        if (i17 == -1) {
            if (i16 != 0) {
                m2.e("MicroMsg.MsgRetransmitUI", "onActivityResult, unknown requestCode = " + i16, null);
                return;
            }
            if (intent.getBooleanExtra("key_is_biz_chat", false)) {
                intent.getLongExtra("key_biz_chat_id", -1L);
            }
            int intExtra = intent.getIntExtra("Retr_Msg_Type", -1);
            if (intExtra != -1) {
                m2.j("MicroMsg.MsgRetransmitUI", "summerbig replace msgType %d->%d", Integer.valueOf(this.f197580f), Integer.valueOf(intExtra));
                this.f197580f = intExtra;
            }
            this.Z = intent.getBooleanExtra("KSendGroupToDo", false);
            intent.getIntExtra("KShowTodoIntroduceView", 0);
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(this.f197580f);
            objArr[1] = Integer.valueOf(this.f197608y);
            objArr[2] = Integer.valueOf(x8.L0(this.f197583i) ? 0 : ((ArrayList) this.f197583i).size());
            m2.j("MicroMsg.MsgRetransmitUI", "summersafecdn onActivityResult doRetransmit msgType[%d], iScene[%d], size[%d]", objArr);
            int i18 = this.f197580f;
            String msgContent = this.f197585m;
            v3 v3Var = (v3) ((com.tencent.mm.plugin.messenger.foundation.x1) ((m3) n0.c(m3.class))).f139960d.get(Integer.valueOf(i18));
            if (v3Var != null) {
                r3 r3VarG = r3.g(this, getString(R.string.zq), true, 3, null);
                String toUserName = (String) ((ArrayList) this.f197583i).get(0);
                s1 s1Var = new s1(this, r3VarG);
                o.g(toUserName, "toUserName");
                o.g(msgContent, "msgContent");
                ((a1) ((qa) n0.c(qa.class))).ya(toUserName, msgContent, new v5(s1Var)).j();
            }
            if (v3Var != null) {
                return;
            }
            I6(stringExtra);
            X6(stringExtra, this.f197583i);
            if (this.V) {
                cp3.g gVarA2 = cp3.g.a();
                gVarA2.c(1);
                MultiMessageForwardStruct multiMessageForwardStruct2 = gVarA2.f205236a;
                multiMessageForwardStruct2.f56439i = 1L;
                multiMessageForwardStruct2.n();
                multiMessageForwardStruct2.k();
                return;
            }
            return;
        }
        String str2 = this.f197585m;
        boolean z16 = x8.f182599a;
        q qVarU = q.u(str2);
        if (qVarU != null && qVarU.f347435i == 5 && (str = qVarU.f347439j) != null) {
            try {
                strEncode = URLEncoder.encode(str, rv.f32703b);
            } catch (UnsupportedEncodingException e16) {
                m2.n("MicroMsg.MsgRetransmitUI", e16, "", new Object[0]);
            }
            g0.INSTANCE.c(13378, strEncode, Long.valueOf(this.Q), Integer.valueOf(this.P), 1, 3);
        } else if (qVarU != null && qVarU.f347435i == 33) {
            AppBrandOuterMenuClickReportEvent appBrandOuterMenuClickReportEvent = new AppBrandOuterMenuClickReportEvent();
            w wVar = appBrandOuterMenuClickReportEvent.f51329g;
            wVar.getClass();
            int i19 = this.T;
            wVar.f214425d = i19;
            if (2 == i19) {
                wVar.f214427f = this.S + ":" + this.R;
            } else {
                wVar.f214427f = this.S;
            }
            wVar.f214426e = qVarU.f347494w2 + 1;
            wVar.f214428g = qVarU.f347426f2;
            wVar.f214422a = qVarU.f347430g2;
            wVar.f214423b = qVarU.f347434h2;
            wVar.f214424c = qVarU.f347498x2;
            wVar.f214429h = 1;
            wVar.f214430i = "";
            wVar.f214431j = x8.i1();
            wVar.f214432k = 3;
            wVar.f214433l = qVarU.f347446k2;
            appBrandOuterMenuClickReportEvent.e();
        }
        if (this.V) {
            cp3.g.a().b();
        }
        if (this.f197607x1) {
            g4 g4Var = (g4) n0.c(g4.class);
            String userName = j1.b().k();
            ((h0) g4Var).getClass();
            o.g(userName, "userName");
            AppMsgImageShareStruct appMsgImageShareStruct = new AppMsgImageShareStruct();
            appMsgImageShareStruct.f52603d = appMsgImageShareStruct.b("Username", userName, true);
            appMsgImageShareStruct.f52604e = 0;
            appMsgImageShareStruct.k();
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x076f  */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2158
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.transmit.MsgRetransmitUI.onCreate(android.os.Bundle):void");
    }
}
