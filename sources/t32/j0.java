package t32;

import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.o5;
import nt0.n9;

/* loaded from: classes9.dex */
public final class j0 implements n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f360447d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdapterView.AdapterContextMenuInfo f360448e;

    public j0(boolean z16, AdapterView.AdapterContextMenuInfo adapterContextMenuInfo) {
        this.f360447d = z16;
        this.f360448e = adapterContextMenuInfo;
    }

    @Override // nt0.n9
    public boolean a() {
        return false;
    }

    @Override // nt0.n9
    public void c() {
        m2.j("Finder.ConversationOnLongClickListener", "longclick delete msg finish", null);
        m2.j("Finder.ConversationOnLongClickListener", "[CONTEXT_MENU_LONG_CLICK_DELETE] ret" + this.f360447d + " position=" + this.f360448e.position, null);
        fk2.p pVar = fk2.p.f230534a;
        o5 o5Var = fk2.p.f230535b;
        o5Var.f230533g = o5Var.f230533g + 1;
    }
}
