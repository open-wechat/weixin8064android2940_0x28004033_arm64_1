package gc4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.f0;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f f237259d = new f();

    public f() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        m2.j("MicroMsg.TimelineEditorReport21874", "sessionId:".concat(strYa), null);
        return strYa;
    }
}
