package com.tencent.mm.plugin.profile.ui;

import a45.f;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.contact.b;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.x9;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import com.tencent.mm.ui.contact.ContactRemarkImagePreviewUI;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import is4.a;
import java.util.ArrayList;
import java.util.Iterator;
import lv0.b0;
import nt0.n8;
import pv0.o;
import s53.h0;
import tw4.e1;
import wq4.xc4;
import yf3.e;
import yf3.g;
import yf3.u;
import yy0.t1;

@Deprecated
/* loaded from: classes.dex */
public class AddDescriptionUI extends VASActivity implements w3 {
    public static final /* synthetic */ int C = 0;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f144885e;

    /* renamed from: f, reason: collision with root package name */
    public MMLimitedClearEditText f144886f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f144887g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f144888h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f144889i;

    /* renamed from: m, reason: collision with root package name */
    public View f144890m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f144891n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f144892o;

    /* renamed from: q, reason: collision with root package name */
    public String f144894q;

    /* renamed from: r, reason: collision with root package name */
    public String f144895r;

    /* renamed from: v, reason: collision with root package name */
    public d3 f144899v;

    /* renamed from: w, reason: collision with root package name */
    public v9 f144900w;

    /* renamed from: x, reason: collision with root package name */
    public String f144901x;

    /* renamed from: y, reason: collision with root package name */
    public String f144902y;

    /* renamed from: p, reason: collision with root package name */
    public int f144893p = 0;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f144896s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f144897t = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f144898u = new ArrayList();

    /* renamed from: z, reason: collision with root package name */
    public final int[] f144903z = new int[3];
    public final u A = new u(this, null);
    public boolean B = true;

    public static void L6(AddDescriptionUI addDescriptionUI, boolean z16) {
        addDescriptionUI.B = true;
        f fVarB = f.b(addDescriptionUI.f144886f.getEditText());
        fVarB.f1004f = 0;
        fVarB.f1003e = 400;
        fVarB.d(new g(addDescriptionUI));
        if (addDescriptionUI.B) {
            boolean zT6 = addDescriptionUI.T6();
            ArrayList arrayList = addDescriptionUI.f144898u;
            if (zT6) {
                if (z16) {
                    ArrayList arrayList2 = addDescriptionUI.f144896s;
                    int size = arrayList2 != null ? arrayList2.size() : 0;
                    if (size > 0) {
                        for (int i16 = 0; i16 < size; i16++) {
                            String strC = o.h().c(addDescriptionUI.f144901x, i16);
                            if (!strC.equals(arrayList2.get(i16))) {
                                w6.c((String) arrayList2.get(i16), strC);
                                w6.h((String) arrayList2.get(i16));
                            }
                            arrayList.add(strC);
                        }
                    }
                } else {
                    arrayList.clear();
                    arrayList.addAll(addDescriptionUI.f144897t);
                }
                addDescriptionUI.Q6();
            }
            m2.j("MiroMsg.AddDescriptionUI", "[dealModRemarkDesc] :%s", addDescriptionUI.f144901x);
            if (addDescriptionUI.S6()) {
                String string = addDescriptionUI.f144886f.getText().toString();
                addDescriptionUI.f144894q = string;
                xc4 xc4Var = new xc4();
                xc4Var.f414205d = addDescriptionUI.f144901x;
                xc4Var.f414206e = string;
                ((b0) n8.b().x()).f(new h0(54, xc4Var));
            }
            String str = addDescriptionUI.f144894q;
            String strB = b.b(arrayList);
            m2.j("MiroMsg.AddDescriptionUI", "[saveStrangerRemarkInfo] :%s ", addDescriptionUI.f144901x);
            if (((o3) n8.b().r()).n(addDescriptionUI.f144901x, true) != null) {
                addDescriptionUI.f144899v.e3(str);
                addDescriptionUI.f144899v.f3(strB);
                addDescriptionUI.f144899v.getClass();
                m2.j("MiroMsg.AddDescriptionUI", "saveStrangerRemarkInfo ret %s, remarkImgUrl:%s", Boolean.valueOf(((o3) n8.b().r()).l0(addDescriptionUI.f144899v)), strB);
                Object[] objArr = new Object[3];
                objArr[0] = Boolean.valueOf(str == null);
                objArr[1] = Integer.valueOf(str != null ? str.length() : 0);
                objArr[2] = str == null ? "" : x8.G1(str);
                m2.j("MiroMsg.AddDescriptionUI", "remarkDesc (%s, %s, %s)", objArr);
            }
            v9 v9VarG0 = ((x9) n8.b().C()).G0(addDescriptionUI.f144901x);
            if (v9VarG0 != null) {
                v9VarG0.field_encryptUsername = addDescriptionUI.f144901x;
                v9VarG0.field_conDescription = str;
                ((x9) n8.b().C()).replace(v9VarG0);
            }
            addDescriptionUI.finish();
        }
    }

