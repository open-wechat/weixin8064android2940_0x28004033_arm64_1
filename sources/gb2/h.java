package gb2;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tw4.g4;
import tw4.o4;
import wa2.k0;
import wa2.m0;

/* loaded from: classes3.dex */
public final class h implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f237097d;

    public h(m mVar) {
        this.f237097d = mVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        String str;
        g4Var.clear();
        m mVar = this.f237097d;
        m0 m0Var = mVar.f237102i;
        int iB = m0Var.Y().B();
        g4Var.g(10001, iB > 0 ? mVar.getContext().getResources().getString(R.string.eni, Integer.valueOf(iB)) : mVar.getContext().getResources().getString(R.string.f47483eg1), R.raw.icon_album);
        g4Var.g(10002, mVar.getContext().getResources().getString(R.string.mnb), R.raw.icon_choose_song_regular);
        k0 k0VarY = m0Var.Y();
        xd2.p bindLinkMicUser = mVar.getBindLinkMicUser();
        if (bindLinkMicUser == null || (str = bindLinkMicUser.f422719a) == null) {
            str = "";
        }
        if (k0VarY.h(str)) {
            g4Var.g(CodecError.CONFIG_SURFACE_NULL, mVar.getContext().getResources().getString(R.string.mjh), R.raw.icon_sound_effects_regular);
            int i16 = mVar.f237108r == 2 ? 3 : 4;
            g72.a aVar = (g72.a) m0Var.l(g72.a.class);
            if (aVar != null) {
                aVar.N3(1, i16);
            }
            g4Var.g(CodecError.CONFIG_SURFACE_NOT_VALID, mVar.getContext().getResources().getString(R.string.mo5), R.raw.icon_next_song_regular);
        }
        List list = g4Var.f367632d;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                m0Var.f0(((MenuItem) it.next()).getItemId());
            }
        }
    }
}
