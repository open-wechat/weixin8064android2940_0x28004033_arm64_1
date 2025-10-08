package nc1;

import android.content.Intent;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import tw4.e1;
import wq4.bw4;
import wq4.ib;
import wq4.jb;
import wq4.ob;
import wq4.p03;
import wq4.ys5;

/* loaded from: classes8.dex */
public class j implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f309831a;

    public j(c0 c0Var) {
        this.f309831a = c0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(final int i16, final int i17, final String str, final com.tencent.mm.modelbase.o oVar) {
        this.f309831a.f309813a.runOnUiThread(new Runnable() { // from class: nc1.j$$a
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                com.tencent.mm.protobuf.f fVar;
                boolean zBooleanValue;
                wd1.c0 c0Var;
                boolean zBooleanValue2;
                wd1.c0 c0Var2;
                c0 c0Var3 = this.f309832d.f309831a;
                AppBrandIDCardUI appBrandIDCardUI = c0Var3.f309813a;
                r3 r3Var = appBrandIDCardUI.A;
                if (r3Var != null && r3Var.isShowing()) {
                    appBrandIDCardUI.A.dismiss();
                }
                int i18 = i16;
                int i19 = i17;
                com.tencent.mm.modelbase.o oVar2 = oVar;
                if (i18 != 0 || i19 != 0 || (fVar = oVar2.f66621b.f66604a) == null) {
                    m2.e("MicroMsg.AppBrandIDCardUI", "getIDCardInfo cgi failed, errType = %d, errCode = %d, errMsg = %s, rr.resp = %s", Integer.valueOf(i18), Integer.valueOf(i19), str, oVar2.f66621b.f66604a);
                    Intent intent = new Intent();
                    intent.putExtra("intent_err_code", CodecError.DEQUEUEINPUTBUFFER_ILLEGAL);
                    intent.putExtra("intent_err_msg", "network err");
                    appBrandIDCardUI.setResult(1, intent);
                    appBrandIDCardUI.finish();
                    return;
                }
                ys5 ys5Var = (ys5) fVar;
                jb jbVar = ys5Var.f415487d;
                if (jbVar == null) {
                    m2.e("MicroMsg.AppBrandIDCardUI", "ShowAuthorizeUserIDResp.auth_base_response is err", null);
                    Intent intent2 = new Intent();
                    intent2.putExtra("intent_err_code", CodecError.DEQUEUEINPUTBUFFER_ILLEGAL);
                    intent2.putExtra("intent_err_msg", "network err");
                    appBrandIDCardUI.setResult(1, intent2);
                    appBrandIDCardUI.finish();
                    return;
                }
                m2.e("MicroMsg.AppBrandIDCardUI", "ShowAuthorizeUserIDResp.auth_base_response.err_code is %d", Integer.valueOf(jbVar.f402239d));
                m2.j("MicroMsg.AppBrandIDCardUI", "ShowAuthorizeUserIDResp.show_status:%d", Integer.valueOf(ys5Var.f415488e));
                int i26 = ys5Var.f415488e;
                if (i26 != 0) {
                    if (i26 != 1) {
                        m2.e("MicroMsg.AppBrandIDCardUI", "ShowAuthorizeUserIDResp.show_status error", null);
                        return;
                    }
                    m2.j("MicroMsg.AppBrandIDCardUI", "showAlert errCode:%d, errMsg:%s", Integer.valueOf(ys5Var.f415487d.f402239d), ys5Var.f415487d.f402240e);
                    jb jbVar2 = ys5Var.f415487d;
                    int i27 = jbVar2.f402239d;
                    String str2 = jbVar2.f402240e;
                    ib ibVar = ys5Var.f415489f;
                    e1.J(appBrandIDCardUI, false, ibVar.f401440e, ibVar.f401439d, appBrandIDCardUI.getString(R.string.f46133mk), "", new k(c0Var3, i27, str2), new l(c0Var3));
                    return;
                }
                if (ys5Var.f415487d.f402239d != 0) {
                    m2.e("MicroMsg.AppBrandIDCardUI", "ShowAuthorizeUserIDResp.auth_base_response is not ok", null);
                    Intent intent3 = new Intent();
                    intent3.putExtra("intent_err_code", ys5Var.f415487d.f402239d);
                    intent3.putExtra("intent_err_msg", ys5Var.f415487d.f402240e);
                    appBrandIDCardUI.setResult(1, intent3);
                    appBrandIDCardUI.finish();
                    return;
                }
                appBrandIDCardUI.f84313p = ys5Var;
                int i28 = appBrandIDCardUI.f84320w;
                if (i28 == 0) {
                    m2.j("MicroMsg.AppBrandIDCardUI", "switchToShowFragment", null);
                    ((rd5.t0) rd5.t0.f344539d).B(new g0(appBrandIDCardUI));
                    return;
                }
                wt0.q0 q0Var = wt0.q0.f417042d;
                if (i28 == 1) {
                    z31.p pVar = appBrandIDCardUI.f84323z;
                    if (pVar != null && (c0Var2 = appBrandIDCardUI.f84322y) != null) {
                        c0Var2.c(pVar);
                    }
                    ys5 ys5Var2 = appBrandIDCardUI.f84313p;
                    if (ys5Var2 == null) {
                        m2.e("MicroMsg.AppBrandIDCardUI", "lost idcard show info", null);
                        appBrandIDCardUI.setResult(0);
                        appBrandIDCardUI.finish();
                        return;
                    }
                    if (ys5Var2.f415503w == null) {
                        m2.e("MicroMsg.AppBrandIDCardUI", "lost idcard info", null);
                        appBrandIDCardUI.setResult(0);
                        appBrandIDCardUI.finish();
                        return;
                    }
                    z31.p pVar2 = new z31.p(appBrandIDCardUI.getContext());
                    appBrandIDCardUI.f84323z = pVar2;
                    pVar2.F = new i0(appBrandIDCardUI);
                    pVar2.E = new j0(appBrandIDCardUI);
                    pVar2.A = new k0(appBrandIDCardUI);
                    pVar2.B = new l0(appBrandIDCardUI);
                    pVar2.C = new s(appBrandIDCardUI);
                    pVar2.G = new t(appBrandIDCardUI);
                    pVar2.H = new u(appBrandIDCardUI);
                    z31.p pVar3 = appBrandIDCardUI.f84323z;
                    String str3 = appBrandIDCardUI.f84313p.f415491h;
                    pVar3.getClass();
                    wt0.d0.f417016a.b(pVar3.f441326e, str3, wt0.a.h(), q0Var);
                    if (TextUtils.isEmpty(appBrandIDCardUI.f84319v)) {
                        appBrandIDCardUI.f84319v = appBrandIDCardUI.f84313p.f415492i;
                    }
                    z31.p pVar4 = appBrandIDCardUI.f84323z;
                    String str4 = appBrandIDCardUI.f84319v;
                    pVar4.getClass();
                    if (str4 == null) {
                        str4 = "";
                    }
                    pVar4.f441327f.setText(str4);
                    z31.p pVar5 = appBrandIDCardUI.f84323z;
                    String str5 = appBrandIDCardUI.f84313p.f415503w.f400697f;
                    pVar5.getClass();
                    if (str5 == null) {
                        str5 = "";
                    }
                    pVar5.f441328g.setText(str5);
                    z31.p pVar6 = appBrandIDCardUI.f84323z;
                    String str6 = appBrandIDCardUI.f84313p.f415503w.f400698g;
                    pVar6.getClass();
                    if (str6 == null) {
                        str6 = "";
                    }
                    pVar6.f441331m.setText(str6);
                    z31.p pVar7 = appBrandIDCardUI.f84323z;
                    String str7 = appBrandIDCardUI.f84313p.f415503w.f400699h;
                    pVar7.getClass();
                    if (str7 == null) {
                        str7 = "";
                    }
                    pVar7.f441334p.setText(str7);
                    z31.p pVar8 = appBrandIDCardUI.f84323z;
                    Boolean boolValueOf = Boolean.valueOf(appBrandIDCardUI.f84313p.f415501u);
                    if (boolValueOf != null) {
                        pVar8.getClass();
                        zBooleanValue2 = boolValueOf.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    pVar8.f441338t.setChecked(zBooleanValue2);
                    pVar8.f441341w.setEnabled(boolValueOf != null ? boolValueOf.booleanValue() : false);
                    z31.p pVar9 = appBrandIDCardUI.f84323z;
                    String str8 = appBrandIDCardUI.f84313p.f415496p;
                    pVar9.getClass();
                    boolean zK0 = x8.K0(str8);
                    CharSequence text = str8;
                    if (zK0) {
                        text = pVar9.getContext().getText(R.string.f46134ml);
                    }
                    pVar9.f441341w.setText(text);
                    z31.p pVar10 = appBrandIDCardUI.f84323z;
                    String str9 = appBrandIDCardUI.f84313p.f415502v;
                    pVar10.getClass();
                    boolean zK02 = x8.K0(str9);
                    CharSequence text2 = str9;
                    if (zK02) {
                        text2 = pVar10.getContext().getText(R.string.f46135mm);
                    }
                    pVar10.f441338t.setText(text2);
                    ob obVar = appBrandIDCardUI.f84313p.f415503w.f400701m;
                    if (obVar != null) {
                        z31.p pVar11 = appBrandIDCardUI.f84323z;
                        String str10 = obVar.f406401d;
                        if (str10 != null) {
                            TextView textView = pVar11.f441339u;
                            textView.setText(str10);
                            textView.setOnClickListener(new z31.o(pVar11));
                        } else {
                            pVar11.getClass();
                        }
                    }
                    if (appBrandIDCardUI.f84313p.f415503w.f400695d != null) {
                        appBrandIDCardUI.f84323z.d(appBrandIDCardUI.f84313p.f415503w.f400695d.f398082d + " " + appBrandIDCardUI.f84313p.f415503w.f400695d.f398083e);
                    } else {
                        m2.j("MicroMsg.AppBrandIDCardUI", "no id card info", null);
                    }
                    ArrayList arrayList = new ArrayList();
                    p03 p03Var = appBrandIDCardUI.f84313p.f415503w.f400696e;
                    if (p03Var != null) {
                        bw4 bw4Var = p03Var.f406939d;
                        if (bw4Var != null) {
                            String str11 = bw4Var.f395950d;
                            String str12 = str11 == null ? "" : str11;
                            String str13 = bw4Var.f395951e;
                            String str14 = str13 == null ? "" : str13;
                            String str15 = bw4Var.f395954h;
                            String str16 = str15 == null ? "" : str15;
                            String str17 = bw4Var.f395955i;
                            String str18 = str17 == null ? "" : str17;
                            String str19 = bw4Var.f395956m;
                            arrayList.add(new PhoneItem(str12, str14, str16, str18, str19 == null ? "" : str19, bw4Var.f395952f, bw4Var.f395953g, true, false, ""));
                        }
                        LinkedList linkedList = appBrandIDCardUI.f84313p.f415503w.f400696e.f406940e;
                        if (linkedList != null) {
                            Iterator it = linkedList.iterator();
                            while (it.hasNext()) {
                                bw4 bw4Var2 = (bw4) it.next();
                                String str20 = bw4Var2.f395950d;
                                String str21 = str20 == null ? "" : str20;
                                String str22 = bw4Var2.f395951e;
                                String str23 = str22 == null ? "" : str22;
                                String str24 = bw4Var2.f395954h;
                                String str25 = str24 == null ? "" : str24;
                                String str26 = bw4Var2.f395955i;
                                String str27 = str26 == null ? "" : str26;
                                String str28 = bw4Var2.f395956m;
                                arrayList.add(new PhoneItem(str21, str23, str25, str27, str28 == null ? "" : str28, bw4Var2.f395952f, bw4Var2.f395953g, false, false, ""));
                            }
                        }
                    }
                    lb1.o0 o0Var = lb1.o0.f297233a;
                    List listC = o0Var.c(arrayList, o0Var.b());
                    appBrandIDCardUI.f84323z.e(listC == null ? new ArrayList() : (ArrayList) listC);
                    o0Var.d(listC);
                    wd1.c0 c0Var4 = appBrandIDCardUI.f84322y;
                    if (c0Var4 != null) {
                        c0Var4.b(appBrandIDCardUI.f84323z);
                        return;
                    }
                    return;
                }
                if (i28 == 2) {
                    z31.p pVar12 = appBrandIDCardUI.f84323z;
                    if (pVar12 != null && (c0Var = appBrandIDCardUI.f84322y) != null) {
                        c0Var.c(pVar12);
                    }
                    ys5 ys5Var3 = appBrandIDCardUI.f84313p;
                    if (ys5Var3 == null) {
                        m2.e("MicroMsg.AppBrandIDCardUI", "wecoin lost idcard show info", null);
                        appBrandIDCardUI.setResult(0);
                        appBrandIDCardUI.finish();
                        return;
                    }
                    if (ys5Var3.f415503w == null) {
                        m2.e("MicroMsg.AppBrandIDCardUI", "wecoin lost idcard info", null);
                        appBrandIDCardUI.setResult(0);
                        appBrandIDCardUI.finish();
                        return;
                    }
                    z31.p pVar13 = new z31.p(appBrandIDCardUI.getContext());
                    appBrandIDCardUI.f84323z = pVar13;
                    pVar13.f441326e.setVisibility(8);
                    pVar13.f441329h.setVisibility(8);
                    appBrandIDCardUI.f84323z.f441325d.setBackgroundResource(R.drawable.b8p);
                    z31.p pVar14 = appBrandIDCardUI.f84323z;
                    v vVar = new v(appBrandIDCardUI);
                    pVar14.getClass();
                    pVar14.E = vVar;
                    z31.p pVar15 = appBrandIDCardUI.f84323z;
                    w wVar = new w(appBrandIDCardUI);
                    pVar15.getClass();
                    pVar15.A = wVar;
                    z31.p pVar16 = appBrandIDCardUI.f84323z;
                    x xVar = new x(appBrandIDCardUI);
                    pVar16.getClass();
                    pVar16.B = xVar;
                    z31.p pVar17 = appBrandIDCardUI.f84323z;
                    y yVar = new y(appBrandIDCardUI);
                    pVar17.getClass();
                    pVar17.D = yVar;
                    z31.p pVar18 = appBrandIDCardUI.f84323z;
                    z zVar = new z(appBrandIDCardUI);
                    pVar18.getClass();
                    pVar18.C = zVar;
                    z31.p pVar19 = appBrandIDCardUI.f84323z;
                    a0 a0Var = new a0(appBrandIDCardUI);
                    pVar19.getClass();
                    pVar19.G = a0Var;
                    z31.p pVar20 = appBrandIDCardUI.f84323z;
                    b0 b0Var = new b0(appBrandIDCardUI);
                    pVar20.getClass();
                    pVar20.H = b0Var;
                    z31.p pVar21 = appBrandIDCardUI.f84323z;
                    String str29 = appBrandIDCardUI.f84313p.f415491h;
                    pVar21.getClass();
                    wt0.d0.f417016a.b(pVar21.f441326e, str29, wt0.a.h(), q0Var);
                    z31.p pVar22 = appBrandIDCardUI.f84323z;
                    String str30 = appBrandIDCardUI.f84308h;
                    pVar22.getClass();
                    if (str30 == null) {
                        str30 = "";
                    }
                    pVar22.f441327f.setText(str30);
                    z31.p pVar23 = appBrandIDCardUI.f84323z;
                    String str31 = appBrandIDCardUI.f84313p.f415503w.f400697f;
                    pVar23.getClass();
                    if (str31 == null) {
                        str31 = "";
                    }
                    pVar23.f441328g.setText(str31);
                    if (x8.K0(appBrandIDCardUI.f84309i)) {
                        z31.p pVar24 = appBrandIDCardUI.f84323z;
                        String str32 = appBrandIDCardUI.f84313p.f415503w.f400698g;
                        pVar24.getClass();
                        if (str32 == null) {
                            str32 = "";
                        }
                        pVar24.f441331m.setText(str32);
                    } else {
                        z31.p pVar25 = appBrandIDCardUI.f84323z;
                        String str33 = appBrandIDCardUI.f84309i;
                        pVar25.getClass();
                        if (str33 == null) {
                            str33 = "";
                        }
                        pVar25.f441331m.setText(str33);
                    }
                    z31.p pVar26 = appBrandIDCardUI.f84323z;
                    String str34 = appBrandIDCardUI.f84313p.f415503w.f400699h;
                    pVar26.getClass();
                    if (str34 == null) {
                        str34 = "";
                    }
                    pVar26.f441334p.setText(str34);
                    boolean z16 = appBrandIDCardUI.f84313p.f415501u;
                    appBrandIDCardUI.M6(z16 ? 12 : 13);
                    z31.p pVar27 = appBrandIDCardUI.f84323z;
                    Boolean boolValueOf2 = Boolean.valueOf(z16);
                    if (boolValueOf2 != null) {
                        pVar27.getClass();
                        zBooleanValue = boolValueOf2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    pVar27.f441338t.setChecked(zBooleanValue);
                    pVar27.f441341w.setEnabled(boolValueOf2 != null ? boolValueOf2.booleanValue() : false);
                    z31.p pVar28 = appBrandIDCardUI.f84323z;
                    String str35 = appBrandIDCardUI.f84313p.f415496p;
                    pVar28.getClass();
                    boolean zK03 = x8.K0(str35);
                    CharSequence text3 = str35;
                    if (zK03) {
                        text3 = pVar28.getContext().getText(R.string.f46134ml);
                    }
                    pVar28.f441341w.setText(text3);
                    z31.p pVar29 = appBrandIDCardUI.f84323z;
                    String str36 = appBrandIDCardUI.f84313p.f415502v;
                    pVar29.getClass();
                    boolean zK04 = x8.K0(str36);
                    CharSequence text4 = str36;
                    if (zK04) {
                        text4 = pVar29.getContext().getText(R.string.f46135mm);
                    }
                    pVar29.f441338t.setText(text4);
                    ob obVar2 = appBrandIDCardUI.f84313p.f415503w.f400701m;
                    if (obVar2 != null) {
                        z31.p pVar30 = appBrandIDCardUI.f84323z;
                        String str37 = obVar2.f406401d;
                        if (str37 != null) {
                            TextView textView2 = pVar30.f441339u;
                            textView2.setText(str37);
                            textView2.setOnClickListener(new z31.o(pVar30));
                        } else {
                            pVar30.getClass();
                        }
                    }
                    if (appBrandIDCardUI.f84313p.f415503w.f400695d != null) {
                        appBrandIDCardUI.f84323z.d(appBrandIDCardUI.f84313p.f415503w.f400695d.f398082d + " " + appBrandIDCardUI.f84313p.f415503w.f400695d.f398083e);
                    } else {
                        m2.j("MicroMsg.AppBrandIDCardUI", "wecoin no id card info", null);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    p03 p03Var2 = appBrandIDCardUI.f84313p.f415503w.f400696e;
                    if (p03Var2 != null) {
                        bw4 bw4Var3 = p03Var2.f406939d;
                        if (bw4Var3 != null) {
                            String str38 = bw4Var3.f395950d;
                            String str39 = str38 == null ? "" : str38;
                            String str40 = bw4Var3.f395951e;
                            String str41 = str40 == null ? "" : str40;
                            String str42 = bw4Var3.f395954h;
                            String str43 = str42 == null ? "" : str42;
                            String str44 = bw4Var3.f395955i;
                            String str45 = str44 == null ? "" : str44;
                            String str46 = bw4Var3.f395956m;
                            arrayList2.add(new PhoneItem(str39, str41, str43, str45, str46 == null ? "" : str46, bw4Var3.f395952f, bw4Var3.f395953g, true, false, ""));
                        }
                        LinkedList linkedList2 = appBrandIDCardUI.f84313p.f415503w.f400696e.f406940e;
                        if (linkedList2 != null) {
                            Iterator it5 = linkedList2.iterator();
                            while (it5.hasNext()) {
                                bw4 bw4Var4 = (bw4) it5.next();
                                String str47 = bw4Var4.f395950d;
                                String str48 = str47 == null ? "" : str47;
                                String str49 = bw4Var4.f395951e;
                                String str50 = str49 == null ? "" : str49;
                                String str51 = bw4Var4.f395954h;
                                String str52 = str51 == null ? "" : str51;
                                String str53 = bw4Var4.f395955i;
                                String str54 = str53 == null ? "" : str53;
                                String str55 = bw4Var4.f395956m;
                                arrayList2.add(new PhoneItem(str48, str50, str52, str54, str55 == null ? "" : str55, bw4Var4.f395952f, bw4Var4.f395953g, false, false, ""));
                            }
                        }
                    }
                    lb1.o0 o0Var2 = lb1.o0.f297233a;
                    List listC2 = o0Var2.c(arrayList2, o0Var2.b());
                    appBrandIDCardUI.f84323z.e(listC2 == null ? new ArrayList() : (ArrayList) listC2);
                    o0Var2.d(listC2);
                    wd1.c0 c0Var5 = appBrandIDCardUI.f84322y;
                    if (c0Var5 != null) {
                        c0Var5.b(appBrandIDCardUI.f84323z);
                    }
                }
            }
        });
    }
}
