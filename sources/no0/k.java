package no0;

import com.tencent.mm.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class k {

    /* renamed from: e, reason: collision with root package name */
    public static final k f312957e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f312958f;

    /* renamed from: g, reason: collision with root package name */
    public static final k f312959g;

    /* renamed from: h, reason: collision with root package name */
    public static final k f312960h;

    /* renamed from: i, reason: collision with root package name */
    public static final k f312961i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ k[] f312962m;

    /* renamed from: d, reason: collision with root package name */
    public final int f312963d;

    static {
        k kVar = new k("None", 0, -1);
        f312957e = kVar;
        k kVar2 = new k("Delete", 1, R.drawable.icon_handlebox_delete);
        f312958f = kVar2;
        k kVar3 = new k("Edit", 2, R.drawable.icon_handlebox_edit);
        f312959g = kVar3;
        k kVar4 = new k("ChangeTimeRange", 3, R.drawable.icon_handlebox_set_duration);
        f312960h = kVar4;
        k kVar5 = new k("TEXT_READ", 4, R.drawable.icon_handlebox_text_read);
        f312961i = kVar5;
        k[] kVarArr = {kVar, kVar2, kVar3, kVar4, kVar5};
        f312962m = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16, int i17) {
        this.f312963d = i17;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f312962m.clone();
    }
}
