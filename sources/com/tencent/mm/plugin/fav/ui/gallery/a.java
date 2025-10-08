package com.tencent.mm.plugin.fav.ui.gallery;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.fav.ui.fa;
import vz1.d2;
import vz1.l2;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class a extends c {

    /* renamed from: a */
    public final d2 f95329a;

    /* renamed from: b */
    public final zk0 f95330b;

    public a(d2 d2Var, zk0 zk0Var) {
        this.f95329a = d2Var;
        this.f95330b = zk0Var;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public boolean a(l2 l2Var) {
        if (l2Var != null) {
            return l2Var.a(this.f95329a);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public boolean b() {
        d2 d2Var = this.f95329a;
        return d2Var != null && d2Var.y0();
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public boolean c() {
        d2 d2Var = this.f95329a;
        return d2Var != null && d2Var.D0();
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public Bitmap d(boolean z16) {
        return fa.g(this.f95330b, this.f95329a, z16);
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public String e() {
        zk0 zk0Var = this.f95330b;
        if (zk0Var != null) {
            return zk0Var.f416111u;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public String f() {
        zk0 zk0Var = this.f95330b;
        if (zk0Var != null) {
            return zk0Var.f416107s;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public String g() {
        String str;
        zk0 zk0Var = this.f95330b;
        return (zk0Var == null || (str = zk0Var.f416093m) == null) ? "" : str;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public String h() {
        String str;
        zk0 zk0Var = this.f95330b;
        return (zk0Var == null || (str = zk0Var.f416085h) == null) ? "" : str;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public String i() {
        String str;
        zk0 zk0Var = this.f95330b;
        return (zk0Var == null || (str = zk0Var.T) == null) ? "" : str;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public String j() {
        String strX;
        zk0 zk0Var = this.f95330b;
        return (zk0Var == null || (strX = vz1.o1.x(zk0Var)) == null) ? "" : strX;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public int k() {
        zk0 zk0Var = this.f95330b;
        if (zk0Var != null) {
            return zk0Var.I;
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public int l() {
        zk0 zk0Var = this.f95330b;
        if (zk0Var != null) {
            return zk0Var.O1;
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public int m() {
        zk0 zk0Var = this.f95330b;
        if (zk0Var != null) {
            return zk0Var.f416120y;
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public zk0 n() {
        return this.f95330b;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public int o() {
        d2 d2Var = this.f95329a;
        if (d2Var != null) {
            return d2Var.field_id;
        }
        return -1;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public d2 p() {
        return this.f95329a;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public long q() {
        zk0 zk0Var = this.f95330b;
        if (zk0Var != null) {
            return zk0Var.R;
        }
        return 0L;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public int r() {
        d2 d2Var = this.f95329a;
        if (d2Var != null) {
            return d2Var.field_itemStatus;
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public long s() {
        d2 d2Var = this.f95329a;
        if (d2Var != null) {
            return d2Var.field_localId;
        }
        return 0L;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public String t() {
        zk0 zk0Var = this.f95330b;
        return zk0Var != null ? zk0Var.f416086h2 : "";
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public Bitmap u() {
        zk0 zk0Var = this.f95330b;
        if (zk0Var != null) {
            return fa.i(zk0Var, this.f95329a);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public long v() {
        zk0 zk0Var = this.f95330b;
        if (zk0Var != null) {
            return zk0Var.f416118x0;
        }
        return 0L;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public String w() {
        String strU;
        zk0 zk0Var = this.f95330b;
        return (zk0Var == null || (strU = vz1.o1.U(zk0Var)) == null) ? "" : strU;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public boolean x() {
        return (this.f95330b == null || this.f95329a == null) ? false : true;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.c
    public void y() {
        zk0 zk0Var;
        d2 d2Var = this.f95329a;
        if (d2Var == null || (zk0Var = this.f95330b) == null) {
            return;
        }
        vz1.o1.p0(d2Var, zk0Var, true);
    }
}
