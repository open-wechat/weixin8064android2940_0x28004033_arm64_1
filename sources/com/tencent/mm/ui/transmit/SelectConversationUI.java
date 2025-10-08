package com.tencent.mm.ui.transmit;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.os.ResultReceiver;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import b32.g1;
import b45.a4;
import b45.b3;
import b45.e3;
import b45.f3;
import b45.g3;
import b45.g4;
import b45.h3;
import b45.h4;
import b45.i3;
import b45.i4;
import b45.j4;
import b45.k3;
import b45.k4;
import b45.l3;
import b45.l4;
import b45.m3;
import b45.m4;
import b45.n3;
import b45.o7;
import b45.p3;
import b45.q3;
import b45.r7;
import b45.s2;
import b45.s3;
import b45.t2;
import b45.u2;
import b45.u3;
import b45.v2;
import b45.v3;
import b45.w2;
import b45.x2;
import b45.x3;
import b45.y2;
import b45.y3;
import b45.z2;
import b45.z3;
import bv4.n0;
import c30.i;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavInitConfirmDialogContentEvent;
import com.tencent.mm.autogen.events.RecordOperationEvent;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.o0;
import com.tencent.mm.plugin.finder.view.ah;
import com.tencent.mm.plugin.finder.view.ih;
import com.tencent.mm.plugin.finder.view.xg;
import com.tencent.mm.plugin.finder.view.zg;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;
import com.tencent.mm.pluginsdk.model.app.ReportUtil$ReportArgs;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import com.tencent.mm.pluginsdk.ui.tools.i0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sendtowework.BaseDataToWeWork;
import com.tencent.mm.sendtowework.TextData;
import com.tencent.mm.storage.b8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.e8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.mm.ui.chatting.t3;
import com.tencent.mm.ui.chatting.w3;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.SelectContactUI;
import com.tencent.mm.ui.contact.e5;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.contact.item.q1;
import com.tencent.mm.ui.contact.j3;
import com.tencent.mm.ui.contact.n4;
import com.tencent.mm.ui.contact.o4;
import com.tencent.mm.ui.contact.o6;
import com.tencent.mm.ui.contact.u8;
import com.tencent.mm.ui.contact.z4;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.f0;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.xa;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wework.api.IWWAPI;
import d05.j0;
import d30.c0;
import d35.l2;
import d35.s;
import dl.hq;
import dl.w9;
import ds2.t;
import dw4.d1;
import dz0.a7;
import dz0.p7;
import e45.b1;
import ez0.c;
import f50.l;
import fj0.e;
import i45.z0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import m00.k0;
import mx0.a0;
import mx0.b0;
import nt0.b2;
import nt0.kc;
import nt0.n8;
import nt0.qc;
import nt0.s1;
import nt0.w1;
import nt0.x1;
import oe2.o1;
import ox0.i2;
import p53.t0;
import p53.u0;
import pp2.a6;
import pp2.f4;
import pp2.f5;
import pp2.g;
import pp2.h;
import pp2.k;
import pp2.m;
import pp2.n;
import pp2.o;
import qo4.l1;
import rg0.a2;
import rg0.j1;
import rn0.q;
import s00.p0;
import s00.x0;
import s63.d;
import tw4.a;
import tw4.e1;
import tw4.f;
import v52.d5;
import vr.y1;
import wq4.k94;
import wq4.m52;
import wq4.po0;
import wq4.q04;
import wq4.s95;
import wq4.sm2;
import wq4.vi2;
import wq4.vm2;
import wt0.d0;
import wt0.q0;
import xb5.y;
import xp4.e4;
import xp4.h1;
import y40.b;
import yb1.j;
import zc1.l0;

@a2
@a(19)
@Deprecated
/* loaded from: classes7.dex */
public class SelectConversationUI extends MMBaseSelectContactUI {

    /* renamed from: v2 */
    public static final int f197614v2 = h5.g(1, 2);
    public boolean B1;
    public ReportUtil$ReportArgs C1;
    public RelativeLayout D;
    public BaseDataToWeWork D1;
    public RelativeLayout E;
    public int E1;
    public LinearLayout F;
    public int F1;
    public ImageView G;
    public long G1;
    public TextView H;
    public String H1;
    public TextView I;
    public ArrayList I1;
    public List J1;
    public String K1;
    public String L1;
    public i8 M1;
    public String N1;
    public int O1;
    public String R1;
    public o6 V1;
    public boolean W1;
    public List X1;
    public String Y1;
    public String Z1;

    /* renamed from: a2 */
    public int f197616a2;

    /* renamed from: b2 */
    public String f197617b2;

    /* renamed from: f2 */
    public long f197621f2;

    /* renamed from: h2 */
    public int f197623h2;

    /* renamed from: i2 */
    public int f197624i2;

    /* renamed from: l1 */
    public int f197627l1;

    /* renamed from: n2 */
    public r3 f197630n2;

    /* renamed from: p0 */
    public int f197632p0;

    /* renamed from: u1 */
    public String f197643u1;

    /* renamed from: v1 */
    public String f197645v1;

    /* renamed from: x0 */
    public long f197647x0;

    /* renamed from: y0 */
    public String f197649y0;

    /* renamed from: J */
    public boolean f197615J = false;
    public boolean K = false;
    public boolean L = false;
    public boolean M = false;
    public boolean N = false;
    public boolean P = false;
    public boolean Q = false;
    public boolean R = false;
    public boolean S = false;
    public boolean T = false;
    public boolean U = false;
    public boolean V = false;
    public boolean W = false;
    public boolean X = false;
    public int Y = 0;
    public boolean Z = false;

    /* renamed from: p1 */
    public boolean f197633p1 = false;

    /* renamed from: q1 */
    public boolean f197635q1 = false;

    /* renamed from: r1 */
    public boolean f197637r1 = false;

    /* renamed from: s1 */
    public int f197639s1 = -1;

    /* renamed from: t1 */
    public long f197641t1 = -1;

    /* renamed from: w1 */
    public Boolean f197646w1 = Boolean.FALSE;

    /* renamed from: x1 */
    public boolean f197648x1 = false;

    /* renamed from: y1 */
    public boolean f197650y1 = false;

    /* renamed from: z1 */
    public List f197651z1 = null;
    public Map A1 = null;
    public boolean P1 = false;
    public String Q1 = null;
    public String S1 = null;
    public String T1 = null;
    public String U1 = null;

    /* renamed from: c2 */
    public int f197618c2 = 0;

    /* renamed from: d2 */
    public boolean f197619d2 = false;

    /* renamed from: e2 */
    public boolean f197620e2 = false;

    /* renamed from: g2 */
    public int f197622g2 = 0;

    /* renamed from: j2 */
    public boolean f197625j2 = false;

    /* renamed from: k2 */
    public boolean f197626k2 = false;

    /* renamed from: l2 */
    public boolean f197628l2 = false;

    /* renamed from: m2 */
    public boolean f197629m2 = true;

    /* renamed from: o2 */
    public long f197631o2 = 0;

    /* renamed from: p2 */
    public int f197634p2 = 0;

    /* renamed from: q2 */
    public final boolean f197636q2 = dc.k();

    /* renamed from: r2 */
    public final boolean f197638r2 = dc.j();

    /* renamed from: s2 */
    public String f197640s2 = "";

    /* renamed from: t2 */
    public final MenuItem.OnMenuItemClickListener f197642t2 = new g4(this);

    /* renamed from: u2 */
    public final MenuItem.OnMenuItemClickListener f197644u2 = new h4(this);

    public static String A7(Context context, String str, String str2) throws Resources.NotFoundException {
        d3 d3VarQ = ((o3) n8.b().r()).q(str);
        String string = context.getResources().getString(R.string.vb);
        if (d3VarQ == null) {
            return string;
        }
        b8 b8VarP3 = ((k8) n8.b().v()).P3(str2);
        int i16 = b8VarP3.f183275q;
        Set set = b2.f314095a;
        if (d3.C3(i16) || d3VarQ.o2()) {
            return (d3VarQ.q2() && (b8VarP3.f183278t == 0)) ? context.getResources().getString(R.string.v_) : context.getResources().getString(R.string.mgi);
        }
        return d3.d4(str) ? E7(context, d3VarQ) : d3.g4(str) ? context.getResources().getString(R.string.va) : context.getResources().getString(R.string.vb);
    }

    public static String E7(Context context, d3 d3Var) {
        String strMa = ((i2) ((b0) n0.c(b0.class))).ma(d3Var.V0(), "openim_card_type_name", a0.TYPE_WORDING);
        return TextUtils.isEmpty(strMa) ? context.getResources().getString(R.string.vb) : String.format("[%s]", strMa);
    }

