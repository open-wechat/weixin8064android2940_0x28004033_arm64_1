package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public abstract class y1 {

    /* renamed from: z */
    public static final List f201324z = Collections.emptyList();

    /* renamed from: d */
    public final View f201325d;

    /* renamed from: e */
    public WeakReference f201326e;

    /* renamed from: p */
    public int f201334p;

    /* renamed from: x */
    public RecyclerView f201342x;

    /* renamed from: y */
    public u0 f201343y;

    /* renamed from: f */
    public int f201327f = -1;

    /* renamed from: g */
    public int f201328g = -1;

    /* renamed from: h */
    public long f201329h = -1;

    /* renamed from: i */
    public int f201330i = -1;

    /* renamed from: m */
    public int f201331m = -1;

    /* renamed from: n */
    public y1 f201332n = null;

    /* renamed from: o */
    public y1 f201333o = null;

    /* renamed from: q */
    public List f201335q = null;

    /* renamed from: r */
    public List f201336r = null;

    /* renamed from: s */
    public int f201337s = 0;

    /* renamed from: t */
    public n1 f201338t = null;

    /* renamed from: u */
    public boolean f201339u = false;

    /* renamed from: v */
    public int f201340v = 0;

    /* renamed from: w */
    public int f201341w = -1;

    public y1(View view) {
        if (view == null) {
            throw new IllegalArgumentException("itemView may not be null");
        }
        this.f201325d = view;
    }

    public void c(Object obj) {
        if (obj == null) {
            d(1024);
            return;
        }
        if ((1024 & this.f201334p) == 0) {
            if (this.f201335q == null) {
                ArrayList arrayList = new ArrayList();
                this.f201335q = arrayList;
                this.f201336r = Collections.unmodifiableList(arrayList);
            }
            ((ArrayList) this.f201335q).add(obj);
        }
    }

    public void d(int i16) {
        this.f201334p = i16 | this.f201334p;
    }

    public final int g() {
        int i16 = this.f201331m;
        return i16 == -1 ? this.f201327f : i16;
    }

    public List i() {
        List list;
        return ((this.f201334p & 1024) != 0 || (list = this.f201335q) == null || ((ArrayList) list).size() == 0) ? f201324z : this.f201336r;
    }

    boolean j() {
        return (this.f201334p & 1) != 0;
    }

    boolean l() {
        return (this.f201334p & 4) != 0;
    }

    public final boolean q() {
        if ((this.f201334p & 16) == 0) {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (!g4.x0.i(this.f201325d)) {
                return true;
            }
        }
        return false;
    }

    boolean r() {
        return (this.f201334p & 8) != 0;
    }

    public boolean t() {
        return this.f201338t != null;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f201327f + " id=" + this.f201329h + ", oldPos=" + this.f201328g + ", pLpos:" + this.f201331m);
        if (t()) {
            sb6.append(" scrap ");
            sb6.append(this.f201339u ? "[changeScrap]" : "[attachedScrap]");
        }
        if (l()) {
            sb6.append(" invalid");
        }
        if (!j()) {
            sb6.append(" unbound");
        }
        boolean z16 = true;
        if ((this.f201334p & 2) != 0) {
            sb6.append(" update");
        }
        if (r()) {
            sb6.append(" removed");
        }
        if (y()) {
            sb6.append(" ignored");
        }
        if (u()) {
            sb6.append(" tmpDetached");
        }
        if (!q()) {
            sb6.append(" not recyclable(" + this.f201337s + ")");
        }
        if ((this.f201334p & 512) == 0 && !l()) {
            z16 = false;
        }
        if (z16) {
            sb6.append(" undefined adapter position");
        }
        if (this.f201325d.getParent() == null) {
            sb6.append(" no parent");
        }
        sb6.append("}");
        return sb6.toString();
    }

    public boolean u() {
        return (this.f201334p & 256) != 0;
    }

    public void v(int i16, boolean z16) {
        if (this.f201328g == -1) {
            this.f201328g = this.f201327f;
        }
        if (this.f201331m == -1) {
            this.f201331m = this.f201327f;
        }
        if (z16) {
            this.f201331m += i16;
        }
        this.f201327f += i16;
        View view = this.f201325d;
        if (view.getLayoutParams() != null) {
            ((RecyclerView.LayoutParams) view.getLayoutParams()).f201049c = true;
        }
    }

    public void w() {
        if (RecyclerView.R1 && u()) {
            throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
        }
        this.f201334p = 0;
        this.f201327f = -1;
        this.f201328g = -1;
        this.f201329h = -1L;
        this.f201331m = -1;
        this.f201337s = 0;
        this.f201332n = null;
        this.f201333o = null;
        List list = this.f201335q;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        this.f201334p &= -1025;
        this.f201340v = 0;
        this.f201341w = -1;
        RecyclerView.j(this);
    }

    public final void x(boolean z16) {
        int i16 = this.f201337s;
        int i17 = z16 ? i16 - 1 : i16 + 1;
        this.f201337s = i17;
        if (i17 < 0) {
            this.f201337s = 0;
            if (RecyclerView.R1) {
                throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            }
            toString();
        } else if (!z16 && i17 == 1) {
            this.f201334p |= 16;
        } else if (z16 && i17 == 0) {
            this.f201334p &= -17;
        }
        if (RecyclerView.S1) {
            toString();
        }
    }

    public boolean y() {
        return (this.f201334p & 128) != 0;
    }
}
