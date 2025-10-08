package od2;

import android.database.Cursor;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class c8 extends com.tencent.mm.ui.contact.z4 {

    /* renamed from: n */
    public final ArrayList f318055n;

    /* renamed from: o */
    public Cursor f318056o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(MMBaseSelectContactUI selectContactUI, List list, boolean z16, boolean z17) {
        super(selectContactUI, list, z16, z17);
        kotlin.jvm.internal.o.g(selectContactUI, "selectContactUI");
        this.f318055n = new ArrayList();
        s();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f318055n.size();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        Object obj = this.f318055n.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        String str = (String) obj;
        com.tencent.mm.storage.d3 d3VarL = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().L(str);
        if (d3VarL == null) {
            d3VarL = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().f0(str);
        }
        j6 j6Var = new j6(i16);
        j6Var.f(d3VarL);
        j6Var.f193914e = this.f194114f;
        return j6Var;
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRoomAdapter", "resetData", null);
        Cursor cursor = this.f318056o;
        if (cursor != null) {
            if (cursor != null) {
                cursor.close();
            }
            this.f318056o = null;
        }
        com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
        List list = this.f194328m;
        ht4.e0 e0Var = no.a.K1;
        Cursor cursorD = q3VarGa.D(5, list, null, this.f194327i, "");
        this.f318056o = cursorD;
        if (cursorD != null) {
            while (cursorD.moveToNext()) {
                String string = cursorD.getString(cursorD.getColumnIndex(gl.d4.COL_USERNAME));
                kotlin.jvm.internal.o.f(string, "getString(...)");
                ArrayList arrayList = this.f318055n;
                if (!arrayList.contains(string)) {
                    arrayList.add(string);
                }
            }
            cursorD.close();
        }
    }
}
