package rf4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import gl.vb;
import java.util.Iterator;
import wq4.mt6;
import wq4.ru4;
import wq4.tt6;
import wq4.wt6;
import wq4.yt6;

/* loaded from: classes8.dex */
public class s1 extends vb {

    /* renamed from: y */
    public static final ht4.e0 f345123y = vb.initAutoDBInfo(s1.class);

    /* renamed from: q */
    public mt6 f345125q;

    /* renamed from: r */
    public wt6 f345126r;

    /* renamed from: p */
    public ru4 f345124p = new ru4();

    /* renamed from: s */
    public boolean f345127s = false;

    /* renamed from: t */
    public String f345128t = "";

    /* renamed from: u */
    public String f345129u = "";

    /* renamed from: v */
    public String f345130v = "";

    /* renamed from: w */
    public String f345131w = "";

    /* renamed from: x */
    public String f345132x = "";

    public s1() {
        this.f345125q = null;
        this.f345126r = null;
        this.f345125q = new mt6();
        if (this.f345126r == null) {
            this.f345126r = new wt6();
        }
    }

    @Override // gl.vb, ht4.f0
    public void convertFrom(Cursor cursor) {
        super.convertFrom(cursor);
        ru4 ru4Var = new ru4();
        this.f345124p = ru4Var;
        try {
            ru4 ru4Var2 = (ru4) ru4Var.parseFrom(this.field_wallet_grey_item_buf);
            this.f345124p = ru4Var2;
            this.f345125q = ru4Var2.f409296h;
            this.f345126r = ru4Var2.f409297i;
            this.f345127s = ru4Var2.f409299n;
            this.f345132x = "";
            Iterator it = ru4Var2.f409301p.iterator();
            while (it.hasNext()) {
                this.f345132x += ((String) it.next()) + "\n";
            }
            yt6 yt6Var = this.f345124p.f409294f;
            if (yt6Var != null) {
                this.f345128t = yy0.j1.b(yt6Var.f415530d);
                this.f345129u = yy0.j1.b(this.f345124p.f409294f.f415531e);
            }
            tt6 tt6Var = this.f345124p.f409295g;
            if (tt6Var != null) {
                this.f345130v = yy0.j1.b(tt6Var.f411049d);
                this.f345131w = yy0.j1.b(this.f345124p.f409295g.f411050e);
            }
        } catch (Exception unused) {
            m2.e("WalletRegionGreyItem", "parser PayIBGGetOverseaWalletRsp error", null);
        }
        if (this.f345125q == null) {
            this.f345125q = new mt6();
        }
        if (this.f345126r == null) {
            this.f345126r = new wt6();
        }
    }

    @Override // gl.vb, ht4.f0
    public ht4.e0 getDBInfo() {
        return f345123y;
    }
}
