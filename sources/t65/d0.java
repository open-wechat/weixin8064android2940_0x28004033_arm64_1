package t65;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class d0 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ boolean f361827d;

    /* renamed from: e */
    public final /* synthetic */ f0 f361828e;

    /* renamed from: f */
    public final /* synthetic */ long f361829f;

    /* renamed from: g */
    public final /* synthetic */ String f361830g;

    public d0(boolean z16, f0 f0Var, long j16, String str) {
        this.f361827d = z16;
        this.f361828e = f0Var;
        this.f361829f = j16;
        this.f361830g = str;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        boolean z16 = this.f361827d;
        f0 f0Var = this.f361828e;
        if (z16) {
            g4Var.h(1, f0Var.getString(R.string.i89), R.raw.icons_outlined_download, f0Var.getColor(R.color.FG_0));
        }
        g4Var.h(6, f0Var.getString(R.string.fz7), R.raw.icons_outlined_pencil, f0Var.getColor(R.color.FG_0));
        boolean z17 = false;
        if (yo.p.f438033b != null) {
            StringBuilder sb6 = new StringBuilder("getGoToChatToShow: ");
            long j16 = this.f361829f;
            sb6.append(j16);
            m2.j("MicroMsg.ImageQueryComposeOp", sb6.toString(), null);
            i8 i8VarN = sn0.g0.U0.n(this.f361830g, j16);
            if (i8VarN == null) {
                m2.e("MicroMsg.ImageQueryComposeOp", "getGoToChatToShow msgInfo is null", null);
            } else {
                boolean z18 = i8VarN.y0() == -1 && !d3.F3(i8VarN.V0());
                m2.j("MicroMsg.ImageQueryComposeOp", "getGoToChatToShow: " + z18, null);
                z17 = z18;
            }
        }
        if (z17) {
            g4Var.h(5, f0Var.getString(R.string.fz5), R.raw.icons_outlined_chats, f0Var.getColor(R.color.FG_0));
        }
        g4Var.h(7, f0Var.getString(R.string.fz8), R.raw.icons_outlined_translate, f0Var.getColor(R.color.FG_0));
        g4Var.h(10, f0Var.getString(R.string.fz6), R.raw.icons_outlined_ocr, f0Var.getColor(R.color.FG_0));
    }
}
