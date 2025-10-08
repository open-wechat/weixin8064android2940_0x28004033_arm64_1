package iv0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.rh4;

/* loaded from: classes9.dex */
public class t {

    /* renamed from: a */
    public String f272627a;

    /* renamed from: b */
    public rh4 f272628b;

    /* renamed from: c */
    public String f272629c;

    public static t a(String str, rh4 rh4Var) {
        t tVar = new t();
        tVar.f272627a = str;
        if (rh4Var != null) {
            try {
                rh4 rh4Var2 = new rh4();
                rh4Var2.parseFrom(rh4Var.toByteArray());
                tVar.f272628b = rh4Var2;
                tVar.f272629c = rh4Var2.getString(13);
                if (x8.K0(rh4Var2.getString(13))) {
                    tVar.f272629c = rh4Var2.getString(16);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.MusicWrapperExtend", e16, "alvinluo createMusicWrapperExtend exception", new Object[0]);
            }
        }
        return tVar;
    }
}
