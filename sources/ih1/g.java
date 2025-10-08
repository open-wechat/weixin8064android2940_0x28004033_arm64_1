package ih1;

import com.tencent.wechat.aff.affroam.w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final f f270032d;

    /* renamed from: e, reason: collision with root package name */
    public static final e[] f270033e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f270034f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f270035g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f270036h;

    /* renamed from: i, reason: collision with root package name */
    public static final g f270037i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ g[] f270038m;

    static {
        g gVar = new g("DEVICE_PC", 0);
        f270034f = gVar;
        g gVar2 = new g("DEVICE_MAC", 1);
        f270035g = gVar2;
        g gVar3 = new g("DEVICE_USB_DISK", 2);
        f270036h = gVar3;
        g gVar4 = new g("DEVICE_NAS", 3);
        g gVar5 = new g("DEVICE_UNKNOWN", 4);
        f270037i = gVar5;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5};
        f270038m = gVarArr;
        wh5.b.a(gVarArr);
        f270032d = new f(null);
        f270033e = new e[]{new e(gVar2, w.AFFROAM_DEVICE_TYPE_MAC, 4011), new e(gVar, w.AFFROAM_DEVICE_TYPE_WINDOWS, 4011), new e(gVar3, w.AFFROAM_DEVICE_TYPE_PORTABLE_DISK, 13001), new e(gVar4, w.AFFROAM_DEVICE_TYPE_NAS, 13000)};
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f270038m.clone();
    }

    public final int h() {
        e eVar;
        e[] eVarArr = f270033e;
        int length = eVarArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                eVar = null;
                break;
            }
            eVar = eVarArr[i16];
            if (eVar.f270029a == this) {
                break;
            }
            i16++;
        }
        if (eVar != null) {
            return eVar.f270031c;
        }
        return -1;
    }
}
