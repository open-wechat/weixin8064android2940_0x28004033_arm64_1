package ep1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.aa.ui.m5;
import com.tencent.mm.plugin.aa.ui.n5;

/* loaded from: classes7.dex */
public final class e implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f222730a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hx2.a f222731b;

    public e(f fVar, hx2.a aVar) {
        this.f222730a = fVar;
        this.f222731b = aVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public final void onClick(View view) {
        a aVar = this.f222730a.f222737f;
        if (aVar != null) {
            Intent intent = new Intent();
            intent.putExtra("key_group_solitatire_create", false);
            hx2.a aVar2 = this.f222731b;
            intent.putExtra("key_group_solitatire_key", aVar2.field_key);
            intent.putExtra("key_group_solitatire_chatroom_username", aVar2.field_username);
            intent.putExtra("KEY_GROUP_SOLITATIRE_READ_ONLY", true);
            t20.k kVar = (t20.k) bv4.n0.c(t20.k.class);
            n5 n5Var = ((m5) aVar).f68531a;
            String str = n5Var.f68539d.f68325n;
            ((t20.i) kVar).getClass();
            ((cx2.e) bv4.n0.c(cx2.e.class)).aa().k(str, aVar2);
            oq4.l.j(n5Var.f68539d.getContext(), "groupsolitaire", ".ui.GroupSolitatireEditUI", intent, null);
        }
    }
}
