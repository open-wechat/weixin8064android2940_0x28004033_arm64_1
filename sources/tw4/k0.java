package tw4;

import java.util.List;

/* loaded from: classes6.dex */
public class k0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f367702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f367703e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f367704f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f367705g;

    public k0(String str, List list, List list2, String str2) {
        this.f367702d = str;
        this.f367703e = list;
        this.f367704f = list2;
        this.f367705g = str2;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        String str = this.f367702d;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            g4Var.setHeaderTitle(str);
        }
        int i16 = 0;
        while (true) {
            List list = this.f367703e;
            if (i16 >= list.size()) {
                break;
            }
            g4Var.f(((Integer) this.f367704f.get(i16)).intValue(), (CharSequence) list.get(i16));
            i16++;
        }
        String str2 = this.f367705g;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return;
        }
        g4Var.f(-1, str2);
    }
}
