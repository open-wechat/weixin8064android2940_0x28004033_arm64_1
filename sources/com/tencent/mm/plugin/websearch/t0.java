package com.tencent.mm.plugin.websearch;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import mh4.c3;
import mh4.n2;
import pa0.k3;
import vj.w8;

@cv4.b
/* loaded from: classes9.dex */
public class t0 extends ug0.o implements mh4.t0 {

    /* renamed from: m */
    public d0 f171611m;

    /* renamed from: n */
    public r0 f171612n;

    /* renamed from: o */
    public e0 f171613o;

    /* renamed from: p */
    public s f171614p;

    /* renamed from: q */
    public r4 f171615q;

    @Override // ug0.o
    public void Ba() {
        n2.f305243a = null;
        d0 d0Var = this.f171611m;
        if (d0Var != null) {
            b0 b0Var = d0Var.f171502p;
            if (b0Var.f171465d != null) {
                rg0.j1.d().d(b0Var.f171465d);
            }
            a0 a0Var = b0Var.f171467f;
            if (a0Var != null) {
                a0Var.f171447e = true;
            }
            c0 c0Var = d0Var.f171504r;
            if (c0Var.f171471a != null) {
                com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
                c0Var.f171471a.getClass();
                s1VarD.s(1161, c0Var.f171472b);
            }
            if (d0Var.f171505s != null) {
                ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(d0Var.f171505s);
                d0Var.f171505s = null;
            }
            ((ArrayList) ((z0) d0Var.f171501o).f171710b).clear();
            d0Var.f171500n.removeCallbacksAndMessages(null);
            d0Var.f171500n.quit();
            this.f171611m = null;
        }
        r0 r0Var = this.f171612n;
        if (r0Var != null) {
            r0Var.getClass();
            rg0.j1.d().s(2975, r0Var);
            ((k3) ((w8) bv4.n0.c(w8.class))).da(r0Var.f171600p);
            if (r0Var.f171595h != null) {
                rg0.j1.d().s(1048, r0Var);
                rg0.j1.d().d(r0Var.f171595h);
                r0Var.f171595h = null;
            }
            this.f171612n = null;
        }
        e0 e0Var = this.f171613o;
        if (e0Var != null) {
            e0Var.f171514n.dead();
            e0Var.f171513m.dead();
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.ma().remove(e0Var);
            this.f171613o = null;
        }
        s sVar = this.f171614p;
        if (sVar != null) {
            sVar.getClass();
            rg0.j1.d().s(1532, sVar);
            this.f171614p = null;
        }
    }

    public mh4.q0 Ca() {
        if (this.f171611m == null) {
            this.f171611m = new d0();
        }
        return this.f171611m;
    }

    public r0 Fa() {
        if (this.f171612n == null) {
            this.f171612n = new r0();
        }
        return this.f171612n;
    }

    public String Ia() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_editor_helper_conf, "{\n    \"reuseBrands\":[\"vivo\",\"samsung\"],\n    \"reuseItems\":[\"\u526a\u8d34\u677f\",\"Clipboard\",\"\u526a\u8cbc\u677f\"],\n    \"sysMenuConfig\":{\n    \t\"vivo\" : [\n    \t\t{\n    \t\t\t\"idName\" : \"clipboard\",\n    \t\t\t\"idPackage\": \"vivo\",\n    \t\t\t\"titleName\": \"vivo_clipboard_title\",\n    \t\t\t\"titlePackage\" : \"vivo\"\n    \t\t}\n    \t],\n    \t\"samsung\" : [\n    \t\t{\n    \t\t\t\"idName\" : \"clipboard\",\n    \t\t\t\"idPackage\": \"android\",\n    \t\t\t\"titleName\": \"tw_clipboard_title_text\",\n    \t\t\t\"titlePackage\" : \"android\"\n    \t\t}\n    \t]\n    }\n}", true);
    }

    public boolean Ka() {
        boolean zG = dw4.b.f216875a.g(true);
        if (zG) {
            d55.b.a(10);
        }
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_is_use_sys_edit_text, v55.y.RepairerConfig_Global_EditText_Int, 1) == 1 || zG || oj.V();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:76:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ma(mh4.c1 r19) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.websearch.t0.Ma(mh4.c1):void");
    }

    @Override // ug0.o
    public void ma(Context context) {
        ((r1) ((mh4.b1) bv4.n0.c(mh4.b1.class))).aa();
        ((rd5.t0) rd5.t0.f344539d).h(new s0(this, rg0.j1.b().f345548f.f345561a), "WebSearchThread");
        ((rd5.t0) rd5.t0.f344539d).h(new c3(-1), "WebSearchThread");
        if (this.f171611m == null) {
            this.f171611m = new d0();
        }
    }
}
