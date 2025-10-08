package fh4;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WearActionEvent;
import com.tencent.mm.sdk.platformtools.a3;
import dl.h20;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;
import wq4.jw6;
import wq4.sw6;

/* loaded from: classes10.dex */
public class m extends b {
    @Override // fh4.b
    public List a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(11032);
        arrayList.add(11034);
        return arrayList;
    }

    @Override // fh4.b
    public byte[] b(int i16, byte[] bArr) {
        if (i16 == 11032) {
            jw6 jw6Var = new jw6();
            if (((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("WearPayBlock", 0) != 0) {
                jw6Var.f402732d = 16777215;
                jw6Var.f402733e = a3.f181960a.getString(R.string.l54);
            } else {
                dh4.a.b(13, 0);
                dh4.a.a(15);
                WearActionEvent wearActionEvent = new WearActionEvent();
                wearActionEvent.f52321g.f212897a = 3;
                wearActionEvent.e();
                h20 h20Var = wearActionEvent.f52322h;
                int i17 = h20Var.f212986e;
                if (i17 == 1) {
                    jw6Var.f402732d = 0;
                    jw6Var.f402733e = "";
                    jw6Var.f402734f = new com.tencent.mm.protobuf.g(h20Var.f212987f);
                    jw6Var.f402735g = new com.tencent.mm.protobuf.g(h20Var.f212988g);
                    jw6Var.f402736h = h20Var.f212989h;
                    jw6Var.f402737i = h20Var.f212990i;
                } else if (i17 == 2) {
                    jw6Var.f402732d = 196611;
                    jw6Var.f402733e = a3.f181960a.getString(R.string.l52);
                } else if (i17 == 3) {
                    jw6Var.f402732d = 196609;
                    jw6Var.f402733e = a3.f181960a.getString(R.string.l51);
                } else if (i17 == 4) {
                    jw6Var.f402732d = 196610;
                    jw6Var.f402733e = a3.f181960a.getString(R.string.l55);
                } else if (i17 == 5) {
                    jw6Var.f402732d = 196612;
                    jw6Var.f402733e = a3.f181960a.getString(R.string.l53);
                }
            }
            try {
                return jw6Var.toByteArray();
            } catch (IOException unused) {
            }
        } else if (i16 == 11034) {
            sw6 sw6Var = new sw6();
            try {
                sw6Var.parseFrom(bArr);
            } catch (IOException unused2) {
            }
            oq4.l.h(a3.f181960a, sw6Var.f410254d, sw6Var.f410255e);
        }
        return new byte[0];
    }

    @Override // fh4.b
    public boolean d(int i16) {
        return i16 == 11032;
    }

    @Override // fh4.b
    public boolean e(int i16) {
        return i16 == 11032;
    }
}
