package fr;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.d0;
import ph5.n0;
import wq4.b83;
import wq4.pp3;

/* loaded from: classes3.dex */
public final class h implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f232873a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f232874b;

    public h(i iVar, String str) {
        this.f232873a = iVar;
        this.f232874b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        i iVar = this.f232873a;
        c4 c4Var = iVar.f232875d;
        if (c4Var != null) {
            c4Var.dismiss();
        }
        if (fVar == null) {
            return null;
        }
        m2.j("MicroMsg.GetInfrequentContactUIC", "getInfrequentContact() called " + fVar.f66520a + ' ' + fVar.f66521b, null);
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            AppCompatActivity activity = iVar.getActivity();
            int i16 = c4.f198366n;
            b4 b4Var = new b4(activity);
            b4Var.f198353c = iVar.getString(R.string.ggb);
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
            return fVar;
        }
        b83 b83Var = (b83) fVar.f66523d;
        if (b83Var == null) {
            return fVar;
        }
        LinkedList infrequent_contact_list = b83Var.f395364d;
        o.f(infrequent_contact_list, "infrequent_contact_list");
        ArrayList arrayList = new ArrayList(d0.q(infrequent_contact_list, 10));
        Iterator it = infrequent_contact_list.iterator();
        while (it.hasNext()) {
            arrayList.add(((pp3) it.next()).f407550d);
        }
        ArrayList arrayList2 = new ArrayList();
        n0.M0(arrayList, arrayList2);
        m2.j("MicroMsg.GetInfrequentContactUIC", "getInfrequentContact()usernameList:" + arrayList2.size() + "  ", null);
        String string = iVar.getContext().getString(R.string.f48574o34);
        o.f(string, "getString(...)");
        Intent intent = new Intent();
        intent.putExtra("INTENT_KEY_TIPS_WORDING", string);
        intent.putExtra("INTENT_KEY_USERNAME_LIST", arrayList2);
        intent.putExtra("INTENT_KEY_REPORT_SESSION_ID", this.f232874b);
        intent.putExtra("INTENT_KEY_LAST_CGI_CONTEXT", b83Var.f395365e);
        oq4.l.j(iVar.getContext(), Scopes.PROFILE, ".ui.RecommendDeleteContactUI", intent, null);
        return fVar;
    }
}