    public static void M6(AddDescriptionUI addDescriptionUI, int i16) {
        addDescriptionUI.getClass();
        Intent intent = new Intent(addDescriptionUI, (Class<?>) ContactRemarkImagePreviewUI.class);
        intent.putExtra("Contact_User", addDescriptionUI.f144901x);
        intent.putExtra("remark_image_path", addDescriptionUI.f144896s);
        intent.putExtra("selected_item", i16);
        intent.putExtra("view_only", false);
        addDescriptionUI.startActivityForResult(intent, 400);
    }

    public static void N6(AddDescriptionUI addDescriptionUI, int i16) {
        addDescriptionUI.f144893p--;
        ArrayList arrayList = addDescriptionUI.f144896s;
        arrayList.remove(i16);
        if (i16 == 0) {
            addDescriptionUI.f144887g.setVisibility(8);
        } else if (i16 == 1) {
            addDescriptionUI.f144888h.setVisibility(8);
        } else if (i16 == 2) {
            addDescriptionUI.f144889i.setVisibility(8);
        }
        addDescriptionUI.f144885e.setVisibility(0);
        addDescriptionUI.f144892o.setVisibility(8);
        addDescriptionUI.U6(arrayList, 0);
        addDescriptionUI.O6();
    }

    public final void O6() {
        if (!S6() && !T6()) {
            enableOptionMenu(false);
        } else if (this.f144886f.c()) {
            enableOptionMenu(false);
        } else {
            enableOptionMenu(true);
        }
    }

    public final String P6(String str, int i16) {
        if (!w6.k(str)) {
            return null;
        }
        int iA = l.a(str);
        String str2 = o.h().c(this.f144901x, i16) + ".tmp";
        if (!x.s(str, 1080, 1080, Bitmap.CompressFormat.JPEG, 80, str2)) {
            m2.e("MiroMsg.AddDescriptionUI", "createThumbNail big pic fail", null);
            return null;
        }
        if (iA == 0 || x.u0(str2, iA, Bitmap.CompressFormat.JPEG, 80, str2)) {
            return str2;
        }
        m2.e("MiroMsg.AddDescriptionUI", "rotate big pic fail", null);
        return null;
    }

    public final void Q6() {
        Iterable<x1> iterableT;
        String strA = o.h().a(this.f144901x);
        r6 r6Var = new r6(strA);
        if (r6Var.m() && r6Var.w() && (iterableT = w6.t(strA, true)) != null) {
            for (x1 x1Var : iterableT) {
                if (x1Var != null) {
                    if (!this.f144898u.contains(strA + x1Var.f199918b)) {
                        x1Var.a();
                    }
                }
            }
        }
    }

    public final void R6() {
        Intent intent = new Intent();
        intent.putExtra("Contact_get_desc_report_data", this.f144903z);
        setResult(-1, intent);
        if (S6() || T6()) {
            e1.z(this, getString(R.string.bgj), null, getString(R.string.bgl), getString(R.string.bgk), new e(this), new yf3.f(this));
        } else {
            hideVKB();
            finish();
        }
    }

    public final boolean S6() {
        String string = this.f144886f.getText().toString();
        String str = this.f144894q;
        return (str == null || !str.equals(string)) && !(t1.b(this.f144894q) && t1.b(string));
    }

    public final boolean T6() {
        ArrayList arrayList = this.f144897t;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f144896s;
        return (size == arrayList2.size() && arrayList.containsAll(arrayList2)) ? false : true;
    }

