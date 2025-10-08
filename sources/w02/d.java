package w02;

import android.widget.CompoundButton;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.TreeMap;
import vz1.d2;
import vz1.g4;

/* loaded from: classes7.dex */
public class d implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f388139a;

    public d(c cVar) {
        this.f388139a = cVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        if (compoundButton.getTag() == null) {
            return;
        }
        d2 d2Var = (d2) compoundButton.getTag();
        c cVar = this.f388139a;
        if (z16) {
            d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(d2Var.field_localId);
            if (d2Var.f387299u1) {
                d2Var.f387300v1 = d2VarV;
                ((TreeMap) cVar.f388129d.f388159d).put(d2Var.f387301w1, d2Var);
            } else {
                ((TreeMap) cVar.f388129d.f388159d).put(x8.f1(Long.valueOf(d2Var.field_localId)), d2VarV);
            }
        } else if (d2Var.f387299u1) {
            ((TreeMap) cVar.f388129d.f388159d).remove(d2Var.f387301w1);
        } else {
            ((TreeMap) cVar.f388129d.f388159d).remove(x8.f1(Long.valueOf(d2Var.field_localId)));
        }
        h hVar = cVar.f388129d.f388160e;
        if (hVar != null) {
            hVar.H4(d2Var.field_localId, z16);
        }
    }
}
