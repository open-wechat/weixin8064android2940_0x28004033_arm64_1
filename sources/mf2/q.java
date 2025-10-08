package mf2;

import com.tencent.mm.R;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class q implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public static final q f304820d = new q();

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            g4Var.a(10002, R.string.ezy);
            g4Var.a(CodecError.CONFIG_SURFACE_NOT_VALID, R.string.eyw);
        }
    }
}