    public final void U6(ArrayList arrayList, int i16) {
        Bitmap bitmapA;
        this.f144892o.setVisibility(8);
        this.f144885e.setVisibility(0);
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            float fG = a.g(this);
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if ((!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) && (bitmapA = j.a(str, fG)) != null) {
                if (i16 == 0) {
                    this.f144893p = 1;
                    this.f144887g.setVisibility(0);
                    this.f144887g.setImageBitmap(bitmapA);
                    this.f144888h.setVisibility(8);
                    this.f144889i.setVisibility(8);
                } else if (i16 == 1) {
                    this.f144893p = 2;
                    this.f144888h.setVisibility(0);
                    this.f144888h.setImageBitmap(bitmapA);
                    this.f144889i.setVisibility(8);
                } else if (i16 == 2) {
                    this.f144893p = 3;
                    this.f144889i.setVisibility(0);
                    this.f144889i.setImageBitmap(bitmapA);
                    this.f144885e.setVisibility(8);
                    this.f144892o.setVisibility(0);
                }
                i16++;
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44078d6;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0219 A[EDGE_INSN: B:54:0x0219->B:41:0x0219 BREAK  A[LOOP:0: B:28:0x01c8->B:55:0x01c8], SYNTHETIC] */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 713
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.AddDescriptionUI.initView():void");
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MiroMsg.AddDescriptionUI", "onAcvityResult requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        ArrayList arrayList = this.f144896s;
        if (i16 == 100) {
            j70.o oVar = (j70.o) n0.c(j70.o.class);
            Context applicationContext = getApplicationContext();
            String strA = py2.a.a();
            ((i70.e) oVar).getClass();
            String strB = g7.b(applicationContext, intent, strA);
            if (strB == null) {
                return;
            }
            arrayList.add(P6(strB, arrayList.size()));
            U6(arrayList, 0);
            O6();
            return;
        }
        if (i16 == 200) {
            if (intent == null) {
                m2.e("MiroMsg.AddDescriptionUI", "data shouldnot be null", null);
                return;
            }
            Iterator<String> it = intent.getStringArrayListExtra("CropImage_OutputPath_List").iterator();
            while (it.hasNext()) {
                arrayList.add(P6(it.next(), arrayList.size()));
            }
            U6(arrayList, 0);
            O6();
            return;
        }
        if (i16 != 400) {
            return;
        }
        if (intent == null) {
            m2.e("MiroMsg.AddDescriptionUI", "data shouldnot be null", null);
            return;
        }
        if (intent.getBooleanExtra("response_delete", false)) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("remark_image_path");
            if (stringArrayListExtra == null || stringArrayListExtra.size() == 0) {
                this.f144893p = 0;
                this.f144887g.setVisibility(8);
                this.f144888h.setVisibility(8);
                this.f144889i.setVisibility(8);
            }
            U6(stringArrayListExtra, 0);
            arrayList.clear();
            arrayList.addAll(stringArrayListExtra);
            O6();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity
    public boolean onClickDialogSpaceOnHalfScreenMode() {
        m2.j("MiroMsg.AddDescriptionUI", "onClickDialogSpaceOnHalfScreenMode", null);
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getContext().getResources().getColor(R.color.aaw));
        setMMTitle(R.string.o0h);
        hideActionbarLine();
        this.f144901x = getIntent().getStringExtra("Contact_User");
        this.f144902y = getIntent().getStringExtra("Contact_verify_string");
        this.f144899v = ((o3) n8.b().r()).n(this.f144901x, true);
        v9 v9VarG0 = ((x9) n8.b().C()).G0(this.f144901x);
        this.f144900w = v9VarG0;
        if (v9VarG0 == null || t1.b(v9VarG0.field_conDescription)) {
            this.f144894q = this.f144899v.f248410r1;
        } else {
            this.f144894q = this.f144900w.field_conDescription;
        }
        String str = this.f144899v.f248412s1;
        this.f144895r = str;
        if (t1.b(str) || this.f144895r.startsWith("http://")) {
            String strB = o.h().b(this.f144901x);
            if (o.h().i(this.f144901x)) {
                this.f144895r = strB;
            } else {
                this.f144895r = "";
            }
        }
        initView();
        O6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            return false;
        }
        R6();
        return true;
    }
}
