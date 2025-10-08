package od2;

import android.database.Cursor;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class g6 extends com.tencent.mm.ui.contact.z4 {

    /* renamed from: n */
    public Cursor f318204n;

    /* renamed from: o */
    public final List f318205o;

    public g6(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, boolean z17) {
        super(mMBaseSelectContactUI, list, z16, true);
        this.f318205o = new ArrayList();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveMultiChatRoomAdapter", "create!", null);
        s();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f318205o).size();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        String str = (String) ((ArrayList) this.f318205o).get(i16);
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveMultiChatRoomAdapter", "resetData", null);
        com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
        List list = this.f194328m;
        ht4.e0 e0Var = no.a.K1;
        this.f318204n = q3VarGa.D(1, list, null, this.f194327i, "");
        h();
        Cursor cursor = this.f318204n;
        if (cursor != null) {
            while (cursor.moveToNext()) {
                String string = cursor.getString(cursor.getColumnIndex(gl.d4.COL_USERNAME));
                List list2 = this.f318205o;
                if (!list2.contains(string)) {
                    kotlin.jvm.internal.o.d(string);
                    String[] HELPER = nt0.b2.f314110p;
                    kotlin.jvm.internal.o.f(HELPER, "HELPER");
                    int length = HELPER.length;
                    boolean z16 = false;
                    int i16 = 0;
                    while (true) {
                        if (i16 < length) {
                            if (kotlin.jvm.internal.o.b(string, HELPER[i16])) {
                                break;
                            } else {
                                i16++;
                            }
                        } else if (!com.tencent.mm.storage.d3.h4(string) && !com.tencent.mm.storage.d3.g4(string) && !com.tencent.mm.storage.d3.d4(string)) {
                            z16 = !nt0.b2.E(string);
                        }
                    }
                    if (z16) {
                        list2.add(string);
                    }
                }
            }
        }
    }
}
