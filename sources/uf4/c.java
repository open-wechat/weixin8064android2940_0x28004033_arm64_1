package uf4;

import com.tencent.mm.plugin.wallet_core.model.BankcardScene;
import gl.nb;
import ht4.f0;
import ht4.i0;
import ht4.l0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class c extends l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f372636f = {l0.getCreateSQLs(BankcardScene.f169563o3, "WalletBankcardScene")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f372637d;

    /* renamed from: e, reason: collision with root package name */
    public final List f372638e;

    public c(i0 i0Var) {
        super(i0Var, BankcardScene.f169563o3, "WalletBankcardScene", nb.f251323x1);
        this.f372638e = new LinkedList();
        this.f372637d = i0Var;
    }

    public boolean G0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            super.insert((BankcardScene) it.next());
        }
        Iterator it5 = this.f372638e.iterator();
        if (!it5.hasNext()) {
            return true;
        }
        s.e.a(it5.next());
        throw null;
    }

    @Override // ht4.l0
    public boolean delete(f0 f0Var, String[] strArr) {
        if (!super.delete((BankcardScene) f0Var, strArr)) {
            return false;
        }
        Iterator it = this.f372638e.iterator();
        if (!it.hasNext()) {
            return true;
        }
        s.e.a(it.next());
        throw null;
    }

    @Override // ht4.l0, ht4.g0
    public boolean update(f0 f0Var, String[] strArr) {
        if (!super.update((BankcardScene) f0Var, strArr)) {
            return false;
        }
        Iterator it = this.f372638e.iterator();
        if (!it.hasNext()) {
            return true;
        }
        s.e.a(it.next());
        throw null;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public boolean insert(BankcardScene bankcardScene) {
        if (!super.insert(bankcardScene)) {
            return false;
        }
        Iterator it = this.f372638e.iterator();
        if (!it.hasNext()) {
            return true;
        }
        s.e.a(it.next());
        throw null;
    }
}
