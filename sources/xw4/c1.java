package xw4;

import android.database.Cursor;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.contact.z4;
import java.util.List;

/* loaded from: classes7.dex */
public class c1 extends z4 implements ht4.x0 {

    /* renamed from: n */
    public Cursor f428021n;

    /* renamed from: o */
    public final String f428022o;

    public c1(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, String str) {
        super(mMBaseSelectContactUI, list, z16, false);
        m2.j("MicroMsg.RecentConversationAdapter", "create!", null);
        this.f428022o = str;
        s();
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        s();
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f428021n.getCount() + 1;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        k4 k4Var = this.f194112d;
        if (i16 == 0) {
            com.tencent.mm.ui.contact.item.n0 n0Var = new com.tencent.mm.ui.contact.item.n0(i16);
            n0Var.f193980x = k4Var.getActivity().getResources().getString(R.string.ig5);
            return n0Var;
        }
        if (i16 <= 0 || !this.f428021n.moveToPosition((i16 + 0) - 1)) {
            m2.e("MicroMsg.RecentConversationAdapter", "create Data Item Error position=%d", Integer.valueOf(i16));
            return null;
        }
        i iVar = new i(i16);
        cu0.b bVar = new cu0.b();
        bVar.convertFrom(this.f428021n);
        if (iVar.C != -1) {
            return iVar;
        }
        iVar.C = bVar.field_bizChatId;
        cu0.h hVarG0 = x2.ya().G0(bVar.field_bizChatId);
        if (hVarG0.G0()) {
            iVar.f193895x = hVarG0.field_chatName;
            iVar.B = hVarG0.field_headImageUrl;
            iVar.f193896y = hVarG0.field_brandUserName;
        } else {
            cu0.a0 a0VarX0 = x2.Ba().x0(hVarG0.field_bizChatServId);
            if (a0VarX0 != null) {
                iVar.f193895x = a0VarX0.field_userName;
                iVar.B = a0VarX0.field_headImageUrl;
                iVar.f193896y = a0VarX0.field_brandUserName;
            }
        }
        if (x8.J0(iVar.f193895x)) {
            iVar.f193895x = k4Var.getActivity().getResources().getString(R.string.i4y);
        }
        if (!x8.K0(iVar.f193896y)) {
            return iVar;
        }
        iVar.f193896y = bVar.field_brandUserName;
        return iVar;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        m2.j("MicroMsg.RecentConversationAdapter", "finish!", null);
        Cursor cursor = this.f428021n;
        if (cursor != null) {
            cursor.close();
            this.f428021n = null;
        }
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        m2.j("MicroMsg.RecentConversationAdapter", "resetData", null);
        Cursor cursor = this.f428021n;
        if (cursor != null) {
            cursor.close();
            this.f428021n = null;
        }
        this.f428021n = x2.Fa().S0(this.f428022o);
    }
}
