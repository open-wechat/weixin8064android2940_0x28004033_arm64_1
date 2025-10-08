package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class y implements qj3.d {

    /* renamed from: d, reason: collision with root package name */
    public static final y f147010d;

    /* renamed from: e, reason: collision with root package name */
    public static final y f147011e;

    /* renamed from: f, reason: collision with root package name */
    public static final y f147012f;

    /* renamed from: g, reason: collision with root package name */
    public static final y f147013g;

    /* renamed from: h, reason: collision with root package name */
    public static final y f147014h;

    /* renamed from: i, reason: collision with root package name */
    public static final y f147015i;

    /* renamed from: m, reason: collision with root package name */
    public static final y f147016m;

    /* renamed from: n, reason: collision with root package name */
    public static final y f147017n;

    /* renamed from: o, reason: collision with root package name */
    public static final y f147018o;

    /* renamed from: p, reason: collision with root package name */
    public static final y f147019p;

    /* renamed from: q, reason: collision with root package name */
    public static final y f147020q;

    /* renamed from: r, reason: collision with root package name */
    public static final y f147021r;

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ y[] f147022s;

    static {
        y yVar = new y("STATUS_PAGE_SELECT_CHANGE", 0);
        f147010d = yVar;
        y yVar2 = new y("STATUS_TAB_SELECT_CHANGE", 1);
        f147011e = yVar2;
        y yVar3 = new y("STATUS_START_INPUT_SEARCH", 2);
        f147012f = yVar3;
        y yVar4 = new y("STATUS_TRIGGER_SEARCH", 3);
        f147013g = yVar4;
        y yVar5 = new y("STATUS_END_INPUT_SEARCH", 4);
        f147014h = yVar5;
        y yVar6 = new y("STATUS_OPTION_CHANGE_MUTE_MUSIC", 5);
        f147015i = yVar6;
        y yVar7 = new y("STATUS_OPTION_CHANGE_MUTE_ORIGIN", 6);
        f147016m = yVar7;
        y yVar8 = new y("STATUS_OPTION_CHANGE_LYRICS", 7);
        f147017n = yVar8;
        y yVar9 = new y("STATUS_OPTION_NEED_CHANGE_MUTE_MUSIC_STATUS", 8);
        f147018o = yVar9;
        y yVar10 = new y("STATUS_OPTION_NEED_REFRESH_LYRICS_STATUS", 9);
        f147019p = yVar10;
        y yVar11 = new y("STATUS_OPTION_CLICK_INTERCEPT", 10);
        f147020q = yVar11;
        y yVar12 = new y("STATUS_SEARCH_NEW_SUCCESS", 11);
        f147021r = yVar12;
        y[] yVarArr = {yVar, yVar2, yVar3, yVar4, yVar5, yVar6, yVar7, yVar8, yVar9, yVar10, yVar11, yVar12};
        f147022s = yVarArr;
        wh5.b.a(yVarArr);
    }

    public y(String str, int i16) {
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f147022s.clone();
    }
}
