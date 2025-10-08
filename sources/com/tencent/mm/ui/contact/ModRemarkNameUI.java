package com.tencent.mm.ui.contact;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.pluginsdk.ui.ProfileEditPhoneNumberView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

@Deprecated
/* loaded from: classes.dex */
public class ModRemarkNameUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: s1 */
    public static final /* synthetic */ int f193541s1 = 0;
    public ImageView A;
    public ImageView B;
    public ImageView C;
    public TextView D;
    public String E;
    public View L;
    public TextView M;
    public TextView N;
    public LinearLayout P;
    public String Q;
    public ProfileEditPhoneNumberView S;
    public FlowLayout T;
    public boolean Y;
    public long Z;

    /* renamed from: e */
    public MMLimitedClearEditText f193543e;

    /* renamed from: f */
    public TextView f193544f;

    /* renamed from: g */
    public com.tencent.mm.storage.d3 f193545g;

    /* renamed from: h */
    public com.tencent.mm.storage.v9 f193546h;

    /* renamed from: i */
    public String f193547i;

    /* renamed from: m */
    public int f193549m;

    /* renamed from: p */
    public String f193552p;

    /* renamed from: p0 */
    public int f193553p0;

    /* renamed from: r */
    public String f193557r;

    /* renamed from: w */
    public TextView f193563w;

    /* renamed from: x */
    public View f193564x;

    /* renamed from: x0 */
    public int f193565x0;

    /* renamed from: y */
    public String f193566y;

    /* renamed from: z */
    public LinearLayout f193568z;

    /* renamed from: n */
    public String f193550n = "";

    /* renamed from: o */
    public String f193551o = "";

    /* renamed from: q */
    public int f193555q = -1;

    /* renamed from: s */
    public boolean f193559s = false;

    /* renamed from: t */
    public MMLimitedClearEditText f193560t = null;

    /* renamed from: u */
    public String f193561u = "";

    /* renamed from: v */
    public boolean f193562v = false;
    public int F = 0;
    public final ArrayList G = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();

    /* renamed from: J */
    public int f193542J = 9;
    public final d6 K = new d6(this, null);
    public int R = 0;
    public List U = new ArrayList();
    public final List V = new ArrayList();
    public final List W = new ArrayList();
    public boolean X = false;

    /* renamed from: y0 */
    public final HashSet f193567y0 = new HashSet();

    /* renamed from: l1 */
    public final HashSet f193548l1 = new HashSet();

    /* renamed from: p1 */
    public final HashSet f193554p1 = new HashSet();

    /* renamed from: q1 */
    public final HashSet f193556q1 = new HashSet();

    /* renamed from: r1 */
    public final HashSet f193558r1 = new HashSet();

    public static void K6(ModRemarkNameUI modRemarkNameUI, int i16) {
        modRemarkNameUI.F--;
        ArrayList arrayList = modRemarkNameUI.G;
        arrayList.remove(i16);
        if (i16 == 0) {
            modRemarkNameUI.A.setVisibility(8);
        } else if (i16 == 1) {
            modRemarkNameUI.B.setVisibility(8);
        } else if (i16 == 2) {
            modRemarkNameUI.C.setVisibility(8);
        }
        modRemarkNameUI.f193568z.setVisibility(0);
        modRemarkNameUI.D.setVisibility(8);
        modRemarkNameUI.W6(arrayList, 0);
        modRemarkNameUI.O6();
    }

    public static void L6(ModRemarkNameUI modRemarkNameUI) throws Resources.NotFoundException, NoSuchAlgorithmException {
        int i16 = modRemarkNameUI.f193549m;
        if (i16 != 0) {
            if (i16 == 3) {
                String strTrim = modRemarkNameUI.f193543e.getText().toString().trim();
                Intent intent = new Intent();
                if (com.tencent.mm.sdk.platformtools.x8.K0(strTrim)) {
                    strTrim = modRemarkNameUI.getResources().getString(R.string.jfq);
                }
                intent.putExtra("k_sns_tag_name", strTrim);
                modRemarkNameUI.setResult(-1, intent);
                modRemarkNameUI.finish();
                return;
            }
            if (i16 != 4) {
                return;
            }
            String strTrim2 = modRemarkNameUI.f193543e.getText().toString().trim();
            if (strTrim2.length() > 32) {
                tw4.e1.x(modRemarkNameUI.getContext(), modRemarkNameUI.getString(R.string.i41), modRemarkNameUI.getString(R.string.i6g), modRemarkNameUI.getString(R.string.sg), null);
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("Contact_Nick", strTrim2);
            modRemarkNameUI.setResult(-1, intent2);
            modRemarkNameUI.finish();
            new UpdateSearchIndexAtOnceEvent().e();
            return;
        }
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.ModRemarkName", "!MMCore.hasSetUin()", null);
        } else if (modRemarkNameUI.f193543e == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.ModRemarkName", "remarkName == null in dealModNickName(), return", null);
        } else {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(modRemarkNameUI.f193545g.h1(), true);
            if (d3VarN != null && !TextUtils.isEmpty(d3VarN.h1())) {
                modRemarkNameUI.f193545g = d3VarN;
            }
            String strTrim3 = modRemarkNameUI.f193543e.getText().toString().trim();
            com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ModRemarkName", "Set New RemarkName : " + strTrim3 + ", Report kvStat, addContactScene = " + modRemarkNameUI.f193542J, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10448, Integer.valueOf(modRemarkNameUI.f193542J));
            if (modRemarkNameUI.f193562v) {
                modRemarkNameUI.f193545g.y1(strTrim3);
                modRemarkNameUI.f193545g.e3(modRemarkNameUI.f193560t.getText().toString());
                boolean zU6 = modRemarkNameUI.U6();
                ArrayList arrayList = modRemarkNameUI.I;
                if (zU6) {
                    ArrayList arrayList2 = modRemarkNameUI.G;
                    int size = arrayList2 != null ? arrayList2.size() : 0;
                    if (size > 0) {
                        for (int i17 = 0; i17 < size; i17++) {
                            String strC = pv0.o.h().c(modRemarkNameUI.f193547i, i17);
                            if (!strC.equals(arrayList2.get(i17))) {
                                com.tencent.mm.vfs.w6.c((String) arrayList2.get(i17), strC);
                                com.tencent.mm.vfs.w6.h((String) arrayList2.get(i17));
                            }
                            arrayList.add(strC);
                        }
                    }
                    modRemarkNameUI.Q6();
                } else {
                    arrayList.clear();
                    arrayList.addAll(modRemarkNameUI.H);
                }
                modRemarkNameUI.f193545g.f3(com.tencent.mm.contact.b.b(arrayList));
                com.tencent.mm.storage.v9 v9Var = new com.tencent.mm.storage.v9(modRemarkNameUI.f193545g.h1(), strTrim3);
                v9Var.field_conDescription = modRemarkNameUI.f193560t.getText().toString().trim();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(modRemarkNameUI.Q)) {
                    v9Var.field_contactLabels = modRemarkNameUI.Q;
                }
                ((com.tencent.mm.storage.x9) nt0.n8.b().C()).replace(v9Var);
                ((com.tencent.mm.storage.o3) nt0.n8.b().r()).l0(modRemarkNameUI.f193545g);
            }
            modRemarkNameUI.finish();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ModRemarkName", "cpan[saveStranger]", null);
        com.tencent.mm.storage.v9 v9VarG0 = ((com.tencent.mm.storage.x9) nt0.n8.b().C()).G0(modRemarkNameUI.f193547i);
        List list = modRemarkNameUI.W;
        if (list != null) {
            String strH = ((kz2.b) lz2.a.a()).h(list);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strH)) {
                v9VarG0.field_contactLabels = "";
                ((com.tencent.mm.storage.x9) nt0.n8.b().C()).replace(v9VarG0);
            } else {
                v9VarG0.field_contactLabels = strH;
                if (com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) {
                    v9VarG0.field_encryptUsername = modRemarkNameUI.f193547i;
                }
                ((com.tencent.mm.storage.x9) nt0.n8.b().C()).replace(v9VarG0);
            }
        }
        d05.z zVar = d05.z.f207384a;
        if (((sz2.m) zVar.a(modRemarkNameUI).a(sz2.m.class)).D3()) {
            ((sz2.m) zVar.a(modRemarkNameUI).a(sz2.m.class)).F3();
        }
        modRemarkNameUI.R6(1L);
    }

    public static void M6(ModRemarkNameUI modRemarkNameUI, int i16) throws ClassNotFoundException {
        modRemarkNameUI.getClass();
        Intent intent = new Intent(modRemarkNameUI, (Class<?>) ContactRemarkImagePreviewUI.class);
        intent.putExtra("Contact_User", modRemarkNameUI.f193547i);
        intent.putExtra("remark_image_path", modRemarkNameUI.G);
        intent.putExtra("selected_item", i16);
        intent.putExtra("view_only", false);
        modRemarkNameUI.startActivityForResult(intent, 400);
    }

    public final boolean N6(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        if (list2 != null) {
            arrayList2.addAll(list2);
        }
        Collections.sort(arrayList);
        Collections.sort(arrayList2);
        return !arrayList.equals(arrayList2);
    }

    public final void O6() {
        this.X = this.S.e();
        if ((!T6() && !V6() && !U6() && !this.X) || this.f193543e.c() || this.f193560t.c()) {
            enableOptionMenu(false);
        } else {
            enableOptionMenu(true);
        }
        if (((sz2.m) component(sz2.m.class)).D3()) {
            enableOptionMenu(true);
        }
    }

    public final String P6(String str, int i16) {
        if (!com.tencent.mm.vfs.w6.k(str)) {
            return null;
        }
        int iA = com.tencent.mm.sdk.platformtools.l.a(str);
        String str2 = pv0.o.h().c(this.f193547i, i16) + ".tmp";
        if (!com.tencent.mm.sdk.platformtools.x.s(str, 1080, 1080, Bitmap.CompressFormat.JPEG, 80, str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.ModRemarkName", "createThumbNail big pic fail", null);
            return null;
        }
        if (iA == 0 || com.tencent.mm.sdk.platformtools.x.u0(str2, iA, Bitmap.CompressFormat.JPEG, 80, str2)) {
            return str2;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.ModRemarkName", "rotate big pic fail", null);
        return null;
    }

    public final void Q6() throws NoSuchAlgorithmException {
        Iterable<com.tencent.mm.vfs.x1> iterableT;
        String strA = pv0.o.h().a(this.f193547i);
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(strA);
        if (r6Var.m() && r6Var.w() && (iterableT = com.tencent.mm.vfs.w6.t(strA, true)) != null) {
            for (com.tencent.mm.vfs.x1 x1Var : iterableT) {
                if (x1Var != null) {
                    if (!this.I.contains(strA + x1Var.f199918b)) {
                        x1Var.a();
                    }
                }
            }
        }
    }

    public void R6(long j16) {
        if (j16 == 1) {
            ((u70.k2) d05.z.f207384a.a(this).a(u70.k2.class)).M3(this.f193543e.getText().toString(), this.S.getPhoneNumberList(), this.G);
            ((yf3.v1) component(yf3.v1.class)).B3();
        }
        ((rd5.t0) rd5.t0.f344539d).g(new t5(this, j16));
    }

    public final void S6() {
        boolean zV6 = V6();
        boolean zT6 = T6();
        if (zV6 || zT6 || U6()) {
            tw4.e1.z(this, getString(R.string.bgj), null, getString(R.string.bgl), getString(R.string.bgk), new r5(this), new s5(this));
        } else {
            finish();
            R6(2L);
        }
    }

    public final boolean T6() {
        String strTrim = this.f193560t.getText().toString().trim();
        String str = this.f193561u;
        return (str == null || !str.equals(strTrim)) && !(com.tencent.mm.sdk.platformtools.x8.K0(this.f193561u) && com.tencent.mm.sdk.platformtools.x8.K0(strTrim));
    }

    public final boolean U6() {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        ArrayList arrayList2 = this.G;
        return (size == arrayList2.size() && arrayList.containsAll(arrayList2)) ? false : true;
    }

    public final boolean V6() {
        String strTrim = this.f193543e.getText().toString().trim();
        if (strTrim == null) {
            strTrim = "";
        }
        int i16 = this.f193549m;
        if (i16 == 0) {
            int i17 = this.f193555q;
            if (i17 == 1) {
                return !com.tencent.mm.sdk.platformtools.x8.K0(strTrim) || this.f193559s;
            }
            if (i17 == 2) {
                return ((com.tencent.mm.sdk.platformtools.x8.K0(strTrim) && com.tencent.mm.sdk.platformtools.x8.K0(this.f193552p)) || strTrim.equals(this.f193552p)) ? false : true;
            }
        }
        if (i16 == 3 && !com.tencent.mm.sdk.platformtools.x8.K0(this.f193552p)) {
            return !this.f193552p.equals(strTrim);
        }
        String str = this.f193551o;
        if (str == null || !str.equals(strTrim)) {
            return (com.tencent.mm.sdk.platformtools.x8.K0(this.f193551o) && com.tencent.mm.sdk.platformtools.x8.K0(strTrim)) ? false : true;
        }
        return false;
    }

    public final void W6(ArrayList arrayList, int i16) {
        Bitmap bitmapA;
        this.D.setVisibility(8);
        this.f193568z.setVisibility(0);
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            float fG = is4.a.g(this);
            com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if ((!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) && (bitmapA = com.tencent.mm.sdk.platformtools.j.a(str, fG)) != null) {
                if (i16 == 0) {
                    this.F = 1;
                    this.A.setVisibility(0);
                    this.A.setImageBitmap(bitmapA);
                    this.B.setVisibility(8);
                    this.C.setVisibility(8);
                } else if (i16 == 1) {
                    this.F = 2;
                    this.B.setVisibility(0);
                    this.B.setImageBitmap(bitmapA);
                    this.C.setVisibility(8);
                } else if (i16 == 2) {
                    this.F = 3;
                    this.C.setVisibility(0);
                    this.C.setImageBitmap(bitmapA);
                    this.f193568z.setVisibility(8);
                    this.D.setVisibility(0);
                }
                i16++;
            }
        }
    }

    public final void X6() {
        List listF;
        com.tencent.mm.storage.v9 v9VarG0 = ((com.tencent.mm.storage.x9) nt0.n8.b().C()).G0(this.f193547i);
        this.f193546h = v9VarG0;
        if (v9VarG0 != null) {
            this.Q = v9VarG0.field_contactLabels;
            listF = ((kz2.b) lz2.a.a()).f(this.Q);
        } else {
            listF = null;
        }
        if (this.U == null) {
            this.U = new ArrayList();
        }
        List list = this.V;
        ((ArrayList) list).clear();
        this.U.clear();
        List list2 = this.W;
        ((ArrayList) list2).clear();
        if (listF != null) {
            this.U.addAll(listF);
            ((ArrayList) list).addAll(listF);
            ((ArrayList) list2).addAll(listF);
        } else {
            new ArrayList();
        }
        List listC = ((kz2.b) lz2.a.a()).c();
        if (listC != null) {
            int i16 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) listC;
                if (i16 >= arrayList.size()) {
                    break;
                }
                if (!this.U.contains(arrayList.get(i16))) {
                    this.U.add((String) arrayList.get(i16));
                }
                i16++;
            }
        }
        Y6(list);
        this.f193553p0 = ((ArrayList) listC).size();
        this.f193565x0 = ((ArrayList) list).size();
        this.f193567y0.addAll(list);
    }

    public final void Y6(List list) {
        ArrayList arrayList = (ArrayList) ((sz2.m) d05.z.f207384a.a(this).a(sz2.m.class)).K3(list);
        if (arrayList.isEmpty()) {
            this.M.setText("");
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        while (i16 < arrayList.size()) {
            sb6.append((String) arrayList.get(i16));
            sb6.append(i16 < arrayList.size() + (-1) ? "\uff0c" : "");
            i16++;
        }
        this.M.setText(sb6.toString());
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c2d;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet(super.importUIComponents());
        hashSet.add(u70.k2.class);
        hashSet.add(j05.k.class);
        hashSet.add(sz2.m.class);
        hashSet.add(yf3.v1.class);
        hashSet.add(u70.b.class);
        return hashSet;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        ArrayList arrayList;
        com.tencent.mm.storage.d3 d3Var;
        boolean z16;
        boolean z17;
        TextView textView;
        int i16;
        String stringExtra = getIntent().getStringExtra("Contact_User");
        this.f193547i = stringExtra;
        if (stringExtra != null && stringExtra.length() > 0) {
            this.f193545g = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(this.f193547i, true);
            this.f193546h = ((com.tencent.mm.storage.x9) nt0.n8.b().C()).G0(this.f193547i);
            Object[] objArr = new Object[3];
            objArr[0] = this.f193547i;
            objArr[1] = Boolean.valueOf(this.f193545g != null);
            com.tencent.mm.storage.d3 d3Var2 = this.f193545g;
            objArr[2] = d3Var2 != null ? d3Var2.h1() : "null";
            com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ModRemarkName", "initView() called user:%s contact:%s contactUsername:%s", objArr);
            com.tencent.mm.storage.d3 d3Var3 = this.f193545g;
            if (d3Var3 == null || com.tencent.mm.sdk.platformtools.x8.K0(d3Var3.h1())) {
                com.tencent.mm.storage.d3 d3Var4 = new com.tencent.mm.storage.d3(this.f193547i);
                this.f193545g = d3Var4;
                String str = this.f193550n;
                if (str == null) {
                    str = "";
                }
                d3Var4.U1(str);
                com.tencent.mm.storage.d3 d3Var5 = this.f193545g;
                String str2 = this.f193551o;
                if (str2 == null) {
                    str2 = "";
                }
                d3Var5.y1(str2);
            }
            com.tencent.mm.storage.d3 d3Var6 = this.f193545g;
            if (d3Var6 != null) {
                this.E = d3Var6.f248412s1;
            }
            if (yy0.t1.b(this.E) || this.E.startsWith("http://")) {
                String strB = pv0.o.h().b(this.f193547i);
                if (pv0.o.h().i(this.f193547i)) {
                    this.E = strB;
                } else {
                    this.E = "";
                }
            }
        }
        this.f193544f = (TextView) findViewById(R.id.obp);
        this.f193543e = (MMLimitedClearEditText) findViewById(R.id.cdb);
        this.T = (FlowLayout) findViewById(R.id.trv);
        this.f193560t = (MMLimitedClearEditText) findViewById(R.id.cda);
        this.f193568z = (LinearLayout) findViewById(R.id.cdj);
        this.A = (ImageView) findViewById(R.id.ha7);
        this.B = (ImageView) findViewById(R.id.ha9);
        this.C = (ImageView) findViewById(R.id.ha8);
        this.D = (TextView) findViewById(R.id.har);
        this.S = (ProfileEditPhoneNumberView) findViewById(R.id.jp2);
        nk.b(getContext());
        int i17 = nk.b(getContext()).x;
        if (i17 > 0) {
            int dimensionPixelSize = (i17 - getResources().getDimensionPixelSize(R.dimen.dn)) / 3;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.A.getLayoutParams();
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = dimensionPixelSize;
            this.A.setLayoutParams(layoutParams);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.B.getLayoutParams();
            layoutParams2.width = dimensionPixelSize;
            layoutParams2.height = dimensionPixelSize;
            this.B.setLayoutParams(layoutParams2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.C.getLayoutParams();
            layoutParams3.width = dimensionPixelSize;
            layoutParams3.height = dimensionPixelSize;
            this.C.setLayoutParams(layoutParams3);
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.f193568z.getLayoutParams();
            layoutParams4.width = dimensionPixelSize;
            layoutParams4.height = dimensionPixelSize;
            this.f193568z.setLayoutParams(layoutParams4);
        }
        com.tencent.mm.plugin.profile.j1 j1Var = com.tencent.mm.plugin.profile.j1.f144791a;
        com.tencent.mm.storage.d3 d3Var7 = this.f193545g;
        Iterator it = (d3Var7 == null ? ph5.p0.f327427d : j1Var.d(d3Var7.h1())).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = this.H;
            if (!zHasNext) {
                break;
            }
            String str3 = (String) it.next();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str3);
                String str4 = z7VarA.f199965f;
                if (str4 != null) {
                    String strK = com.tencent.mm.vfs.e8.k(str4, false, false);
                    if (!str4.equals(strK)) {
                        z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                    arrayList.add(str3);
                    this.G.add(str3);
                }
            }
        }
        W6(arrayList, 0);
        this.A.setOnClickListener(new a6(this));
        this.B.setOnClickListener(new b6(this));
        this.C.setOnClickListener(new c6(this));
        this.A.setOnLongClickListener(new k5(this));
        this.B.setOnLongClickListener(new n5(this));
        this.C.setOnLongClickListener(new q5(this));
        this.f193568z.setOnClickListener(new u5(this));
        v5 v5Var = new v5(this);
        w5 w5Var = new w5(this);
        w5Var.f181279d = v5Var;
        this.f193543e.b(w5Var);
        this.f193543e.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tencent.mm.ui.contact.ModRemarkNameUI$$a
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z18) {
                ModRemarkNameUI modRemarkNameUI = this.f193569d;
                if (z18) {
                    modRemarkNameUI.f193559s = true;
                    modRemarkNameUI.R = 1;
                } else {
                    int i18 = ModRemarkNameUI.f193541s1;
                    modRemarkNameUI.getClass();
                }
            }
        });
        com.tencent.mm.storage.d3 d3Var8 = this.f193545g;
        if (d3Var8 != null && (i16 = this.f193549m) != 3) {
            if (i16 == 4) {
                MMLimitedClearEditText mMLimitedClearEditText = this.f193543e;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                String str5 = this.f193550n;
                boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (str5 == null) {
                    str5 = "";
                }
                float textSize = this.f193543e.getTextSize();
                ((w90.e) xVar).getClass();
                mMLimitedClearEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str5, textSize));
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(d3Var8.F0())) {
                if (this.f193549m != 0 || com.tencent.mm.sdk.platformtools.x8.K0(this.f193551o)) {
                    MMLimitedClearEditText mMLimitedClearEditText2 = this.f193543e;
                    x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                    String strF0 = this.f193545g.F0();
                    if (strF0 == null) {
                        strF0 = "";
                    }
                    float textSize2 = this.f193543e.getTextSize();
                    ((w90.e) xVar2).getClass();
                    mMLimitedClearEditText2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, strF0, textSize2));
                } else {
                    MMLimitedClearEditText mMLimitedClearEditText3 = this.f193543e;
                    x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                    String str6 = this.f193551o;
                    float textSize3 = this.f193543e.getTextSize();
                    ((w90.e) xVar3).getClass();
                    mMLimitedClearEditText3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str6, textSize3));
                }
                this.f193545g.F0().equals(this.f193551o);
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f193551o)) {
                MMLimitedClearEditText mMLimitedClearEditText4 = this.f193543e;
                x90.x xVar4 = (x90.x) bv4.n0.c(x90.x.class);
                String str7 = this.f193551o;
                if (str7 == null) {
                    str7 = "";
                }
                float textSize4 = this.f193543e.getTextSize();
                ((w90.e) xVar4).getClass();
                mMLimitedClearEditText4.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str7, textSize4));
                this.f193545g.F0().equals(this.f193551o);
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(this.f193545g.S0())) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(this.f193550n)) {
                    String strS0 = this.f193545g.S0();
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strS0) && strS0.length() <= 50) {
                        MMLimitedClearEditText mMLimitedClearEditText5 = this.f193543e;
                        x90.x xVar5 = (x90.x) bv4.n0.c(x90.x.class);
                        String strL2 = this.f193545g.l2();
                        if (strL2 == null) {
                            strL2 = "";
                        }
                        float textSize5 = this.f193543e.getTextSize();
                        ((w90.e) xVar5).getClass();
                        mMLimitedClearEditText5.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, strL2, textSize5));
                    } else {
                        this.f193543e.setText("");
                    }
                } else {
                    MMLimitedClearEditText mMLimitedClearEditText6 = this.f193543e;
                    x90.x xVar6 = (x90.x) bv4.n0.c(x90.x.class);
                    String str8 = this.f193550n;
                    if (str8 == null) {
                        str8 = "";
                    }
                    float textSize6 = this.f193543e.getTextSize();
                    ((w90.e) xVar6).getClass();
                    mMLimitedClearEditText6.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str8, textSize6));
                }
            } else if (this.f193549m != 0 || com.tencent.mm.sdk.platformtools.x8.K0(this.f193550n) || this.f193545g.u2()) {
                MMLimitedClearEditText mMLimitedClearEditText7 = this.f193543e;
                x90.x xVar7 = (x90.x) bv4.n0.c(x90.x.class);
                String strS02 = this.f193545g.S0();
                if (strS02 == null) {
                    strS02 = "";
                }
                float textSize7 = this.f193543e.getTextSize();
                ((w90.e) xVar7).getClass();
                mMLimitedClearEditText7.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, strS02, textSize7));
            } else {
                MMLimitedClearEditText mMLimitedClearEditText8 = this.f193543e;
                x90.x xVar8 = (x90.x) bv4.n0.c(x90.x.class);
                String str9 = this.f193550n;
                if (str9 == null) {
                    str9 = "";
                }
                float textSize8 = this.f193543e.getTextSize();
                ((w90.e) xVar8).getClass();
                mMLimitedClearEditText8.setHint(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str9, textSize8));
            }
            MMLimitedClearEditText mMLimitedClearEditText9 = this.f193543e;
            mMLimitedClearEditText9.setSelection(mMLimitedClearEditText9.getText().length());
        }
        if (this.f193549m != 0 || com.tencent.mm.storage.d3.O3(this.f193547i)) {
            int i18 = this.f193549m;
            if (i18 == 3) {
                this.f193544f.setText(R.string.jo5);
                this.f193543e.setHint("");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f193550n)) {
                    this.f193543e.setText(this.f193550n);
                }
                TextView textView2 = (TextView) findViewById(R.id.cdc);
                textView2.setText(R.string.ij0);
                textView2.setVisibility(0);
                View viewFindViewById = findViewById(R.id.jp6);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/ui/contact/ModRemarkNameUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/ui/contact/ModRemarkNameUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById2 = findViewById(R.id.jp1);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/ui/contact/ModRemarkNameUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/contact/ModRemarkNameUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else if (i18 == 4) {
                this.f193544f.setText(R.string.i5k);
                this.f193543e.setHint("");
                TextView textView3 = (TextView) findViewById(R.id.cdc);
                textView3.setText(R.string.i6d);
                textView3.setVisibility(0);
            } else if (com.tencent.mm.storage.d3.O3(this.f193547i)) {
                this.f193544f.setText(R.string.jo5);
            }
        } else {
            this.f193544f.setText(R.string.bf9);
            rz0.a aVarG = nz0.k.aa().g(this.f193545g.h1());
            if (aVarG == null || com.tencent.mm.sdk.platformtools.x8.K0(aVarG.h()) || aVarG.h().equals(this.f193543e.getText())) {
                z16 = false;
            } else {
                String strF = aVarG.f();
                if (strF == null) {
                    strF = "";
                }
                strF.replace(" ", "");
                this.f193563w = (TextView) findViewById(R.id.jpd);
                View viewFindViewById3 = findViewById(R.id.jp5);
                this.f193564x = viewFindViewById3;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/ui/contact/ModRemarkNameUI", "initMobileNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/ui/contact/ModRemarkNameUI", "initMobileNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView textView4 = this.f193563w;
                String string = getString(R.string.bh7, aVarG.h());
                if (string == null) {
                    string = "";
                }
                textView4.setText(string);
                com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(getString(R.string.la6));
                d0Var.b(new f6(this, aVarG.h()), 0, d0Var.length(), 17);
                this.f193563w.append(" ");
                this.f193563w.append(d0Var);
                this.f193563w.setMovementMethod(LinkMovementMethod.getInstance());
                z16 = true;
            }
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ModRemarkName", "initChatRoomNameArea() chatroomName: %s, mobileName: %s, remarkName: %s", this.f193566y, this.f193563w, this.f193543e.getText());
                if (com.tencent.mm.sdk.platformtools.x8.K0(this.f193566y) || (!((textView = this.f193563w) == null || com.tencent.mm.sdk.platformtools.x8.J0(textView.getText())) || (this.f193543e.getText() != null && this.f193566y.equals(this.f193543e.getText().toString())))) {
                    z17 = false;
                } else {
                    this.f193563w = (TextView) findViewById(R.id.jpd);
                    View viewFindViewById4 = findViewById(R.id.jp5);
                    this.f193564x = viewFindViewById4;
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList5.add(0);
                    Collections.reverse(arrayList5);
                    ie0.a.d(viewFindViewById4, arrayList5.toArray(), "com/tencent/mm/ui/contact/ModRemarkNameUI", "initChatRoomNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById4.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(viewFindViewById4, "com/tencent/mm/ui/contact/ModRemarkNameUI", "initChatRoomNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    TextView textView5 = this.f193563w;
                    x90.x xVar9 = (x90.x) bv4.n0.c(x90.x.class);
                    String string2 = getString(R.string.bh6, this.f193566y);
                    if (string2 == null) {
                        string2 = "";
                    }
                    float textSize9 = this.f193563w.getTextSize();
                    ((w90.e) xVar9).getClass();
                    textView5.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, string2, textSize9));
                    com.tencent.mm.pluginsdk.ui.span.d0 d0Var2 = new com.tencent.mm.pluginsdk.ui.span.d0(getString(R.string.la6));
                    d0Var2.b(new f6(this, this.f193566y), 0, d0Var2.length(), 17);
                    this.f193563w.append(" ");
                    this.f193563w.append(d0Var2);
                    this.f193563w.setMovementMethod(LinkMovementMethod.getInstance());
                    z17 = true;
                }
                if (!z17 && ((h80.s) ((i80.o) bv4.n0.c(i80.o.class))).fa(1)) {
                    ((u70.k2) d05.z.f207384a.a(this).a(u70.k2.class)).K3(this.f193547i, new di5.a() { // from class: com.tencent.mm.ui.contact.ModRemarkNameUI$$d
                        @Override // di5.a
                        public final Object invoke() {
                            return this.f193572d.f193543e.getEditText();
                        }
                    }, new di5.a() { // from class: com.tencent.mm.ui.contact.ModRemarkNameUI$$e
                        @Override // di5.a
                        public final Object invoke() {
                            return this.f193573d.S.getPhoneNumberList();
                        }
                    }, new di5.a() { // from class: com.tencent.mm.ui.contact.ModRemarkNameUI$$f
                        @Override // di5.a
                        public final Object invoke() {
                            return Boolean.valueOf(!this.f193574d.S.f());
                        }
                    }, new di5.l() { // from class: com.tencent.mm.ui.contact.ModRemarkNameUI$$g
                        @Override // di5.l
                        public final Object invoke(Object obj) {
                            String str10 = (String) obj;
                            int i19 = ModRemarkNameUI.f193541s1;
                            ModRemarkNameUI modRemarkNameUI = this.f193575d;
                            ProfileEditPhoneNumberView profileEditPhoneNumberView = (ProfileEditPhoneNumberView) modRemarkNameUI.findViewById(R.id.jp2);
                            if (!modRemarkNameUI.S.f()) {
                                return Boolean.FALSE;
                            }
                            profileEditPhoneNumberView.c(str10, false, false);
                            return Boolean.TRUE;
                        }
                    }, null, null);
                }
            }
            if (com.tencent.mm.storage.d3.d4(this.f193547i)) {
                View viewFindViewById5 = findViewById(R.id.jp6);
                if (viewFindViewById5 != null) {
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList6.add(8);
                    Collections.reverse(arrayList6);
                    ie0.a.d(viewFindViewById5, arrayList6.toArray(), "com/tencent/mm/ui/contact/ModRemarkNameUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById5.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(viewFindViewById5, "com/tencent/mm/ui/contact/ModRemarkNameUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById6 = findViewById(R.id.jp1);
                if (viewFindViewById6 != null) {
                    ArrayList arrayList7 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList7.add(8);
                    Collections.reverse(arrayList7);
                    ie0.a.d(viewFindViewById6, arrayList7.toArray(), "com/tencent/mm/ui/contact/ModRemarkNameUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById6.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(viewFindViewById6, "com/tencent/mm/ui/contact/ModRemarkNameUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                ((h80.s) ((i80.o) bv4.n0.c(i80.o.class))).fa(1);
            }
        }
        setMMTitle("");
        if (this.f193543e.getHint() != null && !com.tencent.mm.sdk.platformtools.x8.K0(this.f193543e.getHint().toString())) {
            this.f193552p = this.f193543e.getHint().toString();
            this.f193555q = 1;
        }
        if (this.f193543e.getText() != null && !com.tencent.mm.sdk.platformtools.x8.K0(this.f193543e.getText().toString())) {
            this.f193552p = this.f193543e.getText().toString();
            this.f193555q = 2;
        }
        addTextOptionMenu(0, getString(R.string.y6), new x5(this), null, com.tencent.mm.ui.xa.GREEN);
        setActionbarColor(getContext().getResources().getColor(R.color.aay));
        hideActionbarLine();
        this.mController.H0(getResources().getColor(R.color.aay));
        getController().y0(getString(R.string.sg), new Runnable() { // from class: com.tencent.mm.ui.contact.ModRemarkNameUI$$b
            @Override // java.lang.Runnable
            public final void run() {
                int i19 = ModRemarkNameUI.f193541s1;
                this.f193570d.S6();
            }
        });
        setBackBtnVisible(false);
        MMLimitedClearEditText mMLimitedClearEditText10 = this.f193560t;
        x90.x xVar10 = (x90.x) bv4.n0.c(x90.x.class);
        String str10 = this.f193561u;
        boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str10 == null) {
            str10 = "";
        }
        float textSize10 = this.f193560t.getTextSize();
        ((w90.e) xVar10).getClass();
        SpannableString s16 = com.tencent.mm.pluginsdk.ui.span.a0.j(this, str10, textSize10);
        mMLimitedClearEditText10.getClass();
        kotlin.jvm.internal.o.g(s16, "s");
        mMLimitedClearEditText10.editText.append(s16);
        com.tencent.mm.storage.v9 v9Var = this.f193546h;
        if (v9Var != null) {
            String str11 = v9Var.field_conDescription;
            if (str11 == null) {
                str11 = "";
            }
            this.f193561u = str11;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f193561u) && (d3Var = this.f193545g) != null) {
            this.f193561u = d3Var.f248410r1;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f193561u)) {
            MMLimitedClearEditText mMLimitedClearEditText11 = this.f193560t;
            x90.x xVar11 = (x90.x) bv4.n0.c(x90.x.class);
            String str12 = this.f193561u;
            String str13 = str12 != null ? str12 : "";
            float textSize11 = this.f193560t.getTextSize();
            ((w90.e) xVar11).getClass();
            mMLimitedClearEditText11.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str13, textSize11));
        }
        this.f193560t.b(new e6(this, null));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ModRemarkName", "onAcvityResult requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        ArrayList arrayList = this.G;
        if (i16 == 100) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            Context applicationContext = getApplicationContext();
            String strA = py2.a.a();
            ((i70.e) oVar).getClass();
            String strB = com.tencent.mm.pluginsdk.ui.tools.g7.b(applicationContext, intent, strA);
            if (strB == null) {
                return;
            }
            arrayList.add(P6(strB, arrayList.size()));
            W6(arrayList, 0);
            O6();
            return;
        }
        if (i16 == 200) {
            if (intent == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.ModRemarkName", "data shouldnot be null", null);
                return;
            }
            Iterator<String> it = intent.getStringArrayListExtra("CropImage_OutputPath_List").iterator();
            while (it.hasNext()) {
                arrayList.add(P6(it.next(), arrayList.size()));
            }
            W6(arrayList, 0);
            O6();
            return;
        }
        if (i16 == 400) {
            if (intent == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.ModRemarkName", "data shouldnot be null", null);
                return;
            }
            if (intent.getBooleanExtra("response_delete", false)) {
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("remark_image_path");
                if (stringArrayListExtra == null || stringArrayListExtra.size() == 0) {
                    this.F = 0;
                    this.A.setVisibility(8);
                    this.B.setVisibility(8);
                    this.C.setVisibility(8);
                }
                W6(stringArrayListExtra, 0);
                arrayList.clear();
                arrayList.addAll(stringArrayListExtra);
                O6();
                return;
            }
            return;
        }
        if (i16 != 600) {
            return;
        }
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.ModRemarkName", "data shouldnot be null", null);
            return;
        }
        ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("result_label_id_list");
        ((sz2.m) d05.z.f207384a.a(this).a(sz2.m.class)).B3(stringArrayListExtra2, intent.getIntExtra("recommend_label_adopt_count", 0));
        List listC = ((kz2.b) lz2.a.a()).c();
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ModRemarkName", "onAcvityResult\uff0clabelLists: %s, allLabelListsNow: %s.", stringArrayListExtra2, listC);
        if (!N6(stringArrayListExtra2, this.W) && !N6(listC, this.U)) {
            com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ModRemarkName", "onAcvityResult checkLebalChanges.", null);
            return;
        }
        ArrayList<String> stringArrayListExtra3 = intent.getStringArrayListExtra("contact_search_label_new_list");
        if (stringArrayListExtra3 != null) {
            this.f193548l1.addAll(stringArrayListExtra3);
        }
        ArrayList<String> stringArrayListExtra4 = intent.getStringArrayListExtra("contact_search_label_add_list");
        if (stringArrayListExtra4 != null) {
            this.f193554p1.addAll(stringArrayListExtra4);
        }
        ArrayList<String> stringArrayListExtra5 = intent.getStringArrayListExtra("contact_select_label_add_list");
        if (stringArrayListExtra5 != null) {
            this.f193558r1.addAll(stringArrayListExtra5);
        }
        ArrayList<String> stringArrayListExtra6 = intent.getStringArrayListExtra("contact_select_label_new_list");
        if (stringArrayListExtra6 != null) {
            this.f193556q1.addAll(stringArrayListExtra6);
        }
        if (this.U == null) {
            this.U = new ArrayList();
        }
        X6();
        if (i17 == -1) {
            enableOptionMenu(true);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        MMLimitedClearEditText mMLimitedClearEditText;
        super.onCreate(bundle);
        this.Z = System.currentTimeMillis();
        this.f193542J = getIntent().getIntExtra("Contact_Scene", 9);
        this.f193566y = getIntent().getStringExtra("Contact_RoomNickname");
        this.f193549m = getIntent().getIntExtra("Contact_mode_name_type", 0);
        String stringExtra = getIntent().getStringExtra("Contact_Nick");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f193550n = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("Contact_RemarkName");
        String str = stringExtra2 != null ? stringExtra2 : "";
        this.f193551o = str;
        this.f193557r = str;
        this.f193562v = getIntent().getBooleanExtra("Contact_ModStrangerRemark", true);
        initView();
        int i16 = 8;
        if (com.tencent.mm.storage.d3.d4(this.f193547i)) {
            com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ModRemarkName", "initLabelPanelAll, isOpenIM, userName: %s.", this.f193547i);
            View viewFindViewById = findViewById(R.id.cd9);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/contact/ModRemarkNameUI", "initLabelPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/ui/contact/ModRemarkNameUI", "initLabelPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = findViewById(R.id.cd8);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/ui/contact/ModRemarkNameUI", "initLabelPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/contact/ModRemarkNameUI", "initLabelPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            this.N = (TextView) findViewById(R.id.cd9);
            this.L = findViewById(R.id.cd8);
            this.P = (LinearLayout) findViewById(R.id.cd8);
            this.M = (TextView) findViewById(R.id.cd6);
            ImageView imageView = (ImageView) findViewById(R.id.a4u);
            if (imageView != null) {
                imageView.setImageDrawable(gk.e(this, R.raw.icons_outlined_arrow, is4.a.d(getContext(), R.color.BW_70)));
            }
            this.P.setOnClickListener(this.K);
            if (this.f193549m != 0) {
                View view = this.L;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/ui/contact/ModRemarkNameUI", "initLabelPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/contact/ModRemarkNameUI", "initLabelPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.N.setVisibility(8);
            } else {
                View view2 = this.L;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/ui/contact/ModRemarkNameUI", "initLabelPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/contact/ModRemarkNameUI", "initLabelPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.N.setVisibility(0);
                this.M.setVisibility(0);
            }
            X6();
        }
        O6();
        com.tencent.mm.storage.d3 d3Var = this.f193545g;
        if ((d3Var != null && com.tencent.mm.storage.d3.d4(d3Var.h1())) && (mMLimitedClearEditText = this.f193543e) != null) {
            ViewGroup viewGroup = (ViewGroup) mMLimitedClearEditText.getParent();
            int childCount = viewGroup.getChildCount();
            int i17 = 0;
            while (i17 < childCount) {
                View childAt = viewGroup.getChildAt(i17);
                int id6 = childAt.getId();
                if (id6 != R.id.cdc && id6 != R.id.cdb) {
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(Integer.valueOf(i16));
                    Collections.reverse(arrayList5);
                    ie0.a.d(childAt, arrayList5.toArray(), "com/tencent/mm/ui/contact/ModRemarkNameUI", "hideNonRemarkField", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    childAt.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(childAt, "com/tencent/mm/ui/contact/ModRemarkNameUI", "hideNonRemarkField", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                i17++;
                i16 = 8;
            }
        }
        ((sz2.m) component(sz2.m.class)).E3(this.f193547i, true, (FlowLayout) findViewById(R.id.tba), new di5.a() { // from class: com.tencent.mm.ui.contact.ModRemarkNameUI$$c
            @Override // di5.a
            public final Object invoke() {
                ModRemarkNameUI modRemarkNameUI = this.f193571d;
                modRemarkNameUI.Y6(modRemarkNameUI.V);
                modRemarkNameUI.O6();
                return null;
            }
        });
        ((yf3.v1) component(yf3.v1.class)).C3(qq1.c.WeChatNotesandTabsPage);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            return false;
        }
        S6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        nt0.n8.e().s(g61.c.CTRL_INDEX, this);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        nt0.n8.e().a(g61.c.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ModRemarkName", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        if (n1Var.getType() == 44) {
            if (i16 == 0 || i17 >= 0) {
                finish();
            } else {
                Toast.makeText(this, getString(R.string.i64, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
                finish();
            }
        }
    }
}
