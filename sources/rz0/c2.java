package rz0;

import com.tencent.mm.plugin.account.friend.model.RecoverFriendPresenter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.util.List;
import wq4.sm4;

/* loaded from: classes7.dex */
public class c2 extends de5.i {

    /* renamed from: d */
    public final /* synthetic */ String f350890d;

    /* renamed from: e */
    public final /* synthetic */ List f350891e;

    /* renamed from: f */
    public final /* synthetic */ RecoverFriendPresenter f350892f;

    public c2(RecoverFriendPresenter recoverFriendPresenter, String str, List list) {
        this.f350892f = recoverFriendPresenter;
        this.f350890d = str;
        this.f350891e = list;
    }

    @Override // de5.e
    public void a(Object obj) {
        m2.j("MicroMsg.RecoverFriendPresenter", "after running insert task", null);
        RecoverFriendPresenter recoverFriendPresenter = this.f350892f;
        if (recoverFriendPresenter.f68883o.decrementAndGet() != 0 || recoverFriendPresenter.f68882n) {
            return;
        }
        m2.j("MicroMsg.RecoverFriendPresenter", "all insert tasks are finished!", null);
        x3.h(new b2(this));
    }

    @Override // de5.e
    public void b(Object obj) {
        m2.j("MicroMsg.RecoverFriendPresenter", "before running insert task", null);
    }

    @Override // de5.i
    public void c() throws UnsupportedEncodingException {
        boolean zReplace;
        char cCharAt;
        List<sm4> list = this.f350891e;
        int i16 = 0;
        for (sm4 sm4Var : list) {
            if (x8.K0(sm4Var.f410024h)) {
                zReplace = false;
            } else {
                String str = sm4Var.f410024h;
                String str2 = this.f350890d;
                w0 w0VarA = y1.a(str2, str);
                if (w0VarA == null) {
                    w0VarA = new w0();
                }
                w0VarA.field_encryptUsername = sm4Var.f410024h;
                String str3 = sm4Var.f410023g;
                w0VarA.field_nickname = str3;
                String strA = yy0.k.a(str3);
                if (strA == null) {
                    strA = "";
                }
                String upperCase = strA.toUpperCase();
                w0VarA.field_pinyinName = upperCase;
                if (x8.K0(upperCase) || (cCharAt = upperCase.charAt(0)) < 'A' || cCharAt > 'Z') {
                    cCharAt = '[';
                }
                w0VarA.field_showHead = cCharAt;
                w0VarA.field_ticket = sm4Var.f410021e;
                w0VarA.field_username = sm4Var.f410020d;
                w0VarA.field_oldUsername = str2;
                w0VarA.field_seq = sm4Var.f410022f;
                if (w0VarA.systemRowid == -1) {
                    zReplace = ((t1) ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).aa()).insert(w0VarA);
                    m2.j("MicroMsg.RecoverFriendLogic", "insert local old friend (%s,%s), success %s", sm4Var.f410024h, sm4Var.f410023g, Boolean.valueOf(zReplace));
                } else {
                    zReplace = ((t1) ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).aa()).replace(w0VarA);
                    m2.j("MicroMsg.RecoverFriendLogic", "replace local old friend (%s,%s), success %s", sm4Var.f410024h, sm4Var.f410023g, Boolean.valueOf(zReplace));
                }
            }
            if (zReplace) {
                i16++;
            }
        }
        m2.j("MicroMsg.RecoverFriendLogic", "insert local old %d, success %d", Integer.valueOf(list.size()), Integer.valueOf(i16));
        m2.j("MicroMsg.RecoverFriendPresenter", "insert old account friend %d, success %d", Integer.valueOf(list.size()), Integer.valueOf(i16));
    }
}
