package v44;

import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.n9;

/* loaded from: classes9.dex */
public final class k implements n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f378314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdapterView.AdapterContextMenuInfo f378315e;

    public k(boolean z16, AdapterView.AdapterContextMenuInfo adapterContextMenuInfo) {
        this.f378314d = z16;
        this.f378315e = adapterContextMenuInfo;
    }

    @Override // nt0.n9
    public boolean a() {
        return false;
    }

    @Override // nt0.n9
    public void c() {
        m2.j("MicroMsg.TextStatus.TextStatusConversationLongClickListener", "longclick delete msg finish", null);
        m2.j("MicroMsg.TextStatus.TextStatusConversationLongClickListener", "[CONTEXT_MENU_LONG_CLICK_DELETE] ret" + this.f378314d + " position=" + this.f378315e.position, null);
    }
}
