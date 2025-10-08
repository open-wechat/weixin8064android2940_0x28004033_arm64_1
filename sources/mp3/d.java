package mp3;

import java.util.LinkedHashMap;
import java.util.List;
import ph5.b1;
import ph5.d0;
import ph5.h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final d f306148e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f306149f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f306150g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ d[] f306151h;

    /* renamed from: d, reason: collision with root package name */
    public final int f306152d;

    static {
        d dVar = new d("MSG_NOTIFICATION_OTHER", 0, 0);
        d dVar2 = new d("MSG_NOTIFICATION_SYSTEM", 1, 1);
        f306148e = dVar2;
        d dVar3 = new d("MSG_NOTIFICATION_VOICE_VIDEO", 2, 2);
        f306149f = dVar3;
        d dVar4 = new d("MSG_NOTIFICATION_VOICE_VIDEO_SHORTCUT", 3, 3);
        d dVar5 = new d("MSG_NOTIFICATION_CONTENT", 4, 4);
        f306150g = dVar5;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, new d("MSG_NOTIFICATION_SYSTEM_SETTING", 5, 5), new d("MSG_NOTIFICATION_BANNER", 6, 6), new d("MSG_NOTIFICATION_SOUND", 7, 7)};
        f306151h = dVarArr;
        List listA = wh5.b.a(dVarArr);
        int iC = b1.c(d0.q(listA, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC < 16 ? 16 : iC);
        ph5.e eVar = new ph5.e((h) listA);
        while (eVar.hasNext()) {
            Object next = eVar.next();
            linkedHashMap.put(Integer.valueOf(((d) next).f306152d), next);
        }
    }

    public d(String str, int i16, int i17) {
        this.f306152d = i17;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f306151h.clone();
    }
}
