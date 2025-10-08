package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final c f176044e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d[] f176045f;

    /* renamed from: d, reason: collision with root package name */
    public final int f176046d;

    static {
        d[] dVarArr = {new d("GETCONVERSATIONLIST", 0, 0), new d("ADDCONVERSATION", 1, 1), new d("DELETECONVERSATION", 2, 2), new d("GETGAMELIFEMSG", 3, 3), new d("SENDGAMELIFEMSG", 4, 4), new d("DELETEGAMELIFEMSG", 5, 5), new d("GETGAMELIFECONTACT", 6, 6), new d("GETGAMELIFESESSIONID", 7, 7)};
        f176045f = dVarArr;
        wh5.b.a(dVarArr);
        f176044e = new c(null);
    }

    public d(String str, int i16, int i17) {
        this.f176046d = i17;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f176045f.clone();
    }
}
