package com.tencent.mm.plugin.newtips.model;

import gl.c8;
import java.util.List;
import wq4.f96;

/* loaded from: classes9.dex */
public enum q {
    MMNEWTIPS_SHOWTYPE_NONE("\u65e0\u7ea2\u70b9", 10000),
    MMNEWTIPS_SHOWTYPE_REDPOINT("\u666e\u901a\u7ea2\u70b9", 0),
    MMNEWTIPS_SHOWTYPE_NEW("New \u7ea2\u70b9", 1),
    MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE("\u5e26 TITLE \u7ea2\u70b9", 2),
    MMNEWTIPS_SHOWTYPE_REDPOINT_ICON("\u5e26 ICON \u7ea2\u70b9", 3),
    MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE_ICON("\u540c\u65f6\u5e26 TITLE \u548c ICON \u7ea2\u70b9", 4),
    MMNEWTIPS_SHOWTYPE_COUNTER("\u8ba1\u6570\u7ea2\u70b9", 5);


    /* renamed from: d, reason: collision with root package name */
    public final String f143562d;

    /* renamed from: e, reason: collision with root package name */
    public final int f143563e;

    /* renamed from: f, reason: collision with root package name */
    public List f143564f = null;

    q(String str, int i16) {
        this.f143562d = str;
        this.f143563e = i16;
    }

    public static q a(int i16) {
        q qVar = MMNEWTIPS_SHOWTYPE_REDPOINT;
        return i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? i16 != 10000 ? qVar : MMNEWTIPS_SHOWTYPE_NONE : MMNEWTIPS_SHOWTYPE_COUNTER : MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE_ICON : MMNEWTIPS_SHOWTYPE_REDPOINT_ICON : MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE : MMNEWTIPS_SHOWTYPE_NEW : qVar;
    }

    public static f96 b(q qVar, c8 c8Var) {
        f96 f96Var = new f96();
        int iOrdinal = qVar.ordinal();
        if (iOrdinal == 3) {
            f96Var.f398895e = c8Var.field_title;
        } else if (iOrdinal == 4) {
            f96Var.f398896f = c8Var.field_icon_url;
        } else if (iOrdinal == 5) {
            f96Var.f398896f = c8Var.field_icon_url;
            f96Var.f398895e = c8Var.field_title;
        }
        f96Var.f398907t = c8Var.field_extInfo;
        f96Var.f398910w = c8Var.field_showType;
        f96Var.f398908u = c8Var.field_tipId;
        f96Var.f398909v = c8Var.field_uniqueId;
        return f96Var;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NewTipsShowType{commet='" + this.f143562d + "', value=" + this.f143563e + '}';
    }
}
