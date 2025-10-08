package fl;

/* loaded from: classes7.dex */
public enum z0 {
    undefined(0),
    normal(1000),
    plugin(1001),
    wxstore(1002),
    merchant(1003),
    wagame(1004),
    gift(1005);


    /* renamed from: d, reason: collision with root package name */
    public final int f231011d;

    z0(int i16) {
        this.f231011d = i16;
    }

    public static z0 a(int i16) {
        if (i16 == 0) {
            return undefined;
        }
        switch (i16) {
            case 1000:
                return normal;
            case 1001:
                return plugin;
            case 1002:
                return wxstore;
            case 1003:
                return merchant;
            case 1004:
                return wagame;
            case 1005:
                return gift;
            default:
                return null;
        }
    }
}
