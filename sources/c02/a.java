package c02;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.autogen.events.DeleteFavoriteEvent;
import com.tencent.mm.plugin.fav.o;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.x3;
import dl.y3;
import g02.k0;
import vz1.d2;
import vz1.g4;
import vz1.o1;

/* loaded from: classes9.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        d2 d2VarV;
        DeleteFavoriteEvent deleteFavoriteEvent = (DeleteFavoriteEvent) iEvent;
        x3 x3Var = deleteFavoriteEvent.f51431g;
        long j16 = x3Var.f214546a;
        int i16 = x3Var.f214547b;
        int i17 = x3Var.f214548c;
        String str = x3Var.f214549d;
        m2.j("MicroMsg.Fav.DelFavoriteItemListener", "do delete favitem, localId:%d sourceId:%s favId:%s delType:%s", Long.valueOf(j16), null, Integer.valueOf(i16), Integer.valueOf(i17));
        y3 y3Var = deleteFavoriteEvent.f51432h;
        if (j16 != 0) {
            d2VarV = ((o) ((g4) n0.c(g4.class))).Ta().v(j16);
            if (d2VarV == null) {
                d2VarV = new d2();
                d2VarV.field_localId = j16;
            }
            d2VarV.field_transferCtx = str;
            y3Var.f214624a = o1.m(d2VarV, true, null, i17);
        } else {
            if (!TextUtils.isEmpty(null)) {
                ((k0) ((o) ((g4) n0.c(g4.class))).Ra()).I3(null, str, null);
                throw null;
            }
            if (i16 != 0) {
                d2 d2VarZ7 = ((o) ((g4) n0.c(g4.class))).Ta().z7(i16);
                if (d2VarZ7 == null) {
                    d2VarZ7 = new d2();
                    d2VarZ7.field_id = i16;
                }
                d2VarV = d2VarZ7;
                d2VarV.field_transferCtx = str;
                y3Var.f214624a = o1.m(d2VarV, true, null, i17);
            } else {
                d2VarV = null;
            }
        }
        if (d2VarV != null) {
            return false;
        }
        m2.e("MicroMsg.Fav.DelFavoriteItemListener", "info is null, do nothing", null);
        return false;
    }
}
