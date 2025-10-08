package qz0;

import com.tencent.mm.plugin.account.bind.ui.GoogleFriendUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class s3 implements tw4.d1 {

    /* renamed from: a */
    public final /* synthetic */ ArrayList f341128a;

    /* renamed from: b */
    public final /* synthetic */ rz0.r0 f341129b;

    /* renamed from: c */
    public final /* synthetic */ GoogleFriendUI f341130c;

    public s3(GoogleFriendUI googleFriendUI, ArrayList arrayList, rz0.r0 r0Var) {
        this.f341130c = googleFriendUI;
        this.f341128a = arrayList;
        this.f341129b = r0Var;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        if (i17 != -1) {
            rz0.r0 r0Var = (rz0.r0) this.f341128a.get(i17);
            int i18 = GoogleFriendUI.f68835v;
            this.f341130c.L6(r0Var, this.f341129b);
        }
    }
}
