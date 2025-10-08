package fh4;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.contact.h5;
import gl.d4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import nt0.b2;
import nt0.n8;
import p53.u0;
import wq4.jv6;
import wq4.mw6;
import wq4.nw6;
import wq4.pv6;
import wq4.qv6;

/* loaded from: classes7.dex */
public class d extends b {
    @Override // fh4.b
    public List a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(11008);
        arrayList.add(11009);
        return arrayList;
    }

    @Override // fh4.b
    public byte[] b(int i16, byte[] bArr) {
        LinkedList linkedList;
        LinkedList linkedList2;
        if (i16 != 11008) {
            if (i16 == 11009) {
                dh4.a.a(7);
                pv6 pv6Var = new pv6();
                try {
                    pv6Var.parseFrom(bArr);
                    qv6 qv6Var = new qv6();
                    Cursor cursorE = ((o3) n8.b().r()).E(null, false);
                    int i17 = pv6Var.f407713d;
                    while (true) {
                        linkedList = qv6Var.f408557d;
                        if (cursorE == null || !cursorE.moveToNext()) {
                            break;
                        }
                        if (i17 > 0) {
                            i17--;
                        } else {
                            d3 d3VarN = ((o3) n8.b().r()).n(cursorE.getString(0), true);
                            jv6 jv6Var = new jv6();
                            jv6Var.f402710e = ((o53.a) ((u0) n0.c(u0.class))).aa(d3VarN);
                            jv6Var.f402709d = d3VarN.h1();
                            linkedList.add(jv6Var);
                            if (linkedList.size() >= 5) {
                                qv6Var.f408559f = cursorE.moveToNext();
                                break;
                            }
                        }
                    }
                    if (cursorE != null) {
                        cursorE.close();
                    }
                    qv6Var.f408558e = pv6Var.f407713d + linkedList.size();
                    try {
                        return qv6Var.toByteArray();
                    } catch (IOException e16) {
                        m2.n("MicroMsg.Wear.HttpContactServer", e16, "", new Object[0]);
                        return null;
                    }
                } catch (IOException e17) {
                    m2.n("MicroMsg.Wear.HttpContactServer", e17, "", new Object[0]);
                }
            }
            return null;
        }
        dh4.a.a(6);
        mw6 mw6Var = new mw6();
        try {
            mw6Var.parseFrom(bArr);
            LinkedList linkedList3 = new LinkedList();
            linkedList3.addAll(h5.b());
            linkedList3.addAll(b2.g());
            Cursor cursorR = ((q3) n8.b().s()).r(linkedList3, mw6Var.f405230d, 50);
            int i18 = mw6Var.f405230d != 0 ? 20 : 5;
            nw6 nw6Var = new nw6();
            nw6Var.f406101e = mw6Var.f405230d;
            while (true) {
                linkedList2 = nw6Var.f406100d;
                if (cursorR == null || !cursorR.moveToNext()) {
                    break;
                }
                d3 d3VarN2 = ((o3) n8.b().r()).n(cursorR.getString(cursorR.getColumnIndex(d4.COL_USERNAME)), true);
                nw6Var.f406101e++;
                if (!d3VarN2.o2() && !d3VarN2.r2()) {
                    jv6 jv6Var2 = new jv6();
                    jv6Var2.f402710e = ((o53.a) ((u0) n0.c(u0.class))).aa(d3VarN2);
                    jv6Var2.f402709d = d3VarN2.h1();
                    linkedList2.add(jv6Var2);
                    if (linkedList2.size() >= i18) {
                        nw6Var.f406102f = cursorR.moveToNext();
                        break;
                    }
                }
            }
            linkedList2.size();
            if (cursorR != null) {
                cursorR.close();
            }
            try {
                return nw6Var.toByteArray();
            } catch (IOException unused) {
                return null;
            }
        } catch (IOException e18) {
            m2.n("MicroMsg.Wear.HttpContactServer", e18, "", new Object[0]);
            return null;
        }
    }

    @Override // fh4.b
    public boolean c(int i16) {
        return i16 == 11008 || i16 == 11009;
    }

    @Override // fh4.b
    public boolean d(int i16) {
        return i16 == 11008 || i16 == 11009;
    }
}
