package uj5;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes14.dex */
public abstract class d implements j0 {
    static {
        int i16 = l.f373488b;
    }

    public final h0 b(h0 h0Var) throws z {
        if (h0Var == null || h0Var.isInitialized()) {
            return h0Var;
        }
        z zVar = new z((h0Var instanceof c ? new x0((c) h0Var) : new x0(h0Var)).getMessage());
        zVar.f373541d = h0Var;
        throw zVar;
    }

    public Object c(InputStream inputStream, l lVar) throws IOException {
        h0 h0Var;
        try {
            int i16 = inputStream.read();
            if (i16 == -1) {
                h0Var = null;
            } else {
                if ((i16 & 128) != 0) {
                    i16 &= 127;
                    int i17 = 7;
                    while (true) {
                        if (i17 >= 32) {
                            while (i17 < 64) {
                                int i18 = inputStream.read();
                                if (i18 == -1) {
                                    throw z.b();
                                }
                                if ((i18 & 128) != 0) {
                                    i17 += 7;
                                }
                            }
                            throw new z("CodedInputStream encountered a malformed varint.");
                        }
                        int i19 = inputStream.read();
                        if (i19 == -1) {
                            throw z.b();
                        }
                        i16 |= (i19 & 127) << i17;
                        if ((i19 & 128) == 0) {
                            break;
                        }
                        i17 += 7;
                    }
                }
                h hVar = new h(new a(inputStream, i16));
                h0 h0Var2 = (h0) a(hVar, lVar);
                try {
                    hVar.a(0);
                    h0Var = h0Var2;
                } catch (z e16) {
                    e16.f373541d = h0Var2;
                    throw e16;
                }
            }
            b(h0Var);
            return h0Var;
        } catch (IOException e17) {
            throw new z(e17.getMessage());
        }
    }
}
