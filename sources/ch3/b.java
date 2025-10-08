package ch3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.pluginsdk.model.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import rg0.j1;
import xp4.d4;

/* loaded from: classes7.dex */
public final class b implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final d f23817d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f23818e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f23819f;

    /* renamed from: g, reason: collision with root package name */
    public String f23820g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m f23821h;

    public b(m mVar, d dVar) {
        this.f23821h = mVar;
        this.f23817d = dVar;
    }

    public final void a(boolean z16, boolean z17, String str, String str2) {
        j1.d().s(30, this);
        d dVar = this.f23817d;
        if (dVar != null) {
            dVar.a(z16, z17, str, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        if (scene.getType() != 30) {
            m2.s("MicroMsg.RadarAddContact", "not expected scene,  type = " + scene.getType(), null);
            return;
        }
        m mVar = this.f23821h;
        if (((a3) ((gr.l) scene)).f178571g == 2) {
            if (i16 == 0 && i17 == 0) {
                a(false, true, this.f23820g, "");
                return;
            }
            if (i16 == 4 && i17 == -34) {
                str = mVar.f23849e.getString(R.string.fbm);
            } else if (i16 == 4 && i17 == -94) {
                str = mVar.f23849e.getString(R.string.fbp);
            } else if (i16 != 4 || ((i17 != -24 && i17 != -101) || str == null)) {
                str = mVar.f23849e.getString(R.string.iil);
            }
            kotlin.jvm.internal.o.d(str);
            a(false, false, this.f23820g, str);
            return;
        }
        if (i16 == 0 && i17 == 0) {
            a(true, false, this.f23820g, "");
            return;
        }
        if (i17 == -44) {
            gr.k kVar = (gr.k) n0.c(gr.k.class);
            Context context = mVar.f23849e;
            ((fr.a) kVar).getClass();
            new d4(context, null).g(this.f23818e, this.f23819f);
            return;
        }
        if (i17 == -87) {
            a(false, false, this.f23820g, mVar.f23849e.getString(R.string.f46922bc5));
            return;
        }
        if (i17 != -24 || x8.K0(str)) {
            a(false, false, this.f23820g, (i16 == 4 && i17 == -22) ? mVar.f23849e.getString(R.string.f45826dl) : mVar.f23849e.getString(R.string.f45825dk));
            return;
        }
        String str2 = this.f23820g;
        if (str == null) {
            str = "";
        }
        a(false, false, str2, str);
    }
}
