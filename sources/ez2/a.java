package ez2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f224688d;

    static {
        a[] aVarArr = {new a("ExtDeviceLoginRet_Ok", 0, 0), new a("ExtDeviceLoginRet_Error", 1, -1), new a("ExtDeviceLoginRet_Expired", 2, -2), new a("ExtDeviceLoginRet_UnSupportDev", 3, -3), new a("ExtDeviceLoginRet_UnSupportApp", 4, -4), new a("ExtDeviceLoginRet_UnSupportClient_CanUpdate", 5, -5), new a("ExtDeviceLoginRet_UnSupportClient_NoUpdate", 6, -6), new a("ExtDeviceLoginRet_Error_NeedNotify", 7, -7), new a("ExtDeviceLoginRet_Error_AlbumBind", 8, 8), new a("ExtDeviceLoginRet_Sapm", 9, -9)};
        f224688d = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f224688d.clone();
    }
}
