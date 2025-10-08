package f45;

import android.content.Intent;
import android.view.View;
import b32.a1;
import bv4.n0;
import dz0.w6;
import java.util.ArrayList;
import pp2.f5;

/* loaded from: classes7.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ux4.i f225899d;

    /* renamed from: e */
    public final /* synthetic */ k f225900e;

    public j(ux4.i iVar, k kVar) {
        this.f225899d = iVar;
        this.f225900e = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/transmit/uic/preview/ForwardMsgPreviewFinderFeedUIC$createChattingViewModel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qn4.c cVarK = this.f225899d.k();
        pp2.i iVar = (pp2.i) rn0.q.u(cVarK != null ? cVarK.toXml() : null).x(pp2.i.class);
        Intent intent = new Intent();
        if ((iVar.f329481b.getInteger(25) & 4) > 0) {
            intent.putExtra("member_username", iVar.f329481b.getString(1));
        }
        intent.putExtra("feed_object_id", ah0.v.Y(iVar.f329481b.getString(0)));
        intent.putExtra("feed_object_nonceId", iVar.f329481b.getString(8));
        intent.putExtra("business_type", 0);
        intent.putExtra("key_from_user_name", iVar.f329481b.getString(1));
        intent.putExtra("finder_user_name", iVar.f329481b.getString(1));
        intent.putExtra("tab_type", 6);
        intent.putExtra("key_source_comment_scene", iVar.f329481b.getInteger(29));
        intent.putExtra("feed_local_id", iVar.f329481b.getLong(9));
        intent.putExtra("key_need_related_list", false);
        if (iVar.f329481b.getByteString(26) != null) {
            com.tencent.mm.protobuf.g byteString = iVar.f329481b.getByteString(26);
            kotlin.jvm.internal.o.d(byteString);
            intent.putExtra("key_share_byp_data", byteString.f181696a);
        }
        boolean zQe = ((w6) ((f5) n0.c(f5.class))).Qe();
        k kVar = this.f225900e;
        a1 a1Var = a1.f11528a;
        if (zQe) {
            ((f5) n0.c(f5.class)).getClass();
            a1Var.q(kVar.getContext(), intent);
        } else {
            a32.e eVar = (a32.e) n0.c(a32.e.class);
            kotlin.jvm.internal.o.d(view);
            ((z22.u) eVar).Na(intent, view, 280L);
            ((f5) n0.c(f5.class)).getClass();
            a1Var.w(kVar.getContext(), intent, false);
        }
        ie0.a.h(this, "com/tencent/mm/ui/transmit/uic/preview/ForwardMsgPreviewFinderFeedUIC$createChattingViewModel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
