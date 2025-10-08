package oz2;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;

/* loaded from: classes7.dex */
public final class d0 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactEditLabel f323289d;

    public d0(ContactEditLabel contactEditLabel) {
        this.f323289d = contactEditLabel;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        ContactEditLabel contactEditLabel = this.f323289d;
        y yVar = contactEditLabel.B;
        if (yVar == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        com.tencent.mm.ui.contact.item.d item = yVar.getItem(i16);
        if (item == null || !(item instanceof com.tencent.mm.ui.contact.item.u)) {
            return true;
        }
        String str = ((com.tencent.mm.ui.contact.item.u) item).f193896y;
        y yVar2 = contactEditLabel.B;
        if (yVar2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        if (!yVar2.f194114f) {
            new o55.r(contactEditLabel.getContext()).g(view, i16, j16, new b0(i16), new c0(contactEditLabel, str), contactEditLabel.C, contactEditLabel.D);
        }
        return true;
    }
}
