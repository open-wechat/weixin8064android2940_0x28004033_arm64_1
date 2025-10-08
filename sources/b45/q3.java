package b45;

import android.content.Intent;
import com.tencent.mm.storage.e8;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class q3 implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e8 f12272a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12273b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12274c;

    public q3(SelectConversationUI selectConversationUI, e8 e8Var, String str) {
        this.f12274c = selectConversationUI;
        this.f12272a = e8Var;
        this.f12273b = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        Intent intent = new Intent();
        intent.putExtra("map_view_type", 1);
        e8 e8Var = this.f12272a;
        intent.putExtra("kwebmap_slat", e8Var.f183341b);
        intent.putExtra("kwebmap_lng", e8Var.f183342c);
        intent.putExtra("Kwebmap_locaion", this.f12273b);
        intent.putExtra("kShowshare", false);
        oq4.l.j(this.f12274c.getContext(), oa.b.LOCATION, ".ui.RedirectUI", intent, null);
    }
}
