package pw2;

import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.n9;

/* loaded from: classes9.dex */
public final class k implements n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f331299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdapterView.AdapterContextMenuInfo f331300e;

    public k(boolean z16, AdapterView.AdapterContextMenuInfo adapterContextMenuInfo) {
        this.f331299d = z16;
        this.f331300e = adapterContextMenuInfo;
    }

    @Override // nt0.n9
    public boolean a() {
        return false;
    }

    @Override // nt0.n9
    public void c() {
        m2.j("GameLife.ConversationOnLongClickListener", "longclick delete msg finish [CONTEXT_MENU_LONG_CLICK_DELETE] ret=" + this.f331299d + " position=" + this.f331300e.position, null);
    }
}
