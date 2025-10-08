package fm1;

import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.List;
import nt0.b2;
import wq4.vr;

/* loaded from: classes13.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f231698a;

    /* renamed from: b, reason: collision with root package name */
    public cm1.j f231699b;

    /* renamed from: c, reason: collision with root package name */
    public int f231700c = 3;

    /* renamed from: d, reason: collision with root package name */
    public final List f231701d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public gm1.b f231702e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f231703f;

    public k(MMActivity mMActivity) {
        this.f231698a = mMActivity;
    }

    public final void a() {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i16 = this.f231699b.x0().f397587x;
        List list = this.f231701d;
        if (i16 >= 1 && this.f231703f == null) {
            gm1.b bVar = new gm1.b();
            bVar.f254380t = 1;
            if (TextUtils.isEmpty(this.f231699b.x0().Y)) {
                bVar.f410998d = c(R.string.ari);
            } else {
                bVar.f410998d = this.f231699b.x0().Y;
            }
            bVar.f410999e = "";
            bVar.f411000f = "";
            bVar.f411001g = "card://jump_shop_list";
            ((ArrayList) list).add(bVar);
            return;
        }
        if (this.f231699b.x0().f397587x < 1 || (arrayList = this.f231703f) == null || arrayList.size() < 1) {
            return;
        }
        gm1.b bVar2 = new gm1.b();
        bVar2.f254380t = 1;
        vr vrVar = (vr) this.f231703f.get(0);
        if (!TextUtils.isEmpty(this.f231699b.x0().Y)) {
            bVar2.f410998d = this.f231699b.x0().Y;
        } else if (this.f231699b.o() || vrVar.f412752n >= 5000.0f) {
            bVar2.f410998d = c(R.string.ari);
        } else {
            if (this.f231699b.x0().f397587x == 1 || this.f231703f.size() == 1) {
                m2.j("MicroMsg.CardDetailDataMgr", "shop_count is 1 or mShopList size is 1", null);
                return;
            }
            bVar2.f410998d = c(R.string.aro);
        }
        if (!this.f231699b.o() || vrVar.f412752n >= 2000.0f) {
            bVar2.f410999e = "";
        } else {
            int i17 = this.f231699b.x0().f397587x;
            MMActivity mMActivity = this.f231698a;
            if (i17 > 1 || ((arrayList2 = this.f231703f) != null && arrayList2.size() > 1)) {
                bVar2.f410999e = mMActivity.getString(R.string.au5, um1.a0.D(mMActivity, vrVar.f412752n));
            } else {
                bVar2.f410999e = um1.a0.D(mMActivity, vrVar.f412752n);
            }
        }
        bVar2.f411000f = "";
        bVar2.f411001g = "card://jump_shop_list";
        ((ArrayList) list).add(bVar2);
    }

    public gm1.b b() {
        int i16;
        gm1.b bVar = new gm1.b();
        bVar.f254380t = 1;
        boolean z16 = um1.a0.u(this.f231700c) || um1.a0.w(this.f231700c) || (i16 = this.f231700c) == 23 ? !(!this.f231699b.a0() || this.f231699b.x0().P == null || TextUtils.isEmpty(this.f231699b.x0().P.f398527d) || TextUtils.isEmpty(this.f231699b.x0().f397564g)) : !(i16 != 6 || !this.f231699b.w() || this.f231699b.x0().P == null || TextUtils.isEmpty(this.f231699b.x0().P.f398527d) || TextUtils.isEmpty(this.f231699b.x0().f397564g));
        bVar.f254382v = z16;
        if (!z16 && !TextUtils.isEmpty(this.f231699b.x0().H)) {
            bVar.f410998d = this.f231699b.x0().H;
        } else if (b2.H(this.f231699b.x0().f397564g)) {
            bVar.f410998d = c(R.string.au8);
            bVar.f254382v = false;
        } else {
            bVar.f410998d = c(R.string.au7);
            if (this.f231699b.x0().P == null || this.f231699b.x0().P.f398528e != 1) {
                bVar.f254383w = false;
            } else {
                bVar.f254383w = true;
            }
        }
        if (!TextUtils.isEmpty(this.f231699b.x0().f397560J)) {
            bVar.f410999e = this.f231699b.x0().f397560J;
        }
        bVar.f411000f = "";
        bVar.f411001g = "card://jump_service";
        this.f231702e = bVar;
        return bVar;
    }

    public final String c(int i16) {
        return this.f231698a.getString(i16);
    }

    public String d() {
        StringBuilder sb6 = new StringBuilder();
        if (!TextUtils.isEmpty(this.f231699b.x0().f397589y)) {
            sb6.append(this.f231699b.x0().f397589y);
        } else if (this.f231699b.o()) {
            sb6.append(c(R.string.f46781au3));
        } else if (this.f231699b.d()) {
            sb6.append(c(R.string.f46771as3));
        } else if (this.f231699b.W()) {
            sb6.append(c(R.string.arm));
        } else if (this.f231699b.O()) {
            sb6.append(c(R.string.asa));
        } else if (this.f231699b.v0()) {
            sb6.append(c(R.string.atc));
        }
        return sb6.toString();
    }
}
