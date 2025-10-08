package va2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import kotlinx.coroutines.x0;
import org.json.JSONException;
import ph5.n0;
import wq4.th1;
import yc2.f4;

/* loaded from: classes3.dex */
public final class b implements da2.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f380544a;

    public b(p pVar) {
        this.f380544a = pVar;
    }

    @Override // da2.c
    public void a(int i16, th1 contact) throws JSONException {
        String username;
        kotlin.jvm.internal.o.g(contact, "contact");
        p pVar = this.f380544a;
        ga2.i iVar = (ga2.i) n0.Y(pVar.f380602h, i16);
        if (iVar != null) {
            iVar.f236970d = ga2.h.f236967e;
        }
        pVar.f380603i.notifyItemChanged(i16);
        qa2.s sVar = qa2.s.f334078a;
        f4 f4Var = f4.f433867h;
        FinderContact finderContact = (FinderContact) contact.getCustom(0);
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        qa2.s.g(sVar, f4Var, username, 0, 0, 12, null);
        x0 x0VarA = pVar.f380597c.a();
        if (x0VarA != null) {
            kotlinx.coroutines.l.d(x0VarA, null, null, new e(pVar, contact, i16, null), 3, null);
        }
    }
}
