package i05;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.contact.privacy.ContactMgrUIBase;

/* loaded from: classes7.dex */
public class r implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactMgrUIBase f266052d;

    public r(ContactMgrUIBase contactMgrUIBase) {
        this.f266052d = contactMgrUIBase;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        ContactMgrUIBase contactMgrUIBase = this.f266052d;
        com.tencent.mm.ui.contact.item.d item = contactMgrUIBase.f194162h.getItem(i16);
        if (item != null && (item instanceof com.tencent.mm.ui.contact.item.u)) {
            String str = ((com.tencent.mm.ui.contact.item.u) item).f193896y;
            if (!contactMgrUIBase.f194162h.f194114f) {
                new o55.r(contactMgrUIBase.getContext()).g(view, i16, j16, new p(this, i16), new q(this, str), contactMgrUIBase.f194176y, contactMgrUIBase.f194177z);
            }
            this.f266052d.P6(adapterView, view, i16, j16);
        }
        return true;
    }
}
