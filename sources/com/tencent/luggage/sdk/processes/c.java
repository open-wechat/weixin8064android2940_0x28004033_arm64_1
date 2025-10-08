package com.tencent.luggage.sdk.processes;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f29146d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f29147e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f29148f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f29149g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f29150h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ c[] f29151i;

    static {
        c cVar = new c("KILL_TYPE_SILENT", 0);
        f29146d = cVar;
        c cVar2 = new c("KILL_TYPE_NOTIFY_ACCOUNT_RELEASE", 1);
        f29147e = cVar2;
        c cVar3 = new c("KILL_TYPE_SILENT_IF_INACTIVE", 2);
        f29148f = cVar3;
        c cVar4 = new c("KILL_TYPE_SILENT_ACCOUNT_LOGOUT", 3);
        f29149g = cVar4;
        c cVar5 = new c("KILL_TYPE_API_FORCE_KILL_ALL", 4);
        f29150h = cVar5;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5};
        f29151i = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f29151i.clone();
    }
}
