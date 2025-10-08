package com.tencent.mm.ui.contact;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.pluginsdk.ui.ProfileEditPhoneNumberView;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.cw4;
import wq4.dw4;
import wq4.i95;
import wq4.ic5;
import wq4.nr;
import wq4.rd4;
import wq4.xc4;

@Deprecated
/* loaded from: classes.dex */
public class ContactRemarkInfoModUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int N1 = 0;
    public String A;
    public String A1;
    public String B;
    public FlowLayout B1;
    public String C;
    public FlowLayout C1;
    public String D;
    public String D1;
    public String E1;
    public String F1;
    public TextView U;
    public LinearLayout V;
    public String W;

    /* renamed from: e, reason: collision with root package name */
    public MMLimitedClearEditText f193439e;

    /* renamed from: f, reason: collision with root package name */
    public MMLimitedClearEditText f193440f;

    /* renamed from: g, reason: collision with root package name */
    public ProgressDialog f193441g;

    /* renamed from: h, reason: collision with root package name */
    public NestedScrollView f193442h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f193443i;

    /* renamed from: l1, reason: collision with root package name */
    public int f193444l1;

    /* renamed from: m, reason: collision with root package name */
    public TextView f193445m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f193446n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f193447o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f193448p;

    /* renamed from: p1, reason: collision with root package name */
    public int f193450p1;

    /* renamed from: q, reason: collision with root package name */
    public TextView f193451q;

    /* renamed from: r, reason: collision with root package name */
    public View f193453r;

    /* renamed from: s, reason: collision with root package name */
    public ProgressDialog f193455s;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f193457t;

    /* renamed from: u, reason: collision with root package name */
    public String f193459u;

    /* renamed from: v, reason: collision with root package name */
    public int f193461v;

    /* renamed from: w, reason: collision with root package name */
    public String f193463w;

    /* renamed from: w1, reason: collision with root package name */
    public ProfileEditPhoneNumberView f193464w1;

    /* renamed from: x1, reason: collision with root package name */
    public View f193467x1;

    /* renamed from: y0, reason: collision with root package name */
    public long f193469y0;

    /* renamed from: y1, reason: collision with root package name */
    public View f193470y1;

    /* renamed from: z1, reason: collision with root package name */
    public String f193472z1;

    /* renamed from: x, reason: collision with root package name */
    public int f193465x = 0;

    /* renamed from: y, reason: collision with root package name */
    public LinkedList f193468y = new LinkedList();

    /* renamed from: z, reason: collision with root package name */
    public final LinkedList f193471z = new LinkedList();
    public final ArrayList E = new ArrayList();
    public final ArrayList F = new ArrayList();
    public boolean G = true;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();

    /* renamed from: J, reason: collision with root package name */
    public int f193438J = 0;
    public final ArrayList K = new ArrayList();
    public boolean L = false;
    public boolean M = false;
    public int N = 0;
    public boolean P = false;
    public final ArrayList Q = new ArrayList();
    public final LifecycleScope R = new LifecycleScope("remark", this, 1);
    public final LifecycleScope S = new LifecycleScope("remark_upload", this, 1);
    public final v2 T = new v2(this, null);
    public List X = new ArrayList();
    public List Y = new ArrayList();
    public final List Z = new ArrayList();

    /* renamed from: p0, reason: collision with root package name */
    public final HashSet f193449p0 = new HashSet();

    /* renamed from: x0, reason: collision with root package name */
    public final HashSet f193466x0 = new HashSet();

    /* renamed from: q1, reason: collision with root package name */
    public int f193452q1 = 0;

    /* renamed from: r1, reason: collision with root package name */
    public final HashSet f193454r1 = new HashSet();

    /* renamed from: s1, reason: collision with root package name */
    public final HashSet f193456s1 = new HashSet();

    /* renamed from: t1, reason: collision with root package name */
    public final HashSet f193458t1 = new HashSet();

    /* renamed from: u1, reason: collision with root package name */
    public final HashSet f193460u1 = new HashSet();

    /* renamed from: v1, reason: collision with root package name */
    public final HashSet f193462v1 = new HashSet();
    public final TextWatcher G1 = new g2(this);
    public final w2 H1 = new w2(this, null);
    public Runnable I1 = null;
    public final ht4.x0 J1 = new n2(this);
    public boolean K1 = true;
    public int L1 = 0;
    public boolean M1 = false;

    public static void K6(final ContactRemarkInfoModUI contactRemarkInfoModUI) {
        sz2.m mVar = (sz2.m) contactRemarkInfoModUI.component(sz2.m.class);
        di5.a aVar = new di5.a() { // from class: com.tencent.mm.ui.contact.ContactRemarkInfoModUI$$g
            @Override // di5.a
            public final Object invoke() {
                rz0.a aVarG;
                ContactRemarkInfoModUI contactRemarkInfoModUI2 = this.f193479d;
                contactRemarkInfoModUI2.K1 = true;
                a45.f fVarB = a45.f.b(contactRemarkInfoModUI2.f193439e.getEditText());
                fVarB.f1004f = 0;
                fVarB.f1003e = 64;
                fVarB.d(new a2(contactRemarkInfoModUI2));
                a45.f fVarB2 = a45.f.b(contactRemarkInfoModUI2.f193440f.getEditText());
                fVarB2.f1004f = 0;
                fVarB2.f1003e = 400;
                fVarB2.d(new b2(contactRemarkInfoModUI2));
                if (contactRemarkInfoModUI2.K1) {
                    boolean zY6 = contactRemarkInfoModUI2.Y6();
                    if (!zY6) {
                        contactRemarkInfoModUI2.f193441g = tw4.e1.P(contactRemarkInfoModUI2, contactRemarkInfoModUI2.getString(R.string.f46545yv), contactRemarkInfoModUI2.getResources().getString(R.string.g8r), true, true, new l2(contactRemarkInfoModUI2));
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "[dealModRemarkDesc] :%s", contactRemarkInfoModUI2.f193459u);
                    if (contactRemarkInfoModUI2.X6()) {
                        String string = contactRemarkInfoModUI2.f193440f.getText().toString();
                        contactRemarkInfoModUI2.D = string;
                        xc4 xc4Var = new xc4();
                        xc4Var.f414205d = contactRemarkInfoModUI2.f193459u;
                        xc4Var.f414206e = string;
                        ((lv0.b0) nt0.n8.b().x()).f(new s53.h0(54, xc4Var));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "[dealModRemarkDesc] : don't need to save", null);
                    }
                    String string2 = contactRemarkInfoModUI2.f193439e.getText().toString();
                    com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "Set New RemarkName : " + string2 + ", Report kvStat, addContactScene = " + contactRemarkInfoModUI2.f193461v, null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10448, Integer.valueOf(contactRemarkInfoModUI2.f193461v));
                    int source = contactRemarkInfoModUI2.f193457t.getSource();
                    if ((source == 10 || source == 11 || source == 13) && (aVarG = nz0.k.aa().g(contactRemarkInfoModUI2.f193457t.h1())) != null && !com.tencent.mm.sdk.platformtools.x8.K0(aVarG.h())) {
                        if (com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                            aVarG.f350862q |= 1;
                        } else {
                            aVarG.f350862q &= -2;
                        }
                        nz0.k.aa().i(aVarG.e(), aVarG);
                    }
                    com.tencent.mm.storage.v9 v9VarG0 = ((com.tencent.mm.storage.x9) nt0.n8.b().C()).G0(contactRemarkInfoModUI2.f193457t.h1());
                    if ((v9VarG0 == null || com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) && !com.tencent.mm.sdk.platformtools.x8.K0(contactRemarkInfoModUI2.f193457t.Q0())) {
                        v9VarG0 = ((com.tencent.mm.storage.x9) nt0.n8.b().C()).G0(contactRemarkInfoModUI2.f193457t.Q0());
                    }
                    if (v9VarG0 != null && !com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) {
                        ((com.tencent.mm.storage.x9) nt0.n8.b().C()).x0(v9VarG0.field_encryptUsername);
                    }
                    if (contactRemarkInfoModUI2.Z6(false)) {
                        contactRemarkInfoModUI2.A = string2;
                        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "usernamne %s operationSetRemark %s", contactRemarkInfoModUI2.f193457t.h1(), string2);
                        nt0.b2.n0(contactRemarkInfoModUI2.f193457t, string2);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "remarkNameChanged %s", Boolean.valueOf(contactRemarkInfoModUI2.Z6(false)));
                    }
                    if (contactRemarkInfoModUI2.M1) {
                        rd4 rd4Var = new rd4();
                        rd4Var.f408975d = contactRemarkInfoModUI2.f193459u;
                        dw4 dw4Var = new dw4();
                        dw4Var.f397710e = new LinkedList();
                        ArrayList<String> phoneNumberList = contactRemarkInfoModUI2.f193464w1.getPhoneNumberList();
                        ArrayList arrayList = new ArrayList();
                        if (phoneNumberList != null) {
                            Iterator<String> it = phoneNumberList.iterator();
                            while (it.hasNext()) {
                                String next = it.next();
                                if (ti1.e.c(next)) {
                                    cw4 cw4Var = new cw4();
                                    cw4Var.f396837d = next;
                                    dw4Var.f397710e.add(cw4Var);
                                    arrayList.add(next);
                                }
                            }
                        }
                        dw4Var.f397709d = arrayList.size();
                        rd4Var.f408976e = dw4Var;
                        ((lv0.b0) nt0.n8.b().x()).f(new s53.h0(60, rd4Var));
                        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(contactRemarkInfoModUI2.f193459u, true);
                        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
                            String strA = com.tencent.mm.contact.a.a(arrayList);
                            com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "[dealModPhoneNumberList] username:%s %s", contactRemarkInfoModUI2.f193459u, strA);
                            contactRemarkInfoModUI2.f193457t.b3(strA);
                            com.tencent.mm.contact.a.d(contactRemarkInfoModUI2.f193457t);
                            ((com.tencent.mm.storage.o3) nt0.n8.b().r()).o0(contactRemarkInfoModUI2.f193459u, contactRemarkInfoModUI2.f193457t);
                        }
                    }
                    String str = contactRemarkInfoModUI2.A;
                    String str2 = contactRemarkInfoModUI2.D;
                    ArrayList arrayList2 = contactRemarkInfoModUI2.E;
                    String strB = com.tencent.mm.contact.b.b(arrayList2);
                    com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "[saveRemarkInfo] :%s :%s", contactRemarkInfoModUI2.f193459u, str);
                    com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(contactRemarkInfoModUI2.f193459u, true);
                    if (d3VarN2 == null || ((int) d3VarN2.f61774x2) <= 0 || !d3VarN2.u2()) {
                        com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.ContactRemarkInfoModUI", "[saveRemarkInfo] is error!", null);
                    } else {
                        contactRemarkInfoModUI2.f193457t.y1(str);
                        contactRemarkInfoModUI2.f193457t.e3(str2);
                        contactRemarkInfoModUI2.f193457t.f3(strB);
                        contactRemarkInfoModUI2.f193457t.getClass();
                        ((com.tencent.mm.storage.o3) nt0.n8.b().r()).o0(contactRemarkInfoModUI2.f193459u, contactRemarkInfoModUI2.f193457t);
                        Object[] objArr = new Object[3];
                        objArr[0] = Boolean.valueOf(str2 == null);
                        objArr[1] = Integer.valueOf(str2 != null ? str2.length() : 0);
                        objArr[2] = str2 == null ? "" : com.tencent.mm.sdk.platformtools.x8.G1(str2);
                        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "remarkDesc (%s, %s, %s)", objArr);
                        new UpdateSearchIndexAtOnceEvent().e();
                    }
                    if (zY6) {
                        contactRemarkInfoModUI2.f193455s = tw4.e1.P(contactRemarkInfoModUI2, contactRemarkInfoModUI2.getString(R.string.f46545yv), contactRemarkInfoModUI2.getString(R.string.bcs), true, false, null);
                        if (!contactRemarkInfoModUI2.G || arrayList2 == null || arrayList2.size() <= 0) {
                            nt0.n8.e().g(new pv0.a(contactRemarkInfoModUI2.f193459u, contactRemarkInfoModUI2.f193471z));
                        } else {
                            ArrayList arrayList3 = contactRemarkInfoModUI2.F;
                            arrayList3.addAll(arrayList2);
                            pv0.n.f331080a.b(arrayList3, contactRemarkInfoModUI2.S, new i2(contactRemarkInfoModUI2));
                        }
                    } else {
                        contactRemarkInfoModUI2.finish();
                    }
                }
                return null;
            }
        };
        mVar.getClass();
        kotlinx.coroutines.l.d(androidx.lifecycle.z.a(mVar.getActivity()), null, null, new sz2.g(new ArrayList(mVar.f359919s), new ArrayList(mVar.f359917q), mVar, aVar, null), 3, null);
    }

    public static void L6(ContactRemarkInfoModUI contactRemarkInfoModUI, int i16) throws ClassNotFoundException {
        contactRemarkInfoModUI.Q6();
        ArrayList arrayList = contactRemarkInfoModUI.I;
        arrayList.clear();
        arrayList.addAll(contactRemarkInfoModUI.H);
        arrayList.addAll(contactRemarkInfoModUI.E);
        Intent intent = new Intent(contactRemarkInfoModUI, (Class<?>) ContactRemarkImagePreviewUI.class);
        intent.putExtra("Contact_User", contactRemarkInfoModUI.f193459u);
        intent.putExtra("remark_image_path", arrayList);
        intent.putExtra("view_temp_remark_image", false);
        intent.putExtra("selected_item", i16);
        intent.putExtra("view_only", false);
        contactRemarkInfoModUI.startActivityForResult(intent, 400);
    }

    public static void M6(ContactRemarkInfoModUI contactRemarkInfoModUI, int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        contactRemarkInfoModUI.f193438J--;
        ArrayList arrayList = contactRemarkInfoModUI.H;
        int size = arrayList != null ? arrayList.size() : 0;
        ArrayList arrayList2 = contactRemarkInfoModUI.E;
        int size2 = arrayList2 != null ? arrayList2.size() : 0;
        if (i16 < size) {
            com.tencent.mm.vfs.w6.h((String) arrayList.get(i16));
            arrayList.remove(i16);
            LinkedList linkedList = contactRemarkInfoModUI.f193471z;
            if (linkedList.size() > i16) {
                linkedList.remove(i16);
            }
            ArrayList arrayList3 = contactRemarkInfoModUI.F;
            if (arrayList3.size() > i16) {
                arrayList3.remove(i16);
            }
            contactRemarkInfoModUI.P = true;
        } else {
            int i17 = i16 - size;
            if (i17 < size2) {
                arrayList2.remove(i17);
            }
        }
        contactRemarkInfoModUI.K.remove(i16);
        if (i16 == 0) {
            contactRemarkInfoModUI.f193446n.setVisibility(8);
        } else if (i16 == 1) {
            contactRemarkInfoModUI.f193447o.setVisibility(8);
        } else if (i16 == 2) {
            contactRemarkInfoModUI.f193448p.setVisibility(8);
        }
        contactRemarkInfoModUI.f193443i.setVisibility(0);
        contactRemarkInfoModUI.f193445m.setVisibility(8);
        if (arrayList != null) {
            size = arrayList.size();
        }
        contactRemarkInfoModUI.W6(arrayList, 0);
        contactRemarkInfoModUI.W6(arrayList2, size);
        contactRemarkInfoModUI.P6();
    }

    public final void N6(String str) throws Throwable {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MiroMsg.ContactRemarkInfoModUI", "tag is empty", null);
            return;
        }
        String strTrim = str.trim();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strTrim)) {
            com.tencent.mm.sdk.platformtools.m2.s("MiroMsg.ContactRemarkInfoModUI", "new tag is empty", null);
            return;
        }
        com.tencent.mm.storage.h3 h3VarJ1 = kz2.r.aa().J1(strTrim);
        List list = this.X;
        if (list == null || !list.contains(strTrim) || (h3VarJ1 != null && h3VarJ1.field_isTemporary)) {
            this.f193466x0.add(strTrim);
        }
        HashSet hashSet = this.f193449p0;
        if (hashSet == null || !hashSet.contains(strTrim)) {
            return;
        }
        hashSet.remove(strTrim);
    }

    public final boolean O6(List list, List list2) {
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

    public final void P6() {
        this.M1 = this.f193464w1.e();
        if ((!X6() && !Y6() && !Z6(false) && !this.M1) || this.f193439e.c() || this.f193440f.c()) {
            enableOptionMenu(false);
        } else {
            enableOptionMenu(true);
        }
        if (((sz2.m) component(sz2.m.class)).D3()) {
            enableOptionMenu(true);
        }
        if (this.K.size() >= 3) {
            ((u70.k2) d05.z.f207384a.a(this).a(u70.k2.class)).f370515d.invoke();
        }
    }

    public final void Q6() {
        this.f193439e.clearFocus();
        this.f193440f.clearFocus();
        this.f193464w1.clearFocus();
        hideVKB();
    }

    public final String R6(String str, int i16) {
        if (!com.tencent.mm.vfs.w6.k(str)) {
            return null;
        }
        int iA = com.tencent.mm.sdk.platformtools.l.a(str);
        String strC = pv0.o.h().c(this.f193459u, i16);
        if (!com.tencent.mm.sdk.platformtools.x.s(str, 1080, 1080, Bitmap.CompressFormat.JPEG, 80, strC)) {
            com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.ContactRemarkInfoModUI", "createThumbNail big pic fail", null);
            return null;
        }
        if (iA == 0 || com.tencent.mm.sdk.platformtools.x.u0(strC, iA, Bitmap.CompressFormat.JPEG, 80, strC)) {
            return strC;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.ContactRemarkInfoModUI", "rotate big pic fail", null);
        return null;
    }

    public final void S6() {
        Iterable<com.tencent.mm.vfs.x1> iterableT;
        String strA = pv0.o.h().a(this.f193459u);
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(strA);
        if (r6Var.m() && r6Var.w() && (iterableT = com.tencent.mm.vfs.w6.t(strA, true)) != null) {
            for (com.tencent.mm.vfs.x1 x1Var : iterableT) {
                if (x1Var != null && !this.Q.contains(x1Var.f199918b)) {
                    x1Var.a();
                }
            }
        }
    }

    public void T6(long j16) {
        if (j16 == 1) {
            ((u70.k2) d05.z.f207384a.a(this).a(u70.k2.class)).M3(this.f193439e.getActualText(), this.f193464w1.getPhoneNumberList(), this.E);
            ((yf3.v1) component(yf3.v1.class)).B3();
        }
        ((rd5.t0) rd5.t0.f344539d).g(new m2(this, j16));
    }

    public final void U6() {
        boolean zY6 = Y6();
        boolean zZ6 = Z6(true);
        boolean zX6 = X6();
        if (zY6 || zZ6 || zX6) {
            tw4.e1.z(this, getString(R.string.bgj), null, getString(R.string.bgl), getString(R.string.bgk), new j2(this), new k2(this));
            return;
        }
        T6(2L);
        hideVKB();
        finish();
    }

    public final void V6(boolean z16) {
        ((sz2.m) d05.z.f207384a.a(this).a(sz2.m.class)).J3(600, new Intent(), z16, (ArrayList) this.Z);
    }

    public final void W6(ArrayList arrayList, int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this.f193445m.setVisibility(8);
        this.f193443i.setVisibility(0);
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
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
                if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                    Bitmap bitmapA = com.tencent.mm.sdk.platformtools.j.a(str, fG);
                    com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "loadRemarkImageFromFile() called with imgPath:%s bitmap:%s", str, bitmapA);
                    if (bitmapA != null) {
                        if (i16 == 0) {
                            this.f193438J = 1;
                            this.f193446n.setVisibility(0);
                            this.f193446n.setImageBitmap(bitmapA);
                            this.f193447o.setVisibility(8);
                            this.f193448p.setVisibility(8);
                        } else if (i16 == 1) {
                            this.f193438J = 2;
                            this.f193447o.setVisibility(0);
                            this.f193447o.setImageBitmap(bitmapA);
                            this.f193448p.setVisibility(8);
                        } else if (i16 == 2) {
                            this.f193438J = 3;
                            this.f193448p.setVisibility(0);
                            this.f193448p.setImageBitmap(bitmapA);
                            this.f193443i.setVisibility(8);
                            this.f193445m.setVisibility(0);
                        }
                        i16++;
                    }
                }
            }
        }
    }

    public final boolean X6() {
        String string = this.f193440f.getText().toString();
        String str = this.D;
        return (str == null || !str.equals(string)) && !(com.tencent.mm.sdk.platformtools.x8.K0(this.D) && com.tencent.mm.sdk.platformtools.x8.K0(string));
    }

    public final boolean Y6() {
        ArrayList arrayList = this.E;
        return (arrayList != null && arrayList.size() > 0) || this.P;
    }

    public final boolean Z6(boolean z16) {
        MMLimitedClearEditText mMLimitedClearEditText = this.f193439e;
        if (!mMLimitedClearEditText.isEdited) {
            return false;
        }
        String string = mMLimitedClearEditText.getText().toString();
        if (z16) {
            String str = this.A;
            if ((str == null || !str.equals(string)) && !(com.tencent.mm.sdk.platformtools.x8.K0(this.A) && com.tencent.mm.sdk.platformtools.x8.K0(string))) {
                return string == null || !string.equals(this.f193457t.S0());
            }
            return false;
        }
        String str2 = this.A;
        if (str2 == null || !str2.equals(string)) {
            return (com.tencent.mm.sdk.platformtools.x8.K0(this.A) && com.tencent.mm.sdk.platformtools.x8.K0(string)) ? false : true;
        }
        return false;
    }

    public final void a7() {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(this.f193459u, true);
        this.f193457t = d3VarN;
        this.W = d3VarN.K0();
        this.Y = ((kz2.b) lz2.a.a()).i(this.W);
        this.X.clear();
        List list = this.Y;
        if (list != null) {
            this.X.addAll(list);
        } else {
            this.X = new ArrayList();
            this.Y = new ArrayList();
        }
        List listC = ((kz2.b) lz2.a.a()).c();
        if (listC != null) {
            int i16 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) listC;
                if (i16 >= arrayList.size()) {
                    break;
                }
                if (!this.X.contains(arrayList.get(i16))) {
                    this.X.add((String) arrayList.get(i16));
                }
                i16++;
            }
        }
        List list2 = this.Z;
        ((ArrayList) list2).clear();
        ((ArrayList) list2).addAll(this.Y);
        Iterator it = this.Y.iterator();
        while (it.hasNext()) {
            N6((String) it.next());
        }
        this.f193444l1 = ((ArrayList) listC).size();
        this.f193450p1 = this.Y.size();
        this.f193454r1.addAll(this.Y);
        b7(this.Y);
    }

    public final void b7(List list) {
        ArrayList arrayList = (ArrayList) ((sz2.m) d05.z.f207384a.a(this).a(sz2.m.class)).K3(list);
        if (arrayList.isEmpty()) {
            this.U.setText("");
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        while (i16 < arrayList.size()) {
            sb6.append((String) arrayList.get(i16));
            sb6.append(i16 < arrayList.size() + (-1) ? "\uff0c" : "");
            i16++;
        }
        this.U.setText(sb6.toString());
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a2o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i16;
        ArrayList arrayList;
        boolean z16;
        boolean z17;
        com.tencent.mm.storage.d3 d3Var;
        this.f193442h = (NestedScrollView) findViewById(R.id.mcq);
        this.f193443i = (LinearLayout) findViewById(R.id.cdj);
        this.f193445m = (TextView) findViewById(R.id.har);
        this.f193439e = (MMLimitedClearEditText) findViewById(R.id.cdb);
        this.f193440f = (MMLimitedClearEditText) findViewById(R.id.cda);
        this.f193446n = (ImageView) findViewById(R.id.ha7);
        this.f193447o = (ImageView) findViewById(R.id.ha9);
        this.f193448p = (ImageView) findViewById(R.id.ha8);
        nk.b(getContext());
        int i17 = nk.b(getContext()).x;
        int i18 = 3;
        if (i17 > 0) {
            int dimensionPixelSize = (i17 - getResources().getDimensionPixelSize(R.dimen.f36543dn)) / 3;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f193446n.getLayoutParams();
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = dimensionPixelSize;
            this.f193446n.setLayoutParams(layoutParams);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f193447o.getLayoutParams();
            layoutParams2.width = dimensionPixelSize;
            layoutParams2.height = dimensionPixelSize;
            this.f193447o.setLayoutParams(layoutParams2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f193448p.getLayoutParams();
            layoutParams3.width = dimensionPixelSize;
            layoutParams3.height = dimensionPixelSize;
            this.f193448p.setLayoutParams(layoutParams3);
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.f193443i.getLayoutParams();
            layoutParams4.width = dimensionPixelSize;
            layoutParams4.height = dimensionPixelSize;
            this.f193443i.setLayoutParams(layoutParams4);
        }
        this.f193470y1 = findViewById(R.id.jcz);
        this.f193467x1 = findViewById(R.id.sqx);
        ProfileEditPhoneNumberView profileEditPhoneNumberView = (ProfileEditPhoneNumberView) findViewById(R.id.f42340jp2);
        this.f193464w1 = profileEditPhoneNumberView;
        profileEditPhoneNumberView.f179525d = this.f193457t;
        this.C1 = (FlowLayout) findViewById(R.id.tmd);
        this.B1 = (FlowLayout) findViewById(R.id.trv);
        if (this.A1 == null && (d3Var = this.f193457t) != null) {
            String str = d3Var.f248423x1;
            this.A1 = str;
            com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "is null phone, mContactPhoneNumberList: %s, mContactPhoneNumberByMD5: %s, ", str, this.f193472z1);
        }
        ProfileEditPhoneNumberView profileEditPhoneNumberView2 = this.f193464w1;
        String str2 = this.f193472z1;
        String str3 = this.A1;
        profileEditPhoneNumberView2.f179512e = str2;
        profileEditPhoneNumberView2.f179513f = str3;
        boolean z18 = 0;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            i16 = 0;
        } else {
            profileEditPhoneNumberView2.b(profileEditPhoneNumberView2.f179512e, true, false);
            i16 = 1;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(profileEditPhoneNumberView2.f179513f)) {
            String[] strArrC = com.tencent.mm.contact.a.c(profileEditPhoneNumberView2.f179525d, profileEditPhoneNumberView2.f179513f);
            profileEditPhoneNumberView2.f179514g = strArrC;
            if (strArrC != null) {
                int i19 = i16;
                while (true) {
                    String[] strArr = profileEditPhoneNumberView2.f179514g;
                    if (i19 >= strArr.length + i16) {
                        break;
                    }
                    profileEditPhoneNumberView2.b(strArr[i19 - i16].trim(), false, false);
                    i19++;
                }
                i16 = i19;
            }
        }
        if (i16 < 5) {
            profileEditPhoneNumberView2.g();
        } else {
            profileEditPhoneNumberView2.d();
        }
        ProfileEditPhoneNumberView profileEditPhoneNumberView3 = this.f193464w1;
        profileEditPhoneNumberView3.f179517m = new o2(this);
        if (profileEditPhoneNumberView3.f()) {
            View view = this.f193470y1;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/contact/ContactRemarkInfoModUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/contact/ContactRemarkInfoModUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = this.f193470y1;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/ui/contact/ContactRemarkInfoModUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/contact/ContactRemarkInfoModUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.V = (LinearLayout) findViewById(R.id.cd8);
        TextView textView = (TextView) findViewById(R.id.cd6);
        this.U = textView;
        textView.setVisibility(0);
        ImageView imageView = (ImageView) findViewById(R.id.a4u);
        if (imageView != null) {
            imageView.setImageDrawable(gk.e(this, R.raw.icons_outlined_arrow, is4.a.d(getContext(), R.color.BW_70)));
        }
        this.V.setOnClickListener(this.T);
        setMMTitle("");
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.A)) {
            MMLimitedClearEditText mMLimitedClearEditText = this.f193439e;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String strK2 = this.f193457t.k2();
            if (strK2 == null) {
                strK2 = "";
            }
            float textSize = this.f193439e.getTextSize();
            ((w90.e) xVar).getClass();
            mMLimitedClearEditText.setHint(com.tencent.mm.pluginsdk.ui.span.a0.j(this, strK2, textSize));
        } else {
            MMLimitedClearEditText mMLimitedClearEditText2 = this.f193439e;
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String str4 = this.A;
            if (str4 == null) {
                str4 = "";
            }
            float textSize2 = this.f193439e.getTextSize();
            ((w90.e) xVar2).getClass();
            mMLimitedClearEditText2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str4, textSize2));
        }
        if (this.f193439e.getText() != null) {
            this.B = this.f193439e.getText().toString();
        }
        this.C = this.A;
        MMLimitedClearEditText mMLimitedClearEditText3 = this.f193439e;
        mMLimitedClearEditText3.setSelection(mMLimitedClearEditText3.getText().length());
        this.f193439e.b(this.G1);
        this.f193439e.setOnFocusChangeListener(new p2(this));
        x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
        String str5 = this.D;
        if (str5 == null) {
            str5 = "";
        }
        float textSize3 = this.f193440f.getTextSize();
        ((w90.e) xVar3).getClass();
        this.f193440f.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str5, textSize3));
        MMLimitedClearEditText mMLimitedClearEditText4 = this.f193440f;
        mMLimitedClearEditText4.setSelection(mMLimitedClearEditText4.getText().length());
        this.f193440f.b(this.H1);
        int i26 = 0;
        while (true) {
            arrayList = this.H;
            if (i26 >= i18) {
                break;
            }
            if (i26 < this.f193465x && this.f193468y != null) {
                String strD = pv0.o.h().d(this.f193459u, ((wq4.t4) this.f193468y.get(i26)).f410450d);
                com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(strD);
                String str6 = z7VarA.f199965f;
                if (str6 != null) {
                    String strK = com.tencent.mm.vfs.e8.k(str6, z18, z18);
                    if (!str6.equals(strK)) {
                        z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                    arrayList.add(strD);
                    ArrayList arrayList4 = this.K;
                    if (i26 < arrayList4.size()) {
                        ((ic5) arrayList4.get(i26)).set(2, strD);
                    }
                    if (i26 == 0 && ((wq4.t4) this.f193468y.get(i26)).f410451e == null) {
                        this.F.add(strD);
                        this.f193471z.remove(i26);
                    }
                } else {
                    wq4.t4 cdnInfo = (wq4.t4) this.f193468y.get(i26);
                    f2 f2Var = new f2(this);
                    this.L1++;
                    String username = this.f193459u;
                    kotlin.jvm.internal.o.g(username, "username");
                    kotlin.jvm.internal.o.g(cdnInfo, "cdnInfo");
                    LifecycleScope scope = this.R;
                    kotlin.jvm.internal.o.g(scope, "scope");
                    us4.i.d(scope, null, new pv0.e(username, cdnInfo, i26, f2Var, null), 1, null);
                }
            }
            i26++;
            i18 = 3;
            z18 = 0;
        }
        W6(arrayList, z18);
        this.f193446n.setOnClickListener(new s2(this));
        this.f193447o.setOnClickListener(new t2(this));
        this.f193448p.setOnClickListener(new u2(this));
        this.f193446n.setOnLongClickListener(new t1(this));
        this.f193447o.setOnLongClickListener(new w1(this));
        this.f193448p.setOnLongClickListener(new z1(this));
        this.f193443i.setOnClickListener(new q2(this));
        rz0.a aVarG = nz0.k.aa().g(this.f193457t.h1());
        if (aVarG == null || com.tencent.mm.sdk.platformtools.x8.K0(aVarG.h()) || aVarG.h().equals(this.f193439e.getText().toString())) {
            z16 = false;
        } else {
            this.f193451q = (TextView) findViewById(R.id.jpd);
            View viewFindViewById = findViewById(R.id.jp5);
            this.f193453r = viewFindViewById;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/ui/contact/ContactRemarkInfoModUI", "initMobileNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/contact/ContactRemarkInfoModUI", "initMobileNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView2 = this.f193451q;
            String string = getString(R.string.bh7, aVarG.h());
            if (string == null) {
                string = "";
            }
            textView2.setText(string);
            com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(getString(R.string.la6));
            d0Var.b(new x2(this, aVarG.h()), 0, d0Var.length(), 17);
            this.f193451q.append(" ");
            this.f193451q.append(d0Var);
            this.f193451q.setMovementMethod(LinkMovementMethod.getInstance());
            z16 = true;
        }
        if (!z16) {
            if (this.f193461v != 14 || com.tencent.mm.sdk.platformtools.x8.K0(this.f193463w) || this.f193463w.equals(this.f193439e.getText().toString())) {
                z17 = false;
            } else {
                this.f193451q = (TextView) findViewById(R.id.jpd);
                View viewFindViewById2 = findViewById(R.id.jp5);
                this.f193453r = viewFindViewById2;
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/ui/contact/ContactRemarkInfoModUI", "iniChatroomNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/contact/ContactRemarkInfoModUI", "iniChatroomNameArea", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView textView3 = this.f193451q;
                x90.x xVar4 = (x90.x) bv4.n0.c(x90.x.class);
                String string2 = getString(R.string.bh6, this.f193463w);
                String str7 = string2 != null ? string2 : "";
                float textSize4 = this.f193451q.getTextSize();
                ((w90.e) xVar4).getClass();
                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str7, textSize4));
                com.tencent.mm.pluginsdk.ui.span.d0 d0Var2 = new com.tencent.mm.pluginsdk.ui.span.d0(getString(R.string.la6));
                d0Var2.b(new x2(this, this.f193463w), 0, d0Var2.length(), 17);
                this.f193451q.append(" ");
                this.f193451q.append(d0Var2);
                this.f193451q.setMovementMethod(LinkMovementMethod.getInstance());
                z17 = true;
            }
            if (!z17 && ((h80.s) ((i80.o) bv4.n0.c(i80.o.class))).fa(2)) {
                final u70.k2 k2Var = (u70.k2) d05.z.f207384a.a(this).a(u70.k2.class);
                k2Var.K3(this.f193459u, new di5.a() { // from class: com.tencent.mm.ui.contact.ContactRemarkInfoModUI$$h
                    @Override // di5.a
                    public final Object invoke() {
                        return this.f193480d.f193439e.getEditText();
                    }
                }, new di5.a() { // from class: com.tencent.mm.ui.contact.ContactRemarkInfoModUI$$i
                    @Override // di5.a
                    public final Object invoke() {
                        return this.f193481d.f193464w1.getPhoneNumberList();
                    }
                }, new di5.a() { // from class: com.tencent.mm.ui.contact.ContactRemarkInfoModUI$$j
                    @Override // di5.a
                    public final Object invoke() {
                        return Boolean.valueOf(!this.f193482d.f193464w1.f());
                    }
                }, new di5.l() { // from class: com.tencent.mm.ui.contact.ContactRemarkInfoModUI$$k
                    @Override // di5.l
                    public final Object invoke(Object obj) {
                        String str8 = (String) obj;
                        int i27 = ContactRemarkInfoModUI.N1;
                        ContactRemarkInfoModUI contactRemarkInfoModUI = this.f193483d;
                        contactRemarkInfoModUI.getClass();
                        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "onclick AddPhone", null);
                        if (!contactRemarkInfoModUI.f193464w1.f()) {
                            return Boolean.FALSE;
                        }
                        contactRemarkInfoModUI.f193464w1.c(str8, false, false);
                        contactRemarkInfoModUI.P6();
                        return Boolean.TRUE;
                    }
                }, new di5.l() { // from class: com.tencent.mm.ui.contact.ContactRemarkInfoModUI$$l
                    @Override // di5.l
                    public final Object invoke(Object obj) {
                        i95 i95Var = (i95) obj;
                        final ContactRemarkInfoModUI contactRemarkInfoModUI = this.f193484d;
                        if (!TextUtils.isEmpty(contactRemarkInfoModUI.F1)) {
                            return null;
                        }
                        String talker = contactRemarkInfoModUI.f193459u;
                        LinearLayout addImageView = contactRemarkInfoModUI.f193443i;
                        ArrayList remarkImgInfo = contactRemarkInfoModUI.K;
                        di5.l lVar = new di5.l() { // from class: com.tencent.mm.ui.contact.ContactRemarkInfoModUI$$c
                            @Override // di5.l
                            public final Object invoke(Object obj2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                                String str8 = (String) obj2;
                                ContactRemarkInfoModUI contactRemarkInfoModUI2 = contactRemarkInfoModUI;
                                ArrayList arrayList7 = contactRemarkInfoModUI2.E;
                                arrayList7.add(str8);
                                ic5 ic5Var = new ic5();
                                ic5Var.set(2, str8);
                                Boolean bool = Boolean.TRUE;
                                ic5Var.set(3, bool);
                                contactRemarkInfoModUI2.K.add(ic5Var);
                                ArrayList arrayList8 = contactRemarkInfoModUI2.H;
                                contactRemarkInfoModUI2.W6(arrayList7, (arrayList8 == null || arrayList8.isEmpty()) ? 0 : arrayList8.size());
                                contactRemarkInfoModUI2.P6();
                                return bool;
                            }
                        };
                        u70.k2 k2Var2 = k2Var;
                        k2Var2.getClass();
                        kotlin.jvm.internal.o.g(talker, "talker");
                        kotlin.jvm.internal.o.g(addImageView, "addImageView");
                        kotlin.jvm.internal.o.g(remarkImgInfo, "remarkImgInfo");
                        if (remarkImgInfo.size() >= 3) {
                            return null;
                        }
                        kotlinx.coroutines.l.d(us4.m.b(k2Var2.getActivity()), null, null, new u70.g2(i95Var, talker, k2Var2, remarkImgInfo, addImageView, lVar, null), 3, null);
                        return null;
                    }
                }, null);
            }
        }
        addTextOptionMenu(0, getString(R.string.f46412v5), new r2(this), null, com.tencent.mm.ui.xa.GREEN);
        getController().y0(getString(R.string.f46319sg), new Runnable() { // from class: com.tencent.mm.ui.contact.ContactRemarkInfoModUI$$a
            @Override // java.lang.Runnable
            public final void run() {
                int i27 = ContactRemarkInfoModUI.N1;
                this.f193473d.U6();
            }
        });
        setBackBtnVisible(false);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.A)) {
            enableOptionMenu(true);
        } else {
            enableOptionMenu(false);
        }
        if (!this.M) {
            com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "oncreate initWithViewMode", null);
        }
        Q6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "onAcvityResult requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        ArrayList arrayList = this.K;
        ArrayList arrayList2 = this.H;
        ArrayList arrayList3 = this.E;
        int size = 0;
        if (i16 == 100) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            Context applicationContext = getApplicationContext();
            String strA = py2.a.a();
            ((i70.e) oVar).getClass();
            String strB = com.tencent.mm.pluginsdk.ui.tools.g7.b(applicationContext, intent, strA);
            if (strB == null) {
                return;
            }
            String strR6 = R6(strB, arrayList3.size());
            arrayList3.add(strR6);
            ic5 ic5Var = new ic5();
            ic5Var.set(2, strR6);
            ic5Var.set(3, Boolean.TRUE);
            arrayList.add(ic5Var);
            if (arrayList2 != null && arrayList2.size() > 0) {
                size = arrayList2.size();
            }
            W6(arrayList3, size);
            P6();
            return;
        }
        if (i16 == 200) {
            if (intent == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.ContactRemarkInfoModUI", "data shouldnot be null", null);
                return;
            }
            Iterator<String> it = intent.getStringArrayListExtra("CropImage_OutputPath_List").iterator();
            while (it.hasNext()) {
                String strR62 = R6(it.next(), arrayList3.size());
                arrayList3.add(strR62);
                ic5 ic5Var2 = new ic5();
                ic5Var2.set(2, strR62);
                ic5Var2.set(3, Boolean.TRUE);
                arrayList.add(ic5Var2);
            }
            if (arrayList2 != null && arrayList2.size() > 0) {
                size = arrayList2.size();
            }
            W6(arrayList3, size);
            P6();
            return;
        }
        if (i16 == 400) {
            if (intent == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.ContactRemarkInfoModUI", "data shouldnot be null", null);
                return;
            }
            if (intent.getBooleanExtra("response_delete", false)) {
                this.P = true;
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("remark_image_path");
                if (stringArrayListExtra == null || stringArrayListExtra.size() == 0) {
                    this.f193438J = 0;
                    this.f193446n.setVisibility(8);
                    this.f193447o.setVisibility(8);
                    this.f193448p.setVisibility(8);
                }
                W6(stringArrayListExtra, 0);
                LinkedList linkedList = this.f193471z;
                linkedList.clear();
                arrayList2.clear();
                arrayList3.clear();
                for (int i18 = 0; i18 < arrayList.size(); i18++) {
                    ic5 ic5Var3 = (ic5) arrayList.get(i18);
                    if (stringArrayListExtra.contains(ic5Var3.getString(2))) {
                        if (ic5Var3.getBoolean(3) || com.tencent.mm.sdk.platformtools.x8.K0(ic5Var3.getString(1))) {
                            arrayList3.add(ic5Var3.getString(2));
                        } else {
                            arrayList2.add(ic5Var3.getString(2));
                            nr nrVar = new nr();
                            nrVar.set(0, ic5Var3.getString(0));
                            nrVar.set(1, ic5Var3.getString(1));
                            linkedList.add(nrVar);
                        }
                    }
                }
                P6();
                return;
            }
            return;
        }
        if (i16 != 600) {
            return;
        }
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.ContactRemarkInfoModUI", "data shouldnot be null", null);
            return;
        }
        ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("result_label_id_list");
        ((sz2.m) d05.z.f207384a.a(this).a(sz2.m.class)).B3(stringArrayListExtra2, intent.getIntExtra("recommend_label_adopt_count", 0));
        List listC = ((kz2.b) lz2.a.a()).c();
        List list = this.Z;
        if (O6(stringArrayListExtra2, list) || O6(listC, this.X)) {
            ArrayList<String> stringArrayListExtra3 = intent.getStringArrayListExtra("contact_search_label_new_list");
            if (stringArrayListExtra3 != null) {
                this.f193456s1.addAll(stringArrayListExtra3);
            }
            ArrayList<String> stringArrayListExtra4 = intent.getStringArrayListExtra("contact_search_label_add_list");
            if (stringArrayListExtra4 != null) {
                this.f193458t1.addAll(stringArrayListExtra4);
            }
            ArrayList<String> stringArrayListExtra5 = intent.getStringArrayListExtra("contact_select_label_add_list");
            if (stringArrayListExtra5 != null) {
                this.f193462v1.addAll(stringArrayListExtra5);
            }
            ArrayList<String> stringArrayListExtra6 = intent.getStringArrayListExtra("contact_select_label_new_list");
            if (stringArrayListExtra6 != null) {
                this.f193460u1.addAll(stringArrayListExtra6);
            }
            Iterator<String> it5 = stringArrayListExtra2.iterator();
            while (it5.hasNext()) {
                String next = it5.next();
                if (!((ArrayList) list).contains(next)) {
                    N6(next);
                }
            }
            Iterator it6 = ((ArrayList) list).iterator();
            while (it6.hasNext()) {
                String str = (String) it6.next();
                if (!stringArrayListExtra2.contains(str)) {
                    List list2 = this.Y;
                    if (list2 != null && list2.contains(str)) {
                        this.f193449p0.add(str);
                    }
                    HashSet hashSet = this.f193466x0;
                    if (hashSet != null && hashSet.contains(str)) {
                        hashSet.remove(str);
                    }
                }
            }
            if (this.X == null) {
                this.X = new ArrayList();
            }
            this.X = listC;
            Iterator<String> it7 = stringArrayListExtra2.iterator();
            while (it7.hasNext()) {
                String next2 = it7.next();
                if (this.X.contains(next2)) {
                    this.X.remove(next2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.addAll(this.X);
            this.X.clear();
            this.X.addAll(stringArrayListExtra2);
            this.X.addAll(arrayList4);
            ((ArrayList) list).clear();
            ((ArrayList) list).addAll(stringArrayListExtra2);
            b7(list);
            if (Z6(true) || X6() || Y6() || intent.getBooleanExtra("hasLableChange", false)) {
                enableOptionMenu(true);
            } else {
                enableOptionMenu(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x020a  */
    /* JADX WARN: Type inference failed for: r1v103 */
    /* JADX WARN: Type inference failed for: r1v104 */
    /* JADX WARN: Type inference failed for: r1v105 */
    /* JADX WARN: Type inference failed for: r1v106 */
    /* JADX WARN: Type inference failed for: r1v45, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r18) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 964
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.ContactRemarkInfoModUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        nt0.n8.e().s(638, this);
        nt0.n8.e().s(575, this);
        nt0.n8.e().s(576, this);
        this.f193439e.e(this.G1);
        this.f193440f.e(this.H1);
        LifecycleScope lifecycleScope = this.R;
        if (lifecycleScope != null) {
            lifecycleScope.onDestroy();
        }
        LifecycleScope lifecycleScope2 = this.S;
        if (lifecycleScope2 != null) {
            lifecycleScope2.onDestroy();
        }
        pv0.n.f331081b = null;
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            return false;
        }
        U6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        nt0.n8.e().s(g61.c.CTRL_INDEX, this);
        ((ht4.y0) nt0.n8.b().r()).e(this.J1);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        nt0.n8.e().a(g61.c.CTRL_INDEX, this);
        ((ht4.y0) nt0.n8.b().r()).a(this.J1);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        ArrayList arrayList;
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "onSceneEnd: errType=%d, errCode=%d, errMsg=%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        ProgressDialog progressDialog = this.f193455s;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f193455s = null;
        }
        ProgressDialog progressDialog2 = this.f193441g;
        if (progressDialog2 != null && progressDialog2.isShowing()) {
            this.f193441g.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            tw4.e1.r(this, getString(R.string.f46361tn), null);
            return;
        }
        if (n1Var.getType() == 575) {
            if ((i16 == 0 || i17 == 0) && (arrayList = this.E) != null && arrayList.size() != 0) {
                ArrayList arrayList2 = this.H;
                int size = (arrayList2 == null || arrayList2.size() <= 0) ? 0 : arrayList2.size();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    String strD = pv0.o.h().d(this.f193459u, ((nr) this.f193471z.get(size)).getString(0));
                    com.tencent.mm.vfs.w6.c(str2, strD);
                    arrayList2.add(strD);
                    size++;
                }
            }
            finish();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(dw4.v.class);
        hashSet.add(u70.k2.class);
        hashSet.add(j05.k.class);
        hashSet.add(sz2.m.class);
        hashSet.add(yf3.v1.class);
        hashSet.add(u70.b.class);
    }
}