    /* JADX WARN: Removed duplicated region for block: B:312:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0329  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void n7(final com.tencent.mm.ui.transmit.SelectConversationUI r22, com.tencent.wework.api.IWWAPI.WWAppType r23) {
        /*
            Method dump skipped, instructions count: 922
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.transmit.SelectConversationUI.n7(com.tencent.mm.ui.transmit.SelectConversationUI, com.tencent.wework.api.IWWAPI$WWAppType):void");
    }

    public final Bitmap B7() {
        i8 i8Var = this.M1;
        if (i8Var == null) {
            return null;
        }
        String strI0 = i8Var.I0();
        ((i) ((c0) n0.c(c0.class))).getClass();
        Bitmap bitmapB6 = c2.ya().b6(this.M1, strI0);
        if (bitmapB6 == null) {
            return bitmapB6;
        }
        try {
            int orientationInDegree = Exif.fromFile(strI0).getOrientationInDegree();
            if (orientationInDegree < 0) {
                orientationInDegree = 0;
            }
            return x.s0(bitmapB6, orientationInDegree);
        } catch (Throwable th6) {
            m2.n("MicroMsg.SelectConversationUI", th6, "unexpected exception.", new Object[0]);
            return bitmapB6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String C7(int r8) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.transmit.SelectConversationUI.C7(int):java.lang.String");
    }

    public final String D7() {
        String stringExtra = getIntent().getStringExtra("KSendWording");
        return x8.K0(stringExtra) ? getString(R.string.ya) : stringExtra;
    }

    public final Bitmap F7() {
        t0 t0Var = (t0) n0.c(t0.class);
        i8 i8Var = this.M1;
        String strLb = ((b) t0Var).lb(i8Var, i8Var.I0(), false);
        if (strLb != null) {
            return x.O(strLb, 1080, TAVExporter.VIDEO_EXPORT_WIDTH, true);
        }
        String str = this.S1;
        if (!c.a(str)) {
            return x.O(str, 1080, TAVExporter.VIDEO_EXPORT_WIDTH, true);
        }
        ((e50.i) ((l) n0.c(l.class))).getClass();
        return d.p(str);
    }

    public final void G7(Intent intent, Intent intent2) throws ClassNotFoundException {
        Objects.toString(intent2);
        intent2.setExtrasClassLoader(getClass().getClassLoader());
        intent2.putExtras(intent.getExtras());
        startActivityForResult(intent2, 2);
        f.a(getContext(), intent2);
    }

    public final void H7(h1 h1Var, String str) throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bundle bundle;
        String string;
        String str2;
        boolean z16;
        String str3;
        vm2 vm2Var;
        m52 m52Var;
        h1 h1Var2 = h1Var;
        View viewInflate = null;
        switch (this.F1) {
            case 0:
            case 16:
                Bitmap bitmapB7 = B7();
                if (bitmapB7 == null && this.S1 != null) {
                    Bitmap bitmapE0 = x.e0(this.S1, 140, 140, is4.a.g(a3.f181960a));
                    int orientationInDegree = Exif.fromFile(this.S1).getOrientationInDegree();
                    if (orientationInDegree < 0) {
                        orientationInDegree = 0;
                    }
                    bitmapB7 = x.s0(bitmapE0, orientationInDegree);
                }
                h1Var2.d(bitmapB7, 3);
                break;
            case 1:
                h1Var2.d(F7(), 2);
                break;
            case 2:
            case 10:
                q qVarU = q.u(this.R1);
                if (this.M1.w2() && qVarU == null) {
                    qVarU = q.u(this.R1);
                }
                if (qVarU == null) {
                    if (this.T1 != null) {
                        String string2 = getResources().getString(R.string.zi);
                        String str4 = this.T1;
                        StringBuffer stringBuffer = new StringBuffer(string2);
                        stringBuffer.append(str4);
                        h1Var2.i(stringBuffer.toString());
                        break;
                    }
                } else {
                    String strReplaceAll = qVarU.f347423f;
                    if (w3.b(this.M1, this.f197639s1)) {
                        string = getResources().getString(R.string.kq);
                    } else {
                        int i16 = qVarU.f347435i;
                        if (i16 == 5) {
                            string = getResources().getString(R.string.za);
                        } else if (i16 == 6) {
                            string = getResources().getString(R.string.uv);
                        } else if (i16 == 24) {
                            string = getResources().getString(R.string.x0);
                            RecordOperationEvent recordOperationEvent = new RecordOperationEvent();
                            hq hqVar = recordOperationEvent.f52012g;
                            hqVar.f213060a = 0;
                            hqVar.f213061b = qVarU.f347428g0;
                            recordOperationEvent.e();
                            s95 s95Var = recordOperationEvent.f52013h.f213178a;
                            if (s95Var != null) {
                                str2 = s95Var.f409734e;
                                String str5 = qVarU.f347427g;
                                boolean z17 = x8.f182599a;
                                if (str2 == null) {
                                    str2 = str5;
                                }
                            } else {
                                str2 = null;
                            }
                            strReplaceAll = !x8.K0(str2) ? str2.replaceAll("\n", " ") : str2;
                        } else if (i16 == 19) {
                            string = getResources().getString(R.string.xv);
                        } else if (qVarU.q()) {
                            i0 i0Var = (i0) qVarU.x(i0.class);
                            if (i0Var != null) {
                                ((i) ((c0) n0.c(c0.class))).getClass();
                                o0 o0VarYa = c2.ya();
                                i8 i8Var = this.M1;
                                String strP3 = o0VarYa.p3(i8Var, i8Var.I0(), true);
                                w6.k(strP3);
                                w6.k(this.Q1);
                                if (x8.K0(strP3) || !w6.k(strP3)) {
                                    strP3 = this.Q1;
                                }
                                h1Var2.c(e4.b(this, strP3, qVarU, i0Var));
                                h1Var2.h(false);
                                break;
                            } else {
                                string = getResources().getString(R.string.wn);
                            }
                        } else {
                            int i17 = qVarU.f347435i;
                            if (i17 == 93) {
                                x74.a aVar = (x74.a) qVarU.x(x74.a.class);
                                if (aVar != null) {
                                    ((i) ((c0) n0.c(c0.class))).getClass();
                                    o0 o0VarYa2 = c2.ya();
                                    i8 i8Var2 = this.M1;
                                    String strP32 = o0VarYa2.p3(i8Var2, i8Var2.I0(), true);
                                    if (!x8.K0(strP32)) {
                                        w6.k(strP32);
                                    }
                                    i8 i8Var3 = this.M1;
                                    View viewInflate2 = View.inflate(this, R.layout.cmx, null);
                                    TingCategoryView tingCategoryView = (TingCategoryView) viewInflate2.findViewById(R.id.o9e);
                                    tingCategoryView.setContainerBackgroundColor(getResources().getColor(R.color.d));
                                    tingCategoryView.g(x74.d.b(this, aVar, qVarU, i8Var3));
                                    h1Var2.c(viewInflate2);
                                    h1Var2.h(false);
                                    break;
                                } else {
                                    string = getResources().getString(R.string.yu);
                                }
                            } else if (i17 == 118) {
                                string = getResources().getString(R.string.mjc);
                            } else if (i17 == 4) {
                                string = getResources().getString(R.string.zi);
                            } else if (i17 == 8) {
                                string = getResources().getString(R.string.th);
                            } else if (i17 == 44) {
                                string = x8.K0(qVarU.f347491w) ? getResources().getString(R.string.yk) : x8.z1(getResources().getString(R.string.ts), qVarU.f347491w);
                            } else if (i17 == 33 || i17 == 36 || i17 == 48) {
                                int i18 = qVarU.f347438i2;
                                if (i18 == 2 || i18 == 3 || i17 == 36 || i17 == 48) {
                                    int i19 = qVarU.f347454m2;
                                    if (qVarU.r(false)) {
                                        bundle = new Bundle();
                                        bundle.putInt("key_biz", i19);
                                        bundle.putString("key_footer_text_default", qVarU.f347491w);
                                        bundle.putString("key_footer_text", qVarU.l(getContext(), false));
                                        bundle.putString("key_footer_icon", qVarU.f347502y2);
                                    } else if (qVarU.f347435i == 48) {
                                        bundle = new Bundle();
                                        bundle.putBoolean("is_video", true);
                                        bundle.putString("key_footer_icon", qVarU.f347502y2);
                                        bundle.putString("key_footer_text", qVarU.f347491w);
                                    } else {
                                        m2.s("MicroMsg.SelectConversationUI", "fake native share msg biz invalidate, biz: %d.", Integer.valueOf(i19));
                                        bundle = null;
                                    }
                                    View viewAa = ((j) ((vt0.n0) n0.c(vt0.n0.class))).aa(this, bundle, str == null ? false : b2.W(str), new l3(this));
                                    h1Var2.c(viewAa);
                                    h1Var2.g(Boolean.TRUE);
                                    h1Var2.h(false);
                                    ((i) ((c0) n0.c(c0.class))).getClass();
                                    o0 o0VarYa3 = c2.ya();
                                    i8 i8Var4 = this.M1;
                                    String strP33 = o0VarYa3.p3(i8Var4, i8Var4.I0(), true);
                                    String strA = l0.a(this);
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putString(ConstantsKinda.INTENT_LITEAPP_APPID, qVarU.f347434h2);
                                    bundle2.putString("msg_id", String.format("%d-%d", Integer.valueOf(qVarU.f347494w2), 0));
                                    bundle2.putInt("msg_pkg_type", qVarU.f347494w2);
                                    bundle2.putInt("pkg_version", 0);
                                    if (!x8.K0(strP33)) {
                                        bundle2.putString("image_url", "file://" + strP33);
                                    }
                                    rn0.a aVar2 = (rn0.a) qVarU.x(rn0.a.class);
                                    if (aVar2 != null) {
                                        bundle2.putBoolean("is_dynamic_page", aVar2.f347162b);
                                        bundle2.putString("cache_key", aVar2.f347163c);
                                        bundle2.putInt("sub_type", aVar2.f347182v);
                                    }
                                    bundle2.putString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, qVarU.f347423f);
                                    bundle2.putString("msg_path", qVarU.f347426f2);
                                    ((j) ((vt0.n0) n0.c(vt0.n0.class))).sa(strA, viewAa, bundle2, null);
                                    h1Var2.f425982e = new m3(this, strA, viewAa);
                                    break;
                                } else {
                                    string = getResources().getString(R.string.kq);
                                }
                            } else {
                                string = (i17 == 53 || i17 == 57) ? "" : i17 == 101 ? getResources().getString(R.string.za) : getResources().getString(R.string.ic);
                            }
                        }
                    }
                    if (qVarU.f347435i == 48) {
                        string = getResources().getString(R.string.ve);
                    }
                    int i26 = qVarU.f347435i;
                    if (i26 == 46) {
                        h1Var2.d(B7(), 2);
                    } else if (i26 == 69) {
                        lv2.a aVar3 = (lv2.a) qVarU.x(lv2.a.class);
                        if (aVar3 != null) {
                            h1Var2.i(getResources().getString(R.string.vd) + aVar3.f300859c);
                            if (!x8.K0(aVar3.f300858b)) {
                                String str6 = aVar3.f300858b;
                                com.tencent.mm.ui.widget.dialog.a aVar4 = h1Var2.f425979b.f198396b;
                                aVar4.f198334r = str6;
                                aVar4.U = 8;
                            }
                        }
                    } else {
                        h1Var2.i(string + (strReplaceAll != null ? strReplaceAll : ""));
                        String str7 = qVarU.f347499y;
                        if (str7 != null) {
                            com.tencent.mm.ui.widget.dialog.a aVar5 = h1Var2.f425979b.f198396b;
                            aVar5.f198334r = str7;
                            aVar5.U = 8;
                        }
                    }
                    if (this.f197650y1 && 10 == this.F1 && this.B1) {
                        com.tencent.mm.modelstat.b.b(this.M1, 8);
                        break;
                    }
                }
                break;
            case 3:
                if (this.U1 != null) {
                    StringBuffer stringBuffer2 = new StringBuffer(getResources().getString(R.string.uv));
                    stringBuffer2.append(this.U1);
                    h1Var2.i(stringBuffer2.toString());
                    break;
                }
                break;
            case 4:
                h1Var2.i(this.R1);
                h1Var2.f425979b.f198396b.Q = 2;
                break;
            case 5:
                if (x8.K0(this.N1)) {
                    String strI0 = this.M1.I0();
                    if (x8.K0(strI0)) {
                        h1Var2.e(this.S1);
                        break;
                    } else {
                        h1Var2.e(strI0);
                        break;
                    }
                } else {
                    h1Var2.e(this.N1);
                    break;
                }
            case 8:
                b8 b8VarP3 = ((k8) n8.b().v()).P3(this.R1);
                this.f197643u1 = b8VarP3.f183259a;
                this.f197645v1 = b8VarP3.f183260b;
                int i27 = b8VarP3.f183275q;
                Set set = b2.f314095a;
                this.f197646w1 = Boolean.valueOf(d3.C3(i27));
                L7(h1Var2, this.f197643u1);
                break;
            case 9:
                h1Var2.i(getContext().getString(R.string.vz) + ((k8) n8.b().v()).S7(this.R1).f183344e);
                break;
            case 11:
                h1Var2.d(F7(), 2);
                break;
            case 12:
                List list = t3.f(getContext()).f52012g.f213072m;
                String string3 = getContext().getString(R.string.i25, Integer.valueOf(list != null ? list.size() : 0));
                StringBuffer stringBuffer3 = new StringBuffer(getResources().getString(R.string.wk));
                stringBuffer3.append(string3);
                h1Var2.i(stringBuffer3.toString());
                break;
            case 13:
                String str8 = t3.f(getContext()).f52013h.f213183f.f385528d;
                boolean z18 = x8.f182599a;
                String str9 = str8 != null ? str8 : "";
                StringBuffer stringBuffer4 = new StringBuffer(getResources().getString(R.string.wl));
                stringBuffer4.append(str9);
                h1Var2.i(stringBuffer4.toString());
                if (this.f197650y1 && this.B1) {
                    com.tencent.mm.modelstat.b.b(this.M1, 8);
                    break;
                }
                break;
            case 18:
            case 36:
            case 42:
                String str10 = this.R1;
                boolean z19 = x8.f182599a;
                pp2.i iVar = (pp2.i) q.u(str10).x(pp2.i.class);
                if (iVar != null) {
                    ij0.f fVar = new ij0.f();
                    fVar.f270468b = true;
                    fVar.f270467a = true;
                    fVar.f270477k = true;
                    ij0.i iVarA = fVar.a();
                    View viewInflate3 = View.inflate(this, R.layout.cmz, null);
                    View viewFindViewById = viewInflate3.findViewById(R.id.edt);
                    e.f229622b.c(iVar.f(), (ImageView) viewFindViewById.findViewById(R.id.e_e), iVarA);
                    TextView textView = (TextView) viewFindViewById.findViewById(R.id.bnp);
                    x90.x xVar = (x90.x) n0.c(x90.x.class);
                    String strG = iVar.g();
                    ((w90.e) xVar).getClass();
                    textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, strG));
                    ImageView imageView = (ImageView) viewFindViewById.findViewById(R.id.bnk);
                    imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_channel, is4.a.d(imageView.getContext(), R.color.a7)));
                    ImageView imageView2 = (ImageView) viewFindViewById.findViewById(R.id.g41);
                    ImageView imageView3 = (ImageView) viewFindViewById.findViewById(R.id.fs2);
                    ImageIndicatorView imageIndicatorView = (ImageIndicatorView) viewFindViewById.findViewById(R.id.bnn);
                    TextView textView2 = (TextView) viewFindViewById.findViewById(R.id.ebv);
                    ImageView imageView4 = (ImageView) viewFindViewById.findViewById(R.id.bne);
                    View viewFindViewById2 = viewFindViewById.findViewById(R.id.fsk);
                    View viewFindViewById3 = viewFindViewById.findViewById(R.id.eb5);
                    if (iVar.f329481b.getInteger(5) == 1) {
                        imageView2.setVisibility(8);
                        TextView textView3 = (TextView) viewFindViewById.findViewById(R.id.g3z);
                        x90.x xVar2 = (x90.x) n0.c(x90.x.class);
                        String string4 = iVar.f329481b.getString(4);
                        ((w90.e) xVar2).getClass();
                        textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string4));
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                    } else {
                        if (iVar.f329481b.getList(7).size() > 0) {
                            ((f5) n0.c(f5.class)).getClass();
                            b32.l.f11570a.d(((sm2) iVar.f329481b.getList(7).get(0)).getString(2), imageView2, o1.C);
                        }
                        textView2.setVisibility(8);
                    }
                    if (iVar.f329481b.getInteger(5) == 4 || iVar.f329481b.getInteger(5) == 6) {
                        imageView3.setVisibility(0);
                        if (imageIndicatorView != null) {
                            imageIndicatorView.setVisibility(8);
                        }
                    } else if (iVar.f329481b.getInteger(5) == 2) {
                        imageView3.setVisibility(8);
                        if (imageIndicatorView != null) {
                            imageIndicatorView.setVisibility(0);
                            imageIndicatorView.f160785e = iVar.f329481b.getInteger(6);
                        }
                    } else {
                        imageView3.setVisibility(8);
                        if (imageIndicatorView != null) {
                            imageIndicatorView.setVisibility(8);
                        }
                    }
                    if ((iVar.f329481b.getInteger(25) & 4) > 0 && viewFindViewById2 != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/ui/transmit/SelectConversationUI", "initFinderObjectDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMsgContentFinderObject;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/transmit/SelectConversationUI", "initFinderObjectDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMsgContentFinderObject;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    if (((a7) ((k0) n0.c(k0.class))).sa() == 1) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/ui/transmit/SelectConversationUI", "initFinderObjectDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMsgContentFinderObject;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewFindViewById3, "com/tencent/mm/ui/transmit/SelectConversationUI", "initFinderObjectDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMsgContentFinderObject;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        if (imageIndicatorView != null) {
                            imageIndicatorView.f160789i = R.color.BW_100_Alpha_0_3;
                            imageIndicatorView.f160788h = R.color.an;
                        }
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/ui/transmit/SelectConversationUI", "initFinderObjectDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMsgContentFinderObject;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(viewFindViewById3, "com/tencent/mm/ui/transmit/SelectConversationUI", "initFinderObjectDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMsgContentFinderObject;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    int dimension = (int) getContext().getResources().getDimension(R.dimen.jf);
                    sm2 sm2Var = !iVar.f329481b.getList(7).isEmpty() ? (sm2) iVar.f329481b.getList(7).get(0) : null;
                    LinearLayout linearLayout = (LinearLayout) viewInflate3.findViewById(R.id.bnh);
                    if (sm2Var != null) {
                        float f16 = dimension;
                        int i28 = (int) ((sm2Var.getFloat(4) * f16) / sm2Var.getFloat(3));
                        int i29 = (int) ((f16 * 4.0f) / 3.0f);
                        if (dimension > i28) {
                            imageView2.setLayoutParams(new FrameLayout.LayoutParams(i29, dimension));
                            if (linearLayout != null) {
                                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                                layoutParams.width = i29;
                                linearLayout.setLayoutParams(layoutParams);
                            }
                            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                        } else {
                            imageView2.setLayoutParams(new FrameLayout.LayoutParams(dimension, i29));
                            if (linearLayout != null) {
                                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                                layoutParams2.width = dimension;
                                linearLayout.setLayoutParams(layoutParams2);
                            }
                            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                        }
                    } else {
                        imageView2.setLayoutParams(new FrameLayout.LayoutParams(dimension, dimension));
                        viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                    }
                    int dimension2 = (int) getContext().getResources().getDimension(R.dimen.cn);
                    int iA = tp2.b.a(iVar.f329481b);
                    String strB = tp2.b.b(iVar.f329481b);
                    ((f5) n0.c(f5.class)).getClass();
                    g1.f11555a.c(textView, dimension2, imageView4, iA, strB);
                    if (linearLayout != null) {
                        hn.b.b(linearLayout, R.drawable.aci, R.drawable.ach);
                    }
                    h1Var2 = h1Var;
                    h1Var2.c(viewInflate3);
                    z16 = false;
                } else {
                    z16 = false;
                }
                h1Var2.h(z16);
                break;
            case 19:
                String str11 = this.R1;
                boolean z26 = x8.f182599a;
                f4 f4Var = (f4) q.u(str11).x(f4.class);
                if (f4Var != null) {
                    h1Var2.i(getString(R.string.uy) + f4Var.f329445b);
                    break;
                }
                break;
            case 20:
                String str12 = this.R1;
                boolean z27 = x8.f182599a;
                h hVar = (h) q.u(str12).x(h.class);
                if (hVar != null) {
                    h1Var2.i(getString(R.string.v1) + hVar.f329465e);
                    break;
                }
                break;
            case 21:
            case 25:
                String str13 = this.R1;
                boolean z28 = x8.f182599a;
                n nVar = (n) q.u(str13).x(n.class);
                if (nVar != null && nVar.f329516b != null) {
                    String string5 = getString(R.string.ux);
                    if (nVar.f329516b.getInteger(1) == 1) {
                        str3 = string5 + getString(R.string.f8m, nVar.f329516b.getString(0));
                    } else if (nVar.f329516b.getInteger(1) == 4) {
                        str3 = string5 + nVar.f329516b.getString(3);
                    } else {
                        str3 = string5 + nVar.f329516b.getString(0);
                    }
                    h1Var2.i(str3);
                    break;
                }
                break;
            case 22:
                String str14 = this.R1;
                boolean z29 = x8.f182599a;
                pp2.f fVar2 = (pp2.f) q.u(str14).x(pp2.f.class);
                if (fVar2 != null) {
                    View viewInflate4 = View.inflate(this, R.layout.cmy, null);
                    TextView textView4 = (TextView) viewInflate4.findViewById(R.id.obc);
                    a6 a6Var = (a6) viewInflate4.findViewById(R.id.dz4);
                    a6Var.setItemViewWidth(is4.a.b(viewInflate4.getContext(), 70));
                    LinkedList list2 = fVar2.f329444b.getList(3);
                    List listSubList = list2.subList(0, Math.min(4, list2.size()));
                    LinkedList linkedList = new LinkedList();
                    for (int i36 = 0; i36 < listSubList.size(); i36++) {
                        q04 q04Var = new q04();
                        q04Var.set(0, (String) fVar2.f329444b.getList(3).get(i36));
                        q04Var.set(18, (String) fVar2.f329444b.getList(4).get(i36));
                        q04Var.set(19, q04Var.getString(18));
                        q04Var.set(1, q04Var.getString(0));
                        linkedList.add(q04Var);
                    }
                    ((dz0.w6) ((f5) n0.c(f5.class))).getClass();
                    a6Var.setAdapter(new on2.e(linkedList, false));
                    textView4.setText(fVar2.f329444b.getString(1));
                    h1Var2.c(viewInflate4);
                }
                h1Var2.h(false);
                break;
            case 23:
            case 29:
            case 31:
                String str15 = this.R1;
                boolean z36 = x8.f182599a;
                pp2.c cVar = (pp2.c) q.u(str15).x(pp2.c.class);
                if (cVar != null) {
                    h1Var2.c(J7(cVar));
                }
                h1Var2.h(false);
                break;
            case 26:
                String str16 = this.R1;
                boolean z37 = x8.f182599a;
                o oVar = (o) q.u(str16).x(o.class);
                if (oVar != null) {
                    h1Var2.c(K7(oVar));
                }
                h1Var2.h(false);
                break;
            case 27:
            case 32:
                String str17 = this.R1;
                boolean z38 = x8.f182599a;
                pp2.e eVar = (pp2.e) q.u(str17).x(pp2.e.class);
                if (eVar != null && ((po0) eVar.f329422b.getCustom(6)) != null) {
                    String string6 = getString(R.string.ux);
                    h1Var2.i(eVar.f329422b.getInteger(1) == 7 ? string6 + ((dz0.w6) ((f5) n0.c(f5.class))).Ta((po0) eVar.f329422b.getCustom(6)) : string6 + eVar.f329422b.getString(0));
                    break;
                }
                break;
            case 28:
                String str18 = this.R1;
                boolean z39 = x8.f182599a;
                k kVar = (k) q.u(str18).x(k.class);
                if (kVar != null && (vm2Var = kVar.f329492b) != null) {
                    h1Var2.i(vm2Var.getString(2));
                    break;
                }
                break;
            case 30:
                String str19 = this.R1;
                boolean z46 = x8.f182599a;
                pp2.l lVar = (pp2.l) q.u(str19).x(pp2.l.class);
                if (lVar != null) {
                    f5 f5Var = (f5) n0.c(f5.class);
                    vi2 vi2Var = lVar.f329499b;
                    ((dz0.w6) f5Var).getClass();
                    zg zgVar = ah.f123806a;
                    if (vi2Var != null) {
                        viewInflate = View.inflate(this, R.layout.cn6, null);
                        kotlin.jvm.internal.o.d(viewInflate);
                        zgVar.b(viewInflate, vi2Var);
                    }
                    h1Var2.c(viewInflate);
                }
                h1Var2.h(false);
                break;
            case 33:
            case 37:
                String str20 = this.R1;
                boolean z47 = x8.f182599a;
                m mVar = (m) q.u(str20).x(m.class);
                if (mVar != null) {
                    ((dz0.w6) ((f5) n0.c(f5.class))).getClass();
                    h1Var2.c(ih.f124358a.a(this, mVar));
                    break;
                }
                break;
            case 35:
                String str21 = this.R1;
                boolean z48 = x8.f182599a;
                h hVar2 = (h) q.u(str21).x(h.class);
                if (hVar2 != null) {
                    h1Var2.i(getString(R.string.v0) + hVar2.f329465e);
                    break;
                }
                break;
            case 38:
                String str22 = this.R1;
                boolean z49 = x8.f182599a;
                pp2.d dVar = (pp2.d) q.u(str22).x(pp2.d.class);
                if (dVar != null && (m52Var = dVar.f329419b) != null) {
                    String string7 = m52Var.getString(0);
                    h1Var2.i(string7 != null ? string7 : "");
                    break;
                }
                break;
            case 39:
                String str23 = this.R1;
                boolean z56 = x8.f182599a;
                pp2.e eVar2 = (pp2.e) q.u(str23).x(pp2.e.class);
                if (eVar2 != null) {
                    h1Var2.i(getString(R.string.ux) + eVar2.f329422b.getString(0));
                    break;
                }
                break;
            case 40:
                q qVarU2 = q.u(this.R1);
                g gVar = (g) qVarU2.x(g.class);
                if (gVar != null) {
                    String tail = qVarU2.f347435i == 119 ? getString(R.string.nq0) : getString(R.string.nec);
                    ((dz0.w6) ((f5) n0.c(f5.class))).getClass();
                    kotlin.jvm.internal.o.g(tail, "tail");
                    h1Var2.c(xg.f125317a.a(this, gVar.f329451b, tail));
                }
                h1Var2.h(false);
                break;
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        if (i16 == 1) {
            this.f197651z1.remove(str);
            ((HashMap) this.A1).remove(str);
            S6().notifyDataSetChanged();
            List list = this.f197651z1;
            o6 o6Var = this.V1;
            if (o6Var != null) {
                o6Var.A(list);
            }
            W7();
        }
    }

    public final void I7(h1 h1Var) {
        int i16;
        int i17 = this.F1;
        if (i17 != 0 && i17 != 1) {
            if (i17 != 2) {
                if (i17 == 3) {
                    h1Var.b(new a4(this));
                    return;
                }
                if (i17 == 4) {
                    h1Var.b(new b45.o3(this));
                    return;
                }
                if (i17 != 16) {
                    switch (i17) {
                        case 9:
                            if (n8.b().v() != null) {
                                e8 e8VarS7 = ((k8) n8.b().v()).S7(this.R1);
                                h1Var.b(new q3(this, e8VarS7, e8VarS7.f183344e));
                                break;
                            }
                            break;
                        case 12:
                            t3.f(getContext());
                            break;
                        case 13:
                            h1Var.b(new z3(this));
                            break;
                    }
                    return;
                }
            }
            String str = this.R1;
            boolean z16 = x8.f182599a;
            q qVarU = q.u(str);
            if (qVarU == null) {
                return;
            }
            if ((qVarU.f347435i == 5 && !w3.b(this.M1, this.f197639s1)) || (i16 = qVarU.f347435i) == 69) {
                h1Var.b(new b45.r3(this, qVarU.f347439j));
                return;
            }
            if (i16 == 6) {
                h1Var.b(new s3(this));
                return;
            }
            if (i16 == 24) {
                h1Var.b(new b45.t3(this, qVarU));
                return;
            }
            if (i16 == 19) {
                h1Var.b(new u3(this, qVarU));
                return;
            }
            if (qVarU.q()) {
                h1Var.b(new v3(this, qVarU));
                return;
            }
            int i18 = qVarU.f347435i;
            if (i18 == 4) {
                h1Var.b(new b45.w3(this));
                return;
            } else {
                if (i18 == 53 || i18 == 57) {
                    h1Var.b(new x3(this, qVarU));
                    return;
                }
                return;
            }
        }
        h1Var.b(new p3(this));
    }

    public final View J7(pp2.c cVar) throws Resources.NotFoundException {
        int i16;
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        fVar.f270477k = true;
        ij0.i iVarA = fVar.a();
        View viewInflate = View.inflate(this, R.layout.cn0, null);
        View viewFindViewById = viewInflate.findViewById(R.id.edt);
        ImageView imageView = (ImageView) viewFindViewById.findViewById(R.id.eby);
        ImageView imageView2 = (ImageView) viewFindViewById.findViewById(R.id.e_e);
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.fvb);
        viewFindViewById.findViewById(R.id.g2v);
        e eVar = e.f229621a;
        fj0.a aVar = e.f229622b;
        String string = cVar.f329411b.getString(11);
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        aVar.c(string, imageView2, iVarA);
        TextView textView = (TextView) viewFindViewById.findViewById(R.id.ec1);
        ImageView imageView3 = (ImageView) viewFindViewById.findViewById(R.id.ec2);
        ImageView imageView4 = (ImageView) viewFindViewById.findViewById(R.id.ebz);
        imageView4.setImageDrawable(gk.e(imageView4.getContext(), R.raw.icons_filled_channel, is4.a.d(imageView4.getContext(), R.color.a7)));
        if (cVar.f329411b.getString(21) == null || TextUtils.isEmpty(cVar.f329411b.getString(21))) {
            x90.x xVar = (x90.x) n0.c(x90.x.class);
            String string2 = cVar.f329411b.getString(3);
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string2));
        } else {
            textView.setText(cVar.f329411b.getString(21));
        }
        TextView textView2 = (TextView) viewFindViewById.findViewById(R.id.ebv);
        if (cVar.f329411b.getString(4) == null || cVar.f329411b.getString(4).isEmpty() || !((r00.i) ((ac.e) n0.c(ac.e.class))).aa()) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            x90.x xVar2 = (x90.x) n0.c(x90.x.class);
            String string3 = cVar.f329411b.getString(4);
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string3));
        }
        ImageView imageView5 = (ImageView) viewFindViewById.findViewById(R.id.g41);
        TextView textView3 = (TextView) viewFindViewById.findViewById(R.id.e_l);
        LinearLayout linearLayout = (LinearLayout) viewFindViewById.findViewById(R.id.ebw);
        View viewFindViewById3 = viewFindViewById.findViewById(R.id.eb5);
        ((v4) ((x0) n0.c(x0.class))).Hb(textView, imageView, cVar, 0.0f);
        ((v4) ((x0) n0.c(x0.class))).Qb(imageView3, cVar.f329411b.getString(40), 1.0f, null);
        if (linearLayout != null) {
            hn.b.b(linearLayout, R.drawable.aci, R.drawable.ach);
        }
        if (cVar.f329411b.getInteger(35) == 1) {
            d5 d5Var = (d5) n0.c(d5.class);
            String string4 = cVar.f329411b.getString(5);
            if (string4 == null) {
                string4 = "";
            }
            ((p7) d5Var).da(string4, imageView5, o1.C);
            textView3.setText(cVar.f329411b.getString(36));
            textView3.setVisibility(0);
        } else {
            ((f5) n0.c(f5.class)).getClass();
            b32.l lVar = b32.l.f11570a;
            String string5 = cVar.f329411b.getString(5);
            if (string5 == null) {
                string5 = "";
            }
            lVar.d(string5, imageView5, o1.C);
            textView3.setVisibility(8);
        }
        if (((a7) ((k0) n0.c(k0.class))).sa() == 1) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/ui/transmit/SelectConversationUI", "initFinderLiveObjectDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMSgContentFinderLiveObject;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/ui/transmit/SelectConversationUI", "initFinderLiveObjectDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMSgContentFinderLiveObject;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/ui/transmit/SelectConversationUI", "initFinderLiveObjectDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMSgContentFinderLiveObject;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/ui/transmit/SelectConversationUI", "initFinderLiveObjectDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMSgContentFinderLiveObject;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int dimension = (int) getContext().getResources().getDimension(R.dimen.jf);
        int i17 = (int) (dimension * 1.3333334f);
        imageView5.setLayoutParams(new FrameLayout.LayoutParams(dimension, i17));
        viewFindViewById2.setLayoutParams(new FrameLayout.LayoutParams(dimension, i17));
        if (cVar.f329411b.getString(28) != null && !cVar.f329411b.getString(28).isEmpty() && Objects.equals(cVar.f329411b.getString(31), "1")) {
            ImageView imageView6 = (ImageView) viewFindViewById2.findViewById(R.id.fv8);
            ImageView imageView7 = (ImageView) viewFindViewById2.findViewById(R.id.fv9);
            ((v4) ((x0) n0.c(x0.class))).He(imageView6, y.f422317d, R.drawable.c5e);
            ((v4) ((x0) n0.c(x0.class))).He(imageView7, y.f422318e, R.drawable.c5f);
            TextView textView4 = (TextView) viewFindViewById2.findViewById(R.id.fva);
            textView4.setTextSize(1, 14.0f);
            TextView textView5 = (TextView) viewFindViewById2.findViewById(R.id.fv_);
            textView5.setTextSize(1, 14.0f);
            TextView textView6 = (TextView) viewFindViewById2.findViewById(R.id.fvc);
            textView6.setTextSize(1, 13.0f);
            oj.o0(textView4.getPaint(), 0.8f);
            oj.o0(textView5.getPaint(), 0.8f);
            oj.o0(textView6.getPaint(), 0.8f);
            if (cVar.f329411b.getString(29) == null || cVar.f329411b.getString(29).isEmpty()) {
                i16 = 8;
                textView5.setVisibility(8);
            } else {
                x90.x xVar3 = (x90.x) n0.c(x90.x.class);
                String string6 = cVar.f329411b.getString(29);
                ((w90.e) xVar3).getClass();
                textView5.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string6));
                textView5.setVisibility(0);
                i16 = 8;
            }
            String string7 = getContext().getResources().getString(R.string.esj, cVar.f329411b.getString(28));
            int iB = dimension - (is4.a.b(getContext(), 12) * 2);
            String strReplace = string7.replace("\n", "");
            if (new StaticLayout(strReplace, 0, strReplace.length(), textView4.getPaint(), iB, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() <= 1) {
                string7 = strReplace;
            }
            textView4.setText(string7);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/ui/transmit/SelectConversationUI", "initFinderLiveObjectDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMSgContentFinderLiveObject;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/transmit/SelectConversationUI", "initFinderLiveObjectDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMSgContentFinderLiveObject;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView5.setVisibility(i16);
        }
        viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        ((v4) ((x0) n0.c(x0.class))).gf(viewFindViewById.findViewById(R.id.f4x), false, cVar.f329411b.getInteger(22), cVar.f329411b);
        ((com.tencent.mm.feature.finder.live.c) ((p0) n0.c(p0.class))).aa(cVar.f329411b.getString(0), cVar.f329411b.getString(2));
        return viewInflate;
    }

    public final View K7(o oVar) {
        int i16;
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        fVar.f270477k = true;
        ij0.i iVarA = fVar.a();
        View viewInflate = View.inflate(this, R.layout.cmz, null);
        View viewFindViewById = viewInflate.findViewById(R.id.edt);
        ImageView imageView = (ImageView) viewFindViewById.findViewById(R.id.e_e);
        e eVar = e.f229621a;
        fj0.a aVar = e.f229622b;
        String string = oVar.f329520b.getString(3);
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        aVar.c(string, imageView, iVarA);
        TextView textView = (TextView) viewFindViewById.findViewById(R.id.fuv);
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        String string2 = oVar.f329520b.getString(2);
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string2));
        ImageView imageView2 = (ImageView) viewFindViewById.findViewById(R.id.g41);
        ImageView imageView3 = (ImageView) viewFindViewById.findViewById(R.id.fs2);
        TextView textView2 = (TextView) viewFindViewById.findViewById(R.id.ebv);
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.eb5);
        if (oVar.f329520b.getList(6).size() > 0) {
            boolean zK0 = x8.K0(((k94) oVar.f329520b.getList(6).get(0)).getString(4));
            b32.l lVar = b32.l.f11570a;
            if (zK0) {
                ((f5) n0.c(f5.class)).getClass();
                lVar.d(((k94) oVar.f329520b.getList(6).get(0)).getString(1), imageView2, o1.C);
            } else {
                ((f5) n0.c(f5.class)).getClass();
                lVar.d(((k94) oVar.f329520b.getList(6).get(0)).getString(4), imageView2, o1.C);
            }
        }
        if (x8.K0(oVar.f329520b.getString(4))) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            x90.x xVar2 = (x90.x) n0.c(x90.x.class);
            String string3 = oVar.f329520b.getString(4);
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string3));
        }
        imageView3.setVisibility(0);
        if (((a7) ((k0) n0.c(k0.class))).sa() == 1) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            i16 = 6;
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/ui/transmit/SelectConversationUI", "initMegaVideoDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMsgContentMegaVideo;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/transmit/SelectConversationUI", "initMegaVideoDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMsgContentMegaVideo;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            i16 = 6;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/ui/transmit/SelectConversationUI", "initMegaVideoDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMsgContentMegaVideo;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/transmit/SelectConversationUI", "initMegaVideoDialog", "(Lcom/tencent/mm/plugin/findersdk/api/AppMsgContentMegaVideo;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int dimension = (int) getContext().getResources().getDimension(R.dimen.c6);
        k94 k94Var = (k94) oVar.f329520b.getList(i16).getFirst();
        imageView2.setLayoutParams(new FrameLayout.LayoutParams(dimension, (int) (a4.a.a((k94Var.getFloat(3) * 1.0f) / k94Var.getFloat(2), 1.0f, 1.3333334f) * dimension)));
        viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.bnh);
        if (linearLayout != null) {
            hn.b.b(linearLayout, R.drawable.aci, R.drawable.acg);
        }
        return viewInflate;
    }

    public final void L7(h1 h1Var, String str) {
        ((o3) n8.b().r()).q(str);
        ((o53.a) ((u0) n0.c(u0.class))).getClass();
        String strC = x1.c(str);
        if (!x8.K0(this.f197645v1)) {
            strC = this.f197645v1;
        }
        StringBuffer stringBuffer = new StringBuffer(A7(this, str, this.R1));
        stringBuffer.append(strC);
        h1Var.i(stringBuffer.toString());
    }

    public boolean M7() {
        return this.f197648x1;
    }

    public final void N7(String str, int i16) throws Resources.NotFoundException {
        P6();
        MultiSelectContactView multiSelectContactView = this.f193526i;
        if (multiSelectContactView != null) {
            multiSelectContactView.d(str);
        }
        if (this.f197651z1.contains(str)) {
            this.f197651z1.remove(str);
            if (((HashMap) this.A1).containsKey(str)) {
                ((HashMap) this.A1).remove(str);
                return;
            }
            return;
        }
        this.f197651z1.add(str);
        ((HashMap) this.A1).put(str, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.tools.j7
    public void O5() {
        q1 q1Var;
        o6 o6Var = this.V1;
        if (o6Var == null || (q1Var = o6Var.E) == null) {
            return;
        }
        q1Var.i(false);
    }

    public final void O7() {
        m2.j("MicroMsg.SelectConversationUI", "resetData: recent forward control switch on", null);
        if (x8.L0(this.f197651z1)) {
            m2.e("MicroMsg.SelectConversationUI", "reportAndStorageRecentForward:  mSelectedUserSet is empty ", null);
            return;
        }
        for (int i16 = 0; i16 < this.f197651z1.size(); i16++) {
            String str = (String) this.f197651z1.get(i16);
            Map map = this.A1;
            int iIntValue = (map == null || ((HashMap) map).size() <= 0 || !((HashMap) this.A1).containsKey(str)) ? 0 : ((Integer) ((HashMap) this.A1).get(str)).intValue();
            if (iIntValue == 0) {
                iIntValue = -2;
            }
            Q7(str, iIntValue);
            j3.a(str);
        }
        if (!x8.K0(this.K1)) {
            this.K1 = null;
        }
        if (x8.K0(this.L1)) {
            return;
        }
        this.L1 = null;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public String P5(com.tencent.mm.ui.contact.item.d dVar) {
        String str = dVar.f193927r;
        int i16 = 0;
        if (str != null && d3.H3(str)) {
            List<String> list = this.f197651z1;
            if (list != null) {
                for (String str2 : list) {
                    ((hw.a) ((iw.i) n0.c(iw.i.class))).getClass();
                    if (s1.y(str2)) {
                        i16++;
                    }
                }
            }
            if (i16 != 0) {
                return getString(R.string.ig2, Integer.valueOf(i16));
            }
            return null;
        }
        String str3 = dVar.f193927r;
        if (str3 == null || !d3.f4(str3)) {
            return null;
        }
        List list2 = this.f197651z1;
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (d3.g4((String) it.next())) {
                    i16++;
                }
            }
        }
        if (i16 != 0) {
            return getString(R.string.ig3, Integer.valueOf(i16));
        }
        return null;
    }

    public final void P7(String str) {
        m2.j("MicroMsg.SelectConversationUI", "resetData: recent forward control switch on", null);
        if (x8.K0(str)) {
            m2.e("MicroMsg.SelectConversationUI", "reportAndStorageRecentForward:  userName is empty ", null);
            return;
        }
        j3.a(str);
        Q7(str, this.O1);
        if (!x8.K0(this.K1)) {
            this.K1 = null;
        }
        if (x8.K0(this.L1)) {
            return;
        }
        this.L1 = null;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        o6 o6Var = new o6(this, this.X1, this.W1, this.f197650y1, this.Z, this.E1);
        this.V1 = o6Var;
        boolean z16 = dc.i(getContext()) && !this.f197625j2;
        m2.j("MicroMsg.NewRecentConversationAdapter", "setSupportForwardToWeWork() called with: isSupport = [" + z16 + "]", null);
        o6Var.H = z16;
        if (this.Y == 24 && (h5.d(this.E1, 4) || h5.d(this.E1, 16))) {
            o6 o6Var2 = this.V1;
            o6Var2.I = true;
            o6Var2.s();
            this.V1.f194118J = true;
        }
        if (this.f197628l2) {
            o6 o6Var3 = this.V1;
            o6Var3.I = true;
            o6Var3.s();
            this.V1.f194118J = true;
        }
        o6 o6Var4 = this.V1;
        o6Var4.C = new y3(this);
        o6Var4.D = new i4(this);
        return o6Var4;
    }

    public final void Q7(String str, int i16) {
        int i17;
        int i18;
        int i19;
        try {
            o6 o6Var = this.V1;
            if (o6Var == null) {
                o6Var = null;
            }
            if (o6Var == null) {
                return;
            }
            long jA = kc.a() - this.f197621f2;
            int i26 = 4;
            if (TextUtils.isEmpty(str)) {
                i17 = 0;
            } else {
                i17 = w1.K(str) ? 1 : d3.K3(str) ? 2 : d3.E4(str) ? 4 : 3;
            }
            String strC7 = C7(1);
            int i27 = this.Y;
            if (i27 == 17) {
                i18 = 1;
            } else if (this.B1) {
                i18 = 2;
            } else if (this.L) {
                i18 = 3;
            } else {
                if (i27 != 3) {
                    if (i27 == 14) {
                        i26 = 5;
                    } else if (i27 == 1 || this.K) {
                        i26 = 6;
                    } else if (i27 == 15) {
                        i26 = 7;
                    } else if (i27 == 16 || this.f197633p1 || this.f197637r1) {
                        i26 = 8;
                    } else {
                        if (!this.V && !this.N) {
                            i18 = 0;
                        }
                        i26 = 9;
                    }
                }
                i18 = i26;
            }
            int iW = o6Var.w(str);
            int iX = o6Var.x(str);
            if (i16 == -1) {
                i19 = 0;
            } else if (i16 == -2) {
                i19 = 2;
            } else {
                HashSet hashSet = this.A;
                int headerViewsCount = o6Var.B == 0 ? 0 : this.f193522e.getHeaderViewsCount();
                i19 = (!x8.K0(this.f193527m.g()) || (hashSet != null && hashSet.contains(str))) ? 3 : (o6Var.z(str) && i16 == headerViewsCount) ? 1 : (!o6Var.y(str) || i16 <= headerViewsCount + 1) ? 0 : 2;
            }
            try {
                ((rd5.t0) rd5.t0.f344539d).g(new v2(this, strC7, i17, iW, iX, this.Y == 13 ? 1 : 0, x8.L0(this.f197651z1) ? 0 : 1, i18, i19, str, o6Var.f194129x, jA, o6Var.f194131z, o6Var.f194130y, 2, !x8.K0(this.f197640s2)));
                long longExtra = getIntent().getLongExtra("KEY_START_TIME", 0L);
                if (longExtra != 0) {
                    try {
                        com.tencent.mm.ui.mvvm.uic.conversation.recent.b.c(Long.valueOf(this.f197631o2), Long.valueOf(kc.c() - longExtra), Integer.valueOf(getIntent().getIntExtra("KEY_REPORT_PAGE_ID", -1)), Integer.valueOf(getIntent().getIntExtra("KEY_REPORT_SCENE_TYPE", -1)), Integer.valueOf(getIntent().getIntExtra("KEY_REPORT_MSG_TYPE", -1)), Boolean.valueOf(!x8.L0(this.f197651z1)));
                    } catch (Exception e16) {
                        e = e16;
                        boolean z16 = x8.f182599a;
                        m2.e("MicroMsg.SelectConversationUI", "reportData exception:%s", c4.c(e));
                    }
                }
            } catch (Exception e17) {
                e = e17;
            }
        } catch (Exception e18) {
            e = e18;
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        return new e5(this, this.X1, this.f197650y1, this.B);
    }

    public final void R7(Intent intent, String str, List list) {
        if (list.size() > 0) {
            intent.putExtra("be_send_card_name", str);
            intent.putExtra("received_card_name", x8.c1(list, ","));
            intent.putExtra("Is_Chatroom", false);
        }
    }

    public final void S7(int i16, Intent intent) {
        if (this.F1 == 5) {
            if (intent == null) {
                intent = new Intent();
            }
            intent.putExtra("emoji_thumb_path", this.N1);
            intent.putExtra("emoji_activity_id", getIntent().getStringExtra("emoji_activity_id"));
        }
        if (this.F1 == 30 && intent != null) {
            intent.getStringExtra("Select_Conv_User");
        }
        super.setResult(i16, intent);
    }

    public final void T7(String str) {
        try {
            ArrayList arrayListP1 = x8.P1(str.split(","));
            StringBuffer stringBuffer = new StringBuffer();
            Iterator it = arrayListP1.iterator();
            boolean z16 = false;
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!x8.K0(str2)) {
                    if (z16) {
                        stringBuffer.append(",");
                    }
                    ((o53.a) ((u0) n0.c(u0.class))).getClass();
                    stringBuffer.append(x1.c(str2));
                    z16 = true;
                }
            }
            e1.s(this, getString(R.string.j3x, stringBuffer), "", null);
        } catch (Throwable unused) {
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        int[] intArrayExtra = getIntent().getIntArrayExtra("search_range");
        int i16 = this.Y;
        return (i16 == 4 || i16 == 10) ? new int[]{131072} : intArrayExtra != null ? intArrayExtra : super.U6();
    }

    public final boolean U7(boolean z16) {
        if (!this.f197629m2) {
            return false;
        }
        if (!z16 ? this.f197651z1.size() > 9 : this.f197651z1.size() >= 9) {
            return false;
        }
        e1.s(getContext(), getString(R.string.ifr, Integer.valueOf(getIntent().getIntExtra("max_limit_num", 9))), "", new k4(this));
        return true;
    }

    public final void V7() {
        String string;
        int i16;
        if (this.f197650y1) {
            string = getString(R.string.ifk);
            i16 = R.raw.icons_filled_contacts;
        } else {
            string = getString(R.string.iev);
            i16 = R.raw.icons_filled_add;
        }
        TextView textView = this.H;
        if (textView != null) {
            textView.setText(string);
        }
        ImageView imageView = this.G;
        if (imageView != null) {
            imageView.setImageResource(i16);
        }
    }

    public final void W7() {
        if (M7()) {
            List list = this.f197651z1;
            if (this.f193532r != null && list != null) {
                l7(list.size());
            }
            List list2 = this.f197651z1;
            if ((list2 != null && list2.size() > 0) || this.f197628l2) {
                updateOptionMenuText(1, D7() + "(" + this.f197651z1.size() + ")");
                updateOptionMenuStyle(1, xa.GREEN);
                updateOptionMenuListener(1, this.f197644u2, null);
                enableOptionMenu(1, true);
                return;
            }
            boolean z16 = this.f197650y1;
            MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f197642t2;
            xa xaVar = xa.ALTER_BTN_BACKGROUND;
            if (z16) {
                updateOptionMenuText(1, getString(R.string.yl));
                updateOptionMenuStyle(1, xaVar);
                updateOptionMenuListener(1, onMenuItemClickListener, null);
                enableOptionMenu(1, true);
                MultiSelectContactView multiSelectContactView = this.f193526i;
                if (multiSelectContactView != null) {
                    multiSelectContactView.setVisibility(0);
                }
                Z6();
                return;
            }
            updateOptionMenuText(1, getString(R.string.wm));
            updateOptionMenuStyle(1, xaVar);
            updateOptionMenuListener(1, onMenuItemClickListener, null);
            enableOptionMenu(1, true);
            MultiSelectContactView multiSelectContactView2 = this.f193526i;
            if (multiSelectContactView2 != null) {
                multiSelectContactView2.setVisibility(8);
            }
            View view = this.f193528n;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "showTopSearchView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "showTopSearchView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f193532r.setBackgroundColor(getResources().getColor(R.color.BW_93));
            }
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        String stringExtra = getIntent().getStringExtra("Select_Conv_ui_title");
        return (stringExtra == null || stringExtra.length() <= 0) ? getString(R.string.ig9) : stringExtra;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String userName;
        q1 q1Var;
        if (this.f197650y1) {
            int headerViewsCount = i16 - this.f193522e.getHeaderViewsCount();
            if (headerViewsCount < 0) {
                m2.j("MicroMsg.SelectConversationUI", "Click HeaderView position=%d", Integer.valueOf(i16));
                v7();
                return;
            }
            o4 o4VarS6 = S6();
            com.tencent.mm.ui.contact.item.d item = o4VarS6.getItem(headerViewsCount);
            if (item == null || (userName = item.f193927r) == null) {
                return;
            }
            m2.j("MicroMsg.SelectConversationUI", "ClickUser=%s", userName);
            if (p7(userName)) {
                return;
            }
            if (!this.f197651z1.contains(userName) && U7(true)) {
                P6();
                return;
            }
            N7(userName, i16);
            W7();
            o6 o6Var = this.V1;
            if (o6Var != null && (q1Var = o6Var.E) != null) {
                kotlin.jvm.internal.o.g(userName, "userName");
                ArrayList<u8> arrayList = q1Var.B;
                if (arrayList != null) {
                    for (u8 u8Var : arrayList) {
                        if (kotlin.jvm.internal.o.b(u8Var.f194260d.f194270a, userName)) {
                            u8Var.f194260d.f194272c = !r7.f194272c;
                        }
                    }
                }
            }
            o4VarS6.notifyDataSetChanged();
            return;
        }
        if (i16 < this.f193522e.getHeaderViewsCount()) {
            m2.j("MicroMsg.SelectConversationUI", "Click HeaderView position=%d", Integer.valueOf(i16));
            if (this.f197633p1) {
                z7();
                return;
            }
            u7();
        } else {
            com.tencent.mm.ui.contact.item.d dVar = (com.tencent.mm.ui.contact.item.d) this.f193522e.getAdapter().getItem(i16);
            if (dVar == null) {
                return;
            }
            if ((dVar instanceof com.tencent.mm.ui.contact.item.e) && ((com.tencent.mm.ui.contact.item.e) dVar).H == getResources().getString(R.string.fj)) {
                m2.j("MicroMsg.SelectConversationUI", "doCallSelectBizItem", null);
                Intent intent = new Intent();
                intent.putExtra("list_attr", 16384);
                oq4.l.n(this, "brandservice", ".ui.BrandServiceIndexUI", intent, 4);
                this.L = true;
                return;
            }
            if (dVar instanceof com.tencent.mm.ui.contact.item.i0) {
                Intent intent2 = new Intent();
                intent2.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.B);
                ArrayList arrayList2 = new ArrayList();
                for (String str : ((com.tencent.mm.ui.contact.item.i0) dVar).f193897z.f233101c) {
                    arrayList2.add(str);
                }
                intent2.putExtra("query_phrase_list", arrayList2);
                oq4.l.v(this, ".ui.transmit.MMCreateChatroomUI", intent2, 1);
                return;
            }
            String str2 = dVar.f193927r;
            if (str2 == null) {
                return;
            }
            this.O1 = i16;
            x7(str2);
        }
        if (this.B1) {
            com.tencent.mm.modelstat.b.b(this.M1, 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x00a7  */
    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a7() {
        /*
            Method dump skipped, instructions count: 1061
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.transmit.SelectConversationUI.a7():void");
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        if (M7()) {
            return !this.f197650y1;
        }
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean f7() {
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(-1, R.anim.e1);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void g7() {
        if (this.Y == 5) {
            e1.B(this, getString(R.string.gnh), null, getString(R.string.ihp), getString(R.string.aq7), true, new m4(this), new b45.n4(this));
        } else {
            super.g7();
            hideVKB();
        }
        ReportUtil$ReportArgs reportUtil$ReportArgs = this.C1;
        if (reportUtil$ReportArgs != null) {
            reportUtil$ReportArgs.f178580e = 0;
            com.tencent.mm.pluginsdk.model.app.d5.c(this, reportUtil$ReportArgs, true, true);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void i7(ListView listView, int i16) {
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        List list;
        super.initView();
        this.D = (RelativeLayout) findViewById(R.id.lls);
        this.E = (RelativeLayout) findViewById(R.id.gzk);
        this.F = (LinearLayout) findViewById(R.id.chj);
        this.G = (ImageView) this.D.findViewById(R.id.h6y);
        this.H = (TextView) this.D.findViewById(R.id.ci2);
        TextView textView = (TextView) this.D.findViewById(R.id.gze);
        this.I = textView;
        oj.p0(textView.getPaint());
        this.I.setText(getString(R.string.iex));
        V7();
        this.F.setOnClickListener(new l4(this));
        this.f193522e.setOnScrollListener(new n3(this));
        MultiSelectContactView multiSelectContactView = this.f193526i;
        if (multiSelectContactView == null || (list = this.f197651z1) == null) {
            return;
        }
        multiSelectContactView.e(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:234:0x012f  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r12, int r13, android.content.Intent r14) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 793
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.transmit.SelectConversationUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.g7();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f197621f2 = kc.a();
        ((a15.a0) ((y1) n0.c(y1.class))).getClass();
        d45.y.f208167d.getClass();
        d45.y.f208168e = true;
        String stringExtra = getIntent().getStringExtra("Select_App_Id");
        String stringExtra2 = getIntent().getStringExtra("Select_Open_Id");
        m2.j("MicroMsg.SelectConversationUI", "onCreate, appId = " + stringExtra + ", openId = " + stringExtra2, null);
        if (!x8.K0(stringExtra) && !x8.K0(stringExtra2)) {
            new com.tencent.mm.plugin.base.stub.k(this, stringExtra, stringExtra2, new b3(this)).a();
        }
        l1.c(this);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeAllOptionMenu();
        if (!this.P1) {
            Q7("", -1);
        }
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra("Result_Recevier");
        if (resultReceiver != null) {
            resultReceiver.b(this.f197634p2, null);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f197626k2) {
            m2.j("MicroMsg.SelectConversationUI", "onPause: hasClickForwardToWeWork", null);
            com.tencent.mm.sdk.platformtools.x3.i(new j4(this), 200L);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f197631o2 = kc.c() - getIntent().getLongExtra("KEY_START_TIME", kc.c());
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    public final boolean p7(String str) throws ClassNotFoundException {
        if ("conversationboxservice".equals(str)) {
            Intent intent = new Intent(this, (Class<?>) ConvBoxTransmitUI.class);
            intent.putExtras(getIntent().getExtras());
            intent.putExtra("KIsMultiSelect", this.f197650y1);
            intent.putExtra("Select_Conv_User", x8.c1(this.f197651z1, ","));
            startActivityForResult(intent, 7);
            f.a(getContext(), intent);
            return true;
        }
        if (!"opencustomerservicemsg".equals(str)) {
            return false;
        }
        Intent intent2 = new Intent(this, (Class<?>) OpenImKefuTransmitUI.class);
        intent2.putExtras(getIntent().getExtras());
        intent2.putExtra("KIsMultiSelect", this.f197650y1);
        intent2.putExtra("Select_Conv_User", x8.c1(this.f197651z1, ","));
        startActivityForResult(intent2, 8);
        f.a(getContext(), intent2);
        return true;
    }

    public boolean q7(String str) {
        if (!(d3.d4(str) || d3.h4(str))) {
            return false;
        }
        if (!x8.K0(getIntent().getStringExtra("Select_App_Id")) && this.f197633p1) {
            return false;
        }
        if (this.f197633p1) {
            if (d3.C3(((o3) n8.b().r()).q(this.f197643u1).l1())) {
                T7(str);
                return true;
            }
        }
        if (this.F1 != 8) {
            return false;
        }
        String str2 = ((k8) n8.b().v()).P3(this.R1).f183259a;
        d3 d3VarQ = ((o3) n8.b().r()).q(str2);
        if (d3VarQ == null) {
            m2.e("MicroMsg.SelectConversationUI", "get contact error, cardName: %s, msgContent: %s", str2, this.R1);
            return false;
        }
        int iL1 = d3VarQ.l1();
        Set set = b2.f314095a;
        if (!d3.C3(iL1)) {
            return false;
        }
        T7(str);
        return true;
    }

    public final void r7(int i16, IWWAPI.WWAppType wWAppType) {
        String string;
        switch (i16) {
            case 10:
                string = getString(R.string.ifc);
                break;
            case 11:
                string = getString(R.string.if7);
                break;
            case 12:
                string = getString(R.string.if5);
                break;
            case 13:
            default:
                string = getString(R.string.ifb);
                break;
            case 14:
                string = getString(R.string.if3);
                break;
            case 15:
                string = getString(R.string.if6);
                break;
            case 16:
                string = getString(R.string.if1);
                break;
            case 17:
                string = getString(R.string.if_);
                break;
            case 18:
                string = getString(R.string.ifa);
                break;
            case 19:
                string = getString(R.string.if2);
                break;
            case 20:
                string = getString(R.string.if8);
                break;
        }
        m2.j("MicroMsg.SelectConversationUI", "createTipsAndSendToWeWork() called with: contentTypeForwardToWeWork = [" + i16 + "], wwAppType = [" + wWAppType + "] tips:%s", string);
        this.D1 = new TextData(string);
        AppCompatActivity context = getContext();
        BaseDataToWeWork baseDataToWeWork = this.D1;
        r3 r3Var = dc.f188468a;
        if (baseDataToWeWork != null && (baseDataToWeWork instanceof TextData)) {
            dc.r(context, ((TextData) baseDataToWeWork).f182696d, wWAppType);
        }
    }

    public final void s7(Intent intent, h1 h1Var, HashMap map, boolean z16, String str, String str2, String str3) {
        String str4;
        boolean z17;
        int i16;
        Bundle bundle;
        String strC = qc.c(map.get(ConstantsKinda.INTENT_LITEAPP_APPID), null);
        int iB = qc.b(map.get("pkg_type"), 0);
        int iB2 = qc.b(map.get("pkg_version"), 0);
        String strC2 = qc.c(map.get("cache_key"), null);
        String strC3 = qc.c(map.get(ConstantsKinda.INTENT_LITEAPP_PATH), null);
        String strC4 = qc.c(map.get("delay_load_img_path"), null);
        String strC5 = qc.c(map.get("nickname"), "");
        boolean zA = qc.a(map.get("is_dynamic"), false);
        int iB3 = qc.b(map.get("subType"), 0);
        int iB4 = qc.b(map.get("biz"), 2);
        if (rn0.o.b(iB4)) {
            String strC6 = qc.c(map.get("tail_lang"), "");
            z17 = zA;
            String strC7 = qc.c(map.get("icon_url"), "");
            str4 = "pkg_version";
            Bundle bundle2 = new Bundle();
            i16 = iB2;
            bundle2.putInt("key_biz", iB4);
            bundle2.putString("key_footer_text_default", strC5);
            bundle2.putString("key_footer_text", rn0.o.a(iB4, strC6, getContext()));
            bundle2.putString("key_footer_icon", strC7);
            bundle = bundle2;
        } else {
            str4 = "pkg_version";
            z17 = zA;
            i16 = iB2;
            if (z16) {
                bundle = new Bundle();
                bundle.putBoolean("is_video", true);
                String strC8 = qc.c(map.get("footer_icon"), "");
                String strC9 = qc.c(map.get("footer_text"), "");
                bundle.putString("key_footer_icon", strC8);
                bundle.putString("key_footer_text", strC9);
            } else {
                m2.s("MicroMsg.SelectConversationUI", "fake native share msg biz invalidate, biz: %d.", Integer.valueOf(iB4));
                bundle = null;
            }
        }
        View viewAa = ((j) ((vt0.n0) n0.c(vt0.n0.class))).aa(this, bundle, str3 == null ? false : b2.W(str3), new b45.a3(this, intent));
        String strA = l0.a(this);
        Bundle bundle3 = new Bundle();
        bundle3.putString(ConstantsKinda.INTENT_LITEAPP_APPID, strC);
        bundle3.putString("msg_id", String.format("%d-%d", Integer.valueOf(iB), Integer.valueOf(i16)));
        bundle3.putInt("msg_pkg_type", iB);
        bundle3.putInt(str4, i16);
        bundle3.putString("image_url", str);
        bundle3.putBoolean("is_dynamic_page", z17);
        bundle3.putString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str2);
        bundle3.putString("cache_key", strC2);
        bundle3.putString("msg_path", strC3);
        bundle3.putString("delay_load_img_path", strC4);
        bundle3.putInt("sub_type", iB3);
        if (z16) {
            String strC10 = qc.c(map.get("video_path"), "");
            String strC11 = qc.c(map.get("video_thumb_path"), "");
            bundle3.putBoolean("is_video", true);
            bundle3.putString("video_path", strC10);
            bundle3.putString("video_thumb_path", strC11);
        }
        r7 r7Var = new r7(this);
        r7Var.f12321j = new b45.d3(this, intent, str3, strA, viewAa);
        ((j) ((vt0.n0) n0.c(vt0.n0.class))).sa(strA, viewAa, bundle3, new e3(this, r7Var));
        h1Var.c(viewAa);
        h1Var.g(Boolean.TRUE);
        h1Var.h(false);
        h1Var.f425982e = new f3(this, strA, viewAa);
        h1Var.f425981d = D7();
        h1Var.a(new g3(this, str3, viewAa, r7Var));
        h1Var.k();
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(e45.n0.class);
        hashSet.add(d1.class);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            return false;
        }
        return this.f197651z1.contains(str);
    }

    public final boolean t7(Intent intent, h1 h1Var, String str) throws Resources.NotFoundException {
        HashMap map = (HashMap) getIntent().getSerializableExtra("appbrand_params");
        boolean zA = qc.a(map.get("is_weishi_video"), false);
        boolean zA2 = qc.a(map.get("is_video"), false);
        if (zA) {
            String strC = qc.c(map.get("img_url"), null);
            if (x8.K0(strC)) {
                String strC2 = qc.c(map.get("msg_img_path"), null);
                if (!x8.K0(strC2)) {
                    m2.j("Weishi", "dealRetransmitFromWeishiVideoMiniProgram, imageUrl:%s, msgImgPath:%s", strC, strC2);
                    ((i) ((c0) n0.c(c0.class))).getClass();
                    Bitmap bitmapB6 = c2.ya().b6(null, strC2);
                    if (bitmapB6 != null) {
                        try {
                            int orientationInDegree = Exif.fromFile(strC2).getOrientationInDegree();
                            if (orientationInDegree < 0) {
                                orientationInDegree = 0;
                            }
                            bitmapB6 = x.s0(bitmapB6, orientationInDegree);
                        } catch (Throwable th6) {
                            m2.n("MicroMsg.SelectConversationUI", th6, "unexpected exception.", new Object[0]);
                        }
                    }
                    h1Var.d(bitmapB6, 2);
                }
            } else {
                RelativeLayout relativeLayout = new RelativeLayout(this);
                View viewInflate = LayoutInflater.from(this).inflate(R.layout.a01, (ViewGroup) null);
                relativeLayout.addView(viewInflate, new RelativeLayout.LayoutParams(-2, -2));
                ((RelativeLayout.LayoutParams) viewInflate.getLayoutParams()).addRule(14);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.jlj);
                ((ImageView) viewInflate.findViewById(R.id.h_u)).setImageResource(R.raw.video_icon_in_gird);
                h1Var.c(relativeLayout);
                h1Var.h(false);
                d0.f417016a.n(new h3(this, imageView, strC), strC, null, null);
            }
            h1Var.g(Boolean.TRUE);
            return false;
        }
        int iB = qc.b(map.get("type"), 1);
        String strC3 = qc.c(map.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE), "");
        String strC4 = qc.c(map.get("img_url"), null);
        int iB2 = qc.b(map.get("biz"), 2);
        if (qc.a(map.get("is_native_game_card"), false)) {
            h1Var.i(getResources().getString(R.string.za) + qc.c(map.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE), ""));
            h1Var.g(Boolean.TRUE);
            h1Var.f425981d = D7();
            h1Var.a(new i3(this, intent));
            h1Var.k();
            return true;
        }
        if (!rn0.o.b(iB2) && (iB == 2 || iB == 3)) {
            if (str != null && b2.W(str) && r4.H("group_to_do").getBoolean("introduce_dialog_first", true)) {
                r4 r4VarH = r4.H("group_to_do");
                r4VarH.getClass();
                r4VarH.putBoolean("introduce_dialog_first", false);
                o7.b(this, new w2(this, intent, h1Var, map, zA2, strC4, strC3, str));
            } else {
                s7(intent, h1Var, map, zA2, strC4, strC3, str);
            }
            return true;
        }
        if (!rn0.o.b(iB2)) {
            StringBuffer stringBuffer = new StringBuffer(getResources().getString(R.string.kq));
            stringBuffer.append(strC3);
            h1Var.i(stringBuffer.toString());
            com.tencent.mm.ui.widget.dialog.a aVar = h1Var.f425979b.f198396b;
            aVar.f198334r = strC4;
            aVar.U = 8;
            h1Var.g(Boolean.TRUE);
            return false;
        }
        String string = getResources().getString(R.string.kq);
        String strC5 = qc.c(map.get("nickname"), null);
        if (!x8.K0(strC5)) {
            string = x8.z1(getResources().getString(R.string.ts), strC5);
        }
        h1Var.i(string + strC3);
        r7 r7Var = new r7(this);
        r7Var.f12321j = new x2(this, intent, str);
        d0.f417016a.m(new y2(this, r7Var), strC4, q0.f417042d);
        h1Var.g(Boolean.TRUE);
        h1Var.f425981d = D7();
        h1Var.a(new z2(this, str, r7Var));
        h1Var.k();
        return true;
    }

    public final void u7() {
        m2.j("MicroMsg.SelectConversationUI", "doCallSelectContactUI", null);
        Intent intent = new Intent(this, (Class<?>) SelectContactUI.class);
        intent.putExtra("list_type", 5);
        intent.putExtra("titile", getString(R.string.fx));
        int i16 = this.Y;
        if (((i16 == 4 || i16 == 9) && getIntent().getIntExtra("jsapi_select_mode", 0) == 1) || this.Y == 10) {
            intent.putExtra("block_contact", getIntent().getStringExtra("Select_block_List"));
            intent.putExtra("list_attr", h5.g(32, 16, 1, 2, 4, 16384));
        } else if (this.f197637r1 && !this.f197646w1.booleanValue()) {
            intent.putExtra("list_attr", h5.g(16, 1, 2, 4, 16384));
            intent.putExtra("without_openim", true);
            intent.putExtra("KBlockOpenImFav", true);
        } else if (this.Q) {
            h5.e();
            intent.putExtra("list_attr", h5.g(h5.f193825a, 16384, 64, 4096));
            intent.putExtra("without_openim", true);
            intent.putExtra("KBlockOpenImFav", true);
        } else {
            intent.setClass(this, MvvmContactListUI.class);
            h5.e();
            intent.putExtra("list_attr", h5.f193832h);
            HashSet hashSetG = b2.g();
            hashSetG.add(w1.s());
            hashSetG.add("weixin");
            intent.putExtra("block_contact", x8.J1(hashSetG, ","));
            j0.a(intent, b1.class);
            j0.a(intent, z0.class);
            j0.a(intent, d35.o4.class);
            j0.a(intent, b35.g1.class);
            j0.a(intent, b35.i.class);
            j0.a(intent, d35.s3.class);
            j0.a(intent, d35.j4.class);
            j0.a(intent, s.class);
            j0.a(intent, d35.f3.class);
            j0.a(intent, d35.l3.class);
            j0.a(intent, d35.w2.class);
            j0.a(intent, l2.class);
            j0.a(intent, b35.a0.class);
            j0.a(intent, d35.j.class);
        }
        getContext().startActivityForResult(intent, 1);
    }

    public final void v7() {
        m2.j("MicroMsg.SelectConversationUI", "doCallSelectContactUIForMultiRetransmit", null);
        Intent intent = new Intent(this, (Class<?>) MvvmContactListUI.class);
        intent.putExtra("list_type", 14);
        intent.putExtra("titile", getString(R.string.fx));
        h5.e();
        intent.putExtra("list_attr", h5.f193833i);
        intent.putExtra("already_select_contact", x8.c1(this.f197651z1, ","));
        intent.putExtra("max_limit_num", 9);
        intent.putExtra("block_contact", x8.J1(h5.c(), ","));
        j0.a(intent, b1.class);
        j0.a(intent, d35.o4.class);
        j0.a(intent, b35.g1.class);
        j0.a(intent, b35.i.class);
        j0.a(intent, d35.s3.class);
        j0.a(intent, d35.j4.class);
        j0.a(intent, s.class);
        j0.a(intent, d35.f3.class);
        j0.a(intent, d35.l3.class);
        j0.a(intent, d35.w2.class);
        j0.a(intent, l2.class);
        getContext().startActivityForResult(intent, 5);
    }

    public final void w7(String str) {
        m2.j("MicroMsg.SelectConversationUI", "doChooseMsgFile userName:%s type:%s count:%d ", str, this.Z1, Integer.valueOf(this.f197616a2));
        m2.j("MicroMsg.SelectConversationUI", "doChooseMsgFile extension:%s ", this.f197617b2);
        ((do1.d) ((ln.k) n0.c(ln.k.class))).aa(this, str, this.Z1, this.f197616a2, this.f197617b2, new s2(this), null);
    }

    public void x7(String str) throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z16;
        m2.j("MicroMsg.SelectConversationUI", "doClickUser=%s", str);
        if (q7(str) || p7(str)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Select_Conv_User", str);
        Intent intent2 = (Intent) getIntent().getParcelableExtra("Select_Conv_NextStep");
        if (intent2 != null) {
            G7(intent, intent2);
        } else if (this.f197615J || this.f197633p1 || this.K || this.L || this.M || this.V || this.Q || this.R || this.S || this.T || this.U) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j16 = jElapsedRealtime - this.f197641t1;
            if (j16 <= 40 || j16 >= 300) {
                this.f197641t1 = jElapsedRealtime;
                z16 = true;
            } else {
                this.f197641t1 = jElapsedRealtime;
                z16 = false;
            }
            if (z16) {
                y7(intent, str);
            }
        } else if (this.Y == 11) {
            w7(str);
        } else {
            S7(-1, intent);
            finish();
        }
        hideVKB();
    }

    public final void y7(Intent intent, String str) throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String str2;
        SelectConversationUI selectConversationUI;
        Class<ds2.a0> cls;
        String str3;
        String strR;
        String strReplace;
        String string;
        int iO;
        if (q7(str)) {
            return;
        }
        if (h5.d(this.E1, 256)) {
            S7(-1, intent);
            finish();
            return;
        }
        if (x8.K0(str)) {
            return;
        }
        str2 = "";
        if (d3.E4(str)) {
            int iAa = ((hw.a) ((iw.i) n0.c(iw.i.class))).aa(str);
            if (this.f197635q1 && iAa > (iO = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("CheckBigFileUploadChatroomMemberCountLimit"), 50))) {
                m2.s("MicroMsg.SelectConversationUI", "summerbig SelectConversationUI group limit[%d], count[%d]", Integer.valueOf(iO), Integer.valueOf(iAa));
                e1.r(this, getString(R.string.ifq, Integer.valueOf(iO)), "");
                return;
            }
            getString(R.string.ifo, Integer.valueOf(iAa));
        }
        h1 h1Var = new h1(getContext());
        h1Var.l(str);
        boolean z16 = true;
        if (this.f197633p1) {
            L7(h1Var, this.f197643u1);
            if (d3.E4(str)) {
                String str4 = this.f197643u1;
                nh5.a.g("cardNameToSend is null", str4 != null);
                intent.putExtra("be_send_card_name", str4);
                intent.putExtra("received_card_name", str);
                intent.putExtra("Is_Chatroom", true);
            } else {
                String str5 = this.f197643u1;
                LinkedList linkedList = new LinkedList();
                linkedList.add(str);
                R7(intent, str5, linkedList);
            }
            h1Var.g(Boolean.TRUE);
        } else if (this.K) {
            if (getIntent().hasExtra("appbrand_params") && t7(intent, h1Var, null)) {
                return;
            }
            if (this.f197647x0 != -1) {
                I7(h1Var);
                FavInitConfirmDialogContentEvent favInitConfirmDialogContentEvent = new FavInitConfirmDialogContentEvent();
                long j16 = this.G1;
                w9 w9Var = favInitConfirmDialogContentEvent.f51586g;
                w9Var.f214450a = j16;
                w9Var.f214451b = this.f197632p0;
                w9Var.f214452c = this.f197647x0;
                w9Var.f214453d = this.f197649y0;
                w9Var.f214454e = this.F1;
                w9Var.f214455f = h1Var;
                w9Var.f214457h = this.Y1;
                w9Var.f214456g = getContext();
                w9Var.f214458i = this.M1.V0();
                favInitConfirmDialogContentEvent.e();
            } else if (this.F1 == 17 && this.f197627l1 != 0) {
                String string2 = getContext().getString(R.string.i25, Integer.valueOf(this.f197627l1));
                StringBuffer stringBuffer = new StringBuffer(getResources().getString(R.string.wk));
                stringBuffer.append(string2);
                h1Var.i(stringBuffer.toString());
            }
            h1Var.g(Boolean.TRUE);
        } else if (this.R) {
            if (this.F1 == 17 && this.f197627l1 != 0) {
                String string3 = getContext().getString(R.string.i25, Integer.valueOf(this.f197627l1));
                StringBuffer stringBuffer2 = new StringBuffer(getResources().getString(R.string.wk));
                stringBuffer2.append(string3);
                h1Var.i(stringBuffer2.toString());
                h1Var.g(Boolean.TRUE);
            }
        } else if (this.L && !this.V) {
            HashMap map = (HashMap) getIntent().getSerializableExtra("webview_params");
            String str6 = (String) map.get("img_url");
            String str7 = (String) map.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            String str8 = (String) map.get("url");
            int iO2 = map.containsKey("item_show_type") ? x8.O((String) map.get("item_show_type"), -1) : -1;
            if (this.W) {
                String str9 = (String) map.get("nickname");
                StringBuffer stringBuffer3 = new StringBuffer(getResources().getString(R.string.vd));
                stringBuffer3.append(str9);
                string = stringBuffer3.toString();
            } else if (this.X) {
                String str10 = (String) map.get(oa.b.SOURCE);
                StringBuffer stringBuffer4 = new StringBuffer(str10 == null ? getResources().getString(R.string.za) : str10.equals("2") ? getResources().getString(R.string.t4) : str10.equals("3") ? getResources().getString(R.string.th) : getResources().getString(R.string.za));
                stringBuffer4.append(str7);
                string = stringBuffer4.toString();
            } else {
                StringBuffer stringBuffer5 = new StringBuffer(this.F1 != 4 ? iO2 == 16 ? getResources().getString(R.string.zi) : getResources().getString(R.string.za) : "");
                stringBuffer5.append(str7);
                string = stringBuffer5.toString();
            }
            if (!this.X) {
                h1Var.b(new t2(this, str8));
            }
            h1Var.g(Boolean.TRUE);
            f0 f0Var = h1Var.f425979b;
            if (iO2 == 8 && map.containsKey("coverPicImageUrl")) {
                String str11 = (String) map.get("coverPicImageUrl");
                int iO3 = x8.O((String) map.get("coverPicWidth"), 0);
                int iO4 = x8.O((String) map.get("coverPicHeight"), 0);
                int iO5 = x8.O((String) map.get("picCount"), 0);
                String str12 = (String) map.get("srcUserName");
                if (!x8.K0(str11)) {
                    h1Var.c(xp4.f0.f425956a.a(getContext(), Integer.valueOf(iO2), (String) map.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE), str12, str11, iO3, iO4, iO5, "0", 0));
                    com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
                    aVar.A = false;
                    aVar.B = false;
                    z16 = false;
                }
            }
            if (z16) {
                com.tencent.mm.ui.widget.dialog.a aVar2 = f0Var.f198396b;
                aVar2.f198334r = str6;
                aVar2.U = 8;
                h1Var.i(string);
            }
        } else {
            if (this.M && t7(intent, h1Var, str)) {
                return;
            }
            if (this.P) {
                String string4 = getResources().getString(R.string.vg);
                if (this.U1 != null) {
                    StringBuffer stringBuffer6 = new StringBuffer(string4);
                    stringBuffer6.append(this.U1);
                    string4 = stringBuffer6.toString();
                }
                h1Var.i(string4);
                h1Var.g(Boolean.FALSE);
            } else {
                if (!this.Q) {
                    Class<ds2.a0> cls2 = ds2.a0.class;
                    if (!this.T) {
                        selectConversationUI = this;
                        if (!selectConversationUI.U) {
                            selectConversationUI.H7(h1Var, str);
                            selectConversationUI.I7(h1Var);
                            h1Var.g(Boolean.TRUE);
                            h1Var.f425981d = D7();
                            h1Var.a(new u2(selectConversationUI, intent, str));
                            h1Var.k();
                        }
                        String stringExtra = getIntent().getStringExtra("custom_send_text");
                        String stringExtra2 = getIntent().getStringExtra("Select_Conv_User");
                        k3 k3Var = new k3(this, (HashMap) getIntent().getSerializableExtra("appbrand_params"), stringExtra, getIntent().getStringExtra("kWeAppSourceUsername"), stringExtra2, intent);
                        ((ds2.b0) n0.c(ds2.b0.class)).getClass();
                        kz4.a aVar3 = new kz4.a();
                        aVar3.m(stringExtra);
                        ((b45.b0) ((ds2.a0) n0.c(cls2))).aa(selectConversationUI, aVar3, stringExtra2, t.a(k3Var));
                        return;
                    }
                    String stringExtra3 = getIntent().getStringExtra("Select_Conv_User");
                    String stringExtra4 = getIntent().getStringExtra("kWeAppSourceUsername");
                    String stringExtra5 = getIntent().getStringExtra("KSelectUserList");
                    String str13 = stringExtra5 == null ? "" : stringExtra5;
                    String[] strArrSplit = str13.split(",");
                    e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(stringExtra3);
                    ArrayList arrayList = new ArrayList();
                    String stringExtra6 = getIntent().getStringExtra("custom_send_text");
                    try {
                        int length = strArrSplit.length;
                        int i16 = 0;
                        while (i16 < length) {
                            int i17 = length;
                            String str14 = strArrSplit[i16];
                            if ("notify@all".equals(str14)) {
                                cls = cls2;
                                try {
                                    str3 = str2;
                                    strR = a3.f181960a.getString(R.string.a6j, str2);
                                } catch (Exception e16) {
                                    e = e16;
                                    m2.e("MicroMsg.SelectConversationUI", "dealRetransmitFromAppBrandNotifyGroupMembers e:%s", e);
                                    String str15 = stringExtra6;
                                    b45.j3 j3Var = new b45.j3(this, str15, stringExtra4, str13, strArrSplit, arrayList, stringExtra3, intent);
                                    ((ds2.b0) n0.c(ds2.b0.class)).getClass();
                                    kz4.a aVar4 = new kz4.a();
                                    aVar4.m(str15);
                                    ((b45.b0) ((ds2.a0) n0.c(cls))).aa(this, aVar4, stringExtra3, t.a(j3Var));
                                    return;
                                }
                            } else {
                                str3 = str2;
                                cls = cls2;
                                strR = b2.r(e2VarG0, str14, false);
                            }
                            if (!x8.K0(strR)) {
                                arrayList.add(h65.j.c(strR, str14));
                                if (x8.K0(stringExtra6)) {
                                    m2.s("MicroMsg.SelectConversationUI", "customText is null", null);
                                } else {
                                    if ("notify@all".equals(str14)) {
                                        strReplace = stringExtra6.replace("notify@all", strR + '\u2005');
                                    } else {
                                        strReplace = stringExtra6.replace("@" + str14, "@" + strR).replace("@" + strR, "@" + strR + '\u2005');
                                    }
                                    stringExtra6 = strReplace;
                                }
                            }
                            i16++;
                            length = i17;
                            cls2 = cls;
                            str2 = str3;
                        }
                        cls = cls2;
                    } catch (Exception e17) {
                        e = e17;
                        cls = cls2;
                    }
                    String str152 = stringExtra6;
                    b45.j3 j3Var2 = new b45.j3(this, str152, stringExtra4, str13, strArrSplit, arrayList, stringExtra3, intent);
                    ((ds2.b0) n0.c(ds2.b0.class)).getClass();
                    kz4.a aVar42 = new kz4.a();
                    aVar42.m(str152);
                    ((b45.b0) ((ds2.a0) n0.c(cls))).aa(this, aVar42, stringExtra3, t.a(j3Var2));
                    return;
                }
                h1Var.i(getResources().getString(R.string.xw));
                h1Var.g(Boolean.FALSE);
            }
        }
        selectConversationUI = this;
        h1Var.f425981d = D7();
        h1Var.a(new u2(selectConversationUI, intent, str));
        h1Var.k();
    }

    public final void z7() {
        m2.j("MicroMsg.SelectConversationUI", "doSendCardOrQRCode2CallSelectContactUI", null);
        Intent intent = new Intent(this, (Class<?>) SelectContactUI.class);
        h5.e();
        intent.putExtra("list_attr", h5.f193830f);
        intent.putExtra("list_type", 3);
        intent.putExtra("be_send_card_name", this.f197643u1);
        intent.putExtra("block_contact", getIntent().getStringExtra("Select_block_List"));
        intent.putExtra("Add_SendCard", true);
        intent.putExtra("titile", getString(R.string.fx));
        intent.putExtra("Forbid_SelectChatRoom", this.f197633p1 && d3.d4(this.f197643u1));
        getContext().startActivityForResult(intent, 3);
    }
}
