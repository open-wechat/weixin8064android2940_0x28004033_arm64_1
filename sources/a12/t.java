package a12;

import android.content.DialogInterface;
import com.tencent.mm.plugin.fav.ui.widget.FavTagPanel;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import tw4.b7;
import vz1.a4;
import vz1.g4;

/* loaded from: classes3.dex */
public class t implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b7 f522e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f523f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o55.r f524g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FavTagPanel f525h;

    public t(FavTagPanel favTagPanel, List list, b7 b7Var, y yVar, o55.r rVar) {
        this.f525h = favTagPanel;
        this.f521d = list;
        this.f522e = b7Var;
        this.f523f = yVar;
        this.f524g = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        a4 a4VarVb = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).vb();
        final b7 b7Var = this.f522e;
        final y yVar = this.f523f;
        final o55.r rVar = this.f524g;
        di5.l lVar = new di5.l() { // from class: a12.t$$a
            @Override // di5.l
            public final Object invoke(Object obj) {
                Boolean bool = (Boolean) obj;
                final t tVar = this.f526d;
                tVar.getClass();
                m2.j("MicroMsg.FavTagPanel", "delete tag result = " + bool, null);
                if (bool.booleanValue()) {
                    final b7 b7Var2 = b7Var;
                    final y yVar2 = yVar;
                    final o55.r rVar2 = rVar;
                    zc1.k0.b(new Runnable() { // from class: a12.t$$b
                        @Override // java.lang.Runnable
                        public final void run() {
                            t tVar2 = tVar;
                            tVar2.getClass();
                            b7 b7Var3 = b7Var2;
                            tVar2.f525h.removeView(b7Var3.f367584b);
                            yVar2.b(b7Var3.f367583a);
                            rVar2.a();
                        }
                    });
                }
                ql3.f.INSTANCE.c(29434, 6);
                return null;
            }
        };
        a02.l lVar2 = (a02.l) a4VarVb;
        List list = this.f521d;
        kotlin.jvm.internal.o.g(list, "list");
        us4.i.d(lVar2.N3(), null, new a02.f(lVar2, list, lVar, null), 1, null);
    }
}
