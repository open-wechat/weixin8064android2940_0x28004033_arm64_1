package mq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f306233d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f306234e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f306235f;

    /* renamed from: g, reason: collision with root package name */
    public static final i f306236g;

    /* renamed from: h, reason: collision with root package name */
    public static final i f306237h;

    /* renamed from: i, reason: collision with root package name */
    public static final i f306238i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ i[] f306239m;

    static {
        i iVar = new i("Clip", 0);
        f306233d = iVar;
        i iVar2 = new i("ClipStoryline", 1);
        f306234e = iVar2;
        i iVar3 = new i("DurationModify", 2);
        f306235f = iVar3;
        i iVar4 = new i("Narration", 3);
        f306236g = iVar4;
        i iVar5 = new i("Caption", 4);
        f306237h = iVar5;
        i iVar6 = new i("Clip_Crop", 5);
        f306238i = iVar6;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6};
        f306239m = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f306239m.clone();
    }
}
