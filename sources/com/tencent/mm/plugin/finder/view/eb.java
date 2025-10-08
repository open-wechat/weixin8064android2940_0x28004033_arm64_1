package com.tencent.mm.plugin.finder.view;

import android.graphics.Point;
import android.view.View;
import wq4.th1;

/* loaded from: classes3.dex */
public final class eb {

    /* renamed from: a, reason: collision with root package name */
    public final View f124114a;

    /* renamed from: b, reason: collision with root package name */
    public final fb f124115b;

    /* renamed from: c, reason: collision with root package name */
    public final th1 f124116c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f124117d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f124118e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f124119f;

    /* renamed from: g, reason: collision with root package name */
    public final String f124120g;

    /* renamed from: h, reason: collision with root package name */
    public final String f124121h;

    public eb(View anchorView, fb uiParams, th1 th1Var, boolean z16, boolean z17, boolean z18, String boxId, String likeComment) {
        kotlin.jvm.internal.o.g(anchorView, "anchorView");
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(boxId, "boxId");
        kotlin.jvm.internal.o.g(likeComment, "likeComment");
        this.f124114a = anchorView;
        this.f124115b = uiParams;
        this.f124116c = th1Var;
        this.f124117d = z16;
        this.f124118e = z17;
        this.f124119f = z18;
        this.f124120g = boxId;
        this.f124121h = likeComment;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb)) {
            return false;
        }
        eb ebVar = (eb) obj;
        return kotlin.jvm.internal.o.b(this.f124114a, ebVar.f124114a) && kotlin.jvm.internal.o.b(this.f124115b, ebVar.f124115b) && kotlin.jvm.internal.o.b(this.f124116c, ebVar.f124116c) && this.f124117d == ebVar.f124117d && this.f124118e == ebVar.f124118e && this.f124119f == ebVar.f124119f && kotlin.jvm.internal.o.b(this.f124120g, ebVar.f124120g) && kotlin.jvm.internal.o.b(this.f124121h, ebVar.f124121h);
    }

    public int hashCode() {
        int iHashCode = ((this.f124114a.hashCode() * 31) + this.f124115b.hashCode()) * 31;
        th1 th1Var = this.f124116c;
        return ((((((((((iHashCode + (th1Var == null ? 0 : th1Var.hashCode())) * 31) + Boolean.hashCode(this.f124117d)) * 31) + Boolean.hashCode(this.f124118e)) * 31) + Boolean.hashCode(this.f124119f)) * 31) + this.f124120g.hashCode()) * 31) + this.f124121h.hashCode();
    }

    public String toString() {
        return "PopupMenuConfig(anchorView=" + this.f124114a + ", uiParams=" + this.f124115b + ", contact=" + this.f124116c + ", isAssistant=" + this.f124117d + ", enableCustomMenuColor=" + this.f124118e + ", isBox=" + this.f124119f + ", boxId=" + this.f124120g + ", likeComment=" + this.f124121h + ')';
    }

    public eb(View view, fb fbVar, th1 th1Var, boolean z16, boolean z17, boolean z18, String str, String str2, int i16, kotlin.jvm.internal.i iVar) {
        this(view, (i16 & 2) != 0 ? new fb((Point) ((oh5.n) nb.f124671d).getValue(), gb.f124243d) : fbVar, th1Var, z16, (i16 & 16) != 0 ? false : z17, (i16 & 32) != 0 ? false : z18, (i16 & 64) != 0 ? "" : str, (i16 & 128) != 0 ? "" : str2);
    }
}
