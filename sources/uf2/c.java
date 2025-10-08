package uf2;

import c8.h0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.bb2;

/* loaded from: classes15.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f372623d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(0);
        this.f372623d = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("relsese musicId:");
        d dVar = this.f372623d;
        sb6.append(dVar.f372626e.getString(0));
        sb6.append(",musicName:");
        bb2 bb2Var = dVar.f372626e;
        sb6.append(bb2Var.getString(2));
        m2.j("FinderImgFeedMusicPlayer", sb6.toString(), null);
        dVar.stop();
        h0 h0Var = dVar.f372627f;
        if (h0Var != null) {
            h0Var.b(dVar);
        }
        StringBuilder sb7 = new StringBuilder("release player: ");
        h0 h0Var2 = dVar.f372627f;
        sb7.append(h0Var2 != null ? Integer.valueOf(h0Var2.hashCode()) : null);
        sb7.append(", musicId=");
        sb7.append(bb2Var.getString(0));
        m2.j("FinderImgFeedMusicPlayer", sb7.toString(), null);
        h0 h0Var3 = dVar.f372627f;
        if (h0Var3 != null) {
            h0Var3.release();
        }
        dVar.f372627f = null;
        return f0.f319900a;
    }
}
